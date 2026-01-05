package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.AssetPurchaseOrdersMapper;
import com.ruoyi.stock.mapper.AssetPurchasePaymentDeductionDetailMapper;
import com.ruoyi.stock.service.IAssetPurchaseOrdersService;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.ISupplierInfoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.AssetPurchasePaymentBillMapper;
import com.ruoyi.stock.service.IAssetPurchasePaymentBillService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 资产采购付款单Service业务层处理
 * 
 * @author mirson
 * @date 2025-05-10
 */
@Service
public class AssetPurchasePaymentBillServiceImpl implements IAssetPurchasePaymentBillService 
{
    private static final Logger log = LoggerFactory.getLogger(AssetPurchasePaymentBillServiceImpl.class);

    @Autowired
    private AssetPurchasePaymentBillMapper assetPurchasePaymentBillMapper;

    @Autowired
    private AssetPurchasePaymentDeductionDetailMapper purchasePaymentDeductionDetailMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IAssetPurchaseOrdersService assetPurchaseOrdersService;

    @Autowired
    private ISupplierInfoService supplierInfoService;

    @Autowired
    private AssetPurchaseOrdersMapper assetPurchaseOrdersMapper;

    /**
     * 查询资产采购付款单
     * 
     * @param id 资产采购付款单主键
     * @return 资产采购付款单
     */
    @Override
    public AssetPurchasePaymentBill selectAssetPurchasePaymentBillById(String source, Long id)
    {

        if("form".equalsIgnoreCase(source) || "approve".equalsIgnoreCase(source)) {
            AssetPurchasePaymentBill paymentBill = assetPurchasePaymentBillMapper.selectAssetPurchasePaymentBillById(id);
            if(null == paymentBill) {
                throw new ServiceException("未找到资产采购付款单信息");
            }
            AssetPurchasePaymentDeductionDetail purchasePaymentDeductionDetail = new AssetPurchasePaymentDeductionDetail();
            purchasePaymentDeductionDetail.setAssetPurchasePaymentBillId(id);
            paymentBill.setPurchasePaymentDeductionDetailList(purchasePaymentDeductionDetailMapper.selectAssetPurchasePaymentDeductionDetailList(purchasePaymentDeductionDetail));

            return paymentBill;
        }else {
            // 根据采购订单， 生成采购付款单
            AssetPurchaseOrders purchaseOrders = assetPurchaseOrdersService.selectAssetPurchaseOrdersById(id);
            if(null == purchaseOrders) {
                throw new ServiceException("未找到资产采购订单.");
            }
            AssetPurchasePaymentBill purchasePaymentBill = new AssetPurchasePaymentBill();
            BeanUtils.copyProperties(purchaseOrders, purchasePaymentBill, "id", "purchaseOrderDetailsList");

            purchasePaymentBill.setPaymentType("材料采购");
            purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
            if(null != purchaseOrders.getSupplierCode()) {
                SupplierInfo supplierInfo = supplierInfoService.selectSupplierInfoByCode(purchasePaymentBill.getSupplierCode(), null);
                if(null != supplierInfo) {
                    purchasePaymentBill.setSupplierCode(supplierInfo.getSupplierCode());
                    purchasePaymentBill.setSupplierName(supplierInfo.getSupplierName());
                    purchasePaymentBill.setBankOfDeposit(supplierInfo.getBankOfDepositPrimary());
                    purchasePaymentBill.setAccountName(supplierInfo.getAccountNamePrimary());
                    purchasePaymentBill.setAccountNumber(supplierInfo.getAccountNumberPrimary());
                }
            }
            purchasePaymentBill.setRequestedPaymentAmount(BigDecimal.ZERO);
            purchasePaymentBill.setDeductionAmount(BigDecimal.ZERO);
            purchasePaymentBill.setActualPaymentAmount(BigDecimal.ZERO);
//            if(null != purchaseOrders.getSalesDetailId()) {
//                SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(purchaseOrders.getSalesDetailId());
//                if(null != salesDetail) {
//                    purchasePaymentBill.setFactory(salesDetail.getFactory());
//                }
//            }
            // 采购扣款明细, 置空, 防止前台报错
            purchasePaymentBill.setPurchasePaymentDeductionDetailList(new ArrayList<>());
            // 采购付款明细
            List<AssetPurchasePaymentDetail> purchasePaymentDetailList  = new ArrayList<>();
            purchasePaymentBill.setAssetPurchasePaymentDetailList(purchasePaymentDetailList);

            List<AssetPurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrders.getAssetPurchaseOrderDetailsList();
            if(null != purchaseOrderDetailsList && purchaseOrderDetailsList.size() > 0) {
                for(AssetPurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                    AssetPurchasePaymentDetail paymentDetail = new AssetPurchasePaymentDetail();
                    BeanUtils.copyProperties(orderDetails, paymentDetail, "id");
                    paymentDetail.setAssetPurchaseOrdersId(purchaseOrders.getId());
                    paymentDetail.setAssetPurchaseOrdersDetailsId(orderDetails.getId());
                    paymentDetail.setAssetPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
                    paymentDetail.setStandardOrder(purchaseOrders.getStandardOrderNumber());
                    paymentDetail.setPaymentQuantity(orderDetails.getPaymentedQuantity() == null ? BigDecimal.ZERO : orderDetails.getPaymentedQuantity());
                    paymentDetail.setPaymentAmount(orderDetails.getPaymentedAmount() == null ? BigDecimal.ZERO : orderDetails.getPaymentedAmount());
                    paymentDetail.setCurrentPaymentAmount(BigDecimal.ZERO);
                    paymentDetail.setCurrentPaymentQuantity(BigDecimal.ZERO);
                    paymentDetail.setPaymentDescription("");
                    purchasePaymentDetailList.add(paymentDetail);
                }
            }

            return purchasePaymentBill;
        }

    }

    /**
     * 查询资产采购付款单列表
     * 
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 资产采购付款单
     */
    @Override
    public List<AssetPurchasePaymentBill> selectAssetPurchasePaymentBillList(AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        return assetPurchasePaymentBillMapper.selectAssetPurchasePaymentBillList(assetPurchasePaymentBill);
    }

    /**
     * 新增资产采购付款单
     * 
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertAssetPurchasePaymentBill(AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        assetPurchasePaymentBill.setApplicant(assetPurchasePaymentBill.getCreator());
        assetPurchasePaymentBill.setDocumentDate(new Date());
        assetPurchasePaymentBill.setPaymentStatus(Constants.PAYMENT_INIT);
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(assetPurchasePaymentBill.getPaymentNumber())) {
            assetPurchasePaymentBill.setPaymentNumber(assistService.getAndUpdateAssetPaymentNo());
        }

        int rows = assetPurchasePaymentBillMapper.insertAssetPurchasePaymentBill(assetPurchasePaymentBill);
        insertAssetPurchasePaymentDetail(assetPurchasePaymentBill);
        insertAssetPaymentDeductionDetail(assetPurchasePaymentBill);
        return rows;
    }

    /**
     * 新增采购付款单扣款明细对象信息
     */
    @Transactional
    public void insertAssetPaymentDeductionDetail(AssetPurchasePaymentBill purchasePaymentBill)
    {
        List<AssetPurchasePaymentDeductionDetail> purchasePaymentDeductionDetailList = purchasePaymentBill.getPurchasePaymentDeductionDetailList();
        Long id = purchasePaymentBill.getId();
        if (StringUtils.isNotNull(purchasePaymentDeductionDetailList))
        {
            for (AssetPurchasePaymentDeductionDetail purchasePaymentDeductionDetail : purchasePaymentDeductionDetailList)
            {
                purchasePaymentDeductionDetail.setAssetPurchasePaymentBillId(id);
                purchasePaymentDeductionDetail.setCreator(purchasePaymentBill.getCreator());
                purchasePaymentDeductionDetail.setCreationTime(purchasePaymentBill.getCreationTime());
                purchasePaymentDeductionDetail.setModifier(purchasePaymentBill.getModifier());
                purchasePaymentDeductionDetail.setModificationTime(purchasePaymentBill.getModificationTime());
                purchasePaymentDeductionDetail.setFormStatus(purchasePaymentBill.getFormStatus());
                purchasePaymentDeductionDetailMapper.insertAssetPurchasePaymentDeductionDetail(purchasePaymentDeductionDetail);
            }
        }
    }


    /**
     * 修改资产采购付款单
     * 
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetPurchasePaymentBill(AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(assetPurchasePaymentBill.getPaymentNumber())) {
            assetPurchasePaymentBill.setPaymentNumber(assistService.getAndUpdateAssetPaymentNo());
        }

        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDetailByAssetPurchasePaymentBillId(assetPurchasePaymentBill.getId());
        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDeductionDetailByAssetPurchasePaymentBillId(assetPurchasePaymentBill.getId());
        insertAssetPurchasePaymentDetail(assetPurchasePaymentBill);
        insertAssetPaymentDeductionDetail(assetPurchasePaymentBill);
        return assetPurchasePaymentBillMapper.updateAssetPurchasePaymentBill(assetPurchasePaymentBill);
    }

    /**
     * 更新表单状态
     * @param  assetPurchasePaymentBill 资产采购付款单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetPurchasePaymentBill assetPurchasePaymentBill, String opt){
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(assetPurchasePaymentBill.getPaymentNumber())) {
            assetPurchasePaymentBill.setPaymentNumber(assistService.getAndUpdateAssetPaymentNo());
        }
        AssetPurchasePaymentBill updateAssetPurchasePaymentBill = new AssetPurchasePaymentBill();
        updateAssetPurchasePaymentBill.setId(assetPurchasePaymentBill.getId());
        updateAssetPurchasePaymentBill.setFormStatus(assetPurchasePaymentBill.getFormStatus());
        updateAssetPurchasePaymentBill.setUpdateBy(assetPurchasePaymentBill.getUpdateBy());
        updateAssetPurchasePaymentBill.setUpdateTime(assetPurchasePaymentBill.getUpdateTime());
        updateAssetPurchasePaymentBill.setApprover(assetPurchasePaymentBill.getApprover());
        updateAssetPurchasePaymentBill.setApprovalDate(assetPurchasePaymentBill.getApprovalDate());
        return assetPurchasePaymentBillMapper.updateAssetPurchasePaymentBill(updateAssetPurchasePaymentBill);
    }



    /**
     * 审批表单
     * @param purchasePaymentBill
     * @param opt
     * @return
     */
    @Transactional
    @Override
    public int approve(AssetPurchasePaymentBill purchasePaymentBill, String opt){
        if("Y".equalsIgnoreCase(opt)) {
            purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        List<AssetPurchasePaymentDetail> paymentDetailList = purchasePaymentBill.getAssetPurchasePaymentDetailList();
        if(null != paymentDetailList && paymentDetailList.size() > 0) {
            BigDecimal totalPayedAmount = BigDecimal.ZERO;
            Long purchaseId = 0L;
            // 更新采购单的付款信息
            for(AssetPurchasePaymentDetail paymentDetail : paymentDetailList) {

                AssetPurchaseOrderDetails purchaseOrderDetails = assetPurchaseOrdersMapper.selectAssetPurchaseOrderDetailsById(paymentDetail.getAssetPurchaseOrdersDetailsId());
                if(null == purchaseOrderDetails) {
                    throw new ServiceException("资产采购订单明细不存在.");
                }

                purchaseId = purchaseOrderDetails.getAssetPurchaseOrdersId();

                if("Y".equalsIgnoreCase(opt)) {
                    // 审批通过
                    purchaseOrderDetails.setPaymentedAmount(DecimalUtil.null2Zero(purchaseOrderDetails.getPaymentedAmount()).add(paymentDetail.getCurrentPaymentAmount()));
                    purchaseOrderDetails.setPaymentedQuantity(DecimalUtil.null2Zero(purchaseOrderDetails.getPaymentedQuantity()).add(paymentDetail.getCurrentPaymentQuantity()));
                }else {
                    // 反审
                    purchaseOrderDetails.setPaymentedAmount(DecimalUtil.null2Zero(purchaseOrderDetails.getPaymentedAmount()).subtract(paymentDetail.getCurrentPaymentAmount()));
                    purchaseOrderDetails.setPaymentedQuantity(DecimalUtil.null2Zero(purchaseOrderDetails.getPaymentedQuantity()).subtract(paymentDetail.getCurrentPaymentQuantity()));
                }
                // 已付款金额
                purchaseOrderDetails.setPayedAmount(purchaseOrderDetails.getPaymentedAmount());
                totalPayedAmount = totalPayedAmount.add(purchaseOrderDetails.getPaymentedAmount());
                // 未付款金额
                purchaseOrderDetails.setNonPayAmount(purchaseOrderDetails.getTaxInclusivePurchaseAmount().subtract(purchaseOrderDetails.getPaymentedAmount()));
                // 更新返写采购订单明细的付款金额
                assetPurchaseOrdersMapper.updateAssetPurchaseOrderDetails(purchaseOrderDetails);
                // 更新所有采购付款明细的已付款金额
                assetPurchasePaymentBillMapper.updateAssetPurchasePaymentDetailPaymentInfoByOrderDetailId(paymentDetail.getAssetPurchaseOrdersDetailsId());
            }

            AssetPurchaseOrders purchaseOrders = assetPurchaseOrdersMapper.selectAssetPurchaseOrdersById(purchaseId);
            if(null != purchaseOrders) {
                purchaseOrders.setPayedAmount(totalPayedAmount);
                purchaseOrders.setNonPayAmount(purchaseOrders.getTotalTaxInclusiveAmount().subtract(purchaseOrders.getPayedAmount()));
                assetPurchaseOrdersMapper.updateAssetPurchaseOrders(purchaseOrders);
            }

        }

        return updateFormStatus(purchasePaymentBill, opt);
    }

    /**
     * 更新付款状态
     *
     * @param purchasePaymentBill
     * @return
     */
    @Override
    public int updatePaymentStatus(PurchasePaymentBill purchasePaymentBill) {
        AssetPurchasePaymentBill updatePurchasePaymentBill = new AssetPurchasePaymentBill();
        updatePurchasePaymentBill.setId(purchasePaymentBill.getId());
        updatePurchasePaymentBill.setUpdateBy(purchasePaymentBill.getUpdateBy());
        updatePurchasePaymentBill.setUpdateTime(purchasePaymentBill.getUpdateTime());
        updatePurchasePaymentBill.setPaymentDate(purchasePaymentBill.getPaymentDate());
        updatePurchasePaymentBill.setPaymentStatus(purchasePaymentBill.getPaymentStatus());
        return assetPurchasePaymentBillMapper.updateAssetPurchasePaymentBill(updatePurchasePaymentBill);
    }

    /**
     * 修改资产采购付款单
     *
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetPurchasePaymentBillWithoutNullCheck(AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(assetPurchasePaymentBill.getPaymentNumber())) {
            assetPurchasePaymentBill.setPaymentNumber(assistService.getAndUpdateAssetPaymentNo());
        }
        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDetailByAssetPurchasePaymentBillId(assetPurchasePaymentBill.getId());
        insertAssetPurchasePaymentDetail(assetPurchasePaymentBill);
        return assetPurchasePaymentBillMapper.updateAssetPurchasePaymentBillWithoutNullCheck(assetPurchasePaymentBill);
    }


    /**
     * 批量删除资产采购付款单
     * 
     * @param ids 需要删除的资产采购付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetPurchasePaymentBillByIds(Long[] ids)
    {
        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDetailByAssetPurchasePaymentBillIds(ids);
        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDeductionDetailByAssetPurchasePaymentBillIds(ids);
        return assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentBillByIds(ids);
    }

    /**
     * 删除资产采购付款单信息
     * 
     * @param id 资产采购付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetPurchasePaymentBillById(Long id)
    {
        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDetailByAssetPurchasePaymentBillId(id);
        assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentDeductionDetailByAssetPurchasePaymentBillId(id);
        return assetPurchasePaymentBillMapper.deleteAssetPurchasePaymentBillById(id);
    }

    /**
     * 新增资产采购付款明细信息
     * 
     * @param assetPurchasePaymentBill 资产采购付款单对象
     */
    public void insertAssetPurchasePaymentDetail(AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        List<AssetPurchasePaymentDetail> assetPurchasePaymentDetailList = assetPurchasePaymentBill.getAssetPurchasePaymentDetailList();
        Long id = assetPurchasePaymentBill.getId();
        if (StringUtils.isNotNull(assetPurchasePaymentDetailList))
        {
            List<AssetPurchasePaymentDetail> list = new ArrayList<AssetPurchasePaymentDetail>();
            for (AssetPurchasePaymentDetail assetPurchasePaymentDetail : assetPurchasePaymentDetailList)
            {
                assetPurchasePaymentDetail.setAssetPurchasePaymentBillId(id);
                list.add(assetPurchasePaymentDetail);
            }
            if (list.size() > 0)
            {
                assetPurchasePaymentBillMapper.batchAssetPurchasePaymentDetail(list);
            }
        }
    }
}

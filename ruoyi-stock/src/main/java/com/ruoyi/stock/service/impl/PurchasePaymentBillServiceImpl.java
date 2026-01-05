package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.RedissonLock;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.PurchaseOrdersMapper;
import com.ruoyi.stock.mapper.PurchasePaymentBillMapper;
import com.ruoyi.stock.mapper.PurchasePaymentDeductionDetailMapper;
import com.ruoyi.stock.mapper.SalesDetailMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IPurchaseOrdersService;
import com.ruoyi.stock.service.IPurchasePaymentBillService;
import com.ruoyi.stock.service.ISupplierInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 采购付款单Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-21
 */
@Service
public class PurchasePaymentBillServiceImpl implements IPurchasePaymentBillService {
    private static final Logger log = LoggerFactory.getLogger(PurchasePaymentBillServiceImpl.class);

    @Autowired
    private PurchasePaymentBillMapper purchasePaymentBillMapper;

    @Autowired
    private PurchasePaymentDeductionDetailMapper purchasePaymentDeductionDetailMapper;

    @Autowired
    private PurchaseOrdersMapper purchaseOrdersMapper;

    @Autowired
    private IPurchaseOrdersService purchaseOrdersService;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private ISupplierInfoService supplierInfoService;

    @Autowired
    private SalesDetailMapper salesDetailMapper;

    @Autowired
    private RedissonLock redissonLock;

    /**
     * 查询采购付款单
     *
     * @param id 采购付款单主键
     * @return 采购付款单
     */
    @Override
    public PurchasePaymentBill selectPurchasePaymentBillById(String source, Long id) {

        if("form".equalsIgnoreCase(source) || "approve".equalsIgnoreCase(source)) {
            PurchasePaymentBill purchasePaymentBill = purchasePaymentBillMapper.selectPurchasePaymentBillById(id);
            if(null == purchasePaymentBill) {
                throw new ServiceException("采购付款单不存在.");
            }
            PurchasePaymentDeductionDetail purchasePaymentDeductionDetail = new PurchasePaymentDeductionDetail();
            purchasePaymentDeductionDetail.setPurchasePaymentBillId(id);
            purchasePaymentBill.setPurchasePaymentDeductionDetailList(purchasePaymentDeductionDetailMapper.selectPurchasePaymentDeductionDetailList(purchasePaymentDeductionDetail));
            return purchasePaymentBill;
        } else {
            // 根据采购订单， 生成采购付款单
            PurchaseOrders purchaseOrders = purchaseOrdersService.selectPurchaseOrdersById(id);
            if(null == purchaseOrders) {
                throw new ServiceException("未找到采购订单.");
            }
            PurchasePaymentBill purchasePaymentBill = new PurchasePaymentBill();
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
            if(null != purchaseOrders.getSalesDetailId()) {
                SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(purchaseOrders.getSalesDetailId());
                if(null != salesDetail) {
                    purchasePaymentBill.setFactory(salesDetail.getFactory());
                }
            }
            // 采购扣款明细, 置空, 防止前台报错
            purchasePaymentBill.setPurchasePaymentDeductionDetailList(new ArrayList<>());
            // 采购付款明细
            List<PurchasePaymentDetail> purchasePaymentDetailList  = new ArrayList<>();
            purchasePaymentBill.setPurchasePaymentDetailList(purchasePaymentDetailList);

            List<PurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrders.getPurchaseOrderDetailsList();
            if(null != purchaseOrderDetailsList && purchaseOrderDetailsList.size() > 0) {
                for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                    PurchasePaymentDetail paymentDetail = new PurchasePaymentDetail();
                    BeanUtils.copyProperties(orderDetails, paymentDetail, "id");
                    paymentDetail.setPurchaseOrderId(purchaseOrders.getId());
                    paymentDetail.setPurchaseOrderDetailsId(orderDetails.getId());
                    paymentDetail.setPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
                    paymentDetail.setPurchaseTaskNumber(purchaseOrders.getPurchaseTaskNumber());
                    paymentDetail.setStandardOrder(purchaseOrders.getStandardOrderNumber());
                    paymentDetail.setCurrency(purchaseOrders.getCurrency());
                    paymentDetail.setPaymentQuantity(BigDecimal.ZERO);
                    paymentDetail.setPaymentAmount(BigDecimal.ZERO);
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
     * 查询采购付款单列表
     *
     * @param purchasePaymentBill 采购付款单
     * @return 采购付款单
     */
    @Override
    public List<PurchasePaymentBill> selectPurchasePaymentBillList(PurchasePaymentBill purchasePaymentBill) {
        return purchasePaymentBillMapper.selectPurchasePaymentBillList(purchasePaymentBill);
    }

    /**
     * 生成月结单
     *
     * @param id
     * @param username
     * @return
     */
    @Transactional
    @Override
    public int generateMonthStatement(Long id, String username) {
        String[] lastMonths = DateUtils.getLastMonthStartAndEndDates();
        PurchasePaymentBill purchasePaymentBillDB = purchasePaymentBillMapper.selectPurchasePaymentBillBySettlement(lastMonths[0], lastMonths[1]);
        if (null != purchasePaymentBillDB) {
            throw new ServiceException("已生成" + lastMonths[0] +  "的采购月结单. id:" +  purchasePaymentBillDB.getId() + ", 供应商名称: " + purchasePaymentBillDB.getSupplierName());
        }

        boolean getLock = redissonLock.lock(Constants.LOCK_PURCHASE_STATEMENT, 300);
        if(!getLock) {
            throw new ServiceException("采购月结单正在处理, 请稍后重试!");
        }
        int result = 0;
        try {
            List<PurchaseOrders> purchaseOrdersList = purchaseOrdersMapper.selectPurchaseOrdersListByMonth(lastMonths[0], lastMonths[1]);
            ZoneId zoneId = ZoneId.systemDefault();
            LocalDateTime localDateTime = LocalDate.now().minusMonths(1).withDayOfMonth(1).atStartOfDay();
            Date settlementDate = Date.from(localDateTime.atZone(zoneId).toInstant());
            log.warn("生成采购月结单, 日期{}, 共{}条数据.", lastMonths[0], purchaseOrdersList.size());
            if (null != purchaseOrdersList && purchaseOrdersList.size() > 0) {
                // 根据supplierCode属性进行分组
                Map<String, List<PurchaseOrders>> groupedBySupplierCode = purchaseOrdersList.stream()
                        .collect(Collectors.groupingBy(PurchaseOrders::getSupplierCode));
                log.warn("生成采购月结单, 供应商数量: {}", groupedBySupplierCode.keySet().size());
                Date curDate = new Date();
                for (Map.Entry<String, List<PurchaseOrders>> current : groupedBySupplierCode.entrySet()) {
                    log.warn("生成采购月结单, 供应商: {}, 该供应商的订单数: {}", current.getKey(), current.getValue().size());
                    List<PurchaseOrders> billList = current.getValue();

                    // 根据采购订单， 生成采购付款单
                    PurchaseOrders purchaseOrders = billList.get(0);

                    PurchasePaymentBill purchasePaymentBill = new PurchasePaymentBill();
                    BeanUtils.copyProperties(purchaseOrders, purchasePaymentBill, "id", "purchaseOrderDetailsList");

                    purchasePaymentBill.setPaymentType("材料采购");
                    purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
                    if (null != purchaseOrders.getSupplierCode()) {
                        SupplierInfo supplierInfo = supplierInfoService.selectSupplierInfoByCode(purchaseOrders.getSupplierCode(), null);
                        if (null != supplierInfo) {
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
                    if(null != purchaseOrders.getSalesDetailId()) {
                        SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(purchaseOrders.getSalesDetailId());
                        if(null != salesDetail) {
                            purchasePaymentBill.setFactory(salesDetail.getFactory());
                        }
                    }
                    purchasePaymentBill.setSettlementStatus(Constants.STATUS_YES);
                    purchasePaymentBill.setSettlementDate(settlementDate);
                    purchasePaymentBill.setCreator(username);
                    purchasePaymentBill.setCreationTime(curDate);
                    purchasePaymentBill.setModifier(username);
                    purchasePaymentBill.setModificationTime(curDate);

                    // 采购扣款明细, 置空, 防止前台报错
                    purchasePaymentBill.setPurchasePaymentDeductionDetailList(new ArrayList<>());
                    // 采购付款明细
                    List<PurchasePaymentDetail> purchasePaymentDetailList  = new ArrayList<>();
                    purchasePaymentBill.setPurchasePaymentDetailList(purchasePaymentDetailList);
                    BigDecimal totalRequestedPaymentAmount = new BigDecimal(0);
                    for(PurchaseOrders purchaseOrdersBill : billList) {
                        List<PurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrdersMapper.selectPurchaseOrderDetailsByPurchaseId(purchaseOrdersBill.getId());
                        if(null != purchaseOrderDetailsList && purchaseOrderDetailsList.size() > 0) {
                            for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                                PurchasePaymentDetail paymentDetail = new PurchasePaymentDetail();
                                BeanUtils.copyProperties(orderDetails, paymentDetail, "id");
                                paymentDetail.setPurchaseOrderId(purchaseOrdersBill.getId());
                                paymentDetail.setPurchaseOrderDetailsId(orderDetails.getId());
                                paymentDetail.setPurchaseOrderNumber(purchaseOrdersBill.getPurchaseOrderNumber());
                                paymentDetail.setPurchaseTaskNumber(purchaseOrdersBill.getPurchaseTaskNumber());
                                paymentDetail.setStandardOrder(purchaseOrdersBill.getStandardOrderNumber());
                                paymentDetail.setCurrency(purchaseOrdersBill.getCurrency());
                                paymentDetail.setReceivedQuantity(orderDetails.getTotalReceivedQuantity());
                                paymentDetail.setCurrentPaymentQuantity(orderDetails.getTotalReceivedQuantity());
                                paymentDetail.setCurrentPaymentAmount(DecimalUtil.null2Zero(paymentDetail.getCurrentPaymentQuantity())
                                        .multiply(DecimalUtil.null2Zero(orderDetails.getPurchaseUnitPrice())));
                                paymentDetail.setPaymentQuantity(BigDecimal.ZERO);
                                paymentDetail.setPaymentAmount(BigDecimal.ZERO);
                                paymentDetail.setPaymentDescription("");
                                purchasePaymentDetailList.add(paymentDetail);
                                // 申请付款金额
                                totalRequestedPaymentAmount = totalRequestedPaymentAmount.add(paymentDetail.getCurrentPaymentAmount());
                            }
                        }
                    }

                    purchasePaymentBill.setRequestedPaymentAmount(totalRequestedPaymentAmount);
                    purchasePaymentBill.setActualPaymentAmount(purchasePaymentBill.getRequestedPaymentAmount());

                    insertPurchasePaymentBill(purchasePaymentBill);
                }

            }
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("处理异常: " + e.getMessage());
        }finally {
            redissonLock.unlock(Constants.LOCK_PURCHASE_STATEMENT);
        }


        return result;
    }
    /**
     * 新增采购付款单
     *
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPurchasePaymentBill(PurchasePaymentBill purchasePaymentBill) {
        purchasePaymentBill.setApplicant(purchasePaymentBill.getCreator());
        purchasePaymentBill.setDocumentDate(new Date());
        purchasePaymentBill.setPaymentStatus(Constants.PAYMENT_INIT);
        if (Constants.BILL_STATUS_SUBMIT.equals(purchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(purchasePaymentBill.getPaymentNumber())) {
            purchasePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        int rows = purchasePaymentBillMapper.insertPurchasePaymentBill(purchasePaymentBill);
        insertPurchasePaymentDetail(purchasePaymentBill);
        insertPurchasePaymentDeductionDetail(purchasePaymentBill);
        return rows;
    }

    /**
     * 修改采购付款单
     *
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchasePaymentBill(PurchasePaymentBill purchasePaymentBill) {
        if (Constants.BILL_STATUS_SUBMIT.equals(purchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(purchasePaymentBill.getPaymentNumber())) {
            purchasePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }

        purchasePaymentBillMapper.deletePurchasePaymentDetailByPurchasePaymentBillId(purchasePaymentBill.getId());
        purchasePaymentBillMapper.deletePurchasePaymentDeductionDetailByPurchasePaymentBillId(purchasePaymentBill.getId());
        insertPurchasePaymentDetail(purchasePaymentBill);
        insertPurchasePaymentDeductionDetail(purchasePaymentBill);

        return purchasePaymentBillMapper.updatePurchasePaymentBill(purchasePaymentBill);
    }

    /**
     * 审批表单
     * @param purchasePaymentBill
     * @param opt
     * @return
     */
    @Override
    @Transactional
    public int approve(PurchasePaymentBill purchasePaymentBill, String opt){
        if("Y".equalsIgnoreCase(opt)) {
            purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        List<PurchasePaymentDetail> paymentDetailList = purchasePaymentBill.getPurchasePaymentDetailList();
        if(null != paymentDetailList && paymentDetailList.size() > 0) {
            BigDecimal totalPayedAmount = BigDecimal.ZERO;
            Long purchaseId = 0L;
            // 更新采购单的付款信息
            for(PurchasePaymentDetail paymentDetail : paymentDetailList) {

                PurchaseOrderDetails purchaseOrderDetails = purchaseOrdersMapper.selectPurchaseOrderDetailsById(paymentDetail.getPurchaseOrderDetailsId());
                if(null == purchaseOrderDetails) {
                    throw new ServiceException("采购订单明细不存在.");
                }

                purchaseId = purchaseOrderDetails.getPurchaseOrdersId();

                if("Y".equalsIgnoreCase(opt)) {
                    // 审批通过
                    purchaseOrderDetails.setPaymentedAmount(DecimalUtil.null2Zero(purchaseOrderDetails.getPaymentedAmount()).add(paymentDetail.getCurrentPaymentAmount()));
                    purchaseOrderDetails.setPaymentedQuantity(DecimalUtil.null2Zero(purchaseOrderDetails.getPaymentedQuantity()).add(paymentDetail.getCurrentPaymentQuantity()));
                }else {
                    // 反审
                    purchaseOrderDetails.setPaymentedAmount(purchaseOrderDetails.getPaymentedAmount().subtract(paymentDetail.getCurrentPaymentAmount()));
                    purchaseOrderDetails.setPaymentedQuantity(purchaseOrderDetails.getPaymentedQuantity().subtract(paymentDetail.getCurrentPaymentQuantity()));
                }
                // 已付款金额
                purchaseOrderDetails.setPayedAmount(purchaseOrderDetails.getPaymentedAmount());
                totalPayedAmount = totalPayedAmount.add(purchaseOrderDetails.getPaymentedAmount());
                // 未付款金额
                purchaseOrderDetails.setNonPayAmount(purchaseOrderDetails.getTaxInclusivePurchaseAmount().subtract(purchaseOrderDetails.getPaymentedAmount()));
                // 更新返写采购订单明细的付款金额
                purchaseOrdersMapper.updatePurchaseOrderDetails(purchaseOrderDetails);
                // 更新所有采购付款明细的已付款金额
                purchasePaymentBillMapper.updatePurchasePaymentDetailPaymentInfoByOrderDetailId(paymentDetail.getPurchaseOrderDetailsId());
            }

            PurchaseOrders purchaseOrders = purchaseOrdersMapper.selectPurchaseOrdersById(purchaseId);
            if(null != purchaseOrders) {
                purchaseOrders.setPayedAmount(totalPayedAmount);
                purchaseOrders.setNonPayAmount(purchaseOrders.getTotalTaxInclusiveAmount().subtract(purchaseOrders.getPayedAmount()));
                purchaseOrdersMapper.updatePurchaseOrders(purchaseOrders);
            }

        }

        return updateFormStatus(purchasePaymentBill, opt);
    }


    /**
     * 更新表单状态
     *
     * @param purchasePaymentBill 采购付款单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PurchasePaymentBill purchasePaymentBill, String opt) {
        PurchasePaymentBill updatePurchasePaymentBill = new PurchasePaymentBill();
        updatePurchasePaymentBill.setId(purchasePaymentBill.getId());
        updatePurchasePaymentBill.setFormStatus(purchasePaymentBill.getFormStatus());
        updatePurchasePaymentBill.setUpdateBy(purchasePaymentBill.getUpdateBy());
        updatePurchasePaymentBill.setUpdateTime(purchasePaymentBill.getUpdateTime());
        updatePurchasePaymentBill.setApprover(purchasePaymentBill.getApprover());
        updatePurchasePaymentBill.setApprovalDate(purchasePaymentBill.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(purchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(purchasePaymentBill.getPaymentNumber())) {
            purchasePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        return purchasePaymentBillMapper.updatePurchasePaymentBill(updatePurchasePaymentBill);
    }

    /**
     * 更新付款状态
     *
     * @param purchasePaymentBill
     * @return
     */
    @Override
    public int updatePaymentStatus(PurchasePaymentBill purchasePaymentBill) {
        PurchasePaymentBill updatePurchasePaymentBill = new PurchasePaymentBill();
        updatePurchasePaymentBill.setId(purchasePaymentBill.getId());
        updatePurchasePaymentBill.setUpdateBy(purchasePaymentBill.getUpdateBy());
        updatePurchasePaymentBill.setUpdateTime(purchasePaymentBill.getUpdateTime());
        updatePurchasePaymentBill.setPaymentDate(purchasePaymentBill.getPaymentDate());
        updatePurchasePaymentBill.setPaymentStatus(purchasePaymentBill.getPaymentStatus());
        return purchasePaymentBillMapper.updatePurchasePaymentBill(updatePurchasePaymentBill);
    }

    /**
     * 修改采购付款单
     *
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchasePaymentBillWithoutNullCheck(PurchasePaymentBill purchasePaymentBill) {
        if (Constants.BILL_STATUS_SUBMIT.equals(purchasePaymentBill.getFormStatus()) && StringUtils.isEmpty(purchasePaymentBill.getPaymentNumber())) {
            purchasePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        purchasePaymentBillMapper.deletePurchasePaymentDetailByPurchasePaymentBillId(purchasePaymentBill.getId());
        purchasePaymentBillMapper.deletePurchasePaymentDeductionDetailByPurchasePaymentBillId(purchasePaymentBill.getId());
        insertPurchasePaymentDetail(purchasePaymentBill);
        insertPurchasePaymentDeductionDetail(purchasePaymentBill);
        return purchasePaymentBillMapper.updatePurchasePaymentBillWithoutNullCheck(purchasePaymentBill);
    }


    /**
     * 批量删除采购付款单
     *
     * @param ids 需要删除的采购付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchasePaymentBillByIds(Long[] ids) {
        purchasePaymentBillMapper.deletePurchasePaymentDetailByPurchasePaymentBillIds(ids);
        purchasePaymentBillMapper.deletePurchasePaymentDeductionDetailByPurchasePaymentBillIds(ids);
        return purchasePaymentBillMapper.deletePurchasePaymentBillByIds(ids);
    }

    /**
     * 删除采购付款单信息
     *
     * @param id 采购付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchasePaymentBillById(Long id) {
        purchasePaymentBillMapper.deletePurchasePaymentDetailByPurchasePaymentBillId(id);
        purchasePaymentBillMapper.deletePurchasePaymentDeductionDetailByPurchasePaymentBillId(id);
        return purchasePaymentBillMapper.deletePurchasePaymentBillById(id);
    }

    /**
     * 新增采购付款明细信息
     *
     * @param purchasePaymentBill 采购付款单对象
     */
    public void insertPurchasePaymentDetail(PurchasePaymentBill purchasePaymentBill) {
        List<PurchasePaymentDetail> purchasePaymentDetailList = purchasePaymentBill.getPurchasePaymentDetailList();
        Long id = purchasePaymentBill.getId();
        if (StringUtils.isNotNull(purchasePaymentDetailList)) {
            List<PurchasePaymentDetail> list = new ArrayList<PurchasePaymentDetail>();
            for (PurchasePaymentDetail purchasePaymentDetail : purchasePaymentDetailList) {
                purchasePaymentDetail.setPurchasePaymentBillId(id);
                purchasePaymentDetail.setCreator(purchasePaymentBill.getCreator());
                purchasePaymentDetail.setCreationTime(purchasePaymentBill.getCreationTime());
                purchasePaymentDetail.setModifier(purchasePaymentBill.getModifier());
                purchasePaymentDetail.setModificationTime(purchasePaymentBill.getModificationTime());
                purchasePaymentDetail.setFormStatus(purchasePaymentBill.getFormStatus());
                list.add(purchasePaymentDetail);
            }
            if (list.size() > 0) {
                purchasePaymentBillMapper.batchPurchasePaymentDetail(list);
            }
        }
    }

    /**
     * 新增采购付款单扣款明细对象信息
     */
    @Transactional
    public void insertPurchasePaymentDeductionDetail(PurchasePaymentBill purchasePaymentBill)
    {
        List<PurchasePaymentDeductionDetail> purchasePaymentDeductionDetailList = purchasePaymentBill.getPurchasePaymentDeductionDetailList();
        Long id = purchasePaymentBill.getId();
        if (StringUtils.isNotNull(purchasePaymentDeductionDetailList))
        {
            for (PurchasePaymentDeductionDetail purchasePaymentDeductionDetail : purchasePaymentDeductionDetailList)
            {
                purchasePaymentDeductionDetail.setPurchasePaymentBillId(id);
                purchasePaymentDeductionDetail.setCreator(purchasePaymentBill.getCreator());
                purchasePaymentDeductionDetail.setCreationTime(purchasePaymentBill.getCreationTime());
                purchasePaymentDeductionDetail.setModifier(purchasePaymentBill.getModifier());
                purchasePaymentDeductionDetail.setModificationTime(purchasePaymentBill.getModificationTime());
                purchasePaymentDeductionDetail.setFormStatus(purchasePaymentBill.getFormStatus());
                purchasePaymentDeductionDetailMapper.insertPurchasePaymentDeductionDetail(purchasePaymentDeductionDetail);
            }
        }
    }

}

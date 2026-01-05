package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.ReceiptExpenseDetailsMapper;
import com.ruoyi.stock.mapper.ReceiptMainMapper;
import com.ruoyi.stock.mapper.ReceiptPaymentDetailsMapper;
import com.ruoyi.stock.mapper.SalesMainMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IReceiptMainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 收款单管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-25
 */
@Service
public class ReceiptMainServiceImpl implements IReceiptMainService {
    private static final Logger log = LoggerFactory.getLogger(ReceiptMainServiceImpl.class);

    @Autowired
    private ReceiptMainMapper receiptMainMapper;

    @Autowired
    private ReceiptExpenseDetailsMapper receiptExpenseDetailsMapper;

    @Autowired
    private ReceiptPaymentDetailsMapper receiptPaymentDetailsMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private SalesMainMapper salesMainMapper;

    /**
     * 查询收款单管理
     *
     * @param id 收款单管理主键
     * @return 收款单管理
     */
    @Override
    public ReceiptMain selectReceiptMainById(Long id) {
        ReceiptMain receiptMain = receiptMainMapper.selectReceiptMainById(id);
        if(null == receiptMain) {
            throw new ServiceException("收款单不存在.");
        }
        // 收款费用明细
        ReceiptExpenseDetails queryReceiptExpenseDetails = new ReceiptExpenseDetails();
        queryReceiptExpenseDetails.setReceiptMainId(id);
        List<ReceiptExpenseDetails>  receiptExpenseDetailsList = receiptExpenseDetailsMapper.selectReceiptExpenseDetailsList(queryReceiptExpenseDetails);
        receiptMain.setReceiptExpenseDetailsList(receiptExpenseDetailsList);

        // 收款单收款明细
        ReceiptPaymentDetails queryReceiptPaymentDetails = new ReceiptPaymentDetails();
        queryReceiptPaymentDetails.setReceiptMainId(id);
        List<ReceiptPaymentDetails> receiptPaymentDetailsList = receiptPaymentDetailsMapper.selectReceiptPaymentDetailsList(queryReceiptPaymentDetails);
        receiptMain.setReceiptPaymentDetailsList(receiptPaymentDetailsList);

        return receiptMain;
    }

    /**
     * 查询收款单管理列表
     *
     * @param receiptMain 收款单管理
     * @return 收款单管理
     */
    @Override
    public List<ReceiptMain> selectReceiptMainList(ReceiptMain receiptMain) {
        return receiptMainMapper.selectReceiptMainList(receiptMain);
    }

    /**
     * 新增收款单管理
     *
     * @param receiptMain 收款单管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertReceiptMain(ReceiptMain receiptMain) {
        if (Constants.BILL_STATUS_SUBMIT.equals(receiptMain.getFormStatus()) && StringUtils.isEmpty(receiptMain.getReceiptNumber())) {
            receiptMain.setReceiptNumber(assistService.getAndUpdateWarehouseTransferNo());
        }
        int rows = receiptMainMapper.insertReceiptMain(receiptMain);
        insertReceiptProductDetails(receiptMain);
        insertReceiptExpenseDetails(receiptMain);
        insertReceiptPaymentDetails(receiptMain);
        return rows;
    }

    /**
     * 修改收款单管理
     *
     * @param receiptMain 收款单管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReceiptMain(ReceiptMain receiptMain) {
        if (Constants.BILL_STATUS_SUBMIT.equals(receiptMain.getFormStatus()) && StringUtils.isEmpty(receiptMain.getReceiptNumber())) {
            receiptMain.setReceiptNumber(assistService.getAndUpdateWarehouseTransferNo());
        }

        receiptMainMapper.deleteReceiptProductDetailsByReceiptMainId(receiptMain.getId());
        receiptMainMapper.deleteReceiptPaymentDetailsByReceiptMainId(receiptMain.getId());
        receiptMainMapper.deleteReceiptExpenseDetailsByReceiptMainId(receiptMain.getId());

        insertReceiptProductDetails(receiptMain);
        insertReceiptPaymentDetails(receiptMain);
        insertReceiptExpenseDetails(receiptMain);

        return receiptMainMapper.updateReceiptMain(receiptMain);
    }

    /**
     * 更新表单状态
     *
     * @param receiptMain 收款单管理
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ReceiptMain receiptMain, String opt) {
        ReceiptMain updateReceiptMain = new ReceiptMain();
        updateReceiptMain.setId(receiptMain.getId());
        updateReceiptMain.setFormStatus(receiptMain.getFormStatus());
        updateReceiptMain.setUpdateBy(receiptMain.getUpdateBy());
        updateReceiptMain.setUpdateTime(receiptMain.getUpdateTime());
        updateReceiptMain.setApprover(receiptMain.getApprover());
        updateReceiptMain.setApprovalDate(receiptMain.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(receiptMain.getFormStatus()) && StringUtils.isEmpty(receiptMain.getReceiptNumber())) {
            receiptMain.setReceiptNumber(assistService.getAndUpdateWarehouseTransferNo());
        }
        return receiptMainMapper.updateReceiptMain(updateReceiptMain);
    }

    /**
     * 审批单据
     * @param receiptMain
     * @param opt
     * @return
     */
    @Override
    public int approve(ReceiptMain receiptMain, String opt) {
        int result = 0;
        if("Y".equalsIgnoreCase(opt)) {
            receiptMain.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            receiptMain.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        result = updateFormStatus(receiptMain, opt);

        // 收款金额
        if(null != receiptMain.getReceiptProductDetailsList() && receiptMain.getReceiptProductDetailsList().size() > 0) {
            for(ReceiptProductDetails receiptProductDetails : receiptMain.getReceiptProductDetailsList()) {
                receiptProductDetails.setContractAmount(DecimalUtil.null2Zero(receiptProductDetails.getContractAmount()));
                // 已收款金额
                receiptProductDetails.setReceivedAmount(DecimalUtil.null2Zero(receiptProductDetails.getReceivedAmount()).add(receiptProductDetails.getCurrentReceiptAmount()));
                if(receiptProductDetails.getReceivedAmount().compareTo(receiptProductDetails.getContractAmount()) > 0) {
                    throw new ServiceException("已收款金额: " + receiptProductDetails.getReceivedAmount() + ", 不能超过总金额: " + receiptProductDetails.getContractAmount() );
                }
                // 未收款金额
                receiptProductDetails.setUnreceivedAmount(receiptProductDetails.getContractAmount().subtract(receiptProductDetails.getReceivedAmount()));

                SalesMain salesMain = salesMainMapper.selectSalesMainById(receiptProductDetails.getSalesMainId());
                if(null != salesMain){
                    salesMain.setReceivedAmount(receiptProductDetails.getReceivedAmount());
                    salesMain.setUnreceivedAmount(receiptProductDetails.getUnreceivedAmount());
                    // 更新销售合同收款金额
                    salesMainMapper.updateSalesMain(salesMain);
                    // 更新已关联销售合同的收款单
                    receiptMainMapper.updateReceiptProductReceiveAmount(salesMain.getId(), receiptProductDetails.getReceivedAmount(), receiptProductDetails.getUnreceivedAmount());
                }

            }
        }
        return result;
    }

    /**
     * 核销完成收款单
     *
     * @param id
     * @param amount
     * @param username
     * @return
     */
    @Transactional
    @Override
    public int completeVerification(Long id, BigDecimal amount, String username) {
        ReceiptMain receiptMain = receiptMainMapper.selectReceiptMainById(id);
        if(null == receiptMain) {
            throw new ServiceException("未找到收款单!");
        }
        receiptMain.setModifier(username);
        receiptMain.setModificationTime(new Date());
        if(null == amount) {
            receiptMain.setVerificationStatus("收款完成");
            receiptMain.setVerifiedDate(new Date());
        }else {
            // 核销金额
            receiptMain.setVerifiedAmount(DecimalUtil.null2Zero(receiptMain.getVerifiedAmount()).add(amount));
            if(receiptMain.getVerifiedAmount().compareTo(receiptMain.getTotalAmount()) > 0) {
                throw new ServiceException("已核销金额: " + receiptMain.getVerifiedAmount() + ", 不能超过总金额: " + receiptMain.getTotalAmount() );
            }
            // 未核销金额
            receiptMain.setUnverifiedAmount(DecimalUtil.null2Zero(receiptMain.getTotalAmount()).subtract(receiptMain.getVerifiedAmount()));

            if(receiptMain.getUnverifiedAmount().compareTo(BigDecimal.ZERO) == 0) {
                // 全部核销完成
                receiptMain.setVerificationStatus("收款完成");
            }else {
                receiptMain.setVerificationStatus("部分收款");
            }
            // 生成付款明细
            generateReceiptPaymentDetails(receiptMain, amount);
        }

        return receiptMainMapper.updateReceiptMain(receiptMain);
    }

    /**
     * 生成付款明细
     * @param receiptMain
     * @param amount
     */
    private void generateReceiptPaymentDetails(ReceiptMain receiptMain, BigDecimal amount ) {
        ReceiptPaymentDetails receiptPaymentDetails = new ReceiptPaymentDetails();
        receiptPaymentDetails.setReceiptMainId(receiptMain.getId());
        receiptPaymentDetails.setReceiptNumber(receiptMain.getReceiptNumber());
        receiptPaymentDetails.setReceiptDate(new Date());
        receiptPaymentDetails.setOperatorName(receiptMain.getModifier());
        receiptPaymentDetails.setCurrentReceivedAmount(amount);
        receiptPaymentDetails.setModifier(receiptMain.getModifier());
        receiptPaymentDetails.setModificationTime(receiptMain.getModificationTime());
        receiptPaymentDetails.setCreator(receiptMain.getModifier());
        receiptPaymentDetails.setCreationTime(new Date());


        receiptPaymentDetailsMapper.insertReceiptPaymentDetails(receiptPaymentDetails);
    }

    /**
     * 修改收款单管理
     *
     * @param receiptMain 收款单管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReceiptMainWithoutNullCheck(ReceiptMain receiptMain) {
        if (Constants.BILL_STATUS_SUBMIT.equals(receiptMain.getFormStatus()) && StringUtils.isEmpty(receiptMain.getReceiptNumber())) {
            receiptMain.setReceiptNumber(assistService.getAndUpdateWarehouseTransferNo());
        }
        receiptMainMapper.deleteReceiptProductDetailsByReceiptMainId(receiptMain.getId());
        receiptMainMapper.deleteReceiptPaymentDetailsByReceiptMainId(receiptMain.getId());
        receiptMainMapper.deleteReceiptExpenseDetailsByReceiptMainId(receiptMain.getId());

        insertReceiptProductDetails(receiptMain);
        insertReceiptPaymentDetails(receiptMain);
        insertReceiptExpenseDetails(receiptMain);
        return receiptMainMapper.updateReceiptMainWithoutNullCheck(receiptMain);
    }


    /**
     * 批量删除收款单管理
     *
     * @param ids 需要删除的收款单管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReceiptMainByIds(Long[] ids) {
        receiptMainMapper.deleteReceiptProductDetailsByReceiptMainIds(ids);
        receiptMainMapper.deleteReceiptExpenseDetailsByReceiptMainIds(ids);
        receiptMainMapper.deleteReceiptPaymentDetailsByReceiptMainIds(ids);
        return receiptMainMapper.deleteReceiptMainByIds(ids);
    }

    /**
     * 删除收款单管理信息
     *
     * @param id 收款单管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReceiptMainById(Long id) {
        receiptMainMapper.deleteReceiptProductDetailsByReceiptMainId(id);
        receiptMainMapper.deleteReceiptPaymentDetailsByReceiptMainId(id);
        receiptMainMapper.deleteReceiptExpenseDetailsByReceiptMainId(id);
        return receiptMainMapper.deleteReceiptMainById(id);
    }

    /**
     * 新增收款产品明细信息
     *
     * @param receiptMain 收款单管理对象
     */
    public void insertReceiptProductDetails(ReceiptMain receiptMain) {
        List<ReceiptProductDetails> receiptProductDetailsList = receiptMain.getReceiptProductDetailsList();
        Long id = receiptMain.getId();
        if (StringUtils.isNotNull(receiptProductDetailsList)) {
            List<ReceiptProductDetails> list = new ArrayList<ReceiptProductDetails>();
            for (ReceiptProductDetails receiptProductDetails : receiptProductDetailsList) {
                receiptProductDetails.setReceiptMainId(id);
                receiptProductDetails.setReceiptNumber(receiptMain.getReceiptNumber());
                receiptProductDetails.setCreator(receiptMain.getCreator());
                receiptProductDetails.setCreationTime(receiptMain.getCreationTime());
                receiptProductDetails.setModifier(receiptMain.getModifier());
                receiptProductDetails.setModificationTime(receiptMain.getModificationTime());
                list.add(receiptProductDetails);
            }
            if (list.size() > 0) {
                receiptMainMapper.batchReceiptProductDetails(list);
            }
        }
    }

    /**
     * 新增收款费用明细信息
     *
     * @param receiptMain 收款单管理对象
     */
    private void insertReceiptExpenseDetails(ReceiptMain receiptMain) {
        List<ReceiptExpenseDetails> receiptExpenseDetailsList = receiptMain.getReceiptExpenseDetailsList();
        Long id = receiptMain.getId();
        if (StringUtils.isNotNull(receiptExpenseDetailsList)) {
            for (ReceiptExpenseDetails receiptExpenseDetails : receiptExpenseDetailsList) {
                receiptExpenseDetails.setReceiptMainId(id);
                receiptExpenseDetails.setReceiptNumber(receiptMain.getReceiptNumber());
                receiptExpenseDetails.setCreator(receiptMain.getCreator());
                receiptExpenseDetails.setCreationTime(receiptMain.getCreationTime());
                receiptExpenseDetails.setModifier(receiptMain.getModifier());
                receiptExpenseDetails.setModificationTime(receiptMain.getModificationTime());
                receiptExpenseDetailsMapper.insertReceiptExpenseDetails(receiptExpenseDetails);
            }
        }
    }


    /**
     * 新增收款费用明细信息
     *
     * @param receiptMain 收款单管理对象
     */
    private void insertReceiptPaymentDetails(ReceiptMain receiptMain) {
        List<ReceiptPaymentDetails> receiptPaymentDetailsList = receiptMain.getReceiptPaymentDetailsList();
        Long id = receiptMain.getId();
        if (StringUtils.isNotNull(receiptPaymentDetailsList)) {
            for (ReceiptPaymentDetails receiptPaymentDetails : receiptPaymentDetailsList) {
                receiptPaymentDetails.setReceiptMainId(id);
                receiptPaymentDetails.setReceiptNumber(receiptMain.getReceiptNumber());
                receiptPaymentDetails.setCreator(receiptMain.getCreator());
                receiptPaymentDetails.setCreationTime(receiptMain.getCreationTime());
                receiptPaymentDetails.setModifier(receiptMain.getModifier());
                receiptPaymentDetails.setModificationTime(receiptMain.getModificationTime());
                receiptPaymentDetailsMapper.insertReceiptPaymentDetails(receiptPaymentDetails);
            }
        }
    }

}

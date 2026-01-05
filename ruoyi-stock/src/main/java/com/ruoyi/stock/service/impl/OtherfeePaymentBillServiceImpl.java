package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.OtherfeePaymentDeductionDetailMapper;
import com.ruoyi.stock.service.IAssistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.OtherfeePaymentBillMapper;
import com.ruoyi.stock.service.IOtherfeePaymentBillService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 其他费用付款单Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-23
 */
@Service
public class OtherfeePaymentBillServiceImpl implements IOtherfeePaymentBillService {
    private static final Logger log = LoggerFactory.getLogger(OtherfeePaymentBillServiceImpl.class);

    @Autowired
    private OtherfeePaymentBillMapper otherfeePaymentBillMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private OtherfeePaymentDeductionDetailMapper otherfeePaymentDeductionDetailMapper;

    /**
     * 查询其他费用付款单
     *
     * @param id 其他费用付款单主键
     * @return 其他费用付款单
     */
    @Override
    public OtherfeePaymentBill selectOtherfeePaymentBillById(String source, Long id) {

        OtherfeePaymentBill otherfeePaymentBill = otherfeePaymentBillMapper.selectOtherfeePaymentBillById(id);
        if(null == otherfeePaymentBill) {
            throw new ServiceException("其他费用付款单不存在.");
        }
        OtherfeePaymentDeductionDetail purchasePaymentDeductionDetail = new OtherfeePaymentDeductionDetail();
        purchasePaymentDeductionDetail.setOtherPaymentBillId(id);
        otherfeePaymentBill.setOtherfeePaymentDeductionDetailList(otherfeePaymentDeductionDetailMapper.selectOtherfeePaymentDeductionDetailList(purchasePaymentDeductionDetail));
        return otherfeePaymentBill;
    }

    /**
     * 查询其他费用付款单列表
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @return 其他费用付款单
     */
    @Override
    public List<OtherfeePaymentBill> selectOtherfeePaymentBillList(OtherfeePaymentBill otherfeePaymentBill) {
        return otherfeePaymentBillMapper.selectOtherfeePaymentBillList(otherfeePaymentBill);
    }

    /**
     * 新增其他费用付款单
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOtherfeePaymentBill(OtherfeePaymentBill otherfeePaymentBill, LoginUser loginUser) {
        if (null == otherfeePaymentBill.getApplicantId()) {
            otherfeePaymentBill.setApplicantId(loginUser.getUserId());
            otherfeePaymentBill.setApplicant(loginUser.getUsername());
            otherfeePaymentBill.setApplicantDepartment(loginUser.getUser().getDept().getDeptName());
        }
        if (Constants.BILL_STATUS_SUBMIT.equals(otherfeePaymentBill.getFormStatus()) && StringUtils.isEmpty(otherfeePaymentBill.getPaymentNumber())) {
            otherfeePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }

        int rows = otherfeePaymentBillMapper.insertOtherfeePaymentBill(otherfeePaymentBill);
        insertOtherfeePaymentDetail(otherfeePaymentBill);
        insertOtherfeePaymentDeductionDetail(otherfeePaymentBill);
        return rows;
    }


    /**
     * 审批表单
     * @param otherfeePaymentBill
     * @param opt
     * @return
     */
    @Override
    public int approve(OtherfeePaymentBill otherfeePaymentBill, String opt){
        if("Y".equalsIgnoreCase(opt)) {
            otherfeePaymentBill.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            otherfeePaymentBill.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }

        // 借支单号存在, 付款用途不为借支单
        if(!StringUtils.isEmpty(otherfeePaymentBill.getDebitNumber()) && !"借支".equalsIgnoreCase(otherfeePaymentBill.getPaymentPurpose())) {
            // 处理借支单的金额
            OtherfeePaymentBill query = new OtherfeePaymentBill();
            query.setPaymentNumber(otherfeePaymentBill.getDebitNumber());
            List<OtherfeePaymentBill> otherfeePaymentBills = otherfeePaymentBillMapper.selectOtherfeePaymentBillList(query);
            if(null != otherfeePaymentBills && otherfeePaymentBills.size() > 0 ) {
                OtherfeePaymentBill paymentBill = otherfeePaymentBills.get(0);
                // 借支余额
                BigDecimal debitBalance = DecimalUtil.null2Zero(paymentBill.getDebitBalance());
                // 本次报销金额
                BigDecimal currentClaimAmount = DecimalUtil.null2Zero(otherfeePaymentBill.getCurrentClaimAmount());

                debitBalance = debitBalance.subtract(currentClaimAmount);
                if(debitBalance.compareTo(BigDecimal.ZERO) < 0) {
                    throw new ServiceException("本次报销金额: " + currentClaimAmount + ", 超出借支余额: " + debitBalance);
                }
                paymentBill.setDebitBalance(debitBalance);
                // 更新借支余额
                otherfeePaymentBillMapper.updateOtherfeePaymentBill(paymentBill);
            }


        }

        return updateFormStatus(otherfeePaymentBill, opt);
    }


    /**
     * 修改其他费用付款单
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOtherfeePaymentBill(OtherfeePaymentBill otherfeePaymentBill) {
        if (Constants.BILL_STATUS_SUBMIT.equals(otherfeePaymentBill.getFormStatus()) && StringUtils.isEmpty(otherfeePaymentBill.getPaymentNumber())) {
            otherfeePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }

        otherfeePaymentBillMapper.deleteOtherfeePaymentDetailByOtherPaymentBillId(otherfeePaymentBill.getId());
        insertOtherfeePaymentDetail(otherfeePaymentBill);
        otherfeePaymentBillMapper.deleteOtherfeePaymentDeductionDetailByOtherPaymentBillId(otherfeePaymentBill.getId());
        insertOtherfeePaymentDeductionDetail(otherfeePaymentBill);

        return otherfeePaymentBillMapper.updateOtherfeePaymentBill(otherfeePaymentBill);
    }

    /**
     * 更新表单状态
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(OtherfeePaymentBill otherfeePaymentBill, String opt) {
        OtherfeePaymentBill updateOtherfeePaymentBill = new OtherfeePaymentBill();
        updateOtherfeePaymentBill.setId(otherfeePaymentBill.getId());
        updateOtherfeePaymentBill.setFormStatus(otherfeePaymentBill.getFormStatus());
        updateOtherfeePaymentBill.setUpdateBy(otherfeePaymentBill.getUpdateBy());
        updateOtherfeePaymentBill.setUpdateTime(otherfeePaymentBill.getUpdateTime());
        updateOtherfeePaymentBill.setApprover(otherfeePaymentBill.getApprover());
        updateOtherfeePaymentBill.setApprovalDate(otherfeePaymentBill.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(otherfeePaymentBill.getFormStatus()) && StringUtils.isEmpty(otherfeePaymentBill.getPaymentNumber())) {
            otherfeePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }

        return otherfeePaymentBillMapper.updateOtherfeePaymentBill(updateOtherfeePaymentBill);
    }

    /**
     * 修改其他费用付款单
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOtherfeePaymentBillWithoutNullCheck(OtherfeePaymentBill otherfeePaymentBill) {
        if (Constants.BILL_STATUS_SUBMIT.equals(otherfeePaymentBill.getFormStatus()) && StringUtils.isEmpty(otherfeePaymentBill.getPaymentNumber())) {
            otherfeePaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        otherfeePaymentBillMapper.deleteOtherfeePaymentDetailByOtherPaymentBillId(otherfeePaymentBill.getId());
        otherfeePaymentBillMapper.deleteOtherfeePaymentDeductionDetailByOtherPaymentBillId(otherfeePaymentBill.getId());
        insertOtherfeePaymentDetail(otherfeePaymentBill);
        insertOtherfeePaymentDeductionDetail(otherfeePaymentBill);
        return otherfeePaymentBillMapper.updateOtherfeePaymentBillWithoutNullCheck(otherfeePaymentBill);
    }





    /**
     * 批量删除其他费用付款单
     *
     * @param ids 需要删除的其他费用付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOtherfeePaymentBillByIds(Long[] ids) {
        otherfeePaymentBillMapper.deleteOtherfeePaymentDetailByOtherPaymentBillIds(ids);
        otherfeePaymentBillMapper.deleteOtherfeePaymentDeductionDetailByOtherPaymentBillIds(ids);
        return otherfeePaymentBillMapper.deleteOtherfeePaymentBillByIds(ids);
    }

    /**
     * 删除其他费用付款单信息
     *
     * @param id 其他费用付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOtherfeePaymentBillById(Long id) {
        otherfeePaymentBillMapper.deleteOtherfeePaymentDetailByOtherPaymentBillId(id);
        otherfeePaymentBillMapper.deleteOtherfeePaymentDeductionDetailByOtherPaymentBillId(id);
        return otherfeePaymentBillMapper.deleteOtherfeePaymentBillById(id);
    }

    /**
     * 新增其他费用付款明细信息
     *
     * @param otherfeePaymentBill 其他费用付款单对象
     */
    public void insertOtherfeePaymentDetail(OtherfeePaymentBill otherfeePaymentBill) {
        List<OtherfeePaymentDetail> otherfeePaymentDetailList = otherfeePaymentBill.getOtherfeePaymentDetailList();
        Long id = otherfeePaymentBill.getId();
        if (StringUtils.isNotNull(otherfeePaymentDetailList)) {
            List<OtherfeePaymentDetail> list = new ArrayList<OtherfeePaymentDetail>();
            for (OtherfeePaymentDetail otherfeePaymentDetail : otherfeePaymentDetailList) {
                otherfeePaymentDetail.setOtherPaymentBillId(id);
                if(!StringUtils.isEmpty(otherfeePaymentBill.getPaymentNumber())) {
                    otherfeePaymentDetail.setPaymentNumber(otherfeePaymentBill.getPaymentNumber());
                }
                otherfeePaymentDetail.setCreator(otherfeePaymentBill.getCreator());
                otherfeePaymentDetail.setCreationTime(otherfeePaymentBill.getCreationTime());
                otherfeePaymentDetail.setModifier(otherfeePaymentBill.getModifier());
                otherfeePaymentDetail.setModificationTime(otherfeePaymentBill.getModificationTime());
                otherfeePaymentDetail.setFormStatus(otherfeePaymentBill.getFormStatus());
                list.add(otherfeePaymentDetail);
            }
            if (list.size() > 0) {
                otherfeePaymentBillMapper.batchOtherfeePaymentDetail(list);
            }
        }
    }

    /**
     * 新增其他付款单扣款明细对象信息
     */
    @Transactional
    public void insertOtherfeePaymentDeductionDetail(OtherfeePaymentBill otherfeePaymentBill)
    {
        List<OtherfeePaymentDeductionDetail> purchasePaymentDeductionDetailList = otherfeePaymentBill.getOtherfeePaymentDeductionDetailList();
        Long id = otherfeePaymentBill.getId();
        if (StringUtils.isNotNull(purchasePaymentDeductionDetailList))
        {
            for (OtherfeePaymentDeductionDetail purchasePaymentDeductionDetail : purchasePaymentDeductionDetailList)
            {
                purchasePaymentDeductionDetail.setOtherPaymentBillId(id);
                purchasePaymentDeductionDetail.setCreator(otherfeePaymentBill.getCreator());
                purchasePaymentDeductionDetail.setCreationTime(otherfeePaymentBill.getCreationTime());
                purchasePaymentDeductionDetail.setModifier(otherfeePaymentBill.getModifier());
                purchasePaymentDeductionDetail.setModificationTime(otherfeePaymentBill.getModificationTime());
                purchasePaymentDeductionDetail.setFormStatus(otherfeePaymentBill.getFormStatus());
                otherfeePaymentDeductionDetailMapper.insertOtherfeePaymentDeductionDetail(purchasePaymentDeductionDetail);
            }
        }
    }

}

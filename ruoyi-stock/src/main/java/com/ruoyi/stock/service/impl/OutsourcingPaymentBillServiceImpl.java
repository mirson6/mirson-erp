package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.RedissonLock;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.OutsourcingPaymentBillMapper;
import com.ruoyi.stock.mapper.OutsourcingPaymentDeductionDetailMapper;
import com.ruoyi.stock.mapper.OutsourcingProcessingOrdersMapper;
import com.ruoyi.stock.service.*;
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
 * 委外付款单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
@Service
public class OutsourcingPaymentBillServiceImpl implements IOutsourcingPaymentBillService 
{
    private static final Logger log = LoggerFactory.getLogger(OutsourcingPaymentBillServiceImpl.class);

    @Autowired
    private OutsourcingPaymentBillMapper outsourcingPaymentBillMapper;

    @Autowired
    private OutsourcingProcessingOrdersMapper outsourcingProcessingOrdersMapper;

    @Autowired
    private OutsourcingPaymentDeductionDetailMapper outsourcingPaymentDeductionDetailMapper;

    @Autowired
    private IOutsourcingProcessingOrdersService outsourcingProcessingOrdersService;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private ISupplierInfoService supplierInfoService;

    @Autowired
    private IProductionTaskDetailService productionTaskDetailService;

    @Autowired
    private IPurchaseOrdersService purchaseOrdersService;

    @Autowired
    private RedissonLock redissonLock;


    /**
     * 查询委外付款单
     *
     * @param id     委外付款单主键
     * @param source
     * @return 委外付款单
     */
    @Override
    public OutsourcingPaymentBill selectOutsourcingPaymentBillById(Long id, String source)
    {
        if("form".equalsIgnoreCase(source) || "approve".equalsIgnoreCase(source)) {
            OutsourcingPaymentBill outsourcingPaymentBill = outsourcingPaymentBillMapper.selectOutsourcingPaymentBillById(id);
            if(null == outsourcingPaymentBill){
                throw new ServiceException("委外付款单不存在.");
            }
            List<OutsourcingPaymentDeductionDetail>  outsourcingPaymentDeductionDetailList = outsourcingPaymentDeductionDetailMapper.selectOutsourcingPaymentDeductionDetailByOutsourcingPaymentBillId(id);
            outsourcingPaymentBill.setOutsourcingPaymentDeductionDetailList(outsourcingPaymentDeductionDetailList);
            return outsourcingPaymentBill;
        } else {
            // 根据委外加工单， 生成委外付款单
            OutsourcingProcessingOrders outsourcingProcessingOrders = outsourcingProcessingOrdersService.selectOutsourcingProcessingOrdersById(id);
            if(null == outsourcingProcessingOrders) {
                throw new ServiceException("未找到委外加工单.");
            }
            OutsourcingPaymentBill outsourcingPaymentBill = new OutsourcingPaymentBill();
            BeanUtils.copyProperties(outsourcingProcessingOrders, outsourcingPaymentBill, "id", "outsourcingProcessingOrdersDetailsList");

            outsourcingPaymentBill.setPaymentType("委外加工");
            outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
            if(null != outsourcingProcessingOrders.getSupplierCode()) {
                SupplierInfo supplierInfo = supplierInfoService.selectSupplierInfoByCode(outsourcingProcessingOrders.getSupplierCode(), null);
                if(null != supplierInfo) {
                    outsourcingPaymentBill.setSupplierCode(supplierInfo.getSupplierCode());
                    outsourcingPaymentBill.setSupplierName(supplierInfo.getSupplierName());
                    outsourcingPaymentBill.setBankOfDeposit(supplierInfo.getBankOfDepositPrimary());
                    outsourcingPaymentBill.setAccountName(supplierInfo.getAccountNamePrimary());
                    outsourcingPaymentBill.setAccountNumber(supplierInfo.getAccountNumberPrimary());
                }
            }
            outsourcingPaymentBill.setRequestedPaymentAmount(outsourcingProcessingOrders.getTotalProcessingAmount());
            outsourcingPaymentBill.setDeductionAmount(BigDecimal.ZERO);
            outsourcingPaymentBill.setActualPaymentAmount(outsourcingProcessingOrders.getTotalProcessingAmount());
            // 委外付款明细
            List<OutsourcingPaymentDetail> outsourcingPaymentDetailList  = new ArrayList<>();
            outsourcingPaymentBill.setOutsourcingPaymentDetailList(outsourcingPaymentDetailList);

            OutsourcingPaymentDetail paymentDetail = new OutsourcingPaymentDetail();
            BeanUtils.copyProperties(outsourcingProcessingOrders, paymentDetail, "id", "outsourcingProcessingOrdersDetailsList");
            paymentDetail.setOutsourcingProcessingOrdersId(outsourcingProcessingOrders.getId());
            paymentDetail.setOutsourcingOrderNumber(outsourcingProcessingOrders.getOutsourcingOrderNumber());
            paymentDetail.setStandardOrder(outsourcingProcessingOrders.getStandardOrder());
            ProductionTaskDetail taskDetail = productionTaskDetailService.selectProductionTaskDetailById(outsourcingProcessingOrders.getProductionTaskDetailId());
            if(null != taskDetail) {
                paymentDetail.setUnit(taskDetail.getUnit());
                paymentDetail.setCurrency(taskDetail.getCurrency());
                paymentDetail.setMaterialType(taskDetail.getMaterialType());
            }
            paymentDetail.setProcessingPrice(outsourcingProcessingOrders.getProcessingUnitPrice());
            paymentDetail.setProcessingQuantity(outsourcingProcessingOrders.getProcessingQuantity());
            paymentDetail.setProcessingAmount(outsourcingProcessingOrders.getTotalProcessingAmount());
            paymentDetail.setReceivedQuantity(outsourcingProcessingOrders.getReceivedQuantity());
            paymentDetail.setPaymentAmount(outsourcingProcessingOrders.getPaymentedAmount());
            paymentDetail.setCurrentPaymentAmount(BigDecimal.ZERO);
            paymentDetail.setCurrentPaymentQuantity(BigDecimal.ZERO);
            paymentDetail.setPaymentDescription("");
            outsourcingPaymentDetailList.add(paymentDetail);
            return outsourcingPaymentBill;
        }


    }

    /**
     * 查询委外付款单列表
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 委外付款单
     */
    @Override
    public List<OutsourcingPaymentBill> selectOutsourcingPaymentBillList(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        return outsourcingPaymentBillMapper.selectOutsourcingPaymentBillList(outsourcingPaymentBill);
    }



    /**
     * 新增委外付款单
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOutsourcingPaymentBill(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        outsourcingPaymentBill.setApplicant(outsourcingPaymentBill.getCreator());
        outsourcingPaymentBill.setDocumentDate(new Date());
        outsourcingPaymentBill.setPaymentStatus(Constants.PAYMENT_INIT);
        if(Constants.BILL_STATUS_SUBMIT.equals(outsourcingPaymentBill.getFormStatus()) && StringUtils.isEmpty(outsourcingPaymentBill.getPaymentNumber())) {
            outsourcingPaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        int rows = outsourcingPaymentBillMapper.insertOutsourcingPaymentBill(outsourcingPaymentBill);
        insertOutsourcingPaymentDetail(outsourcingPaymentBill);
        insertOutsourcingPaymentDeductionDetail(outsourcingPaymentBill);
        return rows;
    }

    /**
     * 新增委外付款单(后台)
     * @param outsourcingPaymentBill 委外付款单
     * @return
     */
    @Transactional
    @Override
    public int insertOutsourcingPaymentBillByBackground(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        outsourcingPaymentBill.setApplicant(outsourcingPaymentBill.getCreator());
        outsourcingPaymentBill.setDocumentDate(new Date());
        outsourcingPaymentBill.setPaymentStatus(Constants.PAYMENT_INIT);
        int rows = outsourcingPaymentBillMapper.insertOutsourcingPaymentBill(outsourcingPaymentBill);
        insertOutsourcingPaymentDetail(outsourcingPaymentBill);
        insertOutsourcingPaymentDeductionDetail(outsourcingPaymentBill);
        return rows;
    }


    /**
     * 修改委外付款单
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOutsourcingPaymentBill(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDetailByOutsourcingPaymentBillId(outsourcingPaymentBill.getId());
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDeductionDetailByOutsourcingPaymentBillId(outsourcingPaymentBill.getId());
        insertOutsourcingPaymentDetail(outsourcingPaymentBill);
        insertOutsourcingPaymentDeductionDetail(outsourcingPaymentBill);
        return outsourcingPaymentBillMapper.updateOutsourcingPaymentBill(outsourcingPaymentBill);
    }

    /**
     * 更新表单状态
     * @param  outsourcingPaymentBill 委外付款单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(OutsourcingPaymentBill outsourcingPaymentBill, String opt){
        OutsourcingPaymentBill updateOutsourcingPaymentBill = new OutsourcingPaymentBill();
        updateOutsourcingPaymentBill.setId(outsourcingPaymentBill.getId());
        updateOutsourcingPaymentBill.setFormStatus(outsourcingPaymentBill.getFormStatus());
        updateOutsourcingPaymentBill.setUpdateBy(outsourcingPaymentBill.getUpdateBy());
        updateOutsourcingPaymentBill.setUpdateTime(outsourcingPaymentBill.getUpdateTime());
        updateOutsourcingPaymentBill.setApprover(outsourcingPaymentBill.getApprover());
        updateOutsourcingPaymentBill.setApprovalDate(outsourcingPaymentBill.getApprovalDate());
        if(Constants.BILL_STATUS_SUBMIT.equals(outsourcingPaymentBill.getFormStatus()) && StringUtils.isEmpty(outsourcingPaymentBill.getPaymentNumber())) {
            updateOutsourcingPaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        return outsourcingPaymentBillMapper.updateOutsourcingPaymentBill(updateOutsourcingPaymentBill);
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
        OutsourcingPaymentBill outsourcingPaymentBillDB = outsourcingPaymentBillMapper.selectOutsourcingPaymentBillBySettlement(lastMonths[0], lastMonths[1]);
        if (null != outsourcingPaymentBillDB) {
            throw new ServiceException("已生成" + lastMonths[0] +  "的委外加工月结单. id:" +  outsourcingPaymentBillDB.getId() + ", 供应商名称: " + outsourcingPaymentBillDB.getSupplierName());
        }

        boolean getLock = redissonLock.lock(Constants.LOCK_OUTSOURCING_STATEMENT, 300);
        if(!getLock) {
            throw new ServiceException("委外加工的月结单正在处理, 请稍后重试!");
        }
        int result = 0;
        try {
            List<OutsourcingProcessingOrders> outsourcingProcessingOrdersList = outsourcingProcessingOrdersMapper.selectOutsourcingProcessingOrdersListByMonth(lastMonths[0], lastMonths[1]);
            ZoneId zoneId = ZoneId.systemDefault();
            LocalDateTime localDateTime = LocalDate.now().minusMonths(1).withDayOfMonth(1).atStartOfDay();
            Date settlementDate = Date.from(localDateTime.atZone(zoneId).toInstant());
            log.warn("生成委外加工的月结单, 日期{}, 共{}条数据.", lastMonths[0], outsourcingProcessingOrdersList.size());
            if (null != outsourcingProcessingOrdersList && outsourcingProcessingOrdersList.size() > 0) {
                // 根据supplierCode属性进行分组
                Map<String, List<OutsourcingProcessingOrders>> groupedBySupplierCode = outsourcingProcessingOrdersList.stream()
                        .collect(Collectors.groupingBy(OutsourcingProcessingOrders::getSupplierCode));
                log.warn("生成委外加工的月结单, 供应商数量: {}", groupedBySupplierCode.keySet().size());
                Date curDate = new Date();
                for (Map.Entry<String, List<OutsourcingProcessingOrders>> current : groupedBySupplierCode.entrySet()) {
                    log.warn("生成委外加工的月结单, 供应商: {}, 该供应商的订单数: {}", current.getKey(), current.getValue().size());
                    List<OutsourcingProcessingOrders> billList = current.getValue();

                    // 根据委外加工单， 生成委外付款单
                    OutsourcingProcessingOrders outsourcingProcessingOrders = billList.get(0);

                    OutsourcingPaymentBill outsourcingPaymentBill = new OutsourcingPaymentBill();
                    BeanUtils.copyProperties(outsourcingProcessingOrders, outsourcingPaymentBill, "id", "outsourcingProcessingOrdersDetailsList");

                    outsourcingPaymentBill.setPaymentType("委外加工");
                    outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
                    if (null != outsourcingProcessingOrders.getSupplierCode()) {
                        SupplierInfo supplierInfo = supplierInfoService.selectSupplierInfoByCode(outsourcingProcessingOrders.getSupplierCode(), null);
                        if (null != supplierInfo) {
                            outsourcingPaymentBill.setSupplierCode(supplierInfo.getSupplierCode());
                            outsourcingPaymentBill.setSupplierName(supplierInfo.getSupplierName());
                            outsourcingPaymentBill.setBankOfDeposit(supplierInfo.getBankOfDepositPrimary());
                            outsourcingPaymentBill.setAccountName(supplierInfo.getAccountNamePrimary());
                            outsourcingPaymentBill.setAccountNumber(supplierInfo.getAccountNumberPrimary());
                        }
                    }
                    outsourcingPaymentBill.setRequestedPaymentAmount(outsourcingProcessingOrders.getTotalProcessingAmount());
                    outsourcingPaymentBill.setDeductionAmount(BigDecimal.ZERO);
                    outsourcingPaymentBill.setActualPaymentAmount(outsourcingProcessingOrders.getTotalProcessingAmount());
                    outsourcingPaymentBill.setSettlementStatus(Constants.STATUS_YES);
                    outsourcingPaymentBill.setSettlementDate(settlementDate);
                    outsourcingPaymentBill.setCreator(username);
                    outsourcingPaymentBill.setCreationTime(curDate);
                    outsourcingPaymentBill.setModifier(username);
                    outsourcingPaymentBill.setModificationTime(curDate);

                    // 委外付款明细
                    List<OutsourcingPaymentDetail> outsourcingPaymentDetailList = new ArrayList<>();
                    outsourcingPaymentBill.setOutsourcingPaymentDetailList(outsourcingPaymentDetailList);

                    for (OutsourcingProcessingOrders processingOrders : billList) {
                        OutsourcingPaymentDetail paymentDetail = new OutsourcingPaymentDetail();
                        BeanUtils.copyProperties(processingOrders, paymentDetail, "id", "outsourcingProcessingOrdersDetailsList");
                        paymentDetail.setOutsourcingProcessingOrdersId(processingOrders.getId());
                        paymentDetail.setOutsourcingOrderNumber(processingOrders.getOutsourcingOrderNumber());
                        paymentDetail.setStandardOrder(processingOrders.getStandardOrder());
                        ProductionTaskDetail taskDetail = productionTaskDetailService.selectProductionTaskDetailById(processingOrders.getProductionTaskDetailId());
                        if (null != taskDetail) {
                            paymentDetail.setUnit(taskDetail.getUnit());
                            paymentDetail.setCurrency(taskDetail.getCurrency());
                            paymentDetail.setMaterialType(taskDetail.getMaterialType());
                        }
                        paymentDetail.setProcessingPrice(processingOrders.getProcessingUnitPrice());
                        paymentDetail.setProcessingQuantity(processingOrders.getProcessingQuantity());
                        paymentDetail.setProcessingAmount(processingOrders.getTotalProcessingAmount());
                        paymentDetail.setReceivedQuantity(processingOrders.getReceivedQuantity());
                        paymentDetail.setPaymentAmount(processingOrders.getPaymentedAmount());
                        paymentDetail.setCurrentPaymentAmount(BigDecimal.ZERO);
                        paymentDetail.setCurrentPaymentQuantity(BigDecimal.ZERO);
                        paymentDetail.setPaymentDescription("");
                        outsourcingPaymentDetailList.add(paymentDetail);
                    }

                    result = insertOutsourcingPaymentBillByBackground(outsourcingPaymentBill);

                }

            }
        }catch(Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("处理异常: " + e.getMessage());
        }finally {
            redissonLock.unlock(Constants.LOCK_OUTSOURCING_STATEMENT);
        }


        return result;
    }


    /**
     * 审批表单
     * @param outsourcingPaymentBill
     * @param opt
     * @return
     */
    @Override
    public int approve(OutsourcingPaymentBill outsourcingPaymentBill, String opt){
        if("Y".equalsIgnoreCase(opt)) {
            outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        List<OutsourcingPaymentDetail> paymentDetailList = outsourcingPaymentBill.getOutsourcingPaymentDetailList();
        if(null != paymentDetailList && paymentDetailList.size() > 0) {
            // 更新委外加工单的付款信息
            for(OutsourcingPaymentDetail paymentDetail : paymentDetailList) {
                OutsourcingProcessingOrders outsourcingProcessingOrders = outsourcingProcessingOrdersService.selectOutsourcingProcessingOrdersById(paymentDetail.getOutsourcingProcessingOrdersId());
                if(null == outsourcingProcessingOrders) {
                    throw new ServiceException("委外加工单不存在.");
                }

                if("Y".equalsIgnoreCase(opt)) {
                    // 审批通过
                    outsourcingProcessingOrders.setPaymentedAmount(DecimalUtil.null2Zero(outsourcingProcessingOrders.getPaymentedAmount()).add(paymentDetail.getCurrentPaymentAmount()));
                    outsourcingProcessingOrders.setPaymentedQuantity(DecimalUtil.null2Zero(outsourcingProcessingOrders.getPaymentedQuantity()).add(paymentDetail.getCurrentPaymentQuantity()));
                }else {
                    // 反审
                    outsourcingProcessingOrders.setPaymentedAmount(outsourcingProcessingOrders.getPaymentedAmount().subtract(paymentDetail.getCurrentPaymentAmount()));
                    outsourcingProcessingOrders.setPaymentedQuantity(outsourcingProcessingOrders.getPaymentedQuantity().subtract(paymentDetail.getCurrentPaymentQuantity()));
                }
                // 更新返写委外生产单的付款金额
                outsourcingProcessingOrdersService.updateOutsourcingProcessingOrders(outsourcingProcessingOrders);

                // 更新所有委外付款明细的已付款金额
                outsourcingPaymentBillMapper.updateOutsourcingPaymentDetailPaymentInfoByOutsourcingOrderId(paymentDetail.getOutsourcingProcessingOrdersId());
            }
        }

        return updateFormStatus(outsourcingPaymentBill, opt);
    }

    /**
     * 更新付款状态
     * @param outsourcingPaymentBill
     * @return
     */
    @Override
    public int updatePaymentStatus(OutsourcingPaymentBill outsourcingPaymentBill){
        OutsourcingPaymentBill updateOutsourcingPaymentBill = new OutsourcingPaymentBill();
        updateOutsourcingPaymentBill.setId(outsourcingPaymentBill.getId());
        updateOutsourcingPaymentBill.setUpdateBy(outsourcingPaymentBill.getUpdateBy());
        updateOutsourcingPaymentBill.setUpdateTime(outsourcingPaymentBill.getUpdateTime());
        updateOutsourcingPaymentBill.setPaymentDate(outsourcingPaymentBill.getPaymentDate());
        updateOutsourcingPaymentBill.setPaymentStatus(outsourcingPaymentBill.getPaymentStatus());
        return outsourcingPaymentBillMapper.updateOutsourcingPaymentBill(updateOutsourcingPaymentBill);
    }

    /**
     * 修改委外付款单
     *
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOutsourcingPaymentBillWithoutNullCheck(OutsourcingPaymentBill outsourcingPaymentBill) {
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDetailByOutsourcingPaymentBillId(outsourcingPaymentBill.getId());
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDeductionDetailByOutsourcingPaymentBillId(outsourcingPaymentBill.getId());
        insertOutsourcingPaymentDetail(outsourcingPaymentBill);
        insertOutsourcingPaymentDeductionDetail(outsourcingPaymentBill);
        if(Constants.BILL_STATUS_SUBMIT.equals(outsourcingPaymentBill.getFormStatus()) && StringUtils.isEmpty(outsourcingPaymentBill.getPaymentNumber())) {
            outsourcingPaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
        }
        return outsourcingPaymentBillMapper.updateOutsourcingPaymentBillWithoutNullCheck(outsourcingPaymentBill);
    }


    /**
     * 批量删除委外付款单
     * 
     * @param ids 需要删除的委外付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOutsourcingPaymentBillByIds(Long[] ids)
    {
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDetailByOutsourcingPaymentBillIds(ids);
        return outsourcingPaymentBillMapper.deleteOutsourcingPaymentBillByIds(ids);
    }

    /**
     * 删除委外付款单信息
     * 
     * @param id 委外付款单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOutsourcingPaymentBillById(Long id)
    {
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDetailByOutsourcingPaymentBillId(id);
        outsourcingPaymentBillMapper.deleteOutsourcingPaymentDeductionDetailByOutsourcingPaymentBillId(id);
        return outsourcingPaymentBillMapper.deleteOutsourcingPaymentBillById(id);
    }

    /**
     * 新增委外付款明细信息
     * 
     * @param outsourcingPaymentBill 委外付款单对象
     */
    public void insertOutsourcingPaymentDetail(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        List<OutsourcingPaymentDetail> outsourcingPaymentDetailList = outsourcingPaymentBill.getOutsourcingPaymentDetailList();
        Long id = outsourcingPaymentBill.getId();
        if (StringUtils.isNotNull(outsourcingPaymentDetailList))
        {
            List<OutsourcingPaymentDetail> list = new ArrayList<OutsourcingPaymentDetail>();
            for (OutsourcingPaymentDetail outsourcingPaymentDetail : outsourcingPaymentDetailList)
            {
                outsourcingPaymentDetail.setOutsourcingPaymentBillId(id);
                outsourcingPaymentDetail.setCreator(outsourcingPaymentBill.getCreator());
                outsourcingPaymentDetail.setCreationTime(outsourcingPaymentBill.getCreationTime());
                outsourcingPaymentDetail.setModifier(outsourcingPaymentBill.getModifier());
                outsourcingPaymentDetail.setModificationTime(outsourcingPaymentBill.getModificationTime());
                outsourcingPaymentDetail.setFormStatus(outsourcingPaymentBill.getFormStatus());
                list.add(outsourcingPaymentDetail);
            }
            if (list.size() > 0)
            {
                outsourcingPaymentBillMapper.batchOutsourcingPaymentDetail(list);
            }
        }
    }

    /**
     * 新增委外付款单扣款明细对象信息
     */
    @Transactional
    public void insertOutsourcingPaymentDeductionDetail(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        List<OutsourcingPaymentDeductionDetail> outsourcingPaymentDeductionDetailList = outsourcingPaymentBill.getOutsourcingPaymentDeductionDetailList();
        Long id = outsourcingPaymentBill.getId();
        if (StringUtils.isNotNull(outsourcingPaymentDeductionDetailList))
        {
            for (OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail : outsourcingPaymentDeductionDetailList)
            {
                outsourcingPaymentDeductionDetail.setOutsourcingPaymentBillId(id);
                outsourcingPaymentDeductionDetail.setCreator(outsourcingPaymentBill.getCreator());
                outsourcingPaymentDeductionDetail.setCreationTime(outsourcingPaymentBill.getCreationTime());
                outsourcingPaymentDeductionDetail.setModifier(outsourcingPaymentBill.getModifier());
                outsourcingPaymentDeductionDetail.setModificationTime(outsourcingPaymentBill.getModificationTime());
                outsourcingPaymentDeductionDetail.setFormStatus(outsourcingPaymentBill.getFormStatus());
                outsourcingPaymentDeductionDetailMapper.insertOutsourcingPaymentDeductionDetail(outsourcingPaymentDeductionDetail);
            }
        }
    }

}

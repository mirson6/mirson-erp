package com.ruoyi.web.aspectj;

import com.github.shuaidd.support.WeChatManager;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.manager.AsyncManager;
import com.ruoyi.framework.manager.factory.AsyncFactory;
import com.ruoyi.framework.weixin.WeiXinUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.system.domain.ApprovalProcessInfo;
import com.ruoyi.system.domain.AuditProcess;
import com.ruoyi.system.mapper.ApprovalProcessInfoMapper;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.Date;

/**
 * <p>Description: </p>
 * @date 2024/7/2
 * @author 贺锟 
 * @version 1.0
 */
@Aspect
@Component
public class AuditAspect {

    private static final Logger log = LoggerFactory.getLogger(AuditAspect.class);

    @Autowired
    private ProcessManager processManager;

    @Autowired
    private WeiXinUtils weiXinUtils;

    @Autowired
    private ApprovalProcessInfoMapper approvalProcessInfoMapper;

    @Autowired
    private AuditProperties auditProperties;

    @Pointcut("execution(* com.ruoyi.web.controller..*Controller.submit(..))")
    public void controllerSubmitMethods() {}

    @Pointcut("execution(* com.ruoyi.web.controller..*Controller.approve(..))")
    public void controllerApproveMethods() {}

    @Autowired
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;


    @Around("controllerApproveMethods()")
    public Object around(ProceedingJoinPoint point) throws Throwable
    {
        Object[] args = point.getArgs();
        BaseEntity baseEntity = (BaseEntity) args[0];
        String opt = String.valueOf(args[1]);
        String approveSubject = getApproveSubject(baseEntity, SecurityUtils.getLoginUser());
        ApprovalProcessInfo approvalProcessInfo = approvalProcessInfoMapper.selectApprovalProcessInfoByAudit(approveSubject, baseEntity.getApprovalNumber());
        boolean approveResult = false;
        if(null != approvalProcessInfo) {
            // 获取审批流程
            AuditProcess auditProcess = processManager.getAuditProcess(approveSubject);
            if(null == auditProcess) {
                log.warn("未能配置审批流程, 审批主题: {}", approveSubject);
                return point.proceed();
            }
            if(Constants.APPROVE_PROCESS_STATUS_FINISHED.equalsIgnoreCase(approvalProcessInfo.getProcessStatus())) {
                log.warn("流程已审批完成, 审批主题: {}, 审批编号: {} ", approveSubject, baseEntity.getApprovalNumber());
                return point.proceed();
            }

            if(Constants.APPROVE_PROCESS_LEVEL_FIRST.equals(approvalProcessInfo.getCurrentApprovalStatus())) {
                // 一级审批
                approveResult = approveProcess(approvalProcessInfo, opt, auditProcess, Constants.APPROVE_PROCESS_LEVEL_FIRST_ENG);
            }else if(Constants.APPROVE_PROCESS_LEVEL_SECOND.equals(approvalProcessInfo.getCurrentApprovalStatus())) {
                // 二级审批
                approveResult = approveProcess(approvalProcessInfo, opt, auditProcess, Constants.APPROVE_PROCESS_LEVEL_SECOND_ENG);
            }else if(Constants.APPROVE_PROCESS_LEVEL_THIRD.equals(approvalProcessInfo.getCurrentApprovalStatus())) {
                // 三级审批
                approveResult = approveProcess(approvalProcessInfo, opt, auditProcess, Constants.APPROVE_PROCESS_LEVEL_THIRD_ENG);
            }

        }else {
            // 未找到审批流
            return point.proceed();
        }
        if(!approveResult) {
            // 审批中
            // 更新审批流信息
            approvalProcessInfoMapper.updateApprovalProcessInfo(approvalProcessInfo);
            threadPoolTaskExecutor.execute(new Runnable() {
                @Override
                public void run() {
                    try {
                        weiXinUtils.sendAuditMsg(approvalProcessInfo);
                    }catch(Exception e) {
                        log.error(e.getMessage(), e);
                    }
                }
            });
            return AjaxResult.success();
        }else {
            // 审批结束
            point.proceed();
            return AjaxResult.success(approvalProcessInfoMapper.updateApprovalProcessInfo(approvalProcessInfo));
        }

    }

    /**
     * 执行审批处理逻辑
     * @param approvalProcessInfo
     * @param opt
     * @param auditProcess
     * @param level
     * @return
     */
    private boolean approveProcess(ApprovalProcessInfo approvalProcessInfo, String opt, AuditProcess auditProcess, String level) {
        Date curDate = new Date();
        boolean result = false;
        LoginUser loginUser = SecurityUtils.getLoginUser();
        try {
            // 根据 level 动态获取相应的审批时间和审批状态字段名
            String approvalTimeField = level + "LevelApprovalTime";
            String approvalStatusField = level + "LevelApprovalStatus";
            String approvalLevelActField = level + "LevelActApprover";

            // 获取相应的 Field 对象
            Field timeField = approvalProcessInfo.getClass().getDeclaredField(approvalTimeField);
            Field statusField = approvalProcessInfo.getClass().getDeclaredField(approvalStatusField);
            Field approvalActField = approvalProcessInfo.getClass().getDeclaredField(approvalLevelActField);

            // 设置字段为可访问
            timeField.setAccessible(true);
            statusField.setAccessible(true);
            approvalActField.setAccessible(true);
            String actApproveFiledValue = approvalActField.get(approvalProcessInfo) == null ? "": String.valueOf(approvalActField.get(approvalProcessInfo)) ;
            if(StringUtils.isEmpty(actApproveFiledValue)) {
                actApproveFiledValue = loginUser.getUser().getNickName() + "-" + loginUser.getUser().getDept().getDeptName();
            }else {
                actApproveFiledValue = actApproveFiledValue + "," + loginUser.getUser().getNickName() + "-" + loginUser.getUser().getDept().getDeptName();
            }

            // 设置审批时间
            timeField.set(approvalProcessInfo, curDate);
            String nextAuditPerson = null;
            String currentAuditPerson = null;
            String auditLevel = null;
            if(Constants.APPROVE_PROCESS_LEVEL_FIRST_ENG.equalsIgnoreCase(level)) {
                if(!"admin".equalsIgnoreCase(loginUser.getUsername()) && !auditProcess.isExistFirst(loginUser.getUsername(), loginUser.getUser().getDept().getDeptName())){
                    throw new ServiceException("不能操作, 不是对应的审批人, 审批主题:" + approvalProcessInfo.getApprovalSubject()+", 当前用户: " + loginUser.getUsername() + ", 部门: " + loginUser.getUser().getDept().getDeptName());
                }
                currentAuditPerson = auditProcess.cvt2Str(auditProcess.getFirstAuditPerson());
                nextAuditPerson = auditProcess.cvt2Str(auditProcess.getSecondAuditPerson());
                auditLevel = Constants.APPROVE_PROCESS_LEVEL_SECOND;
            }else if(Constants.APPROVE_PROCESS_LEVEL_SECOND_ENG.equalsIgnoreCase(level)) {
                if(!"admin".equalsIgnoreCase(loginUser.getUsername()) && !auditProcess.isExistSecond(loginUser.getUsername(), loginUser.getUser().getDept().getDeptName())) {
                    throw new ServiceException("不能操作, 不是对应的审批人, 当前为第二层审批, 审批主题::" + approvalProcessInfo.getApprovalSubject() + ", 当前用户: " + loginUser.getUsername() + ", 部门: " + loginUser.getUser().getDept().getDeptName());
                }
                currentAuditPerson = auditProcess.cvt2Str(auditProcess.getSecondAuditPerson());
                nextAuditPerson = auditProcess.cvt2Str(auditProcess.getThirdAuditPerson());
                auditLevel = Constants.APPROVE_PROCESS_LEVEL_THIRD;
            }else if(Constants.APPROVE_PROCESS_LEVEL_THIRD_ENG.equalsIgnoreCase(level)) {
                if(!"admin".equalsIgnoreCase(loginUser.getUsername()) && !auditProcess.isExistThird(loginUser.getUsername(), loginUser.getUser().getDept().getDeptName())) {
                    throw new ServiceException("不能操作, 不是对应的审批人, 当前为第三层审批, 审批主题:" + approvalProcessInfo.getApprovalSubject() + ", 当前用户: " + loginUser.getUsername() + ", 部门: " + loginUser.getUser().getDept().getDeptName());
                }
                currentAuditPerson = auditProcess.cvt2Str(auditProcess.getThirdAuditPerson());
            }

            if (Constants.STATUS_ENG_YES.equalsIgnoreCase(opt)) {
                // 设置审批状态为已批准
                statusField.set(approvalProcessInfo, Constants.APPROVE_PROCESS_STATUS_APPROVED);
                if(!"admin".equalsIgnoreCase(loginUser.getUsername()) && Constants.STATUS_ENG_YES.equalsIgnoreCase(auditProperties.getDepartmentDiff())) {
                    // 检查每个部门都需相应人员审批
                    boolean checked = processManager.checkAuditPersons(currentAuditPerson, actApproveFiledValue);
                    if(!checked) {
                        // 设置当前实际审批人信息
                        approvalActField.set(approvalProcessInfo, actApproveFiledValue);
                        return result;
                    }
                }
                if (!StringUtils.isEmpty(nextAuditPerson)) {
                    approvalProcessInfo.setCurrentApprovalStatus(auditLevel);
                    approvalProcessInfo.setCurrentApprover(nextAuditPerson);

                } else {
                    approvalProcessInfo.setCurrentApprovalStatus(Constants.APPROVE_PROCESS_LEVEL_END);
                    approvalProcessInfo.setProcessStatus(Constants.APPROVE_PROCESS_STATUS_FINISHED);
                    result = true;
                }

            } else {
                // 设置审批状态为已拒绝
                statusField.set(approvalProcessInfo, Constants.APPROVE_PROCESS_STATUS_REJECTED);
                approvalProcessInfo.setCurrentApprovalStatus(Constants.APPROVE_PROCESS_LEVEL_END);
                approvalProcessInfo.setProcessStatus(Constants.APPROVE_PROCESS_STATUS_REJECTED);
                result = true;
            }

            // 设置当前实际审批人信息
            approvalActField.set(approvalProcessInfo, actApproveFiledValue);

        } catch(ServiceException se) {
            log.error(se.getMessage(), se);
            throw se;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

        return result;
    }


    /**
     * 处理完请求后执行
     *
     * @param joinPoint 切点
     */
    @AfterReturning(pointcut = "controllerSubmitMethods()", returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, Object jsonResult)
    {
        if(null != joinPoint.getArgs()) {
            Object object = joinPoint.getArgs()[0];
            String opt = null;
            if(joinPoint.getArgs().length> 1) {
                Object optType = joinPoint.getArgs()[1];
                opt = String.valueOf(optType);
            }

            if(null != object && null != opt && object instanceof BaseEntity) {
                BaseEntity baseEntity = (BaseEntity) object;
                // 获取当前的用户
                LoginUser loginUser = SecurityUtils.getLoginUser();
                String approveSubject = getApproveSubject(baseEntity, loginUser);
                if(null == approveSubject) {
                    return;
                }
                // 保存审批单据信息
                if(Constants.STATUS_ENG_YES.equalsIgnoreCase(opt)) {
                    AsyncManager.me().execute(AsyncFactory.recordAudit(approveSubject, baseEntity, loginUser, processManager.getAuditProcess(approveSubject)));
                }else if (Constants.STATUS_ENG_NO.equalsIgnoreCase(opt)) {
                    AsyncManager.me().execute(AsyncFactory.recallAudit(approveSubject, baseEntity, loginUser));
                }
            }
        }
    }

    /**
     * 获取审批主题
     * @param baseEntity
     * @return
     */
    private String getApproveSubject(BaseEntity baseEntity, LoginUser loginUser) {
        if(baseEntity instanceof SampleInfo) {
            return Constants.APPROVE_SUBJECT_SAMPLE;
        }else if (baseEntity instanceof PurchaseOrders) {
            baseEntity.setApprovalNumber(((PurchaseOrders) baseEntity).getPurchaseOrderNumber());
            return Constants.APPROVE_SUBJECT_PURCHASE;
        }else if( baseEntity instanceof SalesMain) {
            baseEntity.setApprovalNumber(((SalesMain) baseEntity).getContractNumber());
            return Constants.APPROVE_SUBJECT_SALE_CONTRACT;
        }else if( baseEntity instanceof VariationSalesMain) {
            baseEntity.setApprovalNumber(((VariationSalesMain) baseEntity).getVariationContractNumber());
            return Constants.APPROVE_SUBJECT_SALE_CONTRACT_VARIATION;
        }else if( baseEntity instanceof WarehouseInbound) {
            WarehouseInbound warehouseInbound = (WarehouseInbound) baseEntity;
            baseEntity.setApprovalNumber(warehouseInbound.getInboundNumber());
            if("采购入库".equalsIgnoreCase(warehouseInbound.getInboundType())) {
                return Constants.APPROVE_SUBJECT_INBOUND_MATERIAL;
            }else if("生产入库".equalsIgnoreCase(warehouseInbound.getInboundType())) {
                return Constants.APPROVE_SUBJECT_INBOUND_SEMI;
            }
        }else if( baseEntity instanceof WarehouseOutbound) {
            WarehouseOutbound warehouseOutbound = (WarehouseOutbound) baseEntity;
            baseEntity.setApprovalNumber(warehouseOutbound.getOutboundNumber());
            if("生产领料".equalsIgnoreCase(warehouseOutbound.getOutboundType()) && "K厂".equalsIgnoreCase(warehouseOutbound.getFactory())) {
                return Constants.APPROVE_SUBJECT_OUTBOUND_GET_MATERIAL;
            }
        }else if( baseEntity instanceof WarehouseTransferOrder) {
            // 生产物料调拨流程
            WarehouseTransferOrder warehouseTransferOrder = (WarehouseTransferOrder) baseEntity;
            baseEntity.setApprovalNumber(warehouseTransferOrder.getWarehouseTransferOrderNumber());
            if(null != warehouseTransferOrder.getInFactory() && null != warehouseTransferOrder.getOutFactory()) {
                if(!"K厂".equals(warehouseTransferOrder.getInFactory())) {
                    // 调入厂不是K厂, 为外厂
                    String deptName = loginUser.getUser().getDeptName();
                    if("组装部".equals(deptName) || "包装部".equals(deptName) || "效果部".equals(deptName)) {
                        return Constants.APPROVE_SUBJECT_WAREHOUSE_TRANSFER_ORDER2;
                    }else {
                        return Constants.APPROVE_SUBJECT_WAREHOUSE_TRANSFER_ORDER1;
                    }
                }
            }

        }else if(baseEntity instanceof ProductionTaskTransfer) {
            // 生产任务转单
            ProductionTaskTransfer productionTaskTransfer = (ProductionTaskTransfer) baseEntity;
            String deptName = loginUser.getUser().getDeptName();
            if("组装部".equals(deptName) || "包装部".equals(deptName) || "效果部".equals(deptName)) {
                return Constants.APPROVE_SUBJECT_PRODUCTION_TASK_TRANSFER2;
            }else {
                return Constants.APPROVE_SUBJECT_PRODUCTION_TASK_TRANSFER1;
            }

        }else if(baseEntity instanceof OutsourcingProcessingOrders) {
            // 委外加工单
            OutsourcingProcessingOrders outsourcingProcessingOrders = (OutsourcingProcessingOrders) baseEntity;
            baseEntity.setApprovalNumber(outsourcingProcessingOrders.getOutsourcingOrderNumber());
            return Constants.APPROVE_SUBJECT_OUTSOURCING_PROCESSING_ORDERS;

        }else if(baseEntity instanceof OtherfeePaymentBill) {
            // 其他费用付款单
            OtherfeePaymentBill otherfeePaymentBill = (OtherfeePaymentBill) baseEntity;
            baseEntity.setApprovalNumber(otherfeePaymentBill.getPaymentNumber());
            return Constants.APPROVE_SUBJECT_OTHERFEE_PAYMENT_BILL;
        }else if(baseEntity instanceof OutsourcingPaymentBill) {
            // 委外付款单
            OutsourcingPaymentBill outsourcingPaymentBill = (OutsourcingPaymentBill) baseEntity;
            baseEntity.setApprovalNumber(outsourcingPaymentBill.getPaymentNumber());
            return Constants.APPROVE_SUBJECT_OUTSOURCING_PAYMENT_BILL;
        }else if(baseEntity instanceof PurchasePaymentBill) {
            // 采购付款单
            PurchasePaymentBill purchasePaymentBill = (PurchasePaymentBill) baseEntity;
            baseEntity.setApprovalNumber(purchasePaymentBill.getPaymentNumber());
            return Constants.APPROVE_SUBJECT_PURCHASE_PAYMENT_BILL;
        }else if(baseEntity instanceof ProductionPlanManagement) {
            // 生产任务管理
            ProductionPlanManagement productionPlanManagement = (ProductionPlanManagement) baseEntity;
            baseEntity.setApprovalNumber(productionPlanManagement.getStandardOrder() + "-" + productionPlanManagement.getProductNo());
            return Constants.APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT;
        }
        return null;
    }


}

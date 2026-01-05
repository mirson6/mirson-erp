package com.ruoyi.system.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.ApprovalProcessInfo;
import com.ruoyi.system.domain.AuditProcess;
import com.ruoyi.system.mapper.ApprovalProcessInfoMapper;
import com.ruoyi.system.service.IApprovalProcessInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 审批流程信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-24
 */
@Service
public class ApprovalProcessInfoServiceImpl implements IApprovalProcessInfoService
{
    private static final Logger log = LoggerFactory.getLogger(ApprovalProcessInfoServiceImpl.class);

    @Autowired
    private ApprovalProcessInfoMapper approvalProcessInfoMapper;


    /**
     * 查询审批流程信息
     * 
     * @param id 审批流程信息主键
     * @return 审批流程信息
     */
    @Override
    public ApprovalProcessInfo selectApprovalProcessInfoById(Long id)
    {
        return approvalProcessInfoMapper.selectApprovalProcessInfoById(id);
    }

    /**
     * 查询审批流程信息列表
     * 
     * @param approvalProcessInfo 审批流程信息
     * @return 审批流程信息
     */
    @Override
    public List<ApprovalProcessInfo> selectApprovalProcessInfoList(ApprovalProcessInfo approvalProcessInfo)
    {
        return approvalProcessInfoMapper.selectApprovalProcessInfoList(approvalProcessInfo);
    }

    /**
     * 新增审批流程信息
     * 
     * @param approvalProcessInfo 审批流程信息
     * @return 结果
     */
    @Override
    public int insertApprovalProcessInfo(ApprovalProcessInfo approvalProcessInfo)
    {
        return approvalProcessInfoMapper.insertApprovalProcessInfo(approvalProcessInfo);
    }


    /**
     * 新增审批流程
     *
     * @param approvalSubject
     * @param baseEntity
     * @param loginUser
     * @param auditProcess
     * @return
     */
    @Override
    public ApprovalProcessInfo addApprovalProcessInfo(String approvalSubject, BaseEntity baseEntity, LoginUser loginUser, AuditProcess auditProcess) {
        int result = 0;
        ApprovalProcessInfo approvalProcessInfo = approvalProcessInfoMapper.selectApprovalProcessInfoByAudit(approvalSubject, baseEntity.getApprovalNumber());
        Date curDate = new Date();
        if(null == approvalProcessInfo) {
            // 不存在, 新增
            approvalProcessInfo = new ApprovalProcessInfo();
            approvalProcessInfo.setApprovalSubject(approvalSubject);
            if(StringUtils.isEmpty(baseEntity.getApprovalNumber())) {
                log.error("审批单号不能为空, 审批主题：{}", approvalSubject);
                return approvalProcessInfo;
            }
            if(null == auditProcess) {
                log.error("未配置审批流程, 审批主题：{}", approvalSubject);
                return approvalProcessInfo;
            }
            if(null == auditProcess.getFirstAuditPerson()) {
                log.error("未配置一级审批人, 审批主题：{}", approvalSubject);
                return approvalProcessInfo;
            }

            approvalProcessInfo.setFirstLevelApprover(auditProcess.cvt2Str(auditProcess.getFirstAuditPerson()));
            approvalProcessInfo.setCurrentApprover(auditProcess.cvt2Str(auditProcess.getFirstAuditPerson()));
            approvalProcessInfo.setCurrentApprovalStatus(Constants.APPROVE_PROCESS_LEVEL_FIRST);
            approvalProcessInfo.setProcessStatus(Constants.APPROVE_PROCESS_STATUS_APPROVING);

            if(null != auditProcess.getSecondAuditPerson()) {
                approvalProcessInfo.setSecondLevelApprover(auditProcess.cvt2Str(auditProcess.getSecondAuditPerson()));
            }
            if(null != auditProcess.getThirdAuditPerson()) {
                approvalProcessInfo.setThirdLevelApprover(auditProcess.cvt2Str(auditProcess.getThirdAuditPerson()));
            }

            approvalProcessInfo.setApprovalNumber(baseEntity.getApprovalNumber());
            approvalProcessInfo.setApprovalId(baseEntity.getId());
            approvalProcessInfo.setCreator(loginUser.getUsername());
            approvalProcessInfo.setCreationTime(curDate);
            approvalProcessInfo.setCreatorDepartment(loginUser.getUser().getDept().getDeptName());
            approvalProcessInfo.setApprovalDocumentCreationTime(curDate);
        }else {
            // 更新
            approvalProcessInfo.setCurrentApprover(auditProcess.cvt2Str(auditProcess.getFirstAuditPerson()));
            approvalProcessInfo.setCurrentApprovalStatus(Constants.APPROVE_PROCESS_LEVEL_FIRST);
            approvalProcessInfo.setProcessStatus(Constants.APPROVE_PROCESS_STATUS_APPROVING);
        }

        approvalProcessInfo.setModifier(loginUser.getUsername());
        approvalProcessInfo.setModificationTime(curDate);

        if(null == approvalProcessInfo.getId()) {
            // 新增
            result = approvalProcessInfoMapper.insertApprovalProcessInfo(approvalProcessInfo);
        }else {
            // 更新
            result = approvalProcessInfoMapper.updateApprovalProcessInfo(approvalProcessInfo);
        }

        return approvalProcessInfo;

    }

    /**
     * 撤销审批流程
     *
     * @param approvalSubject
     * @param baseEntity
     * @param loginUser
     * @return
     */
    @Override
    public int recallApprovalProcessInfo(String approvalSubject, BaseEntity baseEntity, LoginUser loginUser) {
        int result = 0;
        result = approvalProcessInfoMapper.deleteApprovalProcessInfoByRecall(approvalSubject, baseEntity.getApprovalNumber());
        log.warn("撤销审批流程，操作用户: {}, 审批主题：{}，审批单号：{}, 操作结果:{}", loginUser.getUsername(), approvalSubject, baseEntity.getApprovalNumber(), result);
        return result;
    }

    /**
     * 修改审批流程信息
     * 
     * @param approvalProcessInfo 审批流程信息
     * @return 结果
     */
    @Override
    public int updateApprovalProcessInfo(ApprovalProcessInfo approvalProcessInfo)
    {
        return approvalProcessInfoMapper.updateApprovalProcessInfo(approvalProcessInfo);
    }

    /**
     * 修改审批流程信息
     *
     * @param approvalProcessInfo 审批流程信息
     * @return 结果
     */
    @Override
    public int updateApprovalProcessInfoWithoutNullCheck(ApprovalProcessInfo approvalProcessInfo)
    {
        return approvalProcessInfoMapper.updateApprovalProcessInfoWithoutNullCheck(approvalProcessInfo);
    }


    /**
     * 批量删除审批流程信息
     * 
     * @param ids 需要删除的审批流程信息主键
     * @return 结果
     */
    @Override
    public int deleteApprovalProcessInfoByIds(Long[] ids)
    {
        return approvalProcessInfoMapper.deleteApprovalProcessInfoByIds(ids);
    }

    /**
     * 删除审批流程信息信息
     * 
     * @param id 审批流程信息主键
     * @return 结果
     */
    @Override
    public int deleteApprovalProcessInfoById(Long id)
    {
        return approvalProcessInfoMapper.deleteApprovalProcessInfoById(id);
    }
}

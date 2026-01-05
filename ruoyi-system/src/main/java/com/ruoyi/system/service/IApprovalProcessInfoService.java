package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.system.domain.ApprovalProcessInfo;
import com.ruoyi.system.domain.AuditProcess;

import java.util.List;

/**
 * 审批流程信息Service接口
 * 
 * @author ruoyi
 * @date 2024-05-24
 */
public interface IApprovalProcessInfoService 
{
    /**
     * 查询审批流程信息
     * 
     * @param id 审批流程信息主键
     * @return 审批流程信息
     */
    public ApprovalProcessInfo selectApprovalProcessInfoById(Long id);

    /**
     * 查询审批流程信息列表
     * 
     * @param approvalProcessInfo 审批流程信息
     * @return 审批流程信息集合
     */
    public List<ApprovalProcessInfo> selectApprovalProcessInfoList(ApprovalProcessInfo approvalProcessInfo);

    /**
     * 新增审批流程信息
     * 
     * @param approvalProcessInfo 审批流程信息
     * @return 结果
     */
    public int insertApprovalProcessInfo(ApprovalProcessInfo approvalProcessInfo);

    ApprovalProcessInfo addApprovalProcessInfo(String approvalSubject, BaseEntity baseEntity, LoginUser loginUser, AuditProcess auditProcess);

    int recallApprovalProcessInfo(String approvalSubject, BaseEntity baseEntity, LoginUser loginUser);

    /**
     * 修改审批流程信息
     * 
     * @param approvalProcessInfo 审批流程信息
     * @return 结果
     */
    public int updateApprovalProcessInfo(ApprovalProcessInfo approvalProcessInfo);


    /**
     * 修改审批流程信息
     *
     * @param approvalProcessInfo 审批流程信息
     * @return 结果
     */
    public int updateApprovalProcessInfoWithoutNullCheck(ApprovalProcessInfo approvalProcessInfo);

    /**
     * 批量删除审批流程信息
     * 
     * @param ids 需要删除的审批流程信息主键集合
     * @return 结果
     */
    public int deleteApprovalProcessInfoByIds(Long[] ids);

    /**
     * 删除审批流程信息信息
     * 
     * @param id 审批流程信息主键
     * @return 结果
     */
    public int deleteApprovalProcessInfoById(Long id);
}

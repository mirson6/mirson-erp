package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.ApprovalProcessInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 审批流程信息Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-24
 */
public interface ApprovalProcessInfoMapper 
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
     * 删除审批流程信息
     * 
     * @param id 审批流程信息主键
     * @return 结果
     */
    public int deleteApprovalProcessInfoById(Long id);

    /**
     * 批量删除审批流程信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteApprovalProcessInfoByIds(Long[] ids);

    public int deleteApprovalProcessInfoByRecall(@Param("approvalSubject") String approvalSubject,
                                                 @Param("approvalNumber") String approvalNumber);

    public ApprovalProcessInfo selectApprovalProcessInfoByAudit(@Param("approvalSubject") String approvalSubject,
                                                 @Param("approvalNumber") String approvalNumber);

}

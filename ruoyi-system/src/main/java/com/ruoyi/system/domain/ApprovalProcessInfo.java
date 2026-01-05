package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 流程审批对象 approval_process_info
 *
 * @author ruoyi
 * @date 2024-07-12
 */
public class ApprovalProcessInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 审批主题 */
    @Excel(name = "审批主题")
    private String approvalSubject;

    /** 审批单号 */
    @Excel(name = "审批单号")
    private String approvalNumber;

    /** 一级审批人 */
    @Excel(name = "一级审批人")
    private String firstLevelApprover;

    /** 单据ID */
    @Excel(name = "单据ID")
    private Long approvalId;

    /** 一级审批部门 */
    @Excel(name = "一级审批部门")
    private String firstLevelApproverDepartment;

    /** 一级审批时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "一级审批时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date firstLevelApprovalTime;

    /** 一级实际审批人 */
    @Excel(name = "一级实际审批人")
    private String firstLevelActApprover;

    /** 一级审批意见 */
    @Excel(name = "一级审批意见")
    private String firstLevelApprovalComments;

    /** 一级审批状态 */
    @Excel(name = "一级审批状态")
    private String firstLevelApprovalStatus;

    /** 二级审批人 */
    @Excel(name = "二级审批人")
    private String secondLevelApprover;

    /** 二级审批部门 */
    @Excel(name = "二级审批部门")
    private String secondLevelApproverDepartment;

    /** 二级审批时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "二级审批时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date secondLevelApprovalTime;

    /** 二级审批意见 */
    @Excel(name = "二级审批意见")
    private String secondLevelApprovalComments;

    /** 三级审批人 */
    @Excel(name = "三级审批人")
    private String thirdLevelApprover;

    /** 二级审批状态 */
    @Excel(name = "二级审批状态")
    private String secondLevelApprovalStatus;

    /** 二级实际审批人 */
    @Excel(name = "二级实际审批人")
    private String secondLevelActApprover;

    /** 三级审批部门 */
    @Excel(name = "三级审批部门")
    private String thirdLevelApproverDepartment;

    /** 三级审批时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "三级审批时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date thirdLevelApprovalTime;

    /** 三级审批意见 */
    @Excel(name = "三级审批意见")
    private String thirdLevelApprovalComments;

    /** 当前审批人部门 */
    @Excel(name = "当前审批人部门")
    private String currentApproverDepartment;

    /** 三级审批状态 */
    @Excel(name = "三级审批状态")
    private String thirdLevelApprovalStatus;

    /** 当前审批人 */
    @Excel(name = "当前审批人")
    private String currentApprover;

    /** 三级实际审批人 */
    @Excel(name = "三级实际审批人")
    private String thirdLevelActApprover;

    /** 当前审批状态 */
    @Excel(name = "当前审批状态")
    private String currentApprovalStatus;

    /** 审批单据创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审批单据创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDocumentCreationTime;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 创建人的部门 */
    @Excel(name = "创建人的部门")
    private String creatorDepartment;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    /** 流程状态 */
    @Excel(name = "流程状态")
    private String processStatus;

    /** 审批备注 */
    @Excel(name = "审批备注")
    private String approveDesc;

    /** 关键字匹配 */
    private String keyword;

    /** 过滤状态 */
    private String filterStatus;

    /** 当前用户 */
    private String currentUser;

    /** 当前用户与部门(用户昵称-部门) */
    private String currentUserAndDept;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setApprovalSubject(String approvalSubject)
    {
        this.approvalSubject = approvalSubject;
    }

    public String getApprovalSubject()
    {
        return approvalSubject;
    }
    public void setApprovalNumber(String approvalNumber)
    {
        this.approvalNumber = approvalNumber;
    }

    public String getFilterStatus() {
        return filterStatus;
    }

    public void setFilterStatus(String filterStatus) {
        this.filterStatus = filterStatus;
    }

    public String getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(String currentUser) {
        this.currentUser = currentUser;
    }

    public String getCurrentUserAndDept() {
        return currentUserAndDept;
    }

    public void setCurrentUserAndDept(String currentUserAndDept) {
        this.currentUserAndDept = currentUserAndDept;
    }

    public String getApprovalNumber()
    {
        return approvalNumber;
    }
    public void setFirstLevelApprover(String firstLevelApprover)
    {
        this.firstLevelApprover = firstLevelApprover;
    }

    public String getFirstLevelApprover()
    {
        return firstLevelApprover;
    }
    public void setApprovalId(Long approvalId)
    {
        this.approvalId = approvalId;
    }

    public Long getApprovalId()
    {
        return approvalId;
    }
    public void setFirstLevelApproverDepartment(String firstLevelApproverDepartment)
    {
        this.firstLevelApproverDepartment = firstLevelApproverDepartment;
    }

    public String getFirstLevelApproverDepartment()
    {
        return firstLevelApproverDepartment;
    }
    public void setFirstLevelApprovalTime(Date firstLevelApprovalTime)
    {
        this.firstLevelApprovalTime = firstLevelApprovalTime;
    }

    public Date getFirstLevelApprovalTime()
    {
        return firstLevelApprovalTime;
    }
    public void setFirstLevelActApprover(String firstLevelActApprover)
    {
        this.firstLevelActApprover = firstLevelActApprover;
    }

    public String getFirstLevelActApprover()
    {
        return firstLevelActApprover;
    }
    public void setFirstLevelApprovalComments(String firstLevelApprovalComments)
    {
        this.firstLevelApprovalComments = firstLevelApprovalComments;
    }

    public String getFirstLevelApprovalComments()
    {
        return firstLevelApprovalComments;
    }
    public void setFirstLevelApprovalStatus(String firstLevelApprovalStatus)
    {
        this.firstLevelApprovalStatus = firstLevelApprovalStatus;
    }

    public String getFirstLevelApprovalStatus()
    {
        return firstLevelApprovalStatus;
    }
    public void setSecondLevelApprover(String secondLevelApprover)
    {
        this.secondLevelApprover = secondLevelApprover;
    }

    public String getSecondLevelApprover()
    {
        return secondLevelApprover;
    }
    public void setSecondLevelApproverDepartment(String secondLevelApproverDepartment)
    {
        this.secondLevelApproverDepartment = secondLevelApproverDepartment;
    }

    public String getSecondLevelApproverDepartment()
    {
        return secondLevelApproverDepartment;
    }
    public void setSecondLevelApprovalTime(Date secondLevelApprovalTime)
    {
        this.secondLevelApprovalTime = secondLevelApprovalTime;
    }

    public Date getSecondLevelApprovalTime()
    {
        return secondLevelApprovalTime;
    }
    public void setSecondLevelApprovalComments(String secondLevelApprovalComments)
    {
        this.secondLevelApprovalComments = secondLevelApprovalComments;
    }

    public String getSecondLevelApprovalComments()
    {
        return secondLevelApprovalComments;
    }
    public void setThirdLevelApprover(String thirdLevelApprover)
    {
        this.thirdLevelApprover = thirdLevelApprover;
    }

    public String getThirdLevelApprover()
    {
        return thirdLevelApprover;
    }
    public void setSecondLevelApprovalStatus(String secondLevelApprovalStatus)
    {
        this.secondLevelApprovalStatus = secondLevelApprovalStatus;
    }

    public String getSecondLevelApprovalStatus()
    {
        return secondLevelApprovalStatus;
    }
    public void setSecondLevelActApprover(String secondLevelActApprover)
    {
        this.secondLevelActApprover = secondLevelActApprover;
    }

    public String getSecondLevelActApprover()
    {
        return secondLevelActApprover;
    }
    public void setThirdLevelApproverDepartment(String thirdLevelApproverDepartment)
    {
        this.thirdLevelApproverDepartment = thirdLevelApproverDepartment;
    }

    public String getThirdLevelApproverDepartment()
    {
        return thirdLevelApproverDepartment;
    }
    public void setThirdLevelApprovalTime(Date thirdLevelApprovalTime)
    {
        this.thirdLevelApprovalTime = thirdLevelApprovalTime;
    }

    public Date getThirdLevelApprovalTime()
    {
        return thirdLevelApprovalTime;
    }
    public void setThirdLevelApprovalComments(String thirdLevelApprovalComments)
    {
        this.thirdLevelApprovalComments = thirdLevelApprovalComments;
    }

    public String getThirdLevelApprovalComments()
    {
        return thirdLevelApprovalComments;
    }
    public void setCurrentApproverDepartment(String currentApproverDepartment)
    {
        this.currentApproverDepartment = currentApproverDepartment;
    }

    public String getCurrentApproverDepartment()
    {
        return currentApproverDepartment;
    }
    public void setThirdLevelApprovalStatus(String thirdLevelApprovalStatus)
    {
        this.thirdLevelApprovalStatus = thirdLevelApprovalStatus;
    }

    public String getThirdLevelApprovalStatus()
    {
        return thirdLevelApprovalStatus;
    }
    public void setCurrentApprover(String currentApprover)
    {
        this.currentApprover = currentApprover;
    }

    public String getCurrentApprover()
    {
        return currentApprover;
    }
    public void setThirdLevelActApprover(String thirdLevelActApprover)
    {
        this.thirdLevelActApprover = thirdLevelActApprover;
    }

    public String getThirdLevelActApprover()
    {
        return thirdLevelActApprover;
    }
    public void setCurrentApprovalStatus(String currentApprovalStatus)
    {
        this.currentApprovalStatus = currentApprovalStatus;
    }

    public String getCurrentApprovalStatus()
    {
        return currentApprovalStatus;
    }
    public void setApprovalDocumentCreationTime(Date approvalDocumentCreationTime)
    {
        this.approvalDocumentCreationTime = approvalDocumentCreationTime;
    }

    public Date getApprovalDocumentCreationTime()
    {
        return approvalDocumentCreationTime;
    }
    public void setCreator(String creator)
    {
        this.creator = creator;
    }

    public String getCreator()
    {
        return creator;
    }
    public void setCreationTime(Date creationTime)
    {
        this.creationTime = creationTime;
    }

    public Date getCreationTime()
    {
        return creationTime;
    }
    public void setCreatorDepartment(String creatorDepartment)
    {
        this.creatorDepartment = creatorDepartment;
    }

    public String getCreatorDepartment()
    {
        return creatorDepartment;
    }
    public void setModifier(String modifier)
    {
        this.modifier = modifier;
    }

    public String getModifier()
    {
        return modifier;
    }
    public void setModificationTime(Date modificationTime)
    {
        this.modificationTime = modificationTime;
    }

    public Date getModificationTime()
    {
        return modificationTime;
    }
    public void setProcessStatus(String processStatus)
    {
        this.processStatus = processStatus;
    }

    public String getProcessStatus()
    {
        return processStatus;
    }
    public void setApproveDesc(String approveDesc)
    {
        this.approveDesc = approveDesc;
    }

    public String getApproveDesc()
    {
        return approveDesc;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("approvalSubject", getApprovalSubject())
                .append("approvalNumber", getApprovalNumber())
                .append("firstLevelApprover", getFirstLevelApprover())
                .append("approvalId", getApprovalId())
                .append("firstLevelApproverDepartment", getFirstLevelApproverDepartment())
                .append("firstLevelApprovalTime", getFirstLevelApprovalTime())
                .append("firstLevelActApprover", getFirstLevelActApprover())
                .append("firstLevelApprovalComments", getFirstLevelApprovalComments())
                .append("firstLevelApprovalStatus", getFirstLevelApprovalStatus())
                .append("secondLevelApprover", getSecondLevelApprover())
                .append("secondLevelApproverDepartment", getSecondLevelApproverDepartment())
                .append("secondLevelApprovalTime", getSecondLevelApprovalTime())
                .append("secondLevelApprovalComments", getSecondLevelApprovalComments())
                .append("thirdLevelApprover", getThirdLevelApprover())
                .append("secondLevelApprovalStatus", getSecondLevelApprovalStatus())
                .append("secondLevelActApprover", getSecondLevelActApprover())
                .append("thirdLevelApproverDepartment", getThirdLevelApproverDepartment())
                .append("thirdLevelApprovalTime", getThirdLevelApprovalTime())
                .append("thirdLevelApprovalComments", getThirdLevelApprovalComments())
                .append("currentApproverDepartment", getCurrentApproverDepartment())
                .append("thirdLevelApprovalStatus", getThirdLevelApprovalStatus())
                .append("currentApprover", getCurrentApprover())
                .append("thirdLevelActApprover", getThirdLevelActApprover())
                .append("currentApprovalStatus", getCurrentApprovalStatus())
                .append("approvalDocumentCreationTime", getApprovalDocumentCreationTime())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("creatorDepartment", getCreatorDepartment())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .append("processStatus", getProcessStatus())
                .append("approveDesc", getApproveDesc())
                .toString();
    }
}

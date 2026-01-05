package com.ruoyi.stock.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 计时报工对象 reportwork_time_wage
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
public class ReportworkTimeWage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 报工单号 */
    @Excel(name = "报工单号")
    private String reportworkNo;

    /** 标准订单 */
    private String standardOrder;

    /** 生产订单 */
    private String productionOrder;

    /** 生产任务明细ID */
    private Long productionTaskDetailId;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 报工日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报工日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportingDate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    /** 计时报工明细信息 */
    private List<ReportworkTimeWageDetails> reportworkTimeWageDetailsList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setReportworkNo(String reportworkNo) 
    {
        this.reportworkNo = reportworkNo;
    }

    public String getReportworkNo() 
    {
        return reportworkNo;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
    }
    public void setProductionOrder(String productionOrder) 
    {
        this.productionOrder = productionOrder;
    }

    public String getProductionOrder() 
    {
        return productionOrder;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId() 
    {
        return productionTaskDetailId;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setReportingDate(Date reportingDate) 
    {
        this.reportingDate = reportingDate;
    }

    public Date getReportingDate() 
    {
        return reportingDate;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
    }
    public void setApprover(String approver) 
    {
        this.approver = approver;
    }

    public String getApprover() 
    {
        return approver;
    }
    public void setApprovalDate(Date approvalDate) 
    {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() 
    {
        return approvalDate;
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

    public List<ReportworkTimeWageDetails> getReportworkTimeWageDetailsList()
    {
        return reportworkTimeWageDetailsList;
    }

    public void setReportworkTimeWageDetailsList(List<ReportworkTimeWageDetails> reportworkTimeWageDetailsList)
    {
        this.reportworkTimeWageDetailsList = reportworkTimeWageDetailsList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("reportworkNo", getReportworkNo())
            .append("standardOrder", getStandardOrder())
            .append("productionOrder", getProductionOrder())
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("factory", getFactory())
            .append("workCenter", getWorkCenter())
            .append("reportingDate", getReportingDate())
            .append("remarks", getRemarks())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("reportworkTimeWageDetailsList", getReportworkTimeWageDetailsList())
            .toString();
    }
}

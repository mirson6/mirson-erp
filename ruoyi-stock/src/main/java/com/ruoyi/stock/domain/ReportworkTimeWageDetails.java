package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 计时报工明细对象 reportwork_time_wage_details
 * 
 * @author mirson
 * @date 2025-03-16
 */
public class ReportworkTimeWageDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 计时报工表ID */
    private Long reportworkTimeWageId;

    /** 生产任务明细表ID */
    private Long productionTaskDetailId;

    /** 用户ID */
    private Long employeeId;

    /** 报工单号 */
    private String reportworkNo;

    /** 分厂 */
    private String factory;

    /** 工作中心 */
    private String workCenter;

    /** 报工日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reportingDate;

    /** 白天总时间 */
    private BigDecimal dailyWorkTotalTime;

    /** 用户名称 */
    @Excel(name = "用户名称")
    private String employeeNo;

    /** 用户姓名 */
    @Excel(name = "用户姓名")
    private String employeeName;

    /** 白天上班时间 */
    @Excel(name = "白天上班时间")
    private BigDecimal dailyWorkTime;

    /** 加班时间 */
    @Excel(name = "加班时间")
    private BigDecimal dailyWorkOverTime;

    /** 工价 */
    @Excel(name = "工价")
    private BigDecimal hourlyRate;

    /** 换模次数 */
    @Excel(name = "换模次数")
    private Long moldChangeTimes;

    /** 换模总价 */
    @Excel(name = "换模总价")
    private BigDecimal moldChangePrice;

    /** 金额合计 */
    @Excel(name = "金额合计")
    private BigDecimal totalAmount;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setReportworkTimeWageId(Long reportworkTimeWageId) 
    {
        this.reportworkTimeWageId = reportworkTimeWageId;
    }

    public Long getReportworkTimeWageId() 
    {
        return reportworkTimeWageId;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId() 
    {
        return productionTaskDetailId;
    }
    public void setEmployeeId(Long employeeId) 
    {
        this.employeeId = employeeId;
    }

    public Long getEmployeeId() 
    {
        return employeeId;
    }
    public void setEmployeeNo(String employeeNo) 
    {
        this.employeeNo = employeeNo;
    }

    public String getEmployeeNo() 
    {
        return employeeNo;
    }
    public void setEmployeeName(String employeeName) 
    {
        this.employeeName = employeeName;
    }

    public String getEmployeeName() 
    {
        return employeeName;
    }
    public void setDailyWorkTime(BigDecimal dailyWorkTime) 
    {
        this.dailyWorkTime = dailyWorkTime;
    }

    public BigDecimal getDailyWorkTime() 
    {
        return dailyWorkTime;
    }
    public void setDailyWorkOverTime(BigDecimal dailyWorkOverTime) 
    {
        this.dailyWorkOverTime = dailyWorkOverTime;
    }

    public BigDecimal getDailyWorkOverTime() 
    {
        return dailyWorkOverTime;
    }
    public void setHourlyRate(BigDecimal hourlyRate) 
    {
        this.hourlyRate = hourlyRate;
    }

    public BigDecimal getHourlyRate() 
    {
        return hourlyRate;
    }
    public void setMoldChangeTimes(Long moldChangeTimes) 
    {
        this.moldChangeTimes = moldChangeTimes;
    }

    public Long getMoldChangeTimes() 
    {
        return moldChangeTimes;
    }
    public void setMoldChangePrice(BigDecimal moldChangePrice) 
    {
        this.moldChangePrice = moldChangePrice;
    }

    public BigDecimal getMoldChangePrice() 
    {
        return moldChangePrice;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
    }
    public void setApprovalDate(Date approvalDate) 
    {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() 
    {
        return approvalDate;
    }
    public void setApprover(String approver) 
    {
        this.approver = approver;
    }

    public String getApprover() 
    {
        return approver;
    }
    public void setCreator(String creator) 
    {
        this.creator = creator;
    }

    public String getCreator() 
    {
        return creator;
    }
    public void setCreationDate(Date creationDate) 
    {
        this.creationDate = creationDate;
    }

    public Date getCreationDate() 
    {
        return creationDate;
    }
    public void setModifier(String modifier) 
    {
        this.modifier = modifier;
    }

    public String getModifier() 
    {
        return modifier;
    }
    public void setModificationDate(Date modificationDate) 
    {
        this.modificationDate = modificationDate;
    }

    public Date getModificationDate() 
    {
        return modificationDate;
    }

    public String getReportworkNo() {
        return reportworkNo;
    }

    public void setReportworkNo(String reportworkNo) {
        this.reportworkNo = reportworkNo;
    }

    public String getFactory() {
        return factory;
    }

    public void setFactory(String factory) {
        this.factory = factory;
    }

    public String getWorkCenter() {
        return workCenter;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }

    public Date getReportingDate() {
        return reportingDate;
    }

    public void setReportingDate(Date reportingDate) {
        this.reportingDate = reportingDate;
    }

    public BigDecimal getDailyWorkTotalTime() {
        return dailyWorkTotalTime;
    }

    public void setDailyWorkTotalTime(BigDecimal dailyWorkTotalTime) {
        this.dailyWorkTotalTime = dailyWorkTotalTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("reportworkTimeWageId", getReportworkTimeWageId())
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("employeeId", getEmployeeId())
            .append("employeeNo", getEmployeeNo())
            .append("employeeName", getEmployeeName())
            .append("dailyWorkTime", getDailyWorkTime())
            .append("dailyWorkOverTime", getDailyWorkOverTime())
            .append("hourlyRate", getHourlyRate())
            .append("moldChangeTimes", getMoldChangeTimes())
            .append("moldChangePrice", getMoldChangePrice())
            .append("totalAmount", getTotalAmount())
            .append("remarks", getRemarks())
            .append("documentStatus", getDocumentStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

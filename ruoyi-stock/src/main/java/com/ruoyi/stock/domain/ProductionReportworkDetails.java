package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产报工明细对象 production_reportwork_details
 * 
 * @author ruoyi
 * @date 2024-04-12
 */
public class ProductionReportworkDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 生产报工表ID */
    private Long productionReportworkId;

    /** 生产任务明细表ID */
    private Long productionTaskDetailId;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String toolingCode;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String toolingName;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 工序ID */
    @Excel(name = "工序ID")
    private Long processId;

    /** 员工ID */
    @Excel(name = "员工ID")
    private Long employeeId;

    /** 工号 */
    @Excel(name = "工号")
    private String employeeNo;

    /** 姓名 */
    @Excel(name = "姓名")
    private String employeeName;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 工人生产数 */
    @Excel(name = "工人生产数")
    private BigDecimal producedQuantityPerWorker;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 未生产数 */
    @Excel(name = "未生产数")
    private BigDecimal unproducedQuantity;

    /** 已生产数 */
    @Excel(name = "已生产数")
    private BigDecimal producedQuantity;

    /** 生产数量 */
    @Excel(name = "生产数量")
    private BigDecimal productionQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 可超数量 */
    @Excel(name = "可超数量")
    private BigDecimal overrunQuantity;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /** 物料ID */
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 印网次数 */
    @Excel(name = "印网次数")
    private Long printingScreenCount;

    /** 色号 */
    @Excel(name = "色号")
    private String colorNumber;

    /** 报工类型(生产、计时) */
    @Excel(name = "报工类型(生产、计时)")
    private String reportworkType;

    /** 生产日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期")
    private Date productionDate;

    /** 报工时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报工时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportingTime;

    /** 报工人 */
    @Excel(name = "报工人")
    private String reportingPerson;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 业务编码 */
    private String bizCode;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    /** 任务状态(新单、发单、完成、关闭) */
    @Excel(name = "任务状态(新单、发单、完成、关闭)")
    private String taskStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 报工工资 */
    @Excel(name = "报工工资")
    private BigDecimal workWage;

    // 新增内部订单号字段
    private String innerOrder;

    public void setWorkWage(BigDecimal workWage) 
    {
        this.workWage = workWage;
    }

    public BigDecimal getWorkWage() 
    {
        return workWage;
    }

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductionReportworkId(Long productionReportworkId) 
    {
        this.productionReportworkId = productionReportworkId;
    }

    public Long getProductionReportworkId() 
    {
        return productionReportworkId;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId() 
    {
        return productionTaskDetailId;
    }
    public void setProductionOrder(String productionOrder) 
    {
        this.productionOrder = productionOrder;
    }

    public String getProductionOrder() 
    {
        return productionOrder;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
    }
    public void setToolingCode(String toolingCode) 
    {
        this.toolingCode = toolingCode;
    }

    public String getToolingCode() 
    {
        return toolingCode;
    }
    public void setToolingName(String toolingName) 
    {
        this.toolingName = toolingName;
    }

    public String getToolingName() 
    {
        return toolingName;
    }
    public void setProcessName(String processName) 
    {
        this.processName = processName;
    }

    public String getProcessName() 
    {
        return processName;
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
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setProducedQuantityPerWorker(BigDecimal producedQuantityPerWorker) 
    {
        this.producedQuantityPerWorker = producedQuantityPerWorker;
    }

    public BigDecimal getProducedQuantityPerWorker() 
    {
        return producedQuantityPerWorker;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }


    public String getBizCode() {
        return bizCode;
    }

    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    public String getWorkCenter()
    {
        return workCenter;
    }
    public void setUnproducedQuantity(BigDecimal unproducedQuantity) 
    {
        this.unproducedQuantity = unproducedQuantity;
    }

    public BigDecimal getUnproducedQuantity() 
    {
        return unproducedQuantity;
    }
    public void setProducedQuantity(BigDecimal producedQuantity) 
    {
        this.producedQuantity = producedQuantity;
    }

    public BigDecimal getProducedQuantity() 
    {
        return producedQuantity;
    }
    public void setProductionQuantity(BigDecimal productionQuantity) 
    {
        this.productionQuantity = productionQuantity;
    }

    public BigDecimal getProductionQuantity() 
    {
        return productionQuantity;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setOverrunQuantity(BigDecimal overrunQuantity) 
    {
        this.overrunQuantity = overrunQuantity;
    }

    public BigDecimal getOverrunQuantity() 
    {
        return overrunQuantity;
    }
    public void setUnitPrice(BigDecimal unitPrice) 
    {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() 
    {
        return unitPrice;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }
    public void setMaterialType(String materialType) 
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
    }
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setPrintingScreenCount(Long printingScreenCount) 
    {
        this.printingScreenCount = printingScreenCount;
    }

    public Long getPrintingScreenCount() 
    {
        return printingScreenCount;
    }
    public void setColorNumber(String colorNumber) 
    {
        this.colorNumber = colorNumber;
    }

    public String getColorNumber() 
    {
        return colorNumber;
    }
    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }

    public Date getProductionDate() {
        return productionDate;
    }

    public void setReportingTime(Date reportingTime) 
    {
        this.reportingTime = reportingTime;
    }

    public Date getReportingTime() 
    {
        return reportingTime;
    }
    public void setReportingPerson(String reportingPerson) 
    {
        this.reportingPerson = reportingPerson;
    }

    public String getReportingPerson() 
    {
        return reportingPerson;
    }
    public void setCreator(String creator) 
    {
        this.creator = creator;
    }

    public String getCreator() 
    {
        return creator;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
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
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
    }
    public void setModificationDate(Date modificationDate) 
    {
        this.modificationDate = modificationDate;
    }

    public Date getModificationDate() 
    {
        return modificationDate;
    }
    public void setTaskStatus(String taskStatus) 
    {
        this.taskStatus = taskStatus;
    }

    public String getTaskStatus() 
    {
        return taskStatus;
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

    public void setProcessId(Long processId) 
    {
        this.processId = processId;
    }

    public Long getProcessId() 
    {
        return processId;
    }

    public String getReportworkType() {
        return reportworkType;
    }

    public void setReportworkType(String reportworkType) {
        this.reportworkType = reportworkType;
    }

    public String getInnerOrder() {
        return innerOrder;
    }

    public void setInnerOrder(String innerOrder) {
        this.innerOrder = innerOrder;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionReportworkId", getProductionReportworkId())
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("productionOrder", getProductionOrder())
            .append("standardOrder", getStandardOrder())
            .append("toolingCode", getToolingCode())
            .append("toolingName", getToolingName())
            .append("processName", getProcessName())
            .append("processId", getProcessId())
            .append("employeeId", getEmployeeId())
            .append("employeeNo", getEmployeeNo())
            .append("employeeName", getEmployeeName())
            .append("factory", getFactory())
            .append("producedQuantityPerWorker", getProducedQuantityPerWorker())
            .append("workCenter", getWorkCenter())
            .append("unproducedQuantity", getUnproducedQuantity())
            .append("producedQuantity", getProducedQuantity())
            .append("productionQuantity", getProductionQuantity())
            .append("unit", getUnit())
            .append("overrunQuantity", getOverrunQuantity())
            .append("unitPrice", getUnitPrice())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialType", getMaterialType())
            .append("materialDescription", getMaterialDescription())
            .append("printingScreenCount", getPrintingScreenCount())
            .append("colorNumber", getColorNumber())
            .append("productionDate", getProductionDate())
            .append("reportingTime", getReportingTime())
            .append("reportingPerson", getReportingPerson())
            .append("creator", getCreator())
            .append("remarks", getRemarks())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("documentStatus", getDocumentStatus())
            .append("modificationDate", getModificationDate())
            .append("taskStatus", getTaskStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("workWage", getWorkWage())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产报工对象 production_reportwork
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
public class ProductionReportwork extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 生产任务明细表ID */
    @Excel(name = "生产任务明细表ID")
    private Long productionTaskDetailId;

    /** 生产计划工序ID */
    @Excel(name = "生产计划工序ID")
    private Long productionPlanProcessId;

    /** 生产计划包装工序ID */
    @Excel(name = "生产计划包装工序ID")
    private Long productionPlanPackagingProcessId;

    /** 工模编码 */
    private String toolingCode;

    /** 工模名称 */
    private String toolingName;

    /** 工序名称 */
    private String processName;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 物料ID */
    @Excel(name = "物料ID")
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

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 生产需求数 */
    @Excel(name = "生产需求数")
    private BigDecimal productionDemandQuantity;

    /** 未生产数 */
    @Excel(name = "未生产数")
    private BigDecimal unproducedQuantity;

    /** 已生产数 */
    @Excel(name = "已生产数")
    private BigDecimal producedQuantity;

    /** 任务状态(新单、发单、完成、关闭) */
    @Excel(name = "任务状态(新单、发单、完成、关闭)")
    private String taskStatus;

    /** 报工类型(生产、计时) */
    @Excel(name = "报工类型(生产、计时)")
    private String reportworkType;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 报工时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报工时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportingTime;

    /** 报工人 */
    @Excel(name = "报工人")
    private String reportingPerson;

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

    private String remark;

    /** 生产报工明细信息 */
    private List<ProductionReportworkDetails> productionReportworkDetailsList;

    /** 生产数 */
    private BigDecimal productionQuantity;

    /** 未生产数 */
    private BigDecimal remainingQuantity;

    /** 单位 */
    private String unit;

    /** 单价 */
    private BigDecimal unitPrice;

    /** 可超数量 */
    private Integer excessQuantity;

    /** 丝印印网次数 */
    private Integer silkScreenCount;

    /** 色号 */
    private String color;

    /** 关键词 */
    private String keyword;

    // 新增内部订单号字段
    private String innerOrder;

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId() 
    {
        return productionTaskDetailId;
    }
    public void setProductionPlanProcessId(Long productionPlanProcessId) 
    {
        this.productionPlanProcessId = productionPlanProcessId;
    }

    public String getToolingName() {
        return toolingName;
    }

    public void setToolingName(String toolingName) {
        this.toolingName = toolingName;
    }

    public String getToolingCode() {
        return toolingCode;
    }

    public void setToolingCode(String toolingCode) {
        this.toolingCode = toolingCode;
    }

    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public Long getProductionPlanProcessId()
    {
        return productionPlanProcessId;
    }
    public void setProductionPlanPackagingProcessId(Long productionPlanPackagingProcessId) 
    {
        this.productionPlanPackagingProcessId = productionPlanPackagingProcessId;
    }

    public Long getProductionPlanPackagingProcessId() 
    {
        return productionPlanPackagingProcessId;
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

    public void setProductionQuantity(BigDecimal productionQuantity) {
        this.productionQuantity = productionQuantity;
    }

    public BigDecimal getRemainingQuantity() {
        return remainingQuantity;
    }

    public void setRemainingQuantity(BigDecimal remainingQuantity) {
        this.remainingQuantity = remainingQuantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Integer getExcessQuantity() {
        return excessQuantity;
    }

    public void setExcessQuantity(Integer excessQuantity) {
        this.excessQuantity = excessQuantity;
    }

    public BigDecimal getProductionQuantity() {
        return productionQuantity;
    }

    public Integer getSilkScreenCount() {
        return silkScreenCount;
    }

    public void setSilkScreenCount(Integer silkScreenCount) {
        this.silkScreenCount = silkScreenCount;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getProductionOrder()
    {
        return productionOrder;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public String getReportworkType() {
        return reportworkType;
    }

    public void setReportworkType(String reportworkType) {
        this.reportworkType = reportworkType;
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
    public void setProductionDemandQuantity(BigDecimal productionDemandQuantity) 
    {
        this.productionDemandQuantity = productionDemandQuantity;
    }

    public BigDecimal getProductionDemandQuantity() 
    {
        return productionDemandQuantity;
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
    public void setTaskStatus(String taskStatus) 
    {
        this.taskStatus = taskStatus;
    }

    public String getTaskStatus() 
    {
        return taskStatus;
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

    public List<ProductionReportworkDetails> getProductionReportworkDetailsList()
    {
        return productionReportworkDetailsList;
    }

    public void setProductionReportworkDetailsList(List<ProductionReportworkDetails> productionReportworkDetailsList)
    {
        this.productionReportworkDetailsList = productionReportworkDetailsList;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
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
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("productionPlanProcessId", getProductionPlanProcessId())
            .append("productionPlanPackagingProcessId", getProductionPlanPackagingProcessId())
            .append("standardOrder", getStandardOrder())
            .append("productionOrder", getProductionOrder())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialType", getMaterialType())
            .append("materialDescription", getMaterialDescription())
            .append("factory", getFactory())
            .append("workCenter", getWorkCenter())
            .append("productionDemandQuantity", getProductionDemandQuantity())
            .append("unproducedQuantity", getUnproducedQuantity())
            .append("producedQuantity", getProducedQuantity())
            .append("taskStatus", getTaskStatus())
            .append("documentStatus", getDocumentStatus())
            .append("approvalDate", getApprovalDate())
            .append("reportingTime", getReportingTime())
            .append("reportingPerson", getReportingPerson())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .append("productionReportworkDetailsList", getProductionReportworkDetailsList())
            .toString();
    }
}

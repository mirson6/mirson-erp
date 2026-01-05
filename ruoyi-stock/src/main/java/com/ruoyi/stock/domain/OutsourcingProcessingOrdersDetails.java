package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 委外加工明细对象 outsourcing_processing_orders_details
 *
 * @author ruoyi
 * @date 2024-04-14
 */
public class OutsourcingProcessingOrdersDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 委外订单号 */
    @Excel(name = "委外订单号")
    private String outsourcingOrderNumber;

    /** 委外加工单ID */
    private Long outsourcingProcessingOrdersId;

    /** 生产任务明细ID */
    @Excel(name = "生产任务明细ID")
    private Long productionTaskDetailId;

    /** 标准订单 */
    @Excel(name = "标准订单")
    private String standardOrder;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;


    /** 组件ID */
    @Excel(name = "组件ID")
    private Long componentId;

    /** 组件编码 */
    @Excel(name = "组件编码")
    private String componentCode;

    /** 组件名称 */
    @Excel(name = "组件名称")
    private String componentName;

    /** 组件类型 */
    @Excel(name = "组件类型")
    private String componentType;

    /** 组件类别 */
    @Excel(name = "组件类别")
    private String componentCategory;

    /** 组件描述 */
    @Excel(name = "组件描述")
    private String componentDescription;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 需求数量 */
    @Excel(name = "需求数量")
    private BigDecimal requiredQuantity;

    /** 用量 */
    @Excel(name = "用量")
    private BigDecimal usage;

    /** 基础用量 */
    @Excel(name = "基础用量")
    private BigDecimal basicUseQuantity;

    /** 基础数量 */
    @Excel(name = "基础数量")
    private BigDecimal basicQuantity;

    /** 已出库数 */
    @Excel(name = "已出库数")
    private BigDecimal issuedQuantity;

    /** 待出库数 */
    @Excel(name = "待出库数")
    private BigDecimal pendingQuantity;

    /** 库存数 */
    @Excel(name = "库存数")
    private BigDecimal inventoryQuantity;

    /** 本次出库数 */
    @Excel(name = "本次出库数")
    private BigDecimal currentIssueQuantity;

    /** 可做成品数 */
    @Excel(name = "可做成品数")
    private BigDecimal canBeFinishedQuantity;

    /** 出库仓库 */
    @Excel(name = "出库仓库")
    private String warehouseForIssue;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 创建人 */
    private String creator;

    /** 创建时间 */
    private Date creationTime;

    /** 修改人 */
    private String modifier;

    /** 修改时间 */
    private Date modificationTime;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setOutsourcingOrderNumber(String outsourcingOrderNumber)
    {
        this.outsourcingOrderNumber = outsourcingOrderNumber;
    }

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public String getOutsourcingOrderNumber()
    {
        return outsourcingOrderNumber;
    }
    public void setOutsourcingProcessingOrdersId(Long outsourcingProcessingOrdersId)
    {
        this.outsourcingProcessingOrdersId = outsourcingProcessingOrdersId;
    }

    public Long getProductionTaskDetailId() {
        return productionTaskDetailId;
    }

    public void setProductionTaskDetailId(Long productionTaskDetailId) {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getOutsourcingProcessingOrdersId()
    {
        return outsourcingProcessingOrdersId;
    }
    public void setStandardOrder(String standardOrder)
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder()
    {
        return standardOrder;
    }
    public void setSalesItemNumber(String salesItemNumber)
    {
        this.salesItemNumber = salesItemNumber;
    }

    public String getSalesItemNumber()
    {
        return salesItemNumber;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public void setMaterialCode(String materialCode)
    {
        this.materialCode = materialCode;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getMaterialCategory() {
        return materialCategory;
    }

    public void setMaterialCategory(String materialCategory) {
        this.materialCategory = materialCategory;
    }

    public String getMaterialCode()
    {
        return materialCode;
    }
    public void setMaterialDescription(String materialDescription)
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription()
    {
        return materialDescription;
    }
    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public String getUnit()
    {
        return unit;
    }
    public void setRequiredQuantity(BigDecimal requiredQuantity)
    {
        this.requiredQuantity = requiredQuantity;
    }

    public BigDecimal getRequiredQuantity()
    {
        return requiredQuantity;
    }
    public void setUsage(BigDecimal usage)
    {
        this.usage = usage;
    }

    public BigDecimal getUsage()
    {
        return usage;
    }
    public void setBasicUseQuantity(BigDecimal basicUseQuantity)
    {
        this.basicUseQuantity = basicUseQuantity;
    }

    public BigDecimal getBasicUseQuantity()
    {
        return basicUseQuantity;
    }
    public void setBasicQuantity(BigDecimal basicQuantity)
    {
        this.basicQuantity = basicQuantity;
    }

    public BigDecimal getBasicQuantity()
    {
        return basicQuantity;
    }
    public void setIssuedQuantity(BigDecimal issuedQuantity)
    {
        this.issuedQuantity = issuedQuantity;
    }

    public BigDecimal getIssuedQuantity()
    {
        return issuedQuantity;
    }
    public void setPendingQuantity(BigDecimal pendingQuantity)
    {
        this.pendingQuantity = pendingQuantity;
    }

    public BigDecimal getPendingQuantity()
    {
        return pendingQuantity;
    }
    public void setInventoryQuantity(BigDecimal inventoryQuantity)
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity()
    {
        return inventoryQuantity;
    }
    public void setCurrentIssueQuantity(BigDecimal currentIssueQuantity)
    {
        this.currentIssueQuantity = currentIssueQuantity;
    }

    public BigDecimal getCurrentIssueQuantity()
    {
        return currentIssueQuantity;
    }
    public void setCanBeFinishedQuantity(BigDecimal canBeFinishedQuantity)
    {
        this.canBeFinishedQuantity = canBeFinishedQuantity;
    }

    public BigDecimal getCanBeFinishedQuantity()
    {
        return canBeFinishedQuantity;
    }
    public void setWarehouseForIssue(String warehouseForIssue)
    {
        this.warehouseForIssue = warehouseForIssue;
    }

    public String getWarehouseForIssue()
    {
        return warehouseForIssue;
    }
    public void setRemarks(String remarks)
    {
        this.remarks = remarks;
    }

    public String getRemarks()
    {
        return remarks;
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
    public Long getComponentId() {
        return componentId;
    }

    public void setComponentId(Long componentId) {
        this.componentId = componentId;
    }

    public String getComponentCode() {
        return componentCode;
    }

    public void setComponentCode(String componentCode) {
        this.componentCode = componentCode;
    }

    public String getComponentType() {
        return componentType;
    }

    public void setComponentType(String componentType) {
        this.componentType = componentType;
    }

    public String getComponentCategory() {
        return componentCategory;
    }

    public void setComponentCategory(String componentCategory) {
        this.componentCategory = componentCategory;
    }

    public String getComponentDescription() {
        return componentDescription;
    }

    public void setComponentDescription(String componentDescription) {
        this.componentDescription = componentDescription;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("outsourcingOrderNumber", getOutsourcingOrderNumber())
                .append("outsourcingProcessingOrdersId", getOutsourcingProcessingOrdersId())
                .append("standardOrder", getStandardOrder())
                .append("salesItemNumber", getSalesItemNumber())
                .append("materialId", getMaterialId())
                .append("materialCode", getMaterialCode())
                .append("materialDescription", getMaterialDescription())
                .append("unit", getUnit())
                .append("requiredQuantity", getRequiredQuantity())
                .append("usage", getUsage())
                .append("basicUseQuantity", getBasicUseQuantity())
                .append("basicQuantity", getBasicQuantity())
                .append("issuedQuantity", getIssuedQuantity())
                .append("pendingQuantity", getPendingQuantity())
                .append("inventoryQuantity", getInventoryQuantity())
                .append("currentIssueQuantity", getCurrentIssueQuantity())
                .append("canBeFinishedQuantity", getCanBeFinishedQuantity())
                .append("warehouseForIssue", getWarehouseForIssue())
                .append("remarks", getRemarks())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

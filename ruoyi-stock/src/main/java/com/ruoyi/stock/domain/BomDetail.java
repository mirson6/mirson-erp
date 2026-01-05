package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * BOM明细对象 bom_detail
 * 
 * @author ruoyi
 * @date 2024-01-03
 */
public class BomDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 物料ID (主物料) */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 (主物料) */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;


    private String materialDescription;

    /** 尺码ID */
    @Excel(name = "尺码簿ID")
    private Long sizeBookId;

    /** 尺码序号 */
    @Excel(name = "尺码序号")
    private String sizeSequence;

    /** BOM表类型 */
    @Excel(name = "BOM表类型")
    private String bomTableType;

    /** 组件物料ID */
    @Excel(name = "组件物料ID")
    private Long componentId;

    /** 组件编码 */
    @Excel(name = "组件编码")
    private String componentCode;

    /** 组件名称 */
    @Excel(name = "组件名称")
    private String componentName;

    /** 组件名称 */
    @Excel(name = "组件描述")
    private String componentDescription;

    /** 基本单位ID */
    private Long basicUnitId;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 产品颜色 */
    @Excel(name = "颜色")
    private String productColorNumber;

    /** 生产单位ID */
    @Excel(name = "生产单位ID")
    private Long productionUnitId;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 重量单位ID */
    @Excel(name = "重量单位ID")
    private Long weightUnitId;

    /** 重量单位 */
    @Excel(name = "重量单位")
    private String weightUnit;

    /** 组件单位ID */
    @Excel(name = "组件单位ID")
    private Long componentUnitId;

    /** 组件单位 */
    @Excel(name = "组件单位")
    private String componentUnit;

    /** 组件数量 */
    @Excel(name = "组件数量")
    private BigDecimal componentQuantity;

    /** 基础数量 */
    @Excel(name = "基础数量")
    private BigDecimal basicQuantity;

    /** 基础用量 */
    @Excel(name = "基础用量")
    private BigDecimal basicUseQuantity;

    /** 库存数 */
    @Excel(name = "库存数")
    private BigDecimal inventoryQuantity;

    /** 组件损耗 */
    @Excel(name = "组件损耗")
    private BigDecimal componentLoss;

    /** 组件备注 */
    @Excel(name = "组件备注")
    private String componentRemark;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 原料量 */
    @Excel(name = "原料量")
    private BigDecimal rawQuantity;

    /** 配比含量(千分比) */
    @Excel(name = "配比含量(千分比)")
    private BigDecimal matchRatio;

    /** 顺序号 */
    @Excel(name = "顺序号")
    private String sequenceNumber;

    /** 生产顺序 */
    @Excel(name = "生产顺序")
    private String productionSequence;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String billStatus;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    /**
     * 成份用量（数值类型，3位小数）
     */
    @Excel(name = "成份用量")
    private BigDecimal componentUsageQuantity;

    /**
     * 工作中心（字符类型）
     */
    @Excel(name = "工作中心")
    private String workCenter;


    public Long getSizeBookId() {
        return sizeBookId;
    }

    public void setSizeBookId(Long sizeBookId) {
        this.sizeBookId = sizeBookId;
    }

    public String getMaterialDescription() {
        return materialDescription;
    }

    public void setMaterialDescription(String materialDescription) {
        this.materialDescription = materialDescription;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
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

    public String getSizeSequence() {
        return sizeSequence;
    }

    public void setSizeSequence(String sizeSequence) {
        this.sizeSequence = sizeSequence;
    }

    public String getMaterialType()
    {
        return materialType;
    }
    public void setMaterialCategory(String materialCategory) 
    {
        this.materialCategory = materialCategory;
    }

    public String getMaterialCategory() 
    {
        return materialCategory;
    }
    public void setBomTableType(String bomTableType) 
    {
        this.bomTableType = bomTableType;
    }

    public String getBomTableType() 
    {
        return bomTableType;
    }
    public void setComponentCode(String componentCode) 
    {
        this.componentCode = componentCode;
    }

    public String getComponentCode() 
    {
        return componentCode;
    }
    public void setComponentName(String componentName) 
    {
        this.componentName = componentName;
    }

    public String getComponentName() 
    {
        return componentName;
    }
    public void setBasicUnitId(Long basicUnitId) 
    {
        this.basicUnitId = basicUnitId;
    }

    public Long getBasicUnitId() 
    {
        return basicUnitId;
    }
    public void setBasicUnit(String basicUnit) 
    {
        this.basicUnit = basicUnit;
    }

    public String getBasicUnit() 
    {
        return basicUnit;
    }
    public void setProductColorNumber(String productColorNumber) 
    {
        this.productColorNumber = productColorNumber;
    }

    public String getProductColorNumber() 
    {
        return productColorNumber;
    }
    public void setProductionUnitId(Long productionUnitId) 
    {
        this.productionUnitId = productionUnitId;
    }

    public BigDecimal getRawQuantity() {
        return rawQuantity;
    }

    public void setRawQuantity(BigDecimal rawQuantity) {
        this.rawQuantity = rawQuantity;
    }

    public BigDecimal getMatchRatio() {
        return matchRatio;
    }

    public void setMatchRatio(BigDecimal matchRatio) {
        this.matchRatio = matchRatio;
    }

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public String getProductionSequence() {
        return productionSequence;
    }

    public void setProductionSequence(String productionSequence) {
        this.productionSequence = productionSequence;
    }

    public Long getProductionUnitId()
    {
        return productionUnitId;
    }
    public void setProductionUnit(String productionUnit) 
    {
        this.productionUnit = productionUnit;
    }

    public String getProductionUnit() 
    {
        return productionUnit;
    }
    public void setWeightUnitId(Long weightUnitId) 
    {
        this.weightUnitId = weightUnitId;
    }

    public Long getWeightUnitId() 
    {
        return weightUnitId;
    }
    public void setWeightUnit(String weightUnit) 
    {
        this.weightUnit = weightUnit;
    }

    public String getWeightUnit() 
    {
        return weightUnit;
    }
    public void setComponentUnitId(Long componentUnitId) 
    {
        this.componentUnitId = componentUnitId;
    }

    public Long getComponentUnitId() 
    {
        return componentUnitId;
    }
    public void setComponentUnit(String componentUnit) 
    {
        this.componentUnit = componentUnit;
    }

    public String getComponentUnit() 
    {
        return componentUnit;
    }
    public void setComponentQuantity(BigDecimal componentQuantity) 
    {
        this.componentQuantity = componentQuantity;
    }

    public BigDecimal getComponentQuantity() 
    {
        return componentQuantity;
    }
    public void setBasicQuantity(BigDecimal basicQuantity) 
    {
        this.basicQuantity = basicQuantity;
    }

    public BigDecimal getBasicQuantity() 
    {
        return basicQuantity;
    }
    public void setBasicUseQuantity(BigDecimal basicUseQuantity) 
    {
        this.basicUseQuantity = basicUseQuantity;
    }

    public BigDecimal getInventoryQuantity() {
        return inventoryQuantity;
    }

    public void setInventoryQuantity(BigDecimal inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getBasicUseQuantity()
    {
        return basicUseQuantity;
    }
    public void setComponentLoss(BigDecimal componentLoss) 
    {
        this.componentLoss = componentLoss;
    }

    public BigDecimal getComponentLoss() 
    {
        return componentLoss;
    }
    public void setComponentRemark(String componentRemark) 
    {
        this.componentRemark = componentRemark;
    }

    public String getComponentRemark() 
    {
        return componentRemark;
    }
    public void setEnglishDescription(String englishDescription) 
    {
        this.englishDescription = englishDescription;
    }

    public String getEnglishDescription() 
    {
        return englishDescription;
    }

    public String getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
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

    public String getComponentDescription() {
        return componentDescription;
    }

    public void setComponentDescription(String componentDescription) {
        this.componentDescription = componentDescription;
    }

    public BigDecimal getComponentUsageQuantity() {
        return componentUsageQuantity;
    }

    public void setComponentUsageQuantity(BigDecimal componentUsageQuantity) {
        this.componentUsageQuantity = componentUsageQuantity;
    }

    public String getWorkCenter() {
        return workCenter;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialType", getMaterialType())
            .append("materialCategory", getMaterialCategory())
            .append("bomTableType", getBomTableType())
            .append("componentCode", getComponentCode())
            .append("componentName", getComponentName())
            .append("basicUnitId", getBasicUnitId())
            .append("basicUnit", getBasicUnit())
            .append("productColorNumber", getProductColorNumber())
            .append("productionUnitId", getProductionUnitId())
            .append("productionUnit", getProductionUnit())
            .append("weightUnitId", getWeightUnitId())
            .append("weightUnit", getWeightUnit())
            .append("componentUnitId", getComponentUnitId())
            .append("componentUnit", getComponentUnit())
            .append("componentQuantity", getComponentQuantity())
            .append("basicQuantity", getBasicQuantity())
            .append("basicUseQuantity", getBasicUseQuantity())
            .append("componentLoss", getComponentLoss())
            .append("componentRemark", getComponentRemark())
            .append("englishDescription", getEnglishDescription())
            .append("billStatus", getBillStatus())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

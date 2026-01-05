package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产计划物料清单对象 production_plan_material
 * 
 * @author ruoyi
 * @date 2024-03-12
 */
public class ProductionPlanMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 生产计划ID */
    @Excel(name = "生产计划ID")
    private Long productionPlanId;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料清单ID */
    @Excel(name = "物料清单ID")
    private Long materialBomId;

    /** 上层物料编码 */
    @Excel(name = "上层物料编码")
    private String parentMaterialCode;

    /** 货期号 */
    @Excel(name = "货期号")
    private String deliveryDateNumber;

    /** 生产订单号 */
    @Excel(name = "生产订单号")
    private String productionOrderNo;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 原料类别 */
    @Excel(name = "原料类别")
    private String rawMaterialCategory;

    /** 订单需求数 */
    @Excel(name = "订单需求数")
    private BigDecimal orderRequirement;

    /** 订单需求单位 */
    @Excel(name = "订单需求单位")
    private String orderRequirementUnit;

    /** 生产数 */
    @Excel(name = "生产数")
    private BigDecimal productionNumber;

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

    // 新增工作中心字段
    private String workCenter;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductionPlanId(Long productionPlanId) 
    {
        this.productionPlanId = productionPlanId;
    }

    public Long getProductionPlanId() 
    {
        return productionPlanId;
    }
    public void setSalesDetailId(Long salesDetailId) 
    {
        this.salesDetailId = salesDetailId;
    }

    public Long getSalesDetailId() 
    {
        return salesDetailId;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setMaterialBomId(Long materialBomId) 
    {
        this.materialBomId = materialBomId;
    }

    public Long getMaterialBomId() 
    {
        return materialBomId;
    }
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getOrderRequirementUnit() {
        return orderRequirementUnit;
    }

    public void setOrderRequirementUnit(String orderRequirementUnit) {
        this.orderRequirementUnit = orderRequirementUnit;
    }

    public BigDecimal getProductionNumber() {
        return productionNumber;
    }

    public void setProductionNumber(BigDecimal productionNumber) {
        this.productionNumber = productionNumber;
    }

    public String getMaterialCode()
    {
        return materialCode;
    }
    public void setMaterialName(String materialName) 
    {
        this.materialName = materialName;
    }

    public String getMaterialName() 
    {
        return materialName;
    }
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setBasicUnit(String basicUnit) 
    {
        this.basicUnit = basicUnit;
    }

    public String getBasicUnit() 
    {
        return basicUnit;
    }
    public void setProductionUnit(String productionUnit) 
    {
        this.productionUnit = productionUnit;
    }

    public String getProductionUnit() 
    {
        return productionUnit;
    }
    public void setPurchaseUnit(String purchaseUnit) 
    {
        this.purchaseUnit = purchaseUnit;
    }

    public String getPurchaseUnit() 
    {
        return purchaseUnit;
    }
    public void setRawMaterialCategory(String rawMaterialCategory) 
    {
        this.rawMaterialCategory = rawMaterialCategory;
    }

    public String getRawMaterialCategory() 
    {
        return rawMaterialCategory;
    }
    public void setOrderRequirement(BigDecimal orderRequirement) 
    {
        this.orderRequirement = orderRequirement;
    }

    public BigDecimal getOrderRequirement() 
    {
        return orderRequirement;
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

    public String getParentMaterialCode() {
        return parentMaterialCode;
    }

    public void setParentMaterialCode(String parentMaterialCode) {
        this.parentMaterialCode = parentMaterialCode;
    }

    public String getDeliveryDateNumber() {
        return deliveryDateNumber;
    }

    public void setDeliveryDateNumber(String deliveryDateNumber) {
        this.deliveryDateNumber = deliveryDateNumber;
    }

    public String getProductionOrderNo() {
        return productionOrderNo;
    }

    public void setProductionOrderNo(String productionOrderNo) {
        this.productionOrderNo = productionOrderNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionPlanId", getProductionPlanId())
            .append("salesDetailId", getSalesDetailId())
            .append("materialId", getMaterialId())
            .append("materialBomId", getMaterialBomId())
            .append("materialCode", getMaterialCode())
            .append("materialName", getMaterialName())
            .append("materialDescription", getMaterialDescription())
            .append("basicUnit", getBasicUnit())
            .append("productionUnit", getProductionUnit())
            .append("purchaseUnit", getPurchaseUnit())
            .append("rawMaterialCategory", getRawMaterialCategory())
            .append("orderRequirement", getOrderRequirement())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProductionPlanMaterial that = (ProductionPlanMaterial) o;
        return Objects.equals(id, that.id) && Objects.equals(productionPlanId, that.productionPlanId) && Objects.equals(salesDetailId, that.salesDetailId) && Objects.equals(materialId, that.materialId) && Objects.equals(materialBomId, that.materialBomId) && Objects.equals(parentMaterialCode, that.parentMaterialCode) && Objects.equals(deliveryDateNumber, that.deliveryDateNumber) && Objects.equals(productionOrderNo, that.productionOrderNo) && Objects.equals(materialCode, that.materialCode) && Objects.equals(materialName, that.materialName) && Objects.equals(materialDescription, that.materialDescription) && Objects.equals(basicUnit, that.basicUnit) && Objects.equals(productionUnit, that.productionUnit) && Objects.equals(purchaseUnit, that.purchaseUnit) && Objects.equals(rawMaterialCategory, that.rawMaterialCategory) && Objects.equals(orderRequirement, that.orderRequirement) && Objects.equals(orderRequirementUnit, that.orderRequirementUnit) && Objects.equals(productionNumber, that.productionNumber) && Objects.equals(creator, that.creator) && Objects.equals(creationDate, that.creationDate) && Objects.equals(modifier, that.modifier) && Objects.equals(modificationDate, that.modificationDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, productionPlanId, salesDetailId, materialId, materialBomId, parentMaterialCode, deliveryDateNumber, productionOrderNo, materialCode, materialName, materialDescription, basicUnit, productionUnit, purchaseUnit, rawMaterialCategory, orderRequirement, orderRequirementUnit, productionNumber, creator, creationDate, modifier, modificationDate);
    }

    // 新增getter/setter方法
    public String getWorkCenter() {
        return workCenter;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }
}

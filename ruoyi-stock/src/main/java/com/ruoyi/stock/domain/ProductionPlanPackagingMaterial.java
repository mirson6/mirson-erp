package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产计划包装物料清单对象 production_plan_packaging_material
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
public class ProductionPlanPackagingMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 生产计划ID */
    @Excel(name = "生产计划ID")
    private Long productionPlanId;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 尺码簿ID */
    @Excel(name = "尺码簿ID")
    private Long sizeBookId;

    /** 包装材料ID */
    @Excel(name = "包装材料ID")
    private Long packagingMaterialId;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 上层物料编码 */
    @Excel(name = "上层物料编码")
    private String parentMaterialCode;

    /** 生产订单号 */
    @Excel(name = "生产订单号")
    private String productionOrderNo;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 订单需求数 */
    @Excel(name = "订单需求数")
    private BigDecimal orderRequirement;

    /** 物料子类别 */
    @Excel(name = "物料子类别")
    private String subMaterialCategory;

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

    // 新增getter/setter方法
    public String getWorkCenter() {
        return workCenter;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }

    public String getSubMaterialCategory() {
        return subMaterialCategory;
    }

    public void setSubMaterialCategory(String subMaterialCategory) {
        this.subMaterialCategory = subMaterialCategory;
    }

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

    public String getParentMaterialCode() {
        return parentMaterialCode;
    }

    public void setParentMaterialCode(String parentMaterialCode) {
        this.parentMaterialCode = parentMaterialCode;
    }

    public Long getSalesDetailId()
    {
        return salesDetailId;
    }
    public void setSizeBookId(Long sizeBookId) 
    {
        this.sizeBookId = sizeBookId;
    }

    public Long getSizeBookId() 
    {
        return sizeBookId;
    }
    public void setPackagingMaterialId(Long packagingMaterialId) 
    {
        this.packagingMaterialId = packagingMaterialId;
    }

    public Long getPackagingMaterialId() 
    {
        return packagingMaterialId;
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
    public void setMaterialCategory(String materialCategory) 
    {
        this.materialCategory = materialCategory;
    }

    public String getMaterialCategory() 
    {
        return materialCategory;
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
            .append("sizeBookId", getSizeBookId())
            .append("packagingMaterialId", getPackagingMaterialId())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("basicUnit", getBasicUnit())
            .append("productionUnit", getProductionUnit())
            .append("materialCategory", getMaterialCategory())
            .append("orderRequirement", getOrderRequirement())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

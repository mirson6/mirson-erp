package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产任务物料明细对象 production_task_material
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public class ProductionTaskMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 生产任务ID */
    @Excel(name = "生产任务新增表ID")
    private Long productionTaskAddedId;

    /** 生产任务明细ID */
    private Long productionTaskDetailId;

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

    /** BOM表类型 */
    @Excel(name = "BOM表类型")
    private String bomTableType;

    /** 组件编码 */
    @Excel(name = "组件编码")
    private String componentCode;

    /** 组件名称 */
    @Excel(name = "组件名称")
    private String componentName;

    /** 基本单位ID */
    @Excel(name = "基本单位ID")
    private Long basicUnitId;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 产品颜色 */
    @Excel(name = "产品颜色")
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

    /** 组件损耗 */
    @Excel(name = "组件损耗")
    private BigDecimal componentLoss;

    /** 组件备注 */
    @Excel(name = "组件备注")
    private String componentRemark;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private Long billStatus;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public Long getProductionTaskAddedId() {
        return productionTaskAddedId;
    }

    public void setProductionTaskAddedId(Long productionTaskAddedId) {
        this.productionTaskAddedId = productionTaskAddedId;
    }

    public Long getProductionTaskDetailId() {
        return productionTaskDetailId;
    }

    public void setProductionTaskDetailId(Long productionTaskDetailId) {
        this.productionTaskDetailId = productionTaskDetailId;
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
    public void setBillStatus(Long billStatus) 
    {
        this.billStatus = billStatus;
    }

    public Long getBillStatus() 
    {
        return billStatus;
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

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产任务明细委外记录对象 production_task_detail_outsourcing
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
public class ProductionTaskDetailOutsourcing extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 生产任务明细表ID */
    @Excel(name = "生产任务明细表ID")
    private Long productionTaskDetailId;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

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
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId() 
    {
        return productionTaskDetailId;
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
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("requiredQuantity", getRequiredQuantity())
            .append("usage", getUsage())
            .append("basicUseQuantity", getBasicUseQuantity())
            .append("basicQuantity", getBasicQuantity())
            .append("issuedQuantity", getIssuedQuantity())
            .append("pendingQuantity", getPendingQuantity())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

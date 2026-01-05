package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 转单物料明细对象 production_task_transfer_material
 * 
 * @author ruoyi
 * @date 2024-04-07
 */
public class ProductionTaskTransferMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 生产任务转单表ID */
    @Excel(name = "生产任务转单表ID")
    private Long productionTaskTransferId;

    /** 生产任务明细表ID */
    @Excel(name = "生产任务明细表ID")
    private Long productionTaskDetailId;

    /** 生产计划物料ID（暂无用） */
    @Excel(name = "生产计划物料ID")
    private Long productionPlanMaterialId;

    /** 转单出库数 */
    @Excel(name = "转单出库数")
    private BigDecimal transferOutboundQuantity;

    /** 转单生产需求数 */
    @Excel(name = "转单生产需求数")
    private BigDecimal transferProductionDemand;

    /** 生产需求数 */
    @Excel(name = "生产需求数")
    private BigDecimal productionDemand;

    /** 库存数 */
    @Excel(name = "库存数")
    private BigDecimal inventoryQuantity;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 转单单价 */
    private BigDecimal transferUnitPrice;

    /** 转单金额 */
    private BigDecimal transferAmount;


    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 单位转换比例 */
    private BigDecimal unitConvertRate;

    /**
     * 每个生产需求数
     */
    private BigDecimal perDemandQuantity;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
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
    public void setProductionTaskTransferId(Long productionTaskTransferId) 
    {
        this.productionTaskTransferId = productionTaskTransferId;
    }

    public Long getProductionTaskTransferId() 
    {
        return productionTaskTransferId;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId() 
    {
        return productionTaskDetailId;
    }
    public void setProductionPlanMaterialId(Long productionPlanMaterialId) 
    {
        this.productionPlanMaterialId = productionPlanMaterialId;
    }

    public Long getProductionPlanMaterialId() 
    {
        return productionPlanMaterialId;
    }
    public void setTransferOutboundQuantity(BigDecimal transferOutboundQuantity) 
    {
        this.transferOutboundQuantity = transferOutboundQuantity;
    }

    public BigDecimal getTransferOutboundQuantity() 
    {
        return transferOutboundQuantity;
    }
    public void setTransferProductionDemand(BigDecimal transferProductionDemand) 
    {
        this.transferProductionDemand = transferProductionDemand;
    }

    public BigDecimal getTransferProductionDemand() 
    {
        return transferProductionDemand;
    }
    public void setProductionDemand(BigDecimal productionDemand) 
    {
        this.productionDemand = productionDemand;
    }

    public BigDecimal getProductionDemand() 
    {
        return productionDemand;
    }
    public void setInventoryQuantity(BigDecimal inventoryQuantity) 
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity() 
    {
        return inventoryQuantity;
    }
    public void setProductionUnit(String productionUnit) 
    {
        this.productionUnit = productionUnit;
    }

    public String getProductionUnit() 
    {
        return productionUnit;
    }
    public void setProductionOrder(String productionOrder) 
    {
        this.productionOrder = productionOrder;
    }

    public BigDecimal getPerDemandQuantity() {
        return perDemandQuantity;
    }

    public void setPerDemandQuantity(BigDecimal perDemandQuantity) {
        this.perDemandQuantity = perDemandQuantity;
    }

    public BigDecimal getUnitConvertRate() {
        return unitConvertRate;
    }

    public void setUnitConvertRate(BigDecimal unitConvertRate) {
        this.unitConvertRate = unitConvertRate;
    }

    public String getProductionOrder()
    {
        return productionOrder;
    }
    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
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
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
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

    public BigDecimal getTransferUnitPrice() {
        return transferUnitPrice;
    }

    public void setTransferUnitPrice(BigDecimal transferUnitPrice) {
        this.transferUnitPrice = transferUnitPrice;
    }

    public BigDecimal getTransferAmount() {
        return transferAmount;
    }

    public void setTransferAmount(BigDecimal transferAmount) {
        this.transferAmount = transferAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionTaskTransferId", getProductionTaskTransferId())
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("productionPlanMaterialId", getProductionPlanMaterialId())
            .append("transferOutboundQuantity", getTransferOutboundQuantity())
            .append("transferProductionDemand", getTransferProductionDemand())
            .append("productionDemand", getProductionDemand())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("productionUnit", getProductionUnit())
            .append("productionOrder", getProductionOrder())
            .append("productNumber", getProductNumber())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("workCenter", getWorkCenter())
            .append("factory", getFactory())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

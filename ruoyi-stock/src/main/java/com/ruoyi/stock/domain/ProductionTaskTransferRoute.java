package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 转单工序明细对象 production_task_transfer_route
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
public class ProductionTaskTransferRoute extends BaseEntity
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

    /** 生产计划工序ID（暂无用） */
    @Excel(name = "生产计划工序ID")
    private Long productionPlanProcessId;

    /** 转单出库数 */
    @Excel(name = "转单出库数")
    private BigDecimal transferOutboundQuantity;

    /** 转单需求数 */
    @Excel(name = "转单需求数")
    private BigDecimal transferDemandQuantity;

    /** 生产需求数 */
    @Excel(name = "生产需求数")
    private BigDecimal productionDemandQuantity;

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

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldCode;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String moldName;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 单位转换比例 */
    private BigDecimal unitConvertRate;

    /**
     * 每个生产需求数
     */
    private BigDecimal perDemandQuantity;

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
    public void setProductionPlanProcessId(Long productionPlanProcessId) 
    {
        this.productionPlanProcessId = productionPlanProcessId;
    }

    public Long getProductionPlanProcessId() 
    {
        return productionPlanProcessId;
    }
    public void setTransferOutboundQuantity(BigDecimal transferOutboundQuantity) 
    {
        this.transferOutboundQuantity = transferOutboundQuantity;
    }

    public BigDecimal getTransferOutboundQuantity() 
    {
        return transferOutboundQuantity;
    }
    public void setTransferDemandQuantity(BigDecimal transferDemandQuantity) 
    {
        this.transferDemandQuantity = transferDemandQuantity;
    }

    public BigDecimal getPerDemandQuantity() {
        return perDemandQuantity;
    }

    public void setPerDemandQuantity(BigDecimal perDemandQuantity) {
        this.perDemandQuantity = perDemandQuantity;
    }

    public BigDecimal getTransferDemandQuantity()
    {
        return transferDemandQuantity;
    }
    public void setProductionDemandQuantity(BigDecimal productionDemandQuantity) 
    {
        this.productionDemandQuantity = productionDemandQuantity;
    }

    public BigDecimal getUnitConvertRate() {
        return unitConvertRate;
    }

    public void setUnitConvertRate(BigDecimal unitConvertRate) {
        this.unitConvertRate = unitConvertRate;
    }

    public BigDecimal getProductionDemandQuantity()
    {
        return productionDemandQuantity;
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
    public void setMoldCode(String moldCode) 
    {
        this.moldCode = moldCode;
    }

    public String getMoldCode() 
    {
        return moldCode;
    }
    public void setMoldName(String moldName) 
    {
        this.moldName = moldName;
    }

    public String getMoldName() 
    {
        return moldName;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionTaskTransferId", getProductionTaskTransferId())
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("productionPlanProcessId", getProductionPlanProcessId())
            .append("transferOutboundQuantity", getTransferOutboundQuantity())
            .append("transferDemandQuantity", getTransferDemandQuantity())
            .append("productionDemandQuantity", getProductionDemandQuantity())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("productionUnit", getProductionUnit())
            .append("productionOrder", getProductionOrder())
            .append("productNumber", getProductNumber())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("workCenter", getWorkCenter())
            .append("moldCode", getMoldCode())
            .append("moldName", getMoldName())
            .append("factory", getFactory())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

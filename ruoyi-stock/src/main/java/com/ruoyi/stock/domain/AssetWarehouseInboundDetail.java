package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 资产入库明细对象 asset_warehouse_inbound_detail
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
public class AssetWarehouseInboundDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 资产入库表ID */
    @Excel(name = "资产入库表ID")
    private Long assetWarehouseInboundId;

    /** 资产采购订单ID */
    @Excel(name = "资产采购订单ID")
    private Long assetPurchaseOrderId;

    /** 资产采购订单号 */
    @Excel(name = "资产采购订单号")
    private String assetPurchaseOrderNumber;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 入库单号 */
    @Excel(name = "入库单号")
    private String inboundNumber;

    /** 入库类型 */
    @Excel(name = "入库类型")
    private String inboundType;

    /** 入库仓库 */
    @Excel(name = "入库仓库")
    private String warehouse;

    /** 资产ID */
    @Excel(name = "资产ID")
    private Long assetId;

    /** 资产编码 */
    @Excel(name = "资产编码")
    private String assetCode;

    /** 资产名称 */
    @Excel(name = "资产名称")
    private String assetName;

    /** 旧资产编码 */
    private String oldAssetCode;

    /** 资产图片路径 */
    @Excel(name = "资产图片路径")
    private String assetImagePath;

    /** 采购数量 */
    @Excel(name = "采购数量")
    private BigDecimal purchaseQuantity;

    /** 本次入库数量 */
    @Excel(name = "本次入库数量")
    private BigDecimal currentInboundQuantity;

    /** 已入库数量 */
    @Excel(name = "已入库数量")
    private BigDecimal receivedQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 采购备注 */
    @Excel(name = "采购备注")
    private String purchaseRemarks;

    /** 录入人 */
    @Excel(name = "录入人")
    private String entryPerson;

    /** 录入日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "录入日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date entryDate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 入库时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inboundTime;

    /** 入库人 */
    @Excel(name = "入库人")
    private String inboundPerson;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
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
    public void setAssetWarehouseInboundId(Long assetWarehouseInboundId) 
    {
        this.assetWarehouseInboundId = assetWarehouseInboundId;
    }

    public Long getAssetWarehouseInboundId() 
    {
        return assetWarehouseInboundId;
    }
    public void setAssetPurchaseOrderId(Long assetPurchaseOrderId) 
    {
        this.assetPurchaseOrderId = assetPurchaseOrderId;
    }

    public Long getAssetPurchaseOrderId() 
    {
        return assetPurchaseOrderId;
    }
    public void setAssetPurchaseOrderNumber(String assetPurchaseOrderNumber) 
    {
        this.assetPurchaseOrderNumber = assetPurchaseOrderNumber;
    }

    public String getAssetPurchaseOrderNumber() 
    {
        return assetPurchaseOrderNumber;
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
    public void setInboundNumber(String inboundNumber) 
    {
        this.inboundNumber = inboundNumber;
    }

    public String getInboundNumber() 
    {
        return inboundNumber;
    }
    public void setInboundType(String inboundType) 
    {
        this.inboundType = inboundType;
    }

    public String getInboundType() 
    {
        return inboundType;
    }
    public void setWarehouse(String warehouse) 
    {
        this.warehouse = warehouse;
    }

    public String getWarehouse() 
    {
        return warehouse;
    }
    public void setAssetId(Long assetId) 
    {
        this.assetId = assetId;
    }

    public Long getAssetId() 
    {
        return assetId;
    }
    public void setAssetCode(String assetCode) 
    {
        this.assetCode = assetCode;
    }

    public String getAssetCode() 
    {
        return assetCode;
    }
    public void setAssetName(String assetName) 
    {
        this.assetName = assetName;
    }

    public String getAssetName() 
    {
        return assetName;
    }
    public void setAssetImagePath(String assetImagePath) 
    {
        this.assetImagePath = assetImagePath;
    }

    public String getAssetImagePath() 
    {
        return assetImagePath;
    }

    public BigDecimal getPurchaseQuantity() {
        return purchaseQuantity;
    }

    public void setPurchaseQuantity(BigDecimal purchaseQuantity) {
        this.purchaseQuantity = purchaseQuantity;
    }

    public BigDecimal getCurrentInboundQuantity() {
        return currentInboundQuantity;
    }

    public void setCurrentInboundQuantity(BigDecimal currentInboundQuantity) {
        this.currentInboundQuantity = currentInboundQuantity;
    }

    public void setReceivedQuantity(BigDecimal receivedQuantity)
    {
        this.receivedQuantity = receivedQuantity;
    }

    public BigDecimal getReceivedQuantity() 
    {
        return receivedQuantity;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setOutboundDate(Date outboundDate) 
    {
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate() 
    {
        return outboundDate;
    }
    public void setDeliveryDate(Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() 
    {
        return deliveryDate;
    }
    public void setPurchaseRemarks(String purchaseRemarks) 
    {
        this.purchaseRemarks = purchaseRemarks;
    }

    public String getPurchaseRemarks() 
    {
        return purchaseRemarks;
    }
    public void setEntryPerson(String entryPerson) 
    {
        this.entryPerson = entryPerson;
    }

    public String getEntryPerson() 
    {
        return entryPerson;
    }
    public void setEntryDate(Date entryDate) 
    {
        this.entryDate = entryDate;
    }

    public Date getEntryDate() 
    {
        return entryDate;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setInboundTime(Date inboundTime) 
    {
        this.inboundTime = inboundTime;
    }

    public Date getInboundTime() 
    {
        return inboundTime;
    }
    public void setInboundPerson(String inboundPerson) 
    {
        this.inboundPerson = inboundPerson;
    }

    public String getInboundPerson() 
    {
        return inboundPerson;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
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

    public String getOldAssetCode() {
        return oldAssetCode;
    }

    public void setOldAssetCode(String oldAssetCode) {
        this.oldAssetCode = oldAssetCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("assetWarehouseInboundId", getAssetWarehouseInboundId())
            .append("assetPurchaseOrderId", getAssetPurchaseOrderId())
            .append("assetPurchaseOrderNumber", getAssetPurchaseOrderNumber())
            .append("factory", getFactory())
            .append("workCenter", getWorkCenter())
            .append("inboundNumber", getInboundNumber())
            .append("inboundType", getInboundType())
            .append("warehouse", getWarehouse())
            .append("assetId", getAssetId())
            .append("assetCode", getAssetCode())
            .append("assetName", getAssetName())
            .append("assetImagePath", getAssetImagePath())
            .append("purchaseQuantity", getPurchaseQuantity())
            .append("currentInboundQuantity", getCurrentInboundQuantity())
            .append("receivedQuantity", getReceivedQuantity())
            .append("unit", getUnit())
            .append("outboundDate", getOutboundDate())
            .append("deliveryDate", getDeliveryDate())
            .append("purchaseRemarks", getPurchaseRemarks())
            .append("entryPerson", getEntryPerson())
            .append("entryDate", getEntryDate())
            .append("remarks", getRemarks())
            .append("inboundTime", getInboundTime())
            .append("inboundPerson", getInboundPerson())
            .append("formStatus", getFormStatus())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 入库明细对象 warehouse_inbound_detail
 * 
 * @author ruoyi
 * @date 2024-04-18
 */
public class WarehouseInboundDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 入库表ID */
    private Long warehouseInboundId;

    private Long sequence;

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

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrderNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** 物料ID */
    private Long materialId;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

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

    /** 单价 */
    private BigDecimal unitPrice;

    /** 金额 */
    private BigDecimal amount;

    /** 转换数量 */
    @Excel(name = "转换数量")
    private BigDecimal conversionQuantity;

    /** 转换单位 */
    @Excel(name = "转换单位")
    private String conversionUnit;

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

    /** 转换描述 */
    @Excel(name = "转换描述")
    private String conversionDescription;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 入库时间 */
    private Date inboundTime;

    /** 入库人 */
    private String inboundPerson;

    /** 表单状态 */
    private String formStatus;

    /** 修改人 */
    private String modifier;

    /** 修改时间 */
    private Date modificationTime;

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setFactory(String factory)
    {
        this.factory = factory;
    }

    public Long getWarehouseInboundId() {
        return warehouseInboundId;
    }

    public void setWarehouseInboundId(Long warehouseInboundId) {
        this.warehouseInboundId = warehouseInboundId;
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
    public void setStandardOrderNumber(String standardOrderNumber) 
    {
        this.standardOrderNumber = standardOrderNumber;
    }

    public String getStandardOrderNumber() 
    {
        return standardOrderNumber;
    }
    public void setSalesItemNumber(String salesItemNumber) 
    {
        this.salesItemNumber = salesItemNumber;
    }

    public String getSalesItemNumber() 
    {
        return salesItemNumber;
    }
    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
    }
    public void setPurchaseOrderNumber(String purchaseOrderNumber) 
    {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public String getPurchaseOrderNumber() 
    {
        return purchaseOrderNumber;
    }
    public void setMaterialId(Long materialId) 
    {
        this.materialId = materialId;
    }

    public Long getMaterialId() 
    {
        return materialId;
    }
    public void setMaterialType(String materialType) 
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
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

    public BigDecimal getPurchaseQuantity() {
        return purchaseQuantity;
    }

    public void setPurchaseQuantity(BigDecimal purchaseQuantity) {
        this.purchaseQuantity = purchaseQuantity;
    }

    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public BigDecimal getCurrentInboundQuantity() {
        return currentInboundQuantity;
    }

    public void setCurrentInboundQuantity(BigDecimal currentInboundQuantity) {
        this.currentInboundQuantity = currentInboundQuantity;
    }

    public String getUnit()
    {
        return unit;
    }
    public void setConversionUnit(String conversionUnit)
    {
        this.conversionUnit = conversionUnit;
    }

    public BigDecimal getConversionQuantity() {
        return conversionQuantity;
    }

    public void setConversionQuantity(BigDecimal conversionQuantity) {
        this.conversionQuantity = conversionQuantity;
    }

    public String getConversionUnit()
    {
        return conversionUnit;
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
    public void setConversionDescription(String conversionDescription) 
    {
        this.conversionDescription = conversionDescription;
    }

    public String getConversionDescription() 
    {
        return conversionDescription;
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


    public BigDecimal getReceivedQuantity() {
        return receivedQuantity;
    }

    public void setReceivedQuantity(BigDecimal receivedQuantity) {
        this.receivedQuantity = receivedQuantity;
    }

    public Long getSequence() {
        return sequence;
    }

    public void setSequence(Long sequence) {
        this.sequence = sequence;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("warehouseInboundId", getWarehouseInboundId())
            .append("factory", getFactory())
            .append("workCenter", getWorkCenter())
            .append("inboundNumber", getInboundNumber())
            .append("inboundType", getInboundType())
            .append("warehouse", getWarehouse())
            .append("standardOrderNumber", getStandardOrderNumber())
            .append("salesItemNumber", getSalesItemNumber())
            .append("productNumber", getProductNumber())
            .append("purchaseOrderNumber", getPurchaseOrderNumber())
            .append("materialId", getMaterialId())
            .append("materialType", getMaterialType())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("purchaseQuantity", getPurchaseQuantity())
            .append("currentInboundQuantity", getCurrentInboundQuantity())
            .append("unit", getUnit())
            .append("conversionQuantity", getConversionQuantity())
            .append("conversionUnit", getConversionUnit())
            .append("deliveryDate", getDeliveryDate())
            .append("purchaseRemarks", getPurchaseRemarks())
            .append("entryPerson", getEntryPerson())
            .append("entryDate", getEntryDate())
            .append("conversionDescription", getConversionDescription())
            .append("remarks", getRemarks())
            .append("inboundTime", getInboundTime())
            .append("inboundPerson", getInboundPerson())
            .append("formStatus", getFormStatus())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

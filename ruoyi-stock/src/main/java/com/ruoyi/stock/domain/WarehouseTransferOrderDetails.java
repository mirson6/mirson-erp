package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 调拨单明细对象 warehouse_transfer_order_details
 * 
 * @author ruoyi
 * @date 2024-06-09
 */
public class WarehouseTransferOrderDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 调拨单ID */
    @Excel(name = "调拨单ID")
    private Long warehouseTransferOrderId;

    /** 调拨单号 */
    @Excel(name = "调拨单号")
    private String warehouseTransferOrderNumber;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private BigDecimal inventoryQuantity;

    /** 转单单价 */
    private BigDecimal transferUnitPrice;

    /** 转单金额 */
    private BigDecimal transferAmount;


    /** 调拨出库数 */
    @Excel(name = "调拨出库数")
    private BigDecimal outQuantity;

    /** 收货入库数 */
    @Excel(name = "收货入库数")
    private BigDecimal inQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 转换数量 */
    @Excel(name = "转换数量")
    private BigDecimal conversionQuantity;

    /** 转换单位 */
    @Excel(name = "转换单位")
    private String conversionUnit;

    /** 出库人 */
    @Excel(name = "出库人")
    private String outboundPerson;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 转换描述 */
    @Excel(name = "转换描述")
    private String conversionDescription;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setWarehouseTransferOrderId(Long warehouseTransferOrderId) 
    {
        this.warehouseTransferOrderId = warehouseTransferOrderId;
    }

    public Long getWarehouseTransferOrderId() 
    {
        return warehouseTransferOrderId;
    }
    public void setWarehouseTransferOrderNumber(String warehouseTransferOrderNumber) 
    {
        this.warehouseTransferOrderNumber = warehouseTransferOrderNumber;
    }

    public String getWarehouseTransferOrderNumber() 
    {
        return warehouseTransferOrderNumber;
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
    public void setInventoryQuantity(BigDecimal inventoryQuantity) 
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity() 
    {
        return inventoryQuantity;
    }
    public void setOutQuantity(BigDecimal outQuantity) 
    {
        this.outQuantity = outQuantity;
    }

    public BigDecimal getOutQuantity() 
    {
        return outQuantity;
    }
    public void setInQuantity(BigDecimal inQuantity) 
    {
        this.inQuantity = inQuantity;
    }

    public BigDecimal getInQuantity() 
    {
        return inQuantity;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setConversionQuantity(BigDecimal conversionQuantity) 
    {
        this.conversionQuantity = conversionQuantity;
    }

    public BigDecimal getConversionQuantity() 
    {
        return conversionQuantity;
    }
    public void setConversionUnit(String conversionUnit) 
    {
        this.conversionUnit = conversionUnit;
    }

    public String getConversionUnit() 
    {
        return conversionUnit;
    }
    public void setOutboundPerson(String outboundPerson) 
    {
        this.outboundPerson = outboundPerson;
    }

    public String getOutboundPerson() 
    {
        return outboundPerson;
    }
    public void setOutboundDate(Date outboundDate) 
    {
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate() 
    {
        return outboundDate;
    }
    public void setConversionDescription(String conversionDescription) 
    {
        this.conversionDescription = conversionDescription;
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

    public String getConversionDescription()
    {
        return conversionDescription;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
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

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("warehouseTransferOrderId", getWarehouseTransferOrderId())
            .append("warehouseTransferOrderNumber", getWarehouseTransferOrderNumber())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("materialType", getMaterialType())
            .append("materialCategory", getMaterialCategory())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("outQuantity", getOutQuantity())
            .append("inQuantity", getInQuantity())
            .append("unit", getUnit())
            .append("conversionQuantity", getConversionQuantity())
            .append("conversionUnit", getConversionUnit())
            .append("outboundPerson", getOutboundPerson())
            .append("outboundDate", getOutboundDate())
            .append("conversionDescription", getConversionDescription())
            .append("formStatus", getFormStatus())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

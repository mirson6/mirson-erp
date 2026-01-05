package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库明细对象 warehouse_outbound_detail
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
public class WarehouseOutboundDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;


    /**
     * 序号
     */
    private Long sequence;

    /**
     * 领料数量
     */
    private BigDecimal requestedQuantity;

    /**
     * 转换基数
     */
    private BigDecimal basicQuantity;

    /** 出库表ID */
    @Excel(name = "出库表ID")
    private Long warehouseOutboundId;

    /** 采购任务ID */
    private Long purchaseTaskId;

    /** 仓库ID */
    @Excel(name = "仓库ID")
    private Long warehouseId;

    /** 仓库代码 */
    @Excel(name = "仓库代码")
    private String warehouseCode;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String warehouseName;

    /** 物料ID */
    private Long materialId;

    /** 销售明细表ID */
    @Excel(name = "销售明细表ID")
    private Long salesDetailId;

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrderNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 库存数 */
    @Excel(name = "库存数")
    private BigDecimal inventoryQuantity;

    /** 本次出库数 */
    @Excel(name = "本次出库数")
    private BigDecimal outboundQuantity;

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

    /** 退货原因 */
    private String backReason;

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

    private List<InventoryManagement> inventoryManagementList;

    public BigDecimal getBasicQuantity() {
        return basicQuantity;
    }

    public void setBasicQuantity(BigDecimal basicQuantity) {
        this.basicQuantity = basicQuantity;
    }

    public BigDecimal getRequestedQuantity() {
        return requestedQuantity;
    }

    public void setRequestedQuantity(BigDecimal requestedQuantity) {
        this.requestedQuantity = requestedQuantity;
    }

    public Long getSalesDetailId() {
        return salesDetailId;
    }

    public void setSalesDetailId(Long salesDetailId) {
        this.salesDetailId = salesDetailId;
    }

    public String getStandardOrderNumber() {
        return standardOrderNumber;
    }

    public void setStandardOrderNumber(String standardOrderNumber) {
        this.standardOrderNumber = standardOrderNumber;
    }

    public String getSalesItemNumber() {
        return salesItemNumber;
    }

    public void setSalesItemNumber(String salesItemNumber) {
        this.salesItemNumber = salesItemNumber;
    }

    public String getProductNumber() {
        return productNumber;
    }

    public void setProductNumber(String productNumber) {
        this.productNumber = productNumber;
    }

    public Long getSequence() {
        return sequence;
    }

    public void setSequence(Long sequence) {
        this.sequence = sequence;
    }

    public Long getPurchaseTaskId() {
        return purchaseTaskId;
    }

    public void setPurchaseTaskId(Long purchaseTaskId) {
        this.purchaseTaskId = purchaseTaskId;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMaterialType(String materialType)
    {
        this.materialType = materialType;
    }

    public Long getWarehouseOutboundId() {
        return warehouseOutboundId;
    }

    public void setWarehouseOutboundId(Long warehouseOutboundId) {
        this.warehouseOutboundId = warehouseOutboundId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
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
    public void setInventoryQuantity(BigDecimal inventoryQuantity) 
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity() 
    {
        return inventoryQuantity;
    }
    public void setOutboundQuantity(BigDecimal outboundQuantity) 
    {
        this.outboundQuantity = outboundQuantity;
    }

    public BigDecimal getOutboundQuantity() 
    {
        return outboundQuantity;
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

    public String getBackReason() {
        return backReason;
    }

    public void setBackReason(String backReason) {
        this.backReason = backReason;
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

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public List<InventoryManagement> getInventoryManagementList() {
        return inventoryManagementList;
    }

    public void setInventoryManagementList(List<InventoryManagement> inventoryManagementList) {
        this.inventoryManagementList = inventoryManagementList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("warehouseOutboundId", getWarehouseOutboundId())
            .append("materialId", getMaterialId())
            .append("materialType", getMaterialType())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("outboundQuantity", getOutboundQuantity())
            .append("unit", getUnit())
            .append("conversionQuantity", getConversionQuantity())
            .append("conversionUnit", getConversionUnit())
            .append("outboundPerson", getOutboundPerson())
            .append("outboundDate", getOutboundDate())
            .append("conversionDescription", getConversionDescription())
            .append("remarks", getRemarks())
            .append("formStatus", getFormStatus())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

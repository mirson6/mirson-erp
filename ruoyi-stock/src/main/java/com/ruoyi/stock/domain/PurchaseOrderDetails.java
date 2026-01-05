package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购订单明细对象 purchase_order_details
 *
 * @author ruoyi
 * @date 2024-04-24
 */
public class PurchaseOrderDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 采购订单ID */
    private Long purchaseOrdersId;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 物料ID */
    private Long materialId;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 库存数量 */
    private BigDecimal inventoryQuantity;

    /**
     * 物料类别
     */
    private String materialCategory;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrderNumber;

    /** 未付款金额 */
    private BigDecimal nonPayAmount;

    /** 已付款金额 */
    private BigDecimal payedAmount;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 目标单价 */
    @Excel(name = "目标单价")
    private BigDecimal targetUnitPrice;

    /** 采购单价 */
    @Excel(name = "采购单价")
    private BigDecimal purchaseUnitPrice;

    /** 税率 */
    @Excel(name = "税率")
    private BigDecimal taxRate;

    /** 含税单价 */
    @Excel(name = "含税单价")
    private BigDecimal taxInclusiveUnitPrice;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 重量(kg) */
    private BigDecimal weightUnitQuantity;

    /** 采购需求 */
    @Excel(name = "采购需求")
    private BigDecimal purchaseDemand;

    /** 已采购需求数 */
    @Excel(name = "已采购需求数")
    private BigDecimal totalPurchasedDemand;

    /** 采购数量 */
    @Excel(name = "采购数量")
    private BigDecimal purchaseQuantity;

    /** 采购金额 */
    @Excel(name = "采购金额")
    private BigDecimal purchaseAmount;

    /** 已付款数 */
    @Excel(name = "已付款数")
    private BigDecimal paymentedQuantity;

    /** 已付款金额 */
    @Excel(name = "已付款金额")
    private BigDecimal paymentedAmount;


    /** 含税采购金额 */
    @Excel(name = "含税采购金额")
    private BigDecimal taxInclusivePurchaseAmount;

    /** 已入库数 */
    @Excel(name = "已入库数")
    private BigDecimal totalReceivedQuantity;

    /** 未入库数 */
    @Excel(name = "未入库数")
    private BigDecimal remainingToReceiveQuantity;

    /** 采购任务ID */
    private Long purchaseTaskId;

    /** 采购任务号 */
    @Excel(name = "采购任务号")
    private String purchaseTaskNumber;

    /** 采购任务下单ID */
    private Long purchaseTaskOerderId;


    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 创建人 */
    private String creator;

    /** 创建时间 */
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    /**
     * 序号
     */
    private Long sequence;

    public BigDecimal getInventoryQuantity() {
        return inventoryQuantity;
    }

    public void setInventoryQuantity(BigDecimal inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getPaymentedQuantity() {
        return paymentedQuantity;
    }

    public void setPaymentedQuantity(BigDecimal paymentedQuantity) {
        this.paymentedQuantity = paymentedQuantity;
    }

    public BigDecimal getPaymentedAmount() {
        return paymentedAmount;
    }

    public void setPaymentedAmount(BigDecimal paymentedAmount) {
        this.paymentedAmount = paymentedAmount;
    }

    public Long getSequence() {
        return sequence;
    }

    public void setSequence(Long sequence) {
        this.sequence = sequence;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setSupplierCode(String supplierCode)
    {
        this.supplierCode = supplierCode;
    }

    public String getSupplierCode()
    {
        return supplierCode;
    }
    public void setSupplierName(String supplierName)
    {
        this.supplierName = supplierName;
    }

    public Long getPurchaseOrdersId() {
        return purchaseOrdersId;
    }

    public void setPurchaseOrdersId(Long purchaseOrdersId) {
        this.purchaseOrdersId = purchaseOrdersId;
    }

    public BigDecimal getNonPayAmount() {
        return nonPayAmount;
    }

    public void setNonPayAmount(BigDecimal nonPayAmount) {
        this.nonPayAmount = nonPayAmount;
    }

    public BigDecimal getPayedAmount() {
        return payedAmount;
    }

    public void setPayedAmount(BigDecimal payedAmount) {
        this.payedAmount = payedAmount;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getSupplierName()
    {
        return supplierName;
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
    public void setTargetUnitPrice(BigDecimal targetUnitPrice)
    {
        this.targetUnitPrice = targetUnitPrice;
    }

    public BigDecimal getTargetUnitPrice()
    {
        return targetUnitPrice;
    }
    public void setPurchaseUnitPrice(BigDecimal purchaseUnitPrice)
    {
        this.purchaseUnitPrice = purchaseUnitPrice;
    }

    public BigDecimal getPurchaseUnitPrice()
    {
        return purchaseUnitPrice;
    }
    public void setTaxRate(BigDecimal taxRate)
    {
        this.taxRate = taxRate;
    }

    public BigDecimal getTaxRate()
    {
        return taxRate;
    }
    public void setTaxInclusiveUnitPrice(BigDecimal taxInclusiveUnitPrice)
    {
        this.taxInclusiveUnitPrice = taxInclusiveUnitPrice;
    }

    public String getMaterialCategory() {
        return materialCategory;
    }

    public String getStandardOrderNumber() {
        return standardOrderNumber;
    }

    public void setStandardOrderNumber(String standardOrderNumber) {
        this.standardOrderNumber = standardOrderNumber;
    }

    public void setMaterialCategory(String materialCategory) {
        this.materialCategory = materialCategory;
    }

    public BigDecimal getTaxInclusiveUnitPrice()
    {
        return taxInclusiveUnitPrice;
    }
    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public String getUnit()
    {
        return unit;
    }
    public void setPurchaseDemand(BigDecimal purchaseDemand)
    {
        this.purchaseDemand = purchaseDemand;
    }

    public BigDecimal getWeightUnitQuantity() {
        return weightUnitQuantity;
    }

    public void setWeightUnitQuantity(BigDecimal weightUnitQuantity) {
        this.weightUnitQuantity = weightUnitQuantity;
    }

    public BigDecimal getPurchaseDemand()
    {
        return purchaseDemand;
    }
    public void setTotalPurchasedDemand(BigDecimal totalPurchasedDemand)
    {
        this.totalPurchasedDemand = totalPurchasedDemand;
    }

    public BigDecimal getTotalPurchasedDemand()
    {
        return totalPurchasedDemand;
    }
    public void setPurchaseQuantity(BigDecimal purchaseQuantity)
    {
        this.purchaseQuantity = purchaseQuantity;
    }

    public BigDecimal getPurchaseQuantity()
    {
        return purchaseQuantity;
    }
    public void setPurchaseAmount(BigDecimal purchaseAmount)
    {
        this.purchaseAmount = purchaseAmount;
    }

    public BigDecimal getPurchaseAmount()
    {
        return purchaseAmount;
    }
    public void setTaxInclusivePurchaseAmount(BigDecimal taxInclusivePurchaseAmount)
    {
        this.taxInclusivePurchaseAmount = taxInclusivePurchaseAmount;
    }

    public BigDecimal getTaxInclusivePurchaseAmount()
    {
        return taxInclusivePurchaseAmount;
    }
    public void setTotalReceivedQuantity(BigDecimal totalReceivedQuantity)
    {
        this.totalReceivedQuantity = totalReceivedQuantity;
    }

    public BigDecimal getTotalReceivedQuantity()
    {
        return totalReceivedQuantity;
    }
    public void setRemainingToReceiveQuantity(BigDecimal remainingToReceiveQuantity)
    {
        this.remainingToReceiveQuantity = remainingToReceiveQuantity;
    }

    public BigDecimal getRemainingToReceiveQuantity()
    {
        return remainingToReceiveQuantity;
    }
    public void setDeliveryDate(Date deliveryDate)
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate()
    {
        return deliveryDate;
    }
    public void setRemarks(String remarks)
    {
        this.remarks = remarks;
    }

    public String getRemarks()
    {
        return remarks;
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
    public void setFormStatus(String formStatus)
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus()
    {
        return formStatus;
    }
    public void setModificationTime(Date modificationTime)
    {
        this.modificationTime = modificationTime;
    }

    public Date getModificationTime()
    {
        return modificationTime;
    }

    public Long getPurchaseTaskId() {
        return purchaseTaskId;
    }

    public void setPurchaseTaskId(Long purchaseTaskId) {
        this.purchaseTaskId = purchaseTaskId;
    }

    public String getPurchaseTaskNumber() {
        return purchaseTaskNumber;
    }

    public void setPurchaseTaskNumber(String purchaseTaskNumber) {
        this.purchaseTaskNumber = purchaseTaskNumber;
    }

    public Long getPurchaseTaskOerderId() {
        return purchaseTaskOerderId;
    }

    public void setPurchaseTaskOerderId(Long purchaseTaskOerderId) {
        this.purchaseTaskOerderId = purchaseTaskOerderId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("purchaseOrdersId", getPurchaseOrdersId())
                .append("supplierCode", getSupplierCode())
                .append("materialId", getMaterialId())
                .append("supplierName", getSupplierName())
                .append("materialType", getMaterialType())
                .append("materialCode", getMaterialCode())
                .append("materialDescription", getMaterialDescription())
                .append("targetUnitPrice", getTargetUnitPrice())
                .append("purchaseUnitPrice", getPurchaseUnitPrice())
                .append("taxRate", getTaxRate())
                .append("taxInclusiveUnitPrice", getTaxInclusiveUnitPrice())
                .append("unit", getUnit())
                .append("purchaseDemand", getPurchaseDemand())
                .append("totalPurchasedDemand", getTotalPurchasedDemand())
                .append("purchaseQuantity", getPurchaseQuantity())
                .append("purchaseAmount", getPurchaseAmount())
                .append("taxInclusivePurchaseAmount", getTaxInclusivePurchaseAmount())
                .append("totalReceivedQuantity", getTotalReceivedQuantity())
                .append("remainingToReceiveQuantity", getRemainingToReceiveQuantity())
                .append("deliveryDate", getDeliveryDate())
                .append("remarks", getRemarks())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("formStatus", getFormStatus())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

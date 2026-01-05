package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 资产采购订单明细对象 asset_purchase_order_details
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
public class AssetPurchaseOrderDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 资产采购订单ID */
    @Excel(name = "资产采购订单ID")
    private Long assetPurchaseOrdersId;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 资产ID */
    @Excel(name = "资产ID")
    private Long assetId;

    /** 资产编码 */
    @Excel(name = "资产编码")
    private String assetCode;

    /** 库存数量 */
    private BigDecimal inventoryQuantity;

    /** 资产名称 */
    @Excel(name = "资产名称")
    private String assetName;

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

    /** 含税采购金额 */
    @Excel(name = "含税采购金额")
    private BigDecimal taxInclusivePurchaseAmount;

    /** 回厂数量 */
    @Excel(name = "回厂数量")
    private BigDecimal returnFactoryQuantity;

    /** 单重 */
    @Excel(name = "单重")
    private BigDecimal singleWeight;


    /** 未付款金额 */
    private BigDecimal nonPayAmount;

    /** 已付款金额 */
    private BigDecimal payedAmount;

    /** 已付款数 */
    @Excel(name = "已付款数")
    private BigDecimal paymentedQuantity;

    /** 已付款金额 */
    @Excel(name = "已付款金额")
    private BigDecimal paymentedAmount;

    /** 已入库数 */
    @Excel(name = "已入库数")
    private BigDecimal totalReceivedQuantity;

    /** 未入库数 */
    @Excel(name = "未入库数")
    private BigDecimal remainingToReceiveQuantity;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 资产图片 */
    private String assetImagePath;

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

    public BigDecimal getReturnFactoryQuantity() {
        return returnFactoryQuantity;
    }

    public void setReturnFactoryQuantity(BigDecimal returnFactoryQuantity) {
        this.returnFactoryQuantity = returnFactoryQuantity;
    }

    public BigDecimal getSingleWeight() {
        return singleWeight;
    }

    public void setSingleWeight(BigDecimal singleWeight) {
        this.singleWeight = singleWeight;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setAssetPurchaseOrdersId(Long assetPurchaseOrdersId) 
    {
        this.assetPurchaseOrdersId = assetPurchaseOrdersId;
    }

    public BigDecimal getInventoryQuantity() {
        return inventoryQuantity;
    }

    public void setInventoryQuantity(BigDecimal inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    public Long getAssetPurchaseOrdersId()
    {
        return assetPurchaseOrdersId;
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

    public String getSupplierName() 
    {
        return supplierName;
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

    public BigDecimal getTotalReceivedQuantity()
    {
        return totalReceivedQuantity;
    }
    public void setRemainingToReceiveQuantity(BigDecimal remainingToReceiveQuantity) 
    {
        this.remainingToReceiveQuantity = remainingToReceiveQuantity;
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

    public String getAssetImagePath() {
        return assetImagePath;
    }

    public void setAssetImagePath(String assetImagePath) {
        this.assetImagePath = assetImagePath;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("assetPurchaseOrdersId", getAssetPurchaseOrdersId())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("assetId", getAssetId())
            .append("assetCode", getAssetCode())
            .append("assetName", getAssetName())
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
            .append("formStatus", getFormStatus())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

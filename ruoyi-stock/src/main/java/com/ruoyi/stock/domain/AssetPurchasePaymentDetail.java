package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 资产采购付款明细对象 asset_purchase_payment_detail
 * 
 * @author mirson
 * @date 2025-05-10
 */
public class AssetPurchasePaymentDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 采购付款单ID */
    @Excel(name = "采购付款单ID")
    private Long assetPurchasePaymentBillId;

    /** 资产采购订单ID */
    @Excel(name = "资产采购订单ID")
    private Long assetPurchaseOrdersId;

    /** 资产采购订单明细ID */
    @Excel(name = "资产采购订单明细ID")
    private Long assetPurchaseOrdersDetailsId;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String assetPurchaseOrderNumber;

    /** 采购任务单号 */
    @Excel(name = "采购任务单号")
    private String purchaseTaskNumber;

    /** 标准订单 */
    @Excel(name = "标准订单")
    private String standardOrder;

    /** 物料ID */
    @Excel(name = "物料ID")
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

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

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

    /** 已入库数 */
    @Excel(name = "已入库数")
    private BigDecimal receivedQuantity;

    /** 未入库数 */
    @Excel(name = "未入库数")
    private BigDecimal remainingToReceiveQuantity;

    /** 付款数 */
    @Excel(name = "付款数")
    private BigDecimal paymentQuantity;

    /** 付款金额 */
    @Excel(name = "付款金额")
    private BigDecimal paymentAmount;

    /** 本次付款数量 */
    @Excel(name = "本次付款数量")
    private BigDecimal currentPaymentQuantity;

    /** 本次付款金额 */
    @Excel(name = "本次付款金额")
    private BigDecimal currentPaymentAmount;

    /** 付款说明 */
    @Excel(name = "付款说明")
    private String paymentDescription;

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
    public void setAssetPurchasePaymentBillId(Long assetPurchasePaymentBillId) 
    {
        this.assetPurchasePaymentBillId = assetPurchasePaymentBillId;
    }

    public Long getAssetPurchasePaymentBillId() 
    {
        return assetPurchasePaymentBillId;
    }
    public void setAssetPurchaseOrdersId(Long assetPurchaseOrdersId) 
    {
        this.assetPurchaseOrdersId = assetPurchaseOrdersId;
    }

    public Long getAssetPurchaseOrdersId() 
    {
        return assetPurchaseOrdersId;
    }
    public void setAssetPurchaseOrdersDetailsId(Long assetPurchaseOrdersDetailsId) 
    {
        this.assetPurchaseOrdersDetailsId = assetPurchaseOrdersDetailsId;
    }

    public Long getAssetPurchaseOrdersDetailsId() 
    {
        return assetPurchaseOrdersDetailsId;
    }
    public void setAssetPurchaseOrderNumber(String assetPurchaseOrderNumber) 
    {
        this.assetPurchaseOrderNumber = assetPurchaseOrderNumber;
    }

    public String getAssetPurchaseOrderNumber() 
    {
        return assetPurchaseOrderNumber;
    }
    public void setPurchaseTaskNumber(String purchaseTaskNumber) 
    {
        this.purchaseTaskNumber = purchaseTaskNumber;
    }

    public String getPurchaseTaskNumber() 
    {
        return purchaseTaskNumber;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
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
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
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
    public void setReceivedQuantity(BigDecimal receivedQuantity) 
    {
        this.receivedQuantity = receivedQuantity;
    }

    public BigDecimal getReceivedQuantity() 
    {
        return receivedQuantity;
    }
    public void setRemainingToReceiveQuantity(BigDecimal remainingToReceiveQuantity) 
    {
        this.remainingToReceiveQuantity = remainingToReceiveQuantity;
    }

    public BigDecimal getRemainingToReceiveQuantity() 
    {
        return remainingToReceiveQuantity;
    }
    public void setPaymentQuantity(BigDecimal paymentQuantity) 
    {
        this.paymentQuantity = paymentQuantity;
    }

    public BigDecimal getPaymentQuantity() 
    {
        return paymentQuantity;
    }
    public void setPaymentAmount(BigDecimal paymentAmount) 
    {
        this.paymentAmount = paymentAmount;
    }

    public BigDecimal getPaymentAmount() 
    {
        return paymentAmount;
    }
    public void setCurrentPaymentQuantity(BigDecimal currentPaymentQuantity) 
    {
        this.currentPaymentQuantity = currentPaymentQuantity;
    }

    public BigDecimal getCurrentPaymentQuantity() 
    {
        return currentPaymentQuantity;
    }
    public void setCurrentPaymentAmount(BigDecimal currentPaymentAmount) 
    {
        this.currentPaymentAmount = currentPaymentAmount;
    }

    public BigDecimal getCurrentPaymentAmount() 
    {
        return currentPaymentAmount;
    }
    public void setPaymentDescription(String paymentDescription) 
    {
        this.paymentDescription = paymentDescription;
    }

    public String getPaymentDescription() 
    {
        return paymentDescription;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("assetPurchasePaymentBillId", getAssetPurchasePaymentBillId())
            .append("assetPurchaseOrdersId", getAssetPurchaseOrdersId())
            .append("assetPurchaseOrdersDetailsId", getAssetPurchaseOrdersDetailsId())
            .append("assetPurchaseOrderNumber", getAssetPurchaseOrderNumber())
            .append("purchaseTaskNumber", getPurchaseTaskNumber())
            .append("standardOrder", getStandardOrder())
            .append("materialId", getMaterialId())
            .append("materialType", getMaterialType())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("unit", getUnit())
            .append("currency", getCurrency())
            .append("targetUnitPrice", getTargetUnitPrice())
            .append("purchaseUnitPrice", getPurchaseUnitPrice())
            .append("taxRate", getTaxRate())
            .append("taxInclusiveUnitPrice", getTaxInclusiveUnitPrice())
            .append("purchaseDemand", getPurchaseDemand())
            .append("totalPurchasedDemand", getTotalPurchasedDemand())
            .append("purchaseQuantity", getPurchaseQuantity())
            .append("purchaseAmount", getPurchaseAmount())
            .append("taxInclusivePurchaseAmount", getTaxInclusivePurchaseAmount())
            .append("receivedQuantity", getReceivedQuantity())
            .append("remainingToReceiveQuantity", getRemainingToReceiveQuantity())
            .append("paymentQuantity", getPaymentQuantity())
            .append("paymentAmount", getPaymentAmount())
            .append("currentPaymentQuantity", getCurrentPaymentQuantity())
            .append("currentPaymentAmount", getCurrentPaymentAmount())
            .append("paymentDescription", getPaymentDescription())
            .append("formStatus", getFormStatus())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

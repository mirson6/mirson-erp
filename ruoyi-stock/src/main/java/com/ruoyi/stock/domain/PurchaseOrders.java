package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购订单对象 purchase_orders
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
public class PurchaseOrders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 订购日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订购日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrderNumber;

    /** 未付款金额 */
    private BigDecimal nonPayAmount;

    /** 已付款金额 */
    private BigDecimal payedAmount;

    /** 是否月结 */
    @Excel(name = "是否月结")
    private String supplierSettlementFlag;

    /** 销售合同ID */
    private Long salesMainId;

    /** 销售订单明细ID */
    private Long salesDetailId;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 采购总数量 */
    @Excel(name = "采购总数量")
    private BigDecimal totalPurchaseQuantity;

    /** 采购总金额 */
    @Excel(name = "采购总金额")
    private BigDecimal totalPurchaseAmount;

    /** 含税采购总金额 */
    @Excel(name = "含税采购总金额")
    private BigDecimal totalTaxInclusiveAmount;

    /** 采购总需求数 */
    @Excel(name = "采购总需求数")
    private BigDecimal totalPurchaseDemand;

    /** 已采购数 */
    @Excel(name = "已采购数")
    private BigDecimal totalPurchasedQuantity;

    /** 未采购数 */
    @Excel(name = "未采购数")
    private BigDecimal remainingToPurchaseQuantity;

    /** 采购任务ID */
    private Long purchaseTaskId;

    /** 采购任务号 */
    @Excel(name = "采购任务号")
    private String purchaseTaskNumber;

    /** 采购类型 */
    @Excel(name = "采购类型")
    private String purchaseType;

    /** 入库状态 */
    @Excel(name = "入库状态")
    private String warehouseStatus;


    /** 已入库数量 */
    @Excel(name = "已入库数量")
    private BigDecimal totalReceivedQuantity;

    /** 未入库数量 */
    @Excel(name = "未入库数量")
    private BigDecimal remainingToReceiveQuantity;

    /** 附件路径 */
    @Excel(name = "附件路径")
    private String attachmentPath;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    /** 采购订单明细信息 */
    private List<PurchaseOrderDetails> purchaseOrderDetailsList;

    /** 采购任务下单ID */
    private Long purchaseTaskOerderId;

    /** 物料编码 */
    private String materialCode;

    /** 物料描述 */
    private String materialDescription;

    private String currency;

    public String getSupplierSettlementFlag() {
        return supplierSettlementFlag;
    }

    public void setSupplierSettlementFlag(String supplierSettlementFlag) {
        this.supplierSettlementFlag = supplierSettlementFlag;
    }

    public String getWarehouseStatus() {
        return warehouseStatus;
    }

    public void setWarehouseStatus(String warehouseStatus) {
        this.warehouseStatus = warehouseStatus;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPurchaseOrderNumber(String purchaseOrderNumber) 
    {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public String getPurchaseOrderNumber() 
    {
        return purchaseOrderNumber;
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
    public void setOrderDate(Date orderDate) 
    {
        this.orderDate = orderDate;
    }

    public Date getOrderDate() 
    {
        return orderDate;
    }
    public void setDeliveryDate(Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() 
    {
        return deliveryDate;
    }
    public void setStandardOrderNumber(String standardOrderNumber) 
    {
        this.standardOrderNumber = standardOrderNumber;
    }

    public String getStandardOrderNumber() 
    {
        return standardOrderNumber;
    }
    public void setSalesMainId(Long salesMainId) 
    {
        this.salesMainId = salesMainId;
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

    public Long getSalesMainId()
    {
        return salesMainId;
    }
    public void setSalesDetailId(Long salesDetailId) 
    {
        this.salesDetailId = salesDetailId;
    }

    public Long getSalesDetailId() 
    {
        return salesDetailId;
    }
    public void setContractNumber(String contractNumber) 
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber() 
    {
        return contractNumber;
    }
    public void setTotalPurchaseQuantity(BigDecimal totalPurchaseQuantity) 
    {
        this.totalPurchaseQuantity = totalPurchaseQuantity;
    }

    public BigDecimal getTotalPurchaseQuantity() 
    {
        return totalPurchaseQuantity;
    }
    public void setTotalPurchaseAmount(BigDecimal totalPurchaseAmount) 
    {
        this.totalPurchaseAmount = totalPurchaseAmount;
    }

    public BigDecimal getTotalPurchaseAmount() 
    {
        return totalPurchaseAmount;
    }
    public void setTotalTaxInclusiveAmount(BigDecimal totalTaxInclusiveAmount) 
    {
        this.totalTaxInclusiveAmount = totalTaxInclusiveAmount;
    }

    public BigDecimal getTotalTaxInclusiveAmount() 
    {
        return totalTaxInclusiveAmount;
    }
    public void setTotalPurchaseDemand(BigDecimal totalPurchaseDemand) 
    {
        this.totalPurchaseDemand = totalPurchaseDemand;
    }

    public BigDecimal getTotalPurchaseDemand() 
    {
        return totalPurchaseDemand;
    }
    public void setTotalPurchasedQuantity(BigDecimal totalPurchasedQuantity) 
    {
        this.totalPurchasedQuantity = totalPurchasedQuantity;
    }

    public BigDecimal getTotalPurchasedQuantity() 
    {
        return totalPurchasedQuantity;
    }
    public void setRemainingToPurchaseQuantity(BigDecimal remainingToPurchaseQuantity) 
    {
        this.remainingToPurchaseQuantity = remainingToPurchaseQuantity;
    }

    public BigDecimal getRemainingToPurchaseQuantity() 
    {
        return remainingToPurchaseQuantity;
    }
    public void setPurchaseTaskId(Long purchaseTaskId) 
    {
        this.purchaseTaskId = purchaseTaskId;
    }

    public Long getPurchaseTaskId() 
    {
        return purchaseTaskId;
    }
    public void setPurchaseTaskNumber(String purchaseTaskNumber) 
    {
        this.purchaseTaskNumber = purchaseTaskNumber;
    }

    public String getPurchaseTaskNumber() 
    {
        return purchaseTaskNumber;
    }
    public void setPurchaseType(String purchaseType) 
    {
        this.purchaseType = purchaseType;
    }

    public String getPurchaseType() 
    {
        return purchaseType;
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
    public void setAttachmentPath(String attachmentPath) 
    {
        this.attachmentPath = attachmentPath;
    }

    public String getAttachmentPath() 
    {
        return attachmentPath;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
    }
    public void setApprover(String approver) 
    {
        this.approver = approver;
    }

    public String getApprover() 
    {
        return approver;
    }
    public void setApprovalDate(Date approvalDate) 
    {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() 
    {
        return approvalDate;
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

    public List<PurchaseOrderDetails> getPurchaseOrderDetailsList()
    {
        return purchaseOrderDetailsList;
    }

    public void setPurchaseOrderDetailsList(List<PurchaseOrderDetails> purchaseOrderDetailsList)
    {
        this.purchaseOrderDetailsList = purchaseOrderDetailsList;
    }

    public Long getPurchaseTaskOerderId() {
        return purchaseTaskOerderId;
    }

    public void setPurchaseTaskOerderId(Long purchaseTaskOerderId) {
        this.purchaseTaskOerderId = purchaseTaskOerderId;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getMaterialDescription() {
        return materialDescription;
    }

    public void setMaterialDescription(String materialDescription) {
        this.materialDescription = materialDescription;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderNumber", getPurchaseOrderNumber())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("orderDate", getOrderDate())
            .append("deliveryDate", getDeliveryDate())
            .append("standardOrderNumber", getStandardOrderNumber())
            .append("salesMainId", getSalesMainId())
            .append("salesDetailId", getSalesDetailId())
            .append("contractNumber", getContractNumber())
            .append("totalPurchaseQuantity", getTotalPurchaseQuantity())
            .append("totalPurchaseAmount", getTotalPurchaseAmount())
            .append("totalTaxInclusiveAmount", getTotalTaxInclusiveAmount())
            .append("totalPurchaseDemand", getTotalPurchaseDemand())
            .append("totalPurchasedQuantity", getTotalPurchasedQuantity())
            .append("remainingToPurchaseQuantity", getRemainingToPurchaseQuantity())
            .append("purchaseTaskId", getPurchaseTaskId())
            .append("purchaseTaskNumber", getPurchaseTaskNumber())
            .append("purchaseType", getPurchaseType())
            .append("totalReceivedQuantity", getTotalReceivedQuantity())
            .append("remainingToReceiveQuantity", getRemainingToReceiveQuantity())
            .append("attachmentPath", getAttachmentPath())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("purchaseOrderDetailsList", getPurchaseOrderDetailsList())
            .toString();
    }
}

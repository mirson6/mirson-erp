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
 * 收款单管理对象 receipt_main
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
public class ReceiptMain extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 收款单号 */
    @Excel(name = "收款单号")
    private String receiptNumber;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignTradeCode;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignTradeName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 产品金额 */
    @Excel(name = "产品金额")
    private BigDecimal productAmount;

    /** 产品数 */
    @Excel(name = "产品数")
    private Long productQuantity;

    /** 费用金额 */
    @Excel(name = "费用金额")
    private BigDecimal feeAmount;

    /** 费用数 */
    @Excel(name = "费用数")
    private Long feeQuantity;

    /** 总金额 */
    @Excel(name = "总金额")
    private BigDecimal totalAmount;

    /** 已核销金额 */
    @Excel(name = "已核销金额")
    private BigDecimal verifiedAmount;

    /** 未核销金额 */
    @Excel(name = "未核销金额")
    private BigDecimal unverifiedAmount;

    /** 核销完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "核销完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date verifiedDate;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 收款状态 */
    @Excel(name = "收款状态")
    private String receiptStatus;

    /** 付款方式 */
    @Excel(name = "付款方式")
    private String paymentMethod;

    /** 核销状态 */
    @Excel(name = "核销状态")
    private String verificationStatus;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String documentStatus;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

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

    /** 收款产品明细信息 */
    private List<ReceiptProductDetails> receiptProductDetailsList;

    /** 收款费用明细 */
    private List<ReceiptExpenseDetails> receiptExpenseDetailsList;

    /** 收款付款明细 */
    private List<ReceiptPaymentDetails> receiptPaymentDetailsList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setReceiptNumber(String receiptNumber) 
    {
        this.receiptNumber = receiptNumber;
    }

    public String getReceiptNumber() 
    {
        return receiptNumber;
    }
    public void setForeignTradeCode(String foreignTradeCode) 
    {
        this.foreignTradeCode = foreignTradeCode;
    }

    public String getForeignTradeCode() 
    {
        return foreignTradeCode;
    }
    public void setForeignTradeName(String foreignTradeName) 
    {
        this.foreignTradeName = foreignTradeName;
    }

    public String getForeignTradeName() 
    {
        return foreignTradeName;
    }
    public void setCustomerNumber(String customerNumber) 
    {
        this.customerNumber = customerNumber;
    }

    public String getCustomerNumber() 
    {
        return customerNumber;
    }
    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }
    public void setProductAmount(BigDecimal productAmount) 
    {
        this.productAmount = productAmount;
    }

    public BigDecimal getProductAmount() 
    {
        return productAmount;
    }
    public void setProductQuantity(Long productQuantity) 
    {
        this.productQuantity = productQuantity;
    }

    public Long getProductQuantity() 
    {
        return productQuantity;
    }
    public void setFeeAmount(BigDecimal feeAmount) 
    {
        this.feeAmount = feeAmount;
    }

    public BigDecimal getFeeAmount() 
    {
        return feeAmount;
    }
    public void setFeeQuantity(Long feeQuantity) 
    {
        this.feeQuantity = feeQuantity;
    }

    public Long getFeeQuantity() 
    {
        return feeQuantity;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }
    public void setVerifiedAmount(BigDecimal verifiedAmount) 
    {
        this.verifiedAmount = verifiedAmount;
    }

    public BigDecimal getVerifiedAmount() 
    {
        return verifiedAmount;
    }
    public void setUnverifiedAmount(BigDecimal unverifiedAmount) 
    {
        this.unverifiedAmount = unverifiedAmount;
    }

    public BigDecimal getUnverifiedAmount() 
    {
        return unverifiedAmount;
    }
    public void setVerifiedDate(Date verifiedDate) 
    {
        this.verifiedDate = verifiedDate;
    }

    public Date getVerifiedDate() 
    {
        return verifiedDate;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setReceiptStatus(String receiptStatus) 
    {
        this.receiptStatus = receiptStatus;
    }

    public String getReceiptStatus() 
    {
        return receiptStatus;
    }
    public void setPaymentMethod(String paymentMethod) 
    {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() 
    {
        return paymentMethod;
    }
    public void setVerificationStatus(String verificationStatus) 
    {
        this.verificationStatus = verificationStatus;
    }

    public String getVerificationStatus() 
    {
        return verificationStatus;
    }
    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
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

    public List<ReceiptProductDetails> getReceiptProductDetailsList()
    {
        return receiptProductDetailsList;
    }

    public void setReceiptProductDetailsList(List<ReceiptProductDetails> receiptProductDetailsList)
    {
        this.receiptProductDetailsList = receiptProductDetailsList;
    }

    public List<ReceiptExpenseDetails> getReceiptExpenseDetailsList() {
        return receiptExpenseDetailsList;
    }

    public void setReceiptExpenseDetailsList(List<ReceiptExpenseDetails> receiptExpenseDetailsList) {
        this.receiptExpenseDetailsList = receiptExpenseDetailsList;
    }

    public List<ReceiptPaymentDetails> getReceiptPaymentDetailsList() {
        return receiptPaymentDetailsList;
    }

    public void setReceiptPaymentDetailsList(List<ReceiptPaymentDetails> receiptPaymentDetailsList) {
        this.receiptPaymentDetailsList = receiptPaymentDetailsList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("receiptNumber", getReceiptNumber())
            .append("foreignTradeCode", getForeignTradeCode())
            .append("foreignTradeName", getForeignTradeName())
            .append("customerNumber", getCustomerNumber())
            .append("customerName", getCustomerName())
            .append("productAmount", getProductAmount())
            .append("productQuantity", getProductQuantity())
            .append("feeAmount", getFeeAmount())
            .append("feeQuantity", getFeeQuantity())
            .append("totalAmount", getTotalAmount())
            .append("verifiedAmount", getVerifiedAmount())
            .append("unverifiedAmount", getUnverifiedAmount())
            .append("verifiedDate", getVerifiedDate())
            .append("currency", getCurrency())
            .append("receiptStatus", getReceiptStatus())
            .append("paymentMethod", getPaymentMethod())
            .append("verificationStatus", getVerificationStatus())
            .append("documentDate", getDocumentDate())
            .append("documentStatus", getDocumentStatus())
            .append("remarks", getRemarks())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("receiptProductDetailsList", getReceiptProductDetailsList())
            .toString();
    }
}

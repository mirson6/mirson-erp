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
 * 委外付款单对象 outsourcing_payment_bill
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
public class OutsourcingPaymentBill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 付款单号 */
    @Excel(name = "付款单号")
    private String paymentNumber;

    /** 付款类型 */
    @Excel(name = "付款类型")
    private String paymentType;

    /** 付款用途 */
    @Excel(name = "付款用途")
    private String paymentPurpose;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 开户银行 */
    @Excel(name = "开户银行")
    private String bankOfDeposit;

    /** 开户名称 */
    @Excel(name = "开户名称")
    private String accountName;

    /** 开户账号 */
    @Excel(name = "开户账号")
    private String accountNumber;

    /** 申请付款金额 */
    @Excel(name = "申请付款金额")
    private BigDecimal requestedPaymentAmount;

    /** 扣款金额 */
    @Excel(name = "扣款金额")
    private BigDecimal deductionAmount;

    /** 实际付款金额 */
    @Excel(name = "实际付款金额")
    private BigDecimal actualPaymentAmount;

    /** 实付金额大写 */
    @Excel(name = "实付金额大写")
    private String amountInWords;

    /** 是否个人报销 */
    @Excel(name = "是否个人报销")
    private String personalExpense;

    /** 付款日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "付款日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date paymentDate;

    /** 月结状态 */
    @Excel(name = "月结状态")
    private String settlementStatus;

    /** 月结时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "月结时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date settlementDate;

    /** 支付记录 */
    @Excel(name = "支付记录")
    private String paymentRecord;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 付款描述 */
    @Excel(name = "付款描述")
    private String paymentDescription;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 申请人 */
    @Excel(name = "申请人")
    private String applicant;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 附件 */
    private String attachment;

    /** 付款状态 */
    private String paymentStatus;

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

    /** 委外付款明细信息 */
    private List<OutsourcingPaymentDetail> outsourcingPaymentDetailList;

    /** 委外付款扣款明细信息 */
    private List<OutsourcingPaymentDeductionDetail> outsourcingPaymentDeductionDetailList;

    /** 委外订单号(查询) */
    private String outsourcingOrderNumber;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPaymentNumber(String paymentNumber) 
    {
        this.paymentNumber = paymentNumber;
    }

    public String getPaymentNumber() 
    {
        return paymentNumber;
    }
    public void setPaymentType(String paymentType) 
    {
        this.paymentType = paymentType;
    }

    public String getPaymentType() 
    {
        return paymentType;
    }
    public void setPaymentPurpose(String paymentPurpose) 
    {
        this.paymentPurpose = paymentPurpose;
    }

    public String getPaymentPurpose() 
    {
        return paymentPurpose;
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
    public void setBankOfDeposit(String bankOfDeposit) 
    {
        this.bankOfDeposit = bankOfDeposit;
    }

    public String getBankOfDeposit() 
    {
        return bankOfDeposit;
    }
    public void setAccountName(String accountName) 
    {
        this.accountName = accountName;
    }

    public String getAccountName() 
    {
        return accountName;
    }
    public void setAccountNumber(String accountNumber) 
    {
        this.accountNumber = accountNumber;
    }

    public String getAccountNumber() 
    {
        return accountNumber;
    }
    public void setRequestedPaymentAmount(BigDecimal requestedPaymentAmount) 
    {
        this.requestedPaymentAmount = requestedPaymentAmount;
    }

    public BigDecimal getRequestedPaymentAmount() 
    {
        return requestedPaymentAmount;
    }
    public void setDeductionAmount(BigDecimal deductionAmount) 
    {
        this.deductionAmount = deductionAmount;
    }

    public BigDecimal getDeductionAmount() 
    {
        return deductionAmount;
    }
    public void setActualPaymentAmount(BigDecimal actualPaymentAmount) 
    {
        this.actualPaymentAmount = actualPaymentAmount;
    }

    public BigDecimal getActualPaymentAmount() 
    {
        return actualPaymentAmount;
    }
    public void setAmountInWords(String amountInWords) 
    {
        this.amountInWords = amountInWords;
    }

    public String getAmountInWords() 
    {
        return amountInWords;
    }
    public void setPersonalExpense(String personalExpense) 
    {
        this.personalExpense = personalExpense;
    }

    public String getPersonalExpense() 
    {
        return personalExpense;
    }
    public void setPaymentDate(Date paymentDate) 
    {
        this.paymentDate = paymentDate;
    }

    public Date getPaymentDate() 
    {
        return paymentDate;
    }
    public void setPaymentRecord(String paymentRecord) 
    {
        this.paymentRecord = paymentRecord;
    }

    public String getPaymentRecord() 
    {
        return paymentRecord;
    }
    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }
    public void setPaymentDescription(String paymentDescription) 
    {
        this.paymentDescription = paymentDescription;
    }

    public String getPaymentDescription() 
    {
        return paymentDescription;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setApplicant(String applicant) 
    {
        this.applicant = applicant;
    }

    public String getApplicant() 
    {
        return applicant;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setAttachment(String attachment) 
    {
        this.attachment = attachment;
    }

    public String getAttachment() 
    {
        return attachment;
    }
    public void setPaymentStatus(String paymentStatus) 
    {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentStatus() 
    {
        return paymentStatus;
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

    public List<OutsourcingPaymentDetail> getOutsourcingPaymentDetailList()
    {
        return outsourcingPaymentDetailList;
    }

    public void setOutsourcingPaymentDetailList(List<OutsourcingPaymentDetail> outsourcingPaymentDetailList)
    {
        this.outsourcingPaymentDetailList = outsourcingPaymentDetailList;
    }

    public List<OutsourcingPaymentDeductionDetail> getOutsourcingPaymentDeductionDetailList() {
        return outsourcingPaymentDeductionDetailList;
    }

    public void setOutsourcingPaymentDeductionDetailList(List<OutsourcingPaymentDeductionDetail> outsourcingPaymentDeductionDetailList) {
        this.outsourcingPaymentDeductionDetailList = outsourcingPaymentDeductionDetailList;
    }

    public String getOutsourcingOrderNumber() {
        return outsourcingOrderNumber;
    }

    public void setOutsourcingOrderNumber(String outsourcingOrderNumber) {
        this.outsourcingOrderNumber = outsourcingOrderNumber;
    }

    public String getSettlementStatus() {
        return settlementStatus;
    }

    public void setSettlementStatus(String settlementStatus) {
        this.settlementStatus = settlementStatus;
    }

    public Date getSettlementDate() {
        return settlementDate;
    }

    public void setSettlementDate(Date settlementDate) {
        this.settlementDate = settlementDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("paymentNumber", getPaymentNumber())
            .append("paymentType", getPaymentType())
            .append("paymentPurpose", getPaymentPurpose())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("bankOfDeposit", getBankOfDeposit())
            .append("accountName", getAccountName())
            .append("accountNumber", getAccountNumber())
            .append("requestedPaymentAmount", getRequestedPaymentAmount())
            .append("deductionAmount", getDeductionAmount())
            .append("actualPaymentAmount", getActualPaymentAmount())
            .append("amountInWords", getAmountInWords())
            .append("personalExpense", getPersonalExpense())
            .append("paymentDate", getPaymentDate())
            .append("paymentRecord", getPaymentRecord())
            .append("documentDate", getDocumentDate())
            .append("paymentDescription", getPaymentDescription())
            .append("remarks", getRemarks())
            .append("applicant", getApplicant())
            .append("factory", getFactory())
            .append("attachment", getAttachment())
            .append("paymentStatus", getPaymentStatus())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("outsourcingPaymentDetailList", getOutsourcingPaymentDetailList())
            .toString();
    }
}

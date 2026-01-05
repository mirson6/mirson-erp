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
 * 其他费用付款单对象 otherfee_payment_bill
 *
 * @author ruoyi
 * @date 2024-06-23
 */
public class OtherfeePaymentBill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 付款单号 */
    @Excel(name = "付款单号")
    private String paymentNumber;

    /** 借支单号 */
    @Excel(name = "借支单号")
    private String debitNumber;

    /** 借支金额 */
    @Excel(name = "借支金额")
    private BigDecimal debitAmount;

    /** 借支余额 */
    @Excel(name = "借支余额")
    private BigDecimal debitBalance;

    /** 本次报销金额 */
    @Excel(name = "本次报销金额")
    private BigDecimal currentClaimAmount;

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

    /** 支付记录 */
    @Excel(name = "支付记录")
    private String paymentRecord;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date documentDate;

    /** 付款描述 */
    @Excel(name = "付款描述")
    private String paymentDescription;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 申请人ID */
    private Long applicantId;

    /** 申请人 */
    @Excel(name = "申请人")
    private String applicant;

    /** 申请部门 */
    @Excel(name = "申请部门")
    private String applicantDepartment;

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

    /** 其他费用付款明细信息 */
    private List<OtherfeePaymentDetail> otherfeePaymentDetailList;

    /** 其他费用扣款明细信息 */
    private List<OtherfeePaymentDeductionDetail> otherfeePaymentDeductionDetailList;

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
    public void setDebitNumber(String debitNumber)
    {
        this.debitNumber = debitNumber;
    }

    public String getDebitNumber()
    {
        return debitNumber;
    }
    public void setDebitAmount(BigDecimal debitAmount)
    {
        this.debitAmount = debitAmount;
    }

    public BigDecimal getDebitAmount()
    {
        return debitAmount;
    }
    public void setDebitBalance(BigDecimal debitBalance)
    {
        this.debitBalance = debitBalance;
    }

    public BigDecimal getDebitBalance()
    {
        return debitBalance;
    }
    public void setCurrentClaimAmount(BigDecimal currentClaimAmount)
    {
        this.currentClaimAmount = currentClaimAmount;
    }

    public BigDecimal getCurrentClaimAmount()
    {
        return currentClaimAmount;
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
    public void setApplicantId(Long applicantId)
    {
        this.applicantId = applicantId;
    }

    public Long getApplicantId()
    {
        return applicantId;
    }
    public void setApplicant(String applicant)
    {
        this.applicant = applicant;
    }

    public String getApplicant()
    {
        return applicant;
    }
    public void setApplicantDepartment(String applicantDepartment)
    {
        this.applicantDepartment = applicantDepartment;
    }

    public String getApplicantDepartment()
    {
        return applicantDepartment;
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

    public List<OtherfeePaymentDetail> getOtherfeePaymentDetailList()
    {
        return otherfeePaymentDetailList;
    }

    public void setOtherfeePaymentDetailList(List<OtherfeePaymentDetail> otherfeePaymentDetailList)
    {
        this.otherfeePaymentDetailList = otherfeePaymentDetailList;
    }

    public List<OtherfeePaymentDeductionDetail> getOtherfeePaymentDeductionDetailList() {
        return otherfeePaymentDeductionDetailList;
    }

    public void setOtherfeePaymentDeductionDetailList(List<OtherfeePaymentDeductionDetail> otherfeePaymentDeductionDetailList) {
        this.otherfeePaymentDeductionDetailList = otherfeePaymentDeductionDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("paymentNumber", getPaymentNumber())
                .append("debitNumber", getDebitNumber())
                .append("debitAmount", getDebitAmount())
                .append("debitBalance", getDebitBalance())
                .append("currentClaimAmount", getCurrentClaimAmount())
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
                .append("applicantId", getApplicantId())
                .append("applicant", getApplicant())
                .append("applicantDepartment", getApplicantDepartment())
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
                .append("otherfeePaymentDetailList", getOtherfeePaymentDetailList())
                .toString();
    }
}

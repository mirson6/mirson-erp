package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 供应商信息对象 supplier_info
 * 
 * @author ruoyi
 * @date 2024-03-03
 */
public class SupplierInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 供应商编码 */
    @Excel(name = "供应商编码")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 供应商简称 */
    @Excel(name = "供应商简称")
    private String supplierShortName;

    /** 供应商类别 */
    @Excel(name = "供应商类别")
    private String supplierCategory;

    /** 供应商级别 */
    @Excel(name = "供应商级别")
    private String supplierLevel;

    /** 采购员ID */
    @Excel(name = "采购员ID")
    private String purchaserId;

    /** 采购员 */
    @Excel(name = "采购员")
    private String purchaser;

    /** 税率 */
    @Excel(name = "税率")
    private BigDecimal taxRate;

    /** 贸易条款 */
    @Excel(name = "贸易条款")
    private String tradeTerms;

    /** 付款方式 */
    @Excel(name = "付款方式")
    private String paymentMethod;

    /** 是否月结 */
    @Excel(name = "是否月结")
    private String settlementFlag;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 开户银行(主) */
    @Excel(name = "开户银行(主)")
    private String bankOfDepositPrimary;

    /** 开户名称(主) */
    @Excel(name = "开户名称(主)")
    private String accountNamePrimary;

    /** 开户账号(主) */
    @Excel(name = "开户账号(主)")
    private String accountNumberPrimary;

    /** 供应商联系人 */
    @Excel(name = "供应商联系人")
    private String contactPerson;

    /** 联系人岗位 */
    @Excel(name = "联系人岗位")
    private String contactPosition;

    /** 联系人电话 */
    @Excel(name = "联系人电话")
    private String contactPhone;

    /** 联系人邮箱 */
    @Excel(name = "联系人邮箱")
    private String contactEmail;

    /** 联系地址 */
    @Excel(name = "联系地址")
    private String contactAddress;

    /** 其他联系方式 */
    @Excel(name = "其他联系方式")
    private String otherContactInfo;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String documentStatus;

    /** 审核时间 */
    private Date approvalDate;

    /** 审核人 */
    private String approver;

    /** 供应商状态 */
    @Excel(name = "供应商状态")
    private String supplierStatus;

    /** 经营范围 */
    @Excel(name = "经营范围")
    private String salesRange;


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

    /** 申请人ID */
    private Long applicantId;

    /** 申请人 */
    private String applicant;

    /** 申请部门 */
    private String applicantDepartment;


    public String getSupplierStatus() {
        return supplierStatus;
    }

    public void setSupplierStatus(String supplierStatus) {
        this.supplierStatus = supplierStatus;
    }

    public String getSalesRange() {
        return salesRange;
    }

    public void setSalesRange(String salesRange) {
        this.salesRange = salesRange;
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

    public String getSupplierName() 
    {
        return supplierName;
    }
    public void setSupplierShortName(String supplierShortName) 
    {
        this.supplierShortName = supplierShortName;
    }

    public String getSupplierShortName() 
    {
        return supplierShortName;
    }
    public void setSupplierCategory(String supplierCategory) 
    {
        this.supplierCategory = supplierCategory;
    }

    public String getSupplierCategory() 
    {
        return supplierCategory;
    }
    public void setSupplierLevel(String supplierLevel) 
    {
        this.supplierLevel = supplierLevel;
    }

    public String getSupplierLevel() 
    {
        return supplierLevel;
    }
    public void setPurchaserId(String purchaserId) 
    {
        this.purchaserId = purchaserId;
    }

    public String getPurchaserId() 
    {
        return purchaserId;
    }
    public void setPurchaser(String purchaser) 
    {
        this.purchaser = purchaser;
    }

    public String getPurchaser() 
    {
        return purchaser;
    }
    public void setTaxRate(BigDecimal taxRate) 
    {
        this.taxRate = taxRate;
    }

    public BigDecimal getTaxRate() 
    {
        return taxRate;
    }
    public void setTradeTerms(String tradeTerms) 
    {
        this.tradeTerms = tradeTerms;
    }

    public String getTradeTerms() 
    {
        return tradeTerms;
    }
    public void setPaymentMethod(String paymentMethod) 
    {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() 
    {
        return paymentMethod;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setBankOfDepositPrimary(String bankOfDepositPrimary) 
    {
        this.bankOfDepositPrimary = bankOfDepositPrimary;
    }

    public Long getApplicantId() {
        return applicantId;
    }

    public void setApplicantId(Long applicantId) {
        this.applicantId = applicantId;
    }

    public String getApplicant() {
        return applicant;
    }

    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }

    public String getApplicantDepartment() {
        return applicantDepartment;
    }

    public void setApplicantDepartment(String applicantDepartment) {
        this.applicantDepartment = applicantDepartment;
    }

    public String getBankOfDepositPrimary()
    {
        return bankOfDepositPrimary;
    }
    public void setAccountNamePrimary(String accountNamePrimary) 
    {
        this.accountNamePrimary = accountNamePrimary;
    }

    public String getAccountNamePrimary() 
    {
        return accountNamePrimary;
    }
    public void setAccountNumberPrimary(String accountNumberPrimary) 
    {
        this.accountNumberPrimary = accountNumberPrimary;
    }

    public String getAccountNumberPrimary() 
    {
        return accountNumberPrimary;
    }
    public void setContactPerson(String contactPerson) 
    {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() 
    {
        return contactPerson;
    }
    public void setContactPosition(String contactPosition) 
    {
        this.contactPosition = contactPosition;
    }

    public String getContactPosition() 
    {
        return contactPosition;
    }
    public void setContactPhone(String contactPhone) 
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() 
    {
        return contactPhone;
    }
    public void setContactEmail(String contactEmail) 
    {
        this.contactEmail = contactEmail;
    }

    public String getContactEmail() 
    {
        return contactEmail;
    }
    public void setContactAddress(String contactAddress) 
    {
        this.contactAddress = contactAddress;
    }

    public String getContactAddress() 
    {
        return contactAddress;
    }
    public void setOtherContactInfo(String otherContactInfo) 
    {
        this.otherContactInfo = otherContactInfo;
    }

    public String getOtherContactInfo() 
    {
        return otherContactInfo;
    }
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
    }
    public void setApprovalDate(Date approvalDate) 
    {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() 
    {
        return approvalDate;
    }
    public void setApprover(String approver) 
    {
        this.approver = approver;
    }

    public String getApprover() 
    {
        return approver;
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

    public String getSettlementFlag() {
        return settlementFlag;
    }

    public void setSettlementFlag(String settlementFlag) {
        this.settlementFlag = settlementFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("supplierShortName", getSupplierShortName())
            .append("supplierCategory", getSupplierCategory())
            .append("supplierLevel", getSupplierLevel())
            .append("purchaserId", getPurchaserId())
            .append("purchaser", getPurchaser())
            .append("taxRate", getTaxRate())
            .append("tradeTerms", getTradeTerms())
            .append("paymentMethod", getPaymentMethod())
            .append("currency", getCurrency())
            .append("bankOfDepositPrimary", getBankOfDepositPrimary())
            .append("accountNamePrimary", getAccountNamePrimary())
            .append("accountNumberPrimary", getAccountNumberPrimary())
            .append("contactPerson", getContactPerson())
            .append("contactPosition", getContactPosition())
            .append("contactPhone", getContactPhone())
            .append("contactEmail", getContactEmail())
            .append("contactAddress", getContactAddress())
            .append("otherContactInfo", getOtherContactInfo())
            .append("remark", getRemark())
            .append("documentStatus", getDocumentStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 报价单对象 quotation
 * 
 * @author ruoyi
 * @date 2023-12-21
 */
public class Quotation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 报价单号 */
    @Excel(name = "报价单号")
    private String quotationNumber;

    /** 客户ID */
    private Long customerId;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 去货国家ID */
    private Long destinationCountryId;

    /** 去货国家 */
    @Excel(name = "去货国家")
    private String destinationCountry;

    /** 贸易条款 */
    @Excel(name = "贸易条款")
    private String tradeTerms;

    /** 下单总数量 */
    @Excel(name = "下单总数量")
    private Long totalQuantityOrdered;

    /** 下单总金额 */
    @Excel(name = "下单总金额")
    private BigDecimal totalAmountOrdered;

    /** 附件路径 */
    private String attachmentPath;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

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

    /** 报价单明细信息 */
    private List<QuotationDetails> quotationDetailsList;

    /** 关键词 */
    private String keyword;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setQuotationNumber(String quotationNumber) 
    {
        this.quotationNumber = quotationNumber;
    }

    public String getQuotationNumber() 
    {
        return quotationNumber;
    }
    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }
    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }
    public void setDestinationCountryId(Long destinationCountryId) 
    {
        this.destinationCountryId = destinationCountryId;
    }

    public Long getDestinationCountryId() 
    {
        return destinationCountryId;
    }
    public void setDestinationCountry(String destinationCountry) 
    {
        this.destinationCountry = destinationCountry;
    }

    public String getDestinationCountry() 
    {
        return destinationCountry;
    }
    public void setTradeTerms(String tradeTerms) 
    {
        this.tradeTerms = tradeTerms;
    }

    public String getTradeTerms() 
    {
        return tradeTerms;
    }
    public void setTotalQuantityOrdered(Long totalQuantityOrdered) 
    {
        this.totalQuantityOrdered = totalQuantityOrdered;
    }

    public Long getTotalQuantityOrdered() 
    {
        return totalQuantityOrdered;
    }
    public void setTotalAmountOrdered(BigDecimal totalAmountOrdered) 
    {
        this.totalAmountOrdered = totalAmountOrdered;
    }

    public BigDecimal getTotalAmountOrdered() 
    {
        return totalAmountOrdered;
    }
    public void setAttachmentPath(String attachmentPath) 
    {
        this.attachmentPath = attachmentPath;
    }

    public String getAttachmentPath() 
    {
        return attachmentPath;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    public String getFormStatus() {
        return formStatus;
    }

    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus;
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

    public List<QuotationDetails> getQuotationDetailsList()
    {
        return quotationDetailsList;
    }

    public void setQuotationDetailsList(List<QuotationDetails> quotationDetailsList)
    {
        this.quotationDetailsList = quotationDetailsList;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("quotationNumber", getQuotationNumber())
            .append("customerId", getCustomerId())
            .append("customerName", getCustomerName())
            .append("destinationCountryId", getDestinationCountryId())
            .append("destinationCountry", getDestinationCountry())
            .append("tradeTerms", getTradeTerms())
            .append("totalQuantityOrdered", getTotalQuantityOrdered())
            .append("totalAmountOrdered", getTotalAmountOrdered())
            .append("attachmentPath", getAttachmentPath())
            .append("remarks", getRemarks())
            .append("formStatus", getFormStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("quotationDetailsList", getQuotationDetailsList())
            .toString();
    }
}

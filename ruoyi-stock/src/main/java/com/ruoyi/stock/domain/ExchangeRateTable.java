package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 汇率对象 exchange_rate_table
 * 
 * @author ruoyi
 * @date 2024-03-21
 */
public class ExchangeRateTable extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 本币币种 */
    @Excel(name = "本币币种")
    private String baseCurrency;

    /** 兑换币种 */
    @Excel(name = "兑换币种")
    private String exchangeCurrency;

    /** 有效起始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "有效起始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /** 有效结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "有效结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    /** 兑换比率 */
    @Excel(name = "兑换比率")
    private BigDecimal exchangeRate;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBaseCurrency(String baseCurrency) 
    {
        this.baseCurrency = baseCurrency;
    }

    public String getBaseCurrency() 
    {
        return baseCurrency;
    }
    public void setExchangeCurrency(String exchangeCurrency) 
    {
        this.exchangeCurrency = exchangeCurrency;
    }

    public String getExchangeCurrency() 
    {
        return exchangeCurrency;
    }
    public void setStartDate(Date startDate) 
    {
        this.startDate = startDate;
    }

    public Date getStartDate() 
    {
        return startDate;
    }
    public void setEndDate(Date endDate) 
    {
        this.endDate = endDate;
    }

    public Date getEndDate() 
    {
        return endDate;
    }
    public void setExchangeRate(BigDecimal exchangeRate) 
    {
        this.exchangeRate = exchangeRate;
    }

    public BigDecimal getExchangeRate() 
    {
        return exchangeRate;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("baseCurrency", getBaseCurrency())
            .append("exchangeCurrency", getExchangeCurrency())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("exchangeRate", getExchangeRate())
            .append("formStatus", getFormStatus())
            .append("remark", getRemark())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

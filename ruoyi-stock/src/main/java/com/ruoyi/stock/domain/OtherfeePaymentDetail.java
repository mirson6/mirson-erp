package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 其他费用付款明细对象 otherfee_payment_detail
 * 
 * @author ruoyi
 * @date 2024-06-23
 */
public class OtherfeePaymentDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 其他费用付款单ID */
    @Excel(name = "其他费用付款单ID")
    private Long otherPaymentBillId;

    /** 付款单号 */
    @Excel(name = "付款单号")
    private String paymentNumber;

    /** 费用类型 */
    @Excel(name = "费用类型")
    private String feeType;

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
    public void setOtherPaymentBillId(Long otherPaymentBillId) 
    {
        this.otherPaymentBillId = otherPaymentBillId;
    }

    public Long getOtherPaymentBillId() 
    {
        return otherPaymentBillId;
    }
    public void setPaymentNumber(String paymentNumber) 
    {
        this.paymentNumber = paymentNumber;
    }

    public String getPaymentNumber() 
    {
        return paymentNumber;
    }
    public void setFeeType(String feeType) 
    {
        this.feeType = feeType;
    }

    public String getFeeType() 
    {
        return feeType;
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
            .append("otherPaymentBillId", getOtherPaymentBillId())
            .append("paymentNumber", getPaymentNumber())
            .append("feeType", getFeeType())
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

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 委外付款单扣款明细对象 outsourcing_payment_deduction_detail
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
public class OutsourcingPaymentDeductionDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 委外付款单扣款明细ID */
    private Long id;

    /** 委外付款单ID */
    @Excel(name = "委外付款单ID")
    private Long outsourcingPaymentBillId;

    /** 委外加工单ID */
    @Excel(name = "委外加工单ID")
    private Long outsourcingProcessingOrdersId;

    /** 委外订单号 */
    @Excel(name = "委外订单号")
    private String outsourcingOrderNumber;

    /** 扣款类型 */
    @Excel(name = "扣款类型")
    private String deductionType;

    /** 扣款金额 */
    @Excel(name = "扣款金额")
    private BigDecimal deductionAmount;

    /** 扣款说明 */
    @Excel(name = "扣款说明")
    private String deductionDescription;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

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
    public void setOutsourcingPaymentBillId(Long outsourcingPaymentBillId) 
    {
        this.outsourcingPaymentBillId = outsourcingPaymentBillId;
    }

    public Long getOutsourcingPaymentBillId() 
    {
        return outsourcingPaymentBillId;
    }
    public void setOutsourcingProcessingOrdersId(Long outsourcingProcessingOrdersId) 
    {
        this.outsourcingProcessingOrdersId = outsourcingProcessingOrdersId;
    }

    public Long getOutsourcingProcessingOrdersId() 
    {
        return outsourcingProcessingOrdersId;
    }
    public void setOutsourcingOrderNumber(String outsourcingOrderNumber) 
    {
        this.outsourcingOrderNumber = outsourcingOrderNumber;
    }

    public String getOutsourcingOrderNumber() 
    {
        return outsourcingOrderNumber;
    }
    public void setDeductionType(String deductionType) 
    {
        this.deductionType = deductionType;
    }

    public String getDeductionType() 
    {
        return deductionType;
    }
    public void setDeductionAmount(BigDecimal deductionAmount) 
    {
        this.deductionAmount = deductionAmount;
    }

    public BigDecimal getDeductionAmount() 
    {
        return deductionAmount;
    }
    public void setDeductionDescription(String deductionDescription) 
    {
        this.deductionDescription = deductionDescription;
    }

    public String getDeductionDescription() 
    {
        return deductionDescription;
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
            .append("outsourcingPaymentBillId", getOutsourcingPaymentBillId())
            .append("outsourcingProcessingOrdersId", getOutsourcingProcessingOrdersId())
            .append("outsourcingOrderNumber", getOutsourcingOrderNumber())
            .append("deductionType", getDeductionType())
            .append("deductionAmount", getDeductionAmount())
            .append("deductionDescription", getDeductionDescription())
            .append("formStatus", getFormStatus())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 委外付款明细对象 outsourcing_payment_detail
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
public class OutsourcingPaymentDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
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

    /** 加工单价 */
    @Excel(name = "加工单价")
    private BigDecimal processingPrice;

    /** 加工数量 */
    @Excel(name = "加工数量")
    private BigDecimal processingQuantity;

    /** 加工金额 */
    @Excel(name = "加工金额")
    private BigDecimal processingAmount;

    /** 已入库数 */
    @Excel(name = "已入库数")
    private BigDecimal receivedQuantity;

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
    public void setProcessingPrice(BigDecimal processingPrice) 
    {
        this.processingPrice = processingPrice;
    }

    public BigDecimal getProcessingPrice() 
    {
        return processingPrice;
    }
    public void setProcessingQuantity(BigDecimal processingQuantity) 
    {
        this.processingQuantity = processingQuantity;
    }

    public BigDecimal getProcessingQuantity() 
    {
        return processingQuantity;
    }
    public void setProcessingAmount(BigDecimal processingAmount) 
    {
        this.processingAmount = processingAmount;
    }

    public BigDecimal getProcessingAmount() 
    {
        return processingAmount;
    }
    public void setReceivedQuantity(BigDecimal receivedQuantity) 
    {
        this.receivedQuantity = receivedQuantity;
    }

    public BigDecimal getReceivedQuantity() 
    {
        return receivedQuantity;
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
            .append("outsourcingPaymentBillId", getOutsourcingPaymentBillId())
            .append("outsourcingProcessingOrdersId", getOutsourcingProcessingOrdersId())
            .append("outsourcingOrderNumber", getOutsourcingOrderNumber())
            .append("standardOrder", getStandardOrder())
            .append("materialId", getMaterialId())
            .append("materialType", getMaterialType())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("unit", getUnit())
            .append("currency", getCurrency())
            .append("processingPrice", getProcessingPrice())
            .append("processingQuantity", getProcessingQuantity())
            .append("processingAmount", getProcessingAmount())
            .append("receivedQuantity", getReceivedQuantity())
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

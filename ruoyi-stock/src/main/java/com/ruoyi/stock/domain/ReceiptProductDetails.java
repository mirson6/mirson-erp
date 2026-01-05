package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 收款产品明细对象 receipt_product_details
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
public class ReceiptProductDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 收款单ID */
    @Excel(name = "收款单ID")
    private Long receiptMainId;

    /** 收款单号 */
    @Excel(name = "收款单号")
    private String receiptNumber;

    /** 销售合同ID */
    @Excel(name = "销售合同ID")
    private Long salesMainId;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 客户订单号 */
    @Excel(name = "客户订单号")
    private String customerOrderNumber;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 合同金额 */
    @Excel(name = "合同金额")
    private BigDecimal contractAmount;

    /** 合同数量 */
    @Excel(name = "合同数量")
    private Long contractQuantity;

    /** 已发货金额 */
    @Excel(name = "已发货金额")
    private BigDecimal shippedAmount;

    /** 已收款金额 */
    @Excel(name = "已收款金额")
    private BigDecimal receivedAmount;

    /** 未发货金额 */
    @Excel(name = "未发货金额")
    private BigDecimal unshippedAmount;

    /** 未收款金额 */
    @Excel(name = "未收款金额")
    private BigDecimal unreceivedAmount;

    /** 本次收款金额 */
    @Excel(name = "本次收款金额")
    private BigDecimal currentReceiptAmount;

    /** 操作人编号 */
    @Excel(name = "操作人编号")
    private String operatorCode;

    /** 操作人姓名 */
    @Excel(name = "操作人姓名")
    private String operatorName;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationTime;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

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
    public void setReceiptMainId(Long receiptMainId) 
    {
        this.receiptMainId = receiptMainId;
    }

    public Long getReceiptMainId() 
    {
        return receiptMainId;
    }
    public void setReceiptNumber(String receiptNumber) 
    {
        this.receiptNumber = receiptNumber;
    }

    public String getReceiptNumber() 
    {
        return receiptNumber;
    }
    public void setSalesMainId(Long salesMainId) 
    {
        this.salesMainId = salesMainId;
    }

    public Long getSalesMainId() 
    {
        return salesMainId;
    }
    public void setContractNumber(String contractNumber) 
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber() 
    {
        return contractNumber;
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
    public void setCustomerOrderNumber(String customerOrderNumber) 
    {
        this.customerOrderNumber = customerOrderNumber;
    }

    public String getCustomerOrderNumber() 
    {
        return customerOrderNumber;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setContractAmount(BigDecimal contractAmount) 
    {
        this.contractAmount = contractAmount;
    }

    public BigDecimal getContractAmount() 
    {
        return contractAmount;
    }
    public void setContractQuantity(Long contractQuantity) 
    {
        this.contractQuantity = contractQuantity;
    }

    public Long getContractQuantity() 
    {
        return contractQuantity;
    }
    public void setShippedAmount(BigDecimal shippedAmount) 
    {
        this.shippedAmount = shippedAmount;
    }

    public BigDecimal getShippedAmount() 
    {
        return shippedAmount;
    }
    public void setReceivedAmount(BigDecimal receivedAmount) 
    {
        this.receivedAmount = receivedAmount;
    }

    public BigDecimal getReceivedAmount() 
    {
        return receivedAmount;
    }
    public void setUnshippedAmount(BigDecimal unshippedAmount) 
    {
        this.unshippedAmount = unshippedAmount;
    }

    public BigDecimal getUnshippedAmount() 
    {
        return unshippedAmount;
    }
    public void setUnreceivedAmount(BigDecimal unreceivedAmount) 
    {
        this.unreceivedAmount = unreceivedAmount;
    }

    public BigDecimal getUnreceivedAmount() 
    {
        return unreceivedAmount;
    }
    public void setCurrentReceiptAmount(BigDecimal currentReceiptAmount) 
    {
        this.currentReceiptAmount = currentReceiptAmount;
    }

    public BigDecimal getCurrentReceiptAmount() 
    {
        return currentReceiptAmount;
    }
    public void setOperatorCode(String operatorCode) 
    {
        this.operatorCode = operatorCode;
    }

    public String getOperatorCode() 
    {
        return operatorCode;
    }
    public void setOperatorName(String operatorName) 
    {
        this.operatorName = operatorName;
    }

    public String getOperatorName() 
    {
        return operatorName;
    }
    public void setOperationTime(Date operationTime) 
    {
        this.operationTime = operationTime;
    }

    public Date getOperationTime() 
    {
        return operationTime;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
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
            .append("receiptMainId", getReceiptMainId())
            .append("receiptNumber", getReceiptNumber())
            .append("salesMainId", getSalesMainId())
            .append("contractNumber", getContractNumber())
            .append("customerNumber", getCustomerNumber())
            .append("customerName", getCustomerName())
            .append("customerOrderNumber", getCustomerOrderNumber())
            .append("currency", getCurrency())
            .append("contractAmount", getContractAmount())
            .append("contractQuantity", getContractQuantity())
            .append("shippedAmount", getShippedAmount())
            .append("receivedAmount", getReceivedAmount())
            .append("unshippedAmount", getUnshippedAmount())
            .append("unreceivedAmount", getUnreceivedAmount())
            .append("currentReceiptAmount", getCurrentReceiptAmount())
            .append("operatorCode", getOperatorCode())
            .append("operatorName", getOperatorName())
            .append("operationTime", getOperationTime())
            .append("remarks", getRemarks())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

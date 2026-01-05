package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户信息对象 customer
 * 
 * @author ruoyi
 * @date 2023-12-09
 */
public class Customer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 客户编码 */
    @Excel(name = "客户编码")
    private String customerCode;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 客户类型 */
    @Excel(name = "客户类型")
    private String customerType;

    /** 重量单位 */
    @Excel(name = "重量单位")
    private String weightUnit;

    /** 长度单位 */
    @Excel(name = "长度单位")
    private String lengthUnit;

    /** 唛名 */
    @Excel(name = "唛名")
    private String markName;

    /** 洋行编码 */
    @Excel(name = "洋行编码")
    private String foreignCompanyCode;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignCompanyName;

    /** 洋行英文名 */
    @Excel(name = "洋行英文名")
    private String foreignCompanyEngName;

    /** 去货国家 */
    @Excel(name = "去货国家")
    private String destinationCountry;

    /** 客户级别 */
    @Excel(name = "客户级别")
    private String customerLevel;

    /** 最少下单起订单量 */
    @Excel(name = "最少下单起订单量")
    private Long minimumOrderQuantity;

    /** 销售折扣 */
    @Excel(name = "销售折扣")
    private BigDecimal salesDiscount;

    /** 付款方式 */
    @Excel(name = "付款方式")
    private String payType;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 贸易条款 */
    @Excel(name = "贸易条款")
    private String tradeTerms;

    /** 买方仓库编号 */
    @Excel(name = "买方仓库编号")
    private String buyerWarehouseNumber;

    /** 卸货港口 */
    @Excel(name = "卸货港口")
    private String portOfDischarge;

    /** 买方仓库地址 */
    @Excel(name = "买方仓库地址")
    private String buyerWarehouseAddress;

    /** 单据状态(0：未提交，1：已提交， 2：审批通过，3：反审）  */
    @Excel(name = "单据状态(0：未提交，1：已提交， 2：审批通过，3：反审） ")
    private String billStatus;

    /** 审核人 */
    private String approver;

    /** 审核时间 */
    private Date approvalDate;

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
    public void setCustomerCode(String customerCode) 
    {
        this.customerCode = customerCode;
    }

    public String getCustomerCode() 
    {
        return customerCode;
    }
    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }
    public void setCustomerType(String customerType) 
    {
        this.customerType = customerType;
    }

    public String getCustomerType() 
    {
        return customerType;
    }
    public void setMarkName(String markName) 
    {
        this.markName = markName;
    }

    public String getMarkName() 
    {
        return markName;
    }
    public void setForeignCompanyCode(String foreignCompanyCode) 
    {
        this.foreignCompanyCode = foreignCompanyCode;
    }

    public String getForeignCompanyCode() 
    {
        return foreignCompanyCode;
    }
    public void setForeignCompanyName(String foreignCompanyName) 
    {
        this.foreignCompanyName = foreignCompanyName;
    }

    public String getForeignCompanyName() 
    {
        return foreignCompanyName;
    }
    public void setDestinationCountry(String destinationCountry) 
    {
        this.destinationCountry = destinationCountry;
    }

    public String getDestinationCountry() 
    {
        return destinationCountry;
    }
    public void setCustomerLevel(String customerLevel) 
    {
        this.customerLevel = customerLevel;
    }

    public String getCustomerLevel() 
    {
        return customerLevel;
    }
    public void setMinimumOrderQuantity(Long minimumOrderQuantity) 
    {
        this.minimumOrderQuantity = minimumOrderQuantity;
    }

    public Long getMinimumOrderQuantity() 
    {
        return minimumOrderQuantity;
    }
    public void setSalesDiscount(BigDecimal salesDiscount) 
    {
        this.salesDiscount = salesDiscount;
    }

    public BigDecimal getSalesDiscount() 
    {
        return salesDiscount;
    }
    public void setPayType(String payType) 
    {
        this.payType = payType;
    }

    public String getPayType() 
    {
        return payType;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setTradeTerms(String tradeTerms) 
    {
        this.tradeTerms = tradeTerms;
    }

    public String getTradeTerms() 
    {
        return tradeTerms;
    }
    public void setBuyerWarehouseNumber(String buyerWarehouseNumber) 
    {
        this.buyerWarehouseNumber = buyerWarehouseNumber;
    }

    public String getWeightUnit() {
        return weightUnit;
    }

    public void setWeightUnit(String weightUnit) {
        this.weightUnit = weightUnit;
    }

    public String getLengthUnit() {
        return lengthUnit;
    }

    public void setLengthUnit(String lengthUnit) {
        this.lengthUnit = lengthUnit;
    }

    public String getBuyerWarehouseNumber()
    {
        return buyerWarehouseNumber;
    }
    public void setPortOfDischarge(String portOfDischarge) 
    {
        this.portOfDischarge = portOfDischarge;
    }

    public String getPortOfDischarge() 
    {
        return portOfDischarge;
    }
    public void setBuyerWarehouseAddress(String buyerWarehouseAddress) 
    {
        this.buyerWarehouseAddress = buyerWarehouseAddress;
    }

    public String getBuyerWarehouseAddress() 
    {
        return buyerWarehouseAddress;
    }
    public void setBillStatus(String billStatus) 
    {
        this.billStatus = billStatus;
    }

    public String getBillStatus() 
    {
        return billStatus;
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

    public String getForeignCompanyEngName() {
        return foreignCompanyEngName;
    }

    public void setForeignCompanyEngName(String foreignCompanyEngName) {
        this.foreignCompanyEngName = foreignCompanyEngName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customerCode", getCustomerCode())
            .append("customerName", getCustomerName())
            .append("customerType", getCustomerType())
            .append("markName", getMarkName())
            .append("foreignCompanyCode", getForeignCompanyCode())
            .append("foreignCompanyName", getForeignCompanyName())
            .append("destinationCountry", getDestinationCountry())
            .append("customerLevel", getCustomerLevel())
            .append("minimumOrderQuantity", getMinimumOrderQuantity())
            .append("salesDiscount", getSalesDiscount())
            .append("payType", getPayType())
            .append("currency", getCurrency())
            .append("tradeTerms", getTradeTerms())
            .append("buyerWarehouseNumber", getBuyerWarehouseNumber())
            .append("portOfDischarge", getPortOfDischarge())
            .append("buyerWarehouseAddress", getBuyerWarehouseAddress())
            .append("remark", getRemark())
            .append("billStatus", getBillStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

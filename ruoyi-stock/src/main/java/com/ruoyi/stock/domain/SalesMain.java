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
 * 销售合同管理对象 sales_main
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
public class SalesMain extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignFirmNumber;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignFirmName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 去货国家 */
    @Excel(name = "去货国家")
    private String destinationCountry;

    /** 客户订单号 */
    @Excel(name = "客户订单号")
    private String customerOrderNumber;

    /** 唛名 */
    @Excel(name = "唛名")
    private String markName;

    /** 合同船期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "合同船期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date contractShipDate;

    /** 预计到达日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "预计到达日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date estimatedArrivalDate;

    /** 合同总箱数 */
    @Excel(name = "合同总箱数")
    private Long totalCartonNumber;

    /** 合同总尺码(立方尺) */
    @Excel(name = "合同总尺码(立方尺)")
    private BigDecimal totalCubicFeet;

    /** 合同总金额 */
    @Excel(name = "合同总金额")
    private BigDecimal totalAmount;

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


    /** 出货箱唛 */
    @Excel(name = "出货箱唛")
    private String shippingMark;

    /** 货币 */
    @Excel(name = "货币")
    private String currency;

    /** 重量单位 */
    @Excel(name = "重量单位")
    private String weightUnit;

    /** 复洋行期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "复洋行期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date replicateForeignFirmDate;

    /** 客人验货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "客人验货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date customerInspectionDate;

    /** 落货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "落货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date landingDate;

    /** 卸货港口 */
    @Excel(name = "卸货港口")
    private String portOfDischarge;

    /** DC */
    @Excel(name = "DC")
    private String dc;

    /** 买方仓库编号 */
    @Excel(name = "买方仓库编号")
    private String buyerWarehouseNumber;

    /** 买方仓库地址 */
    @Excel(name = "买方仓库地址")
    private String buyerWarehouseAddress;

    /** 附件路径 */
    @Excel(name = "附件路径")
    private String attachmentPath;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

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

    /** 销售明细信息 */
    private List<SalesDetail> salesDetailList;

    /** 标准定单(用于多订单查询) */
    private List multiStandardOrder;

    // 新增内部订单号字段
    private String innerOrder;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setContractNumber(String contractNumber) 
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber() 
    {
        return contractNumber;
    }
    public void setForeignFirmNumber(String foreignFirmNumber) 
    {
        this.foreignFirmNumber = foreignFirmNumber;
    }

    public String getForeignFirmNumber() 
    {
        return foreignFirmNumber;
    }
    public void setForeignFirmName(String foreignFirmName) 
    {
        this.foreignFirmName = foreignFirmName;
    }

    public String getForeignFirmName() 
    {
        return foreignFirmName;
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
    public void setDestinationCountry(String destinationCountry) 
    {
        this.destinationCountry = destinationCountry;
    }

    public String getDestinationCountry() 
    {
        return destinationCountry;
    }
    public void setCustomerOrderNumber(String customerOrderNumber) 
    {
        this.customerOrderNumber = customerOrderNumber;
    }

    public String getCustomerOrderNumber() 
    {
        return customerOrderNumber;
    }
    public void setMarkName(String markName) 
    {
        this.markName = markName;
    }

    public String getMarkName() 
    {
        return markName;
    }
    public void setContractShipDate(Date contractShipDate) 
    {
        this.contractShipDate = contractShipDate;
    }

    public Date getContractShipDate() 
    {
        return contractShipDate;
    }
    public void setEstimatedArrivalDate(Date estimatedArrivalDate) 
    {
        this.estimatedArrivalDate = estimatedArrivalDate;
    }

    public Date getEstimatedArrivalDate() 
    {
        return estimatedArrivalDate;
    }
    public void setTotalCartonNumber(Long totalCartonNumber) 
    {
        this.totalCartonNumber = totalCartonNumber;
    }

    public Long getTotalCartonNumber() 
    {
        return totalCartonNumber;
    }
    public void setTotalCubicFeet(BigDecimal totalCubicFeet) 
    {
        this.totalCubicFeet = totalCubicFeet;
    }

    public BigDecimal getTotalCubicFeet() 
    {
        return totalCubicFeet;
    }
    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }
    public void setShippingMark(String shippingMark) 
    {
        this.shippingMark = shippingMark;
    }

    public String getShippingMark() 
    {
        return shippingMark;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setWeightUnit(String weightUnit) 
    {
        this.weightUnit = weightUnit;
    }

    public String getWeightUnit() 
    {
        return weightUnit;
    }
    public void setReplicateForeignFirmDate(Date replicateForeignFirmDate) 
    {
        this.replicateForeignFirmDate = replicateForeignFirmDate;
    }

    public Date getReplicateForeignFirmDate() 
    {
        return replicateForeignFirmDate;
    }
    public void setCustomerInspectionDate(Date customerInspectionDate) 
    {
        this.customerInspectionDate = customerInspectionDate;
    }


    public BigDecimal getShippedAmount() {
        return shippedAmount;
    }

    public void setShippedAmount(BigDecimal shippedAmount) {
        this.shippedAmount = shippedAmount;
    }

    public BigDecimal getReceivedAmount() {
        return receivedAmount;
    }

    public void setReceivedAmount(BigDecimal receivedAmount) {
        this.receivedAmount = receivedAmount;
    }

    public BigDecimal getUnshippedAmount() {
        return unshippedAmount;
    }

    public void setUnshippedAmount(BigDecimal unshippedAmount) {
        this.unshippedAmount = unshippedAmount;
    }

    public BigDecimal getUnreceivedAmount() {
        return unreceivedAmount;
    }

    public void setUnreceivedAmount(BigDecimal unreceivedAmount) {
        this.unreceivedAmount = unreceivedAmount;
    }

    public Date getCustomerInspectionDate()
    {
        return customerInspectionDate;
    }
    public void setLandingDate(Date landingDate) 
    {
        this.landingDate = landingDate;
    }

    public Date getLandingDate() 
    {
        return landingDate;
    }
    public void setPortOfDischarge(String portOfDischarge) 
    {
        this.portOfDischarge = portOfDischarge;
    }

    public String getPortOfDischarge() 
    {
        return portOfDischarge;
    }
    public void setDc(String dc) 
    {
        this.dc = dc;
    }

    public String getDc() 
    {
        return dc;
    }
    public void setBuyerWarehouseNumber(String buyerWarehouseNumber) 
    {
        this.buyerWarehouseNumber = buyerWarehouseNumber;
    }

    public String getBuyerWarehouseNumber() 
    {
        return buyerWarehouseNumber;
    }
    public void setBuyerWarehouseAddress(String buyerWarehouseAddress) 
    {
        this.buyerWarehouseAddress = buyerWarehouseAddress;
    }

    public String getBuyerWarehouseAddress() 
    {
        return buyerWarehouseAddress;
    }
    public void setAttachmentPath(String attachmentPath) 
    {
        this.attachmentPath = attachmentPath;
    }

    public String getAttachmentPath() 
    {
        return attachmentPath;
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

    public List<SalesDetail> getSalesDetailList()
    {
        return salesDetailList;
    }

    public void setSalesDetailList(List<SalesDetail> salesDetailList)
    {
        this.salesDetailList = salesDetailList;
    }

    public List getMultiStandardOrder() {
        return multiStandardOrder;
    }

    public void setMultiStandardOrder(List multiStandardOrder) {
        this.multiStandardOrder = multiStandardOrder;
    }

    public String getInnerOrder() {
        return innerOrder;
    }

    public void setInnerOrder(String innerOrder) {
        this.innerOrder = innerOrder;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractNumber", getContractNumber())
            .append("foreignFirmNumber", getForeignFirmNumber())
            .append("foreignFirmName", getForeignFirmName())
            .append("customerNumber", getCustomerNumber())
            .append("customerName", getCustomerName())
            .append("destinationCountry", getDestinationCountry())
            .append("customerOrderNumber", getCustomerOrderNumber())
            .append("markName", getMarkName())
            .append("contractShipDate", getContractShipDate())
            .append("estimatedArrivalDate", getEstimatedArrivalDate())
            .append("totalCartonNumber", getTotalCartonNumber())
            .append("totalCubicFeet", getTotalCubicFeet())
            .append("totalAmount", getTotalAmount())
            .append("shippingMark", getShippingMark())
            .append("currency", getCurrency())
            .append("weightUnit", getWeightUnit())
            .append("replicateForeignFirmDate", getReplicateForeignFirmDate())
            .append("customerInspectionDate", getCustomerInspectionDate())
            .append("landingDate", getLandingDate())
            .append("portOfDischarge", getPortOfDischarge())
            .append("dc", getDc())
            .append("buyerWarehouseNumber", getBuyerWarehouseNumber())
            .append("buyerWarehouseAddress", getBuyerWarehouseAddress())
            .append("attachmentPath", getAttachmentPath())
            .append("formStatus", getFormStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("salesDetailList", getSalesDetailList())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 变更后销售明细对象 variation_sales_detail
 * 
 * @author ruoyi
 * @date 2024-02-14
 */
public class VariationSalesDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售合同ID */
    @Excel(name = "销售合同ID")
    private Long variationSalesMainId;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 项目号 */
    @Excel(name = "项目号")
    private String projectNumber;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String materialName;

    /** 客户货号 */
    @Excel(name = "客户货号")
    private String customerItemNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productItemNumber;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 毛重 */
    @Excel(name = "毛重")
    private BigDecimal grossWeight;

    /** 净重 */
    @Excel(name = "净重")
    private BigDecimal netWeight;

    /** 颜色 */
    @Excel(name = "颜色")
    private String color;

    /** 数量 */
    @Excel(name = "数量")
    private Long quantity;

    /** 变更后数量 */
    @Excel(name = "变更后数量")
    private Long variationQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /** 变更后单价 */
    @Excel(name = "变更后单价")
    private BigDecimal variationUnitPrice;

    /** 金额 */
    @Excel(name = "金额")
    private BigDecimal amount;

    /** 变更后总金额 */
    @Excel(name = "变更后总金额")
    private BigDecimal variationAmount;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 箱数 */
    @Excel(name = "箱数")
    private Long cartonNumber;

    /** 变更后箱数 */
    @Excel(name = "变更后箱数")
    private Long variationCartonNumber;

    /** 箱数范围 */
    @Excel(name = "箱数范围")
    private String cartonRange;

    /** 变更后箱数范围 */
    @Excel(name = "变更后箱数范围")
    private String variationCartonRange;

    /** 打数 */
    @Excel(name = "打数")
    private Long pressNumber;

    /** 变更后打数 */
    @Excel(name = "变更后打数")
    private BigDecimal variationPressNumber;

    /** 包装率 */
    @Excel(name = "包装率")
    private String packingRate;

    /** 变更后包装率 */
    @Excel(name = "变更后包装率")
    private String variationPackingRate;

    /** 体积立方尺 */
    @Excel(name = "体积立方尺")
    private BigDecimal volumeCubicFeet;

    /** 变更后体积立方尺 */
    @Excel(name = "变更后体积立方尺")
    private BigDecimal variationVolumeCubicFeet;

    /** 总体积立方尺 */
    @Excel(name = "总体积立方尺")
    private BigDecimal totalVolumeCubicFeet;

    /** 变更后总体积立方尺 */
    @Excel(name = "变更后总体积立方尺")
    private BigDecimal variationTotalVolumeCubicFeet;

    /** 尺码序号 */
    @Excel(name = "尺码序号")
    private Long sizeSequence;

    /** 印刷银码 */
    @Excel(name = "印刷银码")
    private String printingSilverCode;

    /** 标签说明 */
    @Excel(name = "标签说明")
    private String labelInstructions;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 铁定船期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "铁定船期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ironFixedShipDate;

    /** 验货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "验货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 厂号资料是否审核 */
    @Excel(name = "厂号资料是否审核")
    private String factoryDataAuditStatus;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 中文描述 */
    @Excel(name = "中文描述")
    private String chineseDescription;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public Long getSalesDetailId() {
        return salesDetailId;
    }

    public void setSalesDetailId(Long salesDetailId) {
        this.salesDetailId = salesDetailId;
    }

    public void setVariationSalesMainId(Long variationSalesMainId)
    {
        this.variationSalesMainId = variationSalesMainId;
    }

    public Long getVariationSalesMainId() 
    {
        return variationSalesMainId;
    }
    public void setContractNumber(String contractNumber) 
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber() 
    {
        return contractNumber;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
    }
    public void setProjectNumber(String projectNumber) 
    {
        this.projectNumber = projectNumber;
    }

    public String getProjectNumber() 
    {
        return projectNumber;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setMaterialImagePath(String materialImagePath) 
    {
        this.materialImagePath = materialImagePath;
    }

    public String getMaterialImagePath() 
    {
        return materialImagePath;
    }
    public void setMaterialName(String materialName) 
    {
        this.materialName = materialName;
    }

    public String getMaterialName() 
    {
        return materialName;
    }
    public void setCustomerItemNumber(String customerItemNumber) 
    {
        this.customerItemNumber = customerItemNumber;
    }

    public String getCustomerItemNumber() 
    {
        return customerItemNumber;
    }
    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }
    public void setCustomerNumber(String customerNumber) 
    {
        this.customerNumber = customerNumber;
    }

    public String getCustomerNumber() 
    {
        return customerNumber;
    }
    public void setSalesItemNumber(String salesItemNumber) 
    {
        this.salesItemNumber = salesItemNumber;
    }

    public String getSalesItemNumber() 
    {
        return salesItemNumber;
    }
    public void setProductItemNumber(String productItemNumber) 
    {
        this.productItemNumber = productItemNumber;
    }

    public String getProductItemNumber() 
    {
        return productItemNumber;
    }
    public void setProductName(String productName) 
    {
        this.productName = productName;
    }

    public String getProductName() 
    {
        return productName;
    }
    public void setGrossWeight(BigDecimal grossWeight) 
    {
        this.grossWeight = grossWeight;
    }

    public BigDecimal getGrossWeight() 
    {
        return grossWeight;
    }
    public void setNetWeight(BigDecimal netWeight) 
    {
        this.netWeight = netWeight;
    }

    public BigDecimal getNetWeight() 
    {
        return netWeight;
    }
    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }
    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }
    public void setVariationQuantity(Long variationQuantity) 
    {
        this.variationQuantity = variationQuantity;
    }

    public Long getVariationQuantity() 
    {
        return variationQuantity;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setUnitPrice(BigDecimal unitPrice) 
    {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() 
    {
        return unitPrice;
    }
    public void setVariationUnitPrice(BigDecimal variationUnitPrice) 
    {
        this.variationUnitPrice = variationUnitPrice;
    }

    public BigDecimal getVariationUnitPrice() 
    {
        return variationUnitPrice;
    }
    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }
    public void setVariationAmount(BigDecimal variationAmount) 
    {
        this.variationAmount = variationAmount;
    }

    public BigDecimal getVariationAmount() 
    {
        return variationAmount;
    }
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setCartonNumber(Long cartonNumber) 
    {
        this.cartonNumber = cartonNumber;
    }

    public Long getCartonNumber() 
    {
        return cartonNumber;
    }
    public void setVariationCartonNumber(Long variationCartonNumber) 
    {
        this.variationCartonNumber = variationCartonNumber;
    }

    public Long getVariationCartonNumber() 
    {
        return variationCartonNumber;
    }
    public void setCartonRange(String cartonRange) 
    {
        this.cartonRange = cartonRange;
    }

    public String getCartonRange() 
    {
        return cartonRange;
    }
    public void setVariationCartonRange(String variationCartonRange) 
    {
        this.variationCartonRange = variationCartonRange;
    }

    public String getVariationCartonRange() 
    {
        return variationCartonRange;
    }
    public void setPressNumber(Long pressNumber) 
    {
        this.pressNumber = pressNumber;
    }

    public Long getPressNumber() 
    {
        return pressNumber;
    }

    public BigDecimal getVariationPressNumber() {
        return variationPressNumber;
    }

    public void setVariationPressNumber(BigDecimal variationPressNumber) {
        this.variationPressNumber = variationPressNumber;
    }

    public String getPackingRate() {
        return packingRate;
    }

    public void setPackingRate(String packingRate) {
        this.packingRate = packingRate;
    }

    public String getVariationPackingRate() {
        return variationPackingRate;
    }

    public void setVariationPackingRate(String variationPackingRate) {
        this.variationPackingRate = variationPackingRate;
    }

    public void setVolumeCubicFeet(BigDecimal volumeCubicFeet)
    {
        this.volumeCubicFeet = volumeCubicFeet;
    }

    public BigDecimal getVolumeCubicFeet() 
    {
        return volumeCubicFeet;
    }
    public void setVariationVolumeCubicFeet(BigDecimal variationVolumeCubicFeet) 
    {
        this.variationVolumeCubicFeet = variationVolumeCubicFeet;
    }

    public BigDecimal getVariationVolumeCubicFeet() 
    {
        return variationVolumeCubicFeet;
    }
    public void setTotalVolumeCubicFeet(BigDecimal totalVolumeCubicFeet) 
    {
        this.totalVolumeCubicFeet = totalVolumeCubicFeet;
    }

    public BigDecimal getTotalVolumeCubicFeet() 
    {
        return totalVolumeCubicFeet;
    }
    public void setVariationTotalVolumeCubicFeet(BigDecimal variationTotalVolumeCubicFeet) 
    {
        this.variationTotalVolumeCubicFeet = variationTotalVolumeCubicFeet;
    }

    public BigDecimal getVariationTotalVolumeCubicFeet() 
    {
        return variationTotalVolumeCubicFeet;
    }
    public void setSizeSequence(Long sizeSequence) 
    {
        this.sizeSequence = sizeSequence;
    }

    public Long getSizeSequence() 
    {
        return sizeSequence;
    }
    public void setPrintingSilverCode(String printingSilverCode) 
    {
        this.printingSilverCode = printingSilverCode;
    }

    public String getPrintingSilverCode() 
    {
        return printingSilverCode;
    }
    public void setLabelInstructions(String labelInstructions) 
    {
        this.labelInstructions = labelInstructions;
    }

    public String getLabelInstructions() 
    {
        return labelInstructions;
    }
    public void setDeliveryDate(Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() 
    {
        return deliveryDate;
    }
    public void setIronFixedShipDate(Date ironFixedShipDate) 
    {
        this.ironFixedShipDate = ironFixedShipDate;
    }

    public Date getIronFixedShipDate() 
    {
        return ironFixedShipDate;
    }
    public void setInspectionDate(Date inspectionDate) 
    {
        this.inspectionDate = inspectionDate;
    }

    public Date getInspectionDate() 
    {
        return inspectionDate;
    }

    public String getFactoryDataAuditStatus() {
        return factoryDataAuditStatus;
    }

    public void setFactoryDataAuditStatus(String factoryDataAuditStatus) {
        this.factoryDataAuditStatus = factoryDataAuditStatus;
    }

    public void setEnglishDescription(String englishDescription)
    {
        this.englishDescription = englishDescription;
    }

    public String getEnglishDescription() 
    {
        return englishDescription;
    }
    public void setChineseDescription(String chineseDescription) 
    {
        this.chineseDescription = chineseDescription;
    }

    public String getChineseDescription() 
    {
        return chineseDescription;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("variationSalesMainId", getVariationSalesMainId())
            .append("contractNumber", getContractNumber())
            .append("standardOrder", getStandardOrder())
            .append("projectNumber", getProjectNumber())
            .append("factory", getFactory())
            .append("materialImagePath", getMaterialImagePath())
            .append("materialName", getMaterialName())
            .append("customerItemNumber", getCustomerItemNumber())
            .append("customerName", getCustomerName())
            .append("customerNumber", getCustomerNumber())
            .append("salesItemNumber", getSalesItemNumber())
            .append("productItemNumber", getProductItemNumber())
            .append("productName", getProductName())
            .append("grossWeight", getGrossWeight())
            .append("netWeight", getNetWeight())
            .append("color", getColor())
            .append("quantity", getQuantity())
            .append("variationQuantity", getVariationQuantity())
            .append("unit", getUnit())
            .append("unitPrice", getUnitPrice())
            .append("variationUnitPrice", getVariationUnitPrice())
            .append("amount", getAmount())
            .append("variationAmount", getVariationAmount())
            .append("currency", getCurrency())
            .append("cartonNumber", getCartonNumber())
            .append("variationCartonNumber", getVariationCartonNumber())
            .append("cartonRange", getCartonRange())
            .append("variationCartonRange", getVariationCartonRange())
            .append("pressNumber", getPressNumber())
            .append("variationPressNumber", getVariationPressNumber())
            .append("packingRate", getPackingRate())
            .append("variationPackingRate", getVariationPackingRate())
            .append("volumeCubicFeet", getVolumeCubicFeet())
            .append("variationVolumeCubicFeet", getVariationVolumeCubicFeet())
            .append("totalVolumeCubicFeet", getTotalVolumeCubicFeet())
            .append("variationTotalVolumeCubicFeet", getVariationTotalVolumeCubicFeet())
            .append("sizeSequence", getSizeSequence())
            .append("printingSilverCode", getPrintingSilverCode())
            .append("labelInstructions", getLabelInstructions())
            .append("deliveryDate", getDeliveryDate())
            .append("ironFixedShipDate", getIronFixedShipDate())
            .append("inspectionDate", getInspectionDate())
            .append("factoryDataAuditStatus", getFactoryDataAuditStatus())
            .append("englishDescription", getEnglishDescription())
            .append("chineseDescription", getChineseDescription())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

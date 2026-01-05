package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 销售明细对象 sales_detail
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
public class SalesDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售合同ID */
    private Long salesMainId;

    /** 物料ID或销售货号ID */
    @Excel(name = "物料ID或销售货号ID")
    private Long bomId;

    /** 标准定单 */
    @Excel(name = "标准定单", sort = 1)
    private String standardOrder;

    /** 项目号 */
    @Excel(name = "项目号", sort = 2)
    private String projectNumber;

    /** 分厂 */
    @Excel(name = "分厂", sort = 3)
    private String factory;

    /** 物料图片 */
    private String materialImagePath;

    /** 客户货号 */
    @Excel(name = "客户货号", sort = 4)
    private String customerItemNumber;

    /** 产品名称 */
    @Excel(name = "客户产品名称", sort = 5)
    private String productName;

    /** 客户名称 */
    private String customerName;

    /** 客户编号 */
    private String customerNumber;

    /** 客户物料色号 */
    @Excel(name = "客户物料色号")
    private String customerMaterialColor;

    /** 销售货号 */
    @Excel(name = "销售货号" , sort = 6)
    private String salesItemNumber;

    /** 产品货号 */
    @Excel(name = "产品货号/色号", sort = 7)
    private String productItemNumber;

    /** 旧货号编码 */
    @Excel(name = "旧货号编码")
    private String oldProductCode;

    /** 产品名称 */
    @Excel(name = "产品名称", sort = 8)
    private String materialName;

    /** 颜色 */
    @Excel(name = "颜色", sort=9 )
    private String color;

    /** 数量 */
    @Excel(name = "数量", sort = 10)
    private Long quantity;

    @Excel(name = "外箱枝数")
    private BigDecimal outerBoxBranches;

    /** 未发货金额 */
    @Excel(name = "未发货金额")
    private BigDecimal unshippedAmount;
    /** 已发货金额 */
    @Excel(name = "已发货金额")
    private BigDecimal shippedAmount;

    /** 未发货数量 */
    @Excel(name = "未发货数量")
    private BigDecimal unshippedQuantity;
    /** 已发货数量 */
    @Excel(name = "已发货数量")
    private BigDecimal shippedQuantity;

    /** 单位 */
    @Excel(name = "单位", sort = 11)
    private String unit;

    /** 单价 */
    @Excel(name = "单价", sort = 12)
    private BigDecimal unitPrice;

    /** 金额 */
    @Excel(name = "金额", sort = 13)
    private BigDecimal amount;

    /** 币种 */
    @Excel(name = "币种", sort = 14)
    private String currency;

    /** 箱数 */
    @Excel(name = "箱数", sort = 15)
    private Long cartonNumber;

    /** 箱数范围 */
    @Excel(name = "箱数范围" , sort = 16)
    private String cartonRange;

    /** 打数 */
    @Excel(name = "打数" , sort = 17)
    private BigDecimal pressNumber;

    /** 包装率 */
    @Excel(name = "包装率", sort = 18)
    private String packingRate;

    /** 体积立方尺 */
    @Excel(name = "体积立方尺", sort = 19)
    private BigDecimal volumeCubicFeet;

    /** 总体积立方尺 */
    @Excel(name = "总体积立方尺" , sort = 20)
    private BigDecimal totalVolumeCubicFeet;

    /** 尺码序号 */
    @Excel(name = "尺码序号", sort = 21)
    private String sizeSequence;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd" , sort = 22)
    private Date deliveryDate;

    /** 铁定船期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "铁定船期", width = 30, dateFormat = "yyyy-MM-dd" , sort = 22)
    private Date ironFixedShipDate;

    /** 验货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "验货日期", width = 30, dateFormat = "yyyy-MM-dd" , sort = 23)
    private Date inspectionDate;

    /** 厂号资料是否审核 */
    @Excel(name = "厂号资料是否审核" , sort = 24)
    private String factoryDataAuditStatus;

    // 新增内部订单号字段
    private String innerOrder;

    /** 中文描述 */
    @Excel(name = "备注" , sort = 25)
    private String chineseDescription;

    /** 印刷银码 */
    private String printingSilverCode;

    /** 标签说明 */
    private String labelInstructions;

    /** 毛重 */
    private BigDecimal grossWeight;

    /** 净重 */
    private BigDecimal netWeight;

    /** 英文描述 */
    private String englishDescription;

    /** 表单状态 */
    private String formStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    private String approver;

    /** 创建人 */
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date creationTime;

    /** 修改人 */
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date modificationTime;

    private BomMain bomMain;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSalesMainId(Long salesMainId) 
    {
        this.salesMainId = salesMainId;
    }


    public Long getBomId() {
        return bomId;
    }

    public void setBomId(Long bomId) {
        this.bomId = bomId;
    }

    public BigDecimal getUnshippedAmount() {
        return unshippedAmount;
    }

    public void setUnshippedAmount(BigDecimal unshippedAmount) {
        this.unshippedAmount = unshippedAmount;
    }

    public BigDecimal getShippedAmount() {
        return shippedAmount;
    }

    public void setShippedAmount(BigDecimal shippedAmount) {
        this.shippedAmount = shippedAmount;
    }

    public BigDecimal getUnshippedQuantity() {
        return unshippedQuantity;
    }

    public void setUnshippedQuantity(BigDecimal unshippedQuantity) {
        this.unshippedQuantity = unshippedQuantity;
    }

    public BigDecimal getShippedQuantity() {
        return shippedQuantity;
    }

    public void setShippedQuantity(BigDecimal shippedQuantity) {
        this.shippedQuantity = shippedQuantity;
    }

    public Long getSalesMainId()
    {
        return salesMainId;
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
    public void setCustomerItemNumber(String customerItemNumber) 
    {
        this.customerItemNumber = customerItemNumber;
    }


    public BomMain getBomMain() {
        return bomMain;
    }

    public void setBomMain(BomMain bomMain) {
        this.bomMain = bomMain;
    }

    public String getCustomerMaterialColor() {
        return customerMaterialColor;
    }

    public void setCustomerMaterialColor(String customerMaterialColor) {
        this.customerMaterialColor = customerMaterialColor;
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
    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getOuterBoxBranches() {
        return outerBoxBranches;
    }

    public void setOuterBoxBranches(BigDecimal outerBoxBranches) {
        this.outerBoxBranches = outerBoxBranches;
    }

    public BigDecimal getAmount()
    {
        return amount;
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
    public void setCartonRange(String cartonRange) 
    {
        this.cartonRange = cartonRange;
    }

    public String getCartonRange() 
    {
        return cartonRange;
    }

    public BigDecimal getPressNumber() {
        return pressNumber;
    }

    public void setPressNumber(BigDecimal pressNumber) {
        this.pressNumber = pressNumber;
    }

    public String getPackingRate() {
        return packingRate;
    }

    public void setPackingRate(String packingRate) {
        this.packingRate = packingRate;
    }

    public void setVolumeCubicFeet(BigDecimal volumeCubicFeet)
    {
        this.volumeCubicFeet = volumeCubicFeet;
    }

    public BigDecimal getVolumeCubicFeet() 
    {
        return volumeCubicFeet;
    }
    public void setTotalVolumeCubicFeet(BigDecimal totalVolumeCubicFeet) 
    {
        this.totalVolumeCubicFeet = totalVolumeCubicFeet;
    }

    public BigDecimal getTotalVolumeCubicFeet() 
    {
        return totalVolumeCubicFeet;
    }

    public String getSizeSequence() {
        return sizeSequence;
    }

    public void setSizeSequence(String sizeSequence) {
        this.sizeSequence = sizeSequence;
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

    public String getMaterialImagePath() {
        return materialImagePath;
    }

    public void setMaterialImagePath(String materialImagePath) {
        this.materialImagePath = materialImagePath;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getOldProductCode() {
        return oldProductCode;
    }

    public void setOldProductCode(String oldProductCode) {
        this.oldProductCode = oldProductCode;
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
                .append("salesMainId", getSalesMainId())
                .append("standardOrder", getStandardOrder())
                .append("projectNumber", getProjectNumber())
                .append("factory", getFactory())
                .append("materialImagePath", getMaterialImagePath())
                .append("materialname", getMaterialName())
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
                .append("unit", getUnit())
                .append("unitPrice", getUnitPrice())
                .append("amount", getAmount())
                .append("currency", getCurrency())
                .append("cartonNumber", getCartonNumber())
                .append("cartonRange", getCartonRange())
                .append("pressNumber", getPressNumber())
                .append("packingRate", getPackingRate())
                .append("volumeCubicFeet", getVolumeCubicFeet())
                .append("totalVolumeCubicFeet", getTotalVolumeCubicFeet())
                .append("sizeSequence", getSizeSequence())
                .append("printingSilverCode", getPrintingSilverCode())
                .append("labelInstructions", getLabelInstructions())
                .append("deliveryDate", getDeliveryDate())
                .append("ironFixedShipDate", getIronFixedShipDate())
                .append("inspectionDate", getInspectionDate())
                .append("factoryDataAuditStatus", getFactoryDataAuditStatus())
                .append("englishDescription", getEnglishDescription())
                .append("chineseDescription", getChineseDescription())
                .append("formStatus", getFormStatus())
                .append("approvalDate", getApprovalDate())
                .append("approver", getApprover())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

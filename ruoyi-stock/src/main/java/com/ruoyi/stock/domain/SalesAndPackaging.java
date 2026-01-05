package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.stock.domain.SalesPackagingMaterial;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售货号及包装对象 sales_and_packaging
 *
 * @author ruoyi
 * @date 2024-01-13
 */
public class SalesAndPackaging extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignTradeNumber;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignTradeName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 旧货号 */
    @Excel(name = "旧货号")
    private String oldProductNo;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 客户货号 */
    @Excel(name = "客户货号")
    private String customerItemNumber;

    /** 客户颜色 */
    @Excel(name = "客户颜色")
    private String customerColor;


    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 基础数量 */
    @Excel(name = "基础数量")
    private BigDecimal basicQuantity;

    /** 配件数量 */
    @Excel(name = "配件数量")
    private BigDecimal accessoryQuantity;

    /** 单位基础数 */
    @Excel(name = "单位基础数")
    private BigDecimal unitBasicNumber;

    /** 尺码簿ID */
    @Excel(name = "尺码簿主键")
    private Long sizeBookId;

    /** 尺码簿序号 */
    @Excel(name = "尺码序号")
    private String sizeBookNumber;

    /** 立方尺 */
    @Excel(name = "立方尺")
    private BigDecimal cubicFeet;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 内盒枝数 */
    @Excel(name = "内盒枝数")
    private Long innerBoxBranches;

    /** 每箱内盒数 */
    @Excel(name = "每箱内盒数")
    private Long boxesPerInnerBox;

    /** 外箱枝数 */
    @Excel(name = "外箱枝数")
    private Long outerBoxBranches;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 转换率 */
    @Excel(name = "转换率")
    private BigDecimal conversionRate;

    /** 是否杂装 */
    @Excel(name = "是否杂装")
    private Integer miscellaneousPackaging;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 标签说明 */
    @Excel(name = "标签说明")
    private String labelInstructions;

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
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 产品色号 */
    @Excel(name = "产品色号")
    private String productColorNumber;


    /** 销售货号关联产品信息 */
    private List<SalesPackagingProductRelation> salesPackagingProductRelationList;

    /** 销售货号关联的物料信息 */
    private List<SalesPackagingMaterial> salesPackagingMaterialRelationList;


    public String getEnglishDescription() {
        return englishDescription;
    }

    public void setEnglishDescription(String englishDescription) {
        this.englishDescription = englishDescription;
    }

    public String getLabelInstructions() {
        return labelInstructions;
    }

    public void setLabelInstructions(String labelInstructions) {
        this.labelInstructions = labelInstructions;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public BigDecimal getCubicFeet() {
        return cubicFeet;
    }

    public void setCubicFeet(BigDecimal cubicFeet) {
        this.cubicFeet = cubicFeet;
    }

    public String getMaterialImagePath() {
        return materialImagePath;
    }

    public void setMaterialImagePath(String materialImagePath) {
        this.materialImagePath = materialImagePath;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setForeignTradeNumber(String foreignTradeNumber)
    {
        this.foreignTradeNumber = foreignTradeNumber;
    }

    public String getForeignTradeNumber()
    {
        return foreignTradeNumber;
    }
    public void setForeignTradeName(String foreignTradeName)
    {
        this.foreignTradeName = foreignTradeName;
    }

    public String getForeignTradeName()
    {
        return foreignTradeName;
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
    public void setSalesNumber(String salesNumber)
    {
        this.salesNumber = salesNumber;
    }

    public String getSalesNumber()
    {
        return salesNumber;
    }
    public void setBasicQuantity(BigDecimal basicQuantity)
    {
        this.basicQuantity = basicQuantity;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getProductColorNumber() {
        return productColorNumber;
    }

    public void setProductColorNumber(String productColorNumber) {
        this.productColorNumber = productColorNumber;
    }

    public BigDecimal getBasicQuantity()
    {
        return basicQuantity;
    }
    public void setAccessoryQuantity(BigDecimal accessoryQuantity)
    {
        this.accessoryQuantity = accessoryQuantity;
    }

    public BigDecimal getAccessoryQuantity()
    {
        return accessoryQuantity;
    }
    public void setUnitBasicNumber(BigDecimal unitBasicNumber)
    {
        this.unitBasicNumber = unitBasicNumber;
    }

    public BigDecimal getUnitBasicNumber()
    {
        return unitBasicNumber;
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
    public void setConversionRate(BigDecimal conversionRate)
    {
        this.conversionRate = conversionRate;
    }

    public BigDecimal getConversionRate()
    {
        return conversionRate;
    }
    public void setMiscellaneousPackaging(Integer miscellaneousPackaging)
    {
        this.miscellaneousPackaging = miscellaneousPackaging;
    }

    public String getCustomerItemNumber() {
        return customerItemNumber;
    }

    public void setCustomerItemNumber(String customerItemNumber) {
        this.customerItemNumber = customerItemNumber;
    }

    public String getCustomerColor() {
        return customerColor;
    }

    public void setCustomerColor(String customerColor) {
        this.customerColor = customerColor;
    }

    public Integer getMiscellaneousPackaging()
    {
        return miscellaneousPackaging;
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
    public void setCreationDate(Date creationDate)
    {
        this.creationDate = creationDate;
    }

    public Date getCreationDate()
    {
        return creationDate;
    }
    public void setModifier(String modifier)
    {
        this.modifier = modifier;
    }

    public String getModifier()
    {
        return modifier;
    }
    public void setModificationDate(Date modificationDate)
    {
        this.modificationDate = modificationDate;
    }

    public Date getModificationDate()
    {
        return modificationDate;
    }

    public List<SalesPackagingProductRelation> getSalesPackagingProductRelationList()
    {
        return salesPackagingProductRelationList;
    }

    public void setSalesPackagingProductRelationList(List<SalesPackagingProductRelation> salesPackagingProductRelationList)
    {
        this.salesPackagingProductRelationList = salesPackagingProductRelationList;
    }

    public List<SalesPackagingMaterial> getSalesPackagingMaterialRelationList() {
        return salesPackagingMaterialRelationList;
    }

    public void setSalesPackagingMaterialRelationList(List<SalesPackagingMaterial> salesPackagingMaterialRelationList) {
        this.salesPackagingMaterialRelationList = salesPackagingMaterialRelationList;
    }

    public Long getSizeBookId() {
        return sizeBookId;
    }

    public void setSizeBookId(Long sizeBookId) {
        this.sizeBookId = sizeBookId;
    }

    public String getSizeBookNumber() {
        return sizeBookNumber;
    }

    public void setSizeBookNumber(String sizeBookNumber) {
        this.sizeBookNumber = sizeBookNumber;
    }

    public String getProductNumber() {
        return productNumber;
    }

    public void setProductNumber(String productNumber) {
        this.productNumber = productNumber;
    }

    public Long getInnerBoxBranches() {
        return innerBoxBranches;
    }

    public void setInnerBoxBranches(Long innerBoxBranches) {
        this.innerBoxBranches = innerBoxBranches;
    }

    public Long getBoxesPerInnerBox() {
        return boxesPerInnerBox;
    }

    public void setBoxesPerInnerBox(Long boxesPerInnerBox) {
        this.boxesPerInnerBox = boxesPerInnerBox;
    }

    public Long getOuterBoxBranches() {
        return outerBoxBranches;
    }

    public void setOuterBoxBranches(Long outerBoxBranches) {
        this.outerBoxBranches = outerBoxBranches;
    }


    public String getOldProductNo() {
        return oldProductNo;
    }

    public void setOldProductNo(String oldProductNo) {
        this.oldProductNo = oldProductNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("foreignTradeNumber", getForeignTradeNumber())
                .append("foreignTradeName", getForeignTradeName())
                .append("customerNumber", getCustomerNumber())
                .append("customerName", getCustomerName())
                .append("salesNumber", getSalesNumber())
                .append("basicQuantity", getBasicQuantity())
                .append("accessoryQuantity", getAccessoryQuantity())
                .append("unitBasicNumber", getUnitBasicNumber())
                .append("unit", getUnit())
                .append("currency", getCurrency())
                .append("conversionRate", getConversionRate())
                .append("miscellaneousPackaging", getMiscellaneousPackaging())
                .append("remark", getRemark())
                .append("formStatus", getFormStatus())
                .append("approvalDate", getApprovalDate())
                .append("approver", getApprover())
                .append("creator", getCreator())
                .append("creationDate", getCreationDate())
                .append("modifier", getModifier())
                .append("modificationDate", getModificationDate())
                .append("salesPackagingProductRelationList", getSalesPackagingProductRelationList())
                .toString();
    }
}

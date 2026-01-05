package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 报价单明细对象 quotation_details
 * 
 * @author ruoyi
 * @date 2023-12-21
 */
public class QuotationDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 产品ID */
    @Excel(name = "产品ID")
    private Long productId;

    /** 报价单ID */
    @Excel(name = "报价单ID")
    private Long quotationId;

    /** 物料图片 */
    @Excel(name = "物料图片")
    private String materialImagePath;

    /** 旧物料编号 */
    @Excel(name = "旧物料编号")
    private String oldMaterialNumber;

    private Long materialId;

    private String materialType;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 产品色号 */
    @Excel(name = "产品色号")
    private String productColorNumber;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 销售价 */
    @Excel(name = "销售价")
    private BigDecimal unitPrice;

    /** 折扣 */
    @Excel(name = "折扣")
    private BigDecimal discount;

    /** 下单销售价 */
    @Excel(name = "下单销售价")
    private BigDecimal orderUnitPrice;

    /** 下单数量 */
    @Excel(name = "下单数量")
    private Long orderQuantity;

    /** 下单金额 */
    @Excel(name = "下单金额")
    private BigDecimal orderAmount;

    /** 最小下单量 */
    @Excel(name = "最小下单量")
    private Long minimumOrderQuantity;

    /** 美元价格 */
    @Excel(name = "美元价格")
    private BigDecimal usDollarPrice;

    /** 内盒数 */
    @Excel(name = "内盒数")
    private Long innerBoxQuantity;

    /** 外箱数 */
    @Excel(name = "外箱数")
    private Long outerBoxQuantity;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String baseUnit;

    /** 内盒尺寸长度 */
    @Excel(name = "内盒尺寸长度")
    private BigDecimal innerBoxLength;

    /** 内盒尺寸宽度 */
    @Excel(name = "内盒尺寸宽度")
    private BigDecimal innerBoxWidth;

    /** 内盒尺寸高度 */
    @Excel(name = "内盒尺寸高度")
    private BigDecimal innerBoxHeight;

    /** 外盒尺寸长度 */
    @Excel(name = "外盒尺寸长度")
    private BigDecimal outerBoxLength;

    /** 外盒尺寸宽度 */
    @Excel(name = "外盒尺寸宽度")
    private BigDecimal outerBoxWidth;

    /** 外盒尺寸高度 */
    @Excel(name = "外盒尺寸高度")
    private BigDecimal outerBoxHeight;

    /** 最小订单数量 */
    @Excel(name = "最小订单数量")
    private BigDecimal moqQuantity;

    /** 最小订单件数 */
    @Excel(name = "最小订单件数")
    private BigDecimal moqCases;

    /** 立方尺 */
    @Excel(name = "立方尺")
    private BigDecimal cubicFoot;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductId(Long productId) 
    {
        this.productId = productId;
    }

    public Long getProductId() 
    {
        return productId;
    }
    public void setQuotationId(Long quotationId) 
    {
        this.quotationId = quotationId;
    }

    public Long getQuotationId() 
    {
        return quotationId;
    }
    public void setMaterialImagePath(String materialImagePath) 
    {
        this.materialImagePath = materialImagePath;
    }

    public String getMaterialImagePath() 
    {
        return materialImagePath;
    }
    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
    }
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setEnglishDescription(String englishDescription) 
    {
        this.englishDescription = englishDescription;
    }

    public String getEnglishDescription() 
    {
        return englishDescription;
    }
    public void setProductColorNumber(String productColorNumber) 
    {
        this.productColorNumber = productColorNumber;
    }

    public String getProductColorNumber() 
    {
        return productColorNumber;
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
    public void setDiscount(BigDecimal discount) 
    {
        this.discount = discount;
    }

    public BigDecimal getMoqQuantity() {
        return moqQuantity;
    }

    public void setMoqQuantity(BigDecimal moqQuantity) {
        this.moqQuantity = moqQuantity;
    }

    public BigDecimal getMoqCases() {
        return moqCases;
    }

    public void setMoqCases(BigDecimal moqCases) {
        this.moqCases = moqCases;
    }

    public BigDecimal getCubicFoot() {
        return cubicFoot;
    }

    public void setCubicFoot(BigDecimal cubicFoot) {
        this.cubicFoot = cubicFoot;
    }

    public BigDecimal getDiscount()
    {
        return discount;
    }
    public void setOrderUnitPrice(BigDecimal orderUnitPrice) 
    {
        this.orderUnitPrice = orderUnitPrice;
    }

    public BigDecimal getOrderUnitPrice() 
    {
        return orderUnitPrice;
    }
    public void setOrderQuantity(Long orderQuantity) 
    {
        this.orderQuantity = orderQuantity;
    }

    public Long getOrderQuantity() 
    {
        return orderQuantity;
    }
    public void setOrderAmount(BigDecimal orderAmount) 
    {
        this.orderAmount = orderAmount;
    }

    public BigDecimal getOrderAmount() 
    {
        return orderAmount;
    }
    public void setMinimumOrderQuantity(Long minimumOrderQuantity) 
    {
        this.minimumOrderQuantity = minimumOrderQuantity;
    }

    public Long getMinimumOrderQuantity() 
    {
        return minimumOrderQuantity;
    }
    public void setUsDollarPrice(BigDecimal usDollarPrice) 
    {
        this.usDollarPrice = usDollarPrice;
    }

    public BigDecimal getUsDollarPrice() 
    {
        return usDollarPrice;
    }
    public void setInnerBoxQuantity(Long innerBoxQuantity) 
    {
        this.innerBoxQuantity = innerBoxQuantity;
    }

    public Long getInnerBoxQuantity() 
    {
        return innerBoxQuantity;
    }
    public void setOuterBoxQuantity(Long outerBoxQuantity) 
    {
        this.outerBoxQuantity = outerBoxQuantity;
    }

    public Long getOuterBoxQuantity() 
    {
        return outerBoxQuantity;
    }
    public void setBaseUnit(String baseUnit) 
    {
        this.baseUnit = baseUnit;
    }

    public String getBaseUnit() 
    {
        return baseUnit;
    }
    public void setInnerBoxLength(BigDecimal innerBoxLength) 
    {
        this.innerBoxLength = innerBoxLength;
    }

    public BigDecimal getInnerBoxLength() 
    {
        return innerBoxLength;
    }
    public void setInnerBoxWidth(BigDecimal innerBoxWidth) 
    {
        this.innerBoxWidth = innerBoxWidth;
    }

    public BigDecimal getInnerBoxWidth() 
    {
        return innerBoxWidth;
    }
    public void setInnerBoxHeight(BigDecimal innerBoxHeight) 
    {
        this.innerBoxHeight = innerBoxHeight;
    }

    public BigDecimal getInnerBoxHeight() 
    {
        return innerBoxHeight;
    }
    public void setOuterBoxLength(BigDecimal outerBoxLength) 
    {
        this.outerBoxLength = outerBoxLength;
    }

    public BigDecimal getOuterBoxLength() 
    {
        return outerBoxLength;
    }
    public void setOuterBoxWidth(BigDecimal outerBoxWidth) 
    {
        this.outerBoxWidth = outerBoxWidth;
    }

    public BigDecimal getOuterBoxWidth() 
    {
        return outerBoxWidth;
    }
    public void setOuterBoxHeight(BigDecimal outerBoxHeight) 
    {
        this.outerBoxHeight = outerBoxHeight;
    }

    public BigDecimal getOuterBoxHeight() 
    {
        return outerBoxHeight;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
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

    public String getFormStatus() {
        return formStatus;
    }

    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus;
    }

    public String getOldMaterialNumber() {
        return oldMaterialNumber;
    }

    public void setOldMaterialNumber(String oldMaterialNumber) {
        this.oldMaterialNumber = oldMaterialNumber;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productId", getProductId())
            .append("quotationId", getQuotationId())
            .append("materialImagePath", getMaterialImagePath())
            .append("productNumber", getProductNumber())
            .append("materialDescription", getMaterialDescription())
            .append("englishDescription", getEnglishDescription())
            .append("productColorNumber", getProductColorNumber())
            .append("unit", getUnit())
            .append("unitPrice", getUnitPrice())
            .append("discount", getDiscount())
            .append("orderUnitPrice", getOrderUnitPrice())
            .append("orderQuantity", getOrderQuantity())
            .append("orderAmount", getOrderAmount())
            .append("minimumOrderQuantity", getMinimumOrderQuantity())
            .append("usDollarPrice", getUsDollarPrice())
            .append("innerBoxQuantity", getInnerBoxQuantity())
            .append("outerBoxQuantity", getOuterBoxQuantity())
            .append("baseUnit", getBaseUnit())
            .append("innerBoxLength", getInnerBoxLength())
            .append("innerBoxWidth", getInnerBoxWidth())
            .append("innerBoxHeight", getInnerBoxHeight())
            .append("outerBoxLength", getOuterBoxLength())
            .append("outerBoxWidth", getOuterBoxWidth())
            .append("outerBoxHeight", getOuterBoxHeight())
            .append("remarks", getRemarks())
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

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
 * 尺码簿对象 size_book
 * 
 * @author ruoyi
 * @date 2023-12-26
 */
public class SizeBook extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name="尺码簿主键")
    private Long id;

    /** 物料主ID */
    @Excel(name = "物料主ID")
    private Long materialMasterId;

    /** 旧货号 */
    @Excel(name = "旧货号")
    private String oldProductNo;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNo;

    /** 洋行配置ID */
    @Excel(name = "洋行配置ID")
    private Long foreignConfigurationId;

    /** 洋行编码 */
    @Excel(name = "洋行编码")
    private String foreignCode;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignName;

    /** 洋行英文名 */
    @Excel(name = "洋行英文名")
    private String foreignEnglishName;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 客户ID */
    @Excel(name = "客户ID")
    private Long customerId;

    /** 客户编码 */
    @Excel(name = "客户编码")
    private String customerCode;

    /** 客户中文名 */
    @Excel(name = "客户中文名")
    private String customerChineseName;

    /** 特别包装 */
    @Excel(name = "特别包装")
    private String specialPackaging;

    /** 顺序号 */
    @Excel(name = "顺序号")
    private String sequenceNumber;

    /** 内盒长 */
    @Excel(name = "内盒长")
    private BigDecimal innerBoxLength;

    /** 内盒宽 */
    @Excel(name = "内盒宽")
    private BigDecimal innerBoxWidth;

    /** 内盒高 */
    @Excel(name = "内盒高")
    private BigDecimal innerBoxHeight;

    /** 内盒枝数 */
    @Excel(name = "内盒枝数")
    private Long innerBoxBranches;

    /** 每箱内盒数 */
    @Excel(name = "每箱内盒数")
    private Long boxesPerInnerBox;

    /** 内盒纸质(地) */
    @Excel(name = "内盒纸质(地)")
    private String innerBoxPaperQualityGround;

    /** 内盒纸质(天) */
    @Excel(name = "内盒纸质(天)")
    private String innerBoxPaperQualityTop;

    /** 有无内盒内箱 */
    @Excel(name = "有无内盒内箱")
    private String innerBoxHasOuterBox;

    /** 是否内箱 */
    @Excel(name = "是否内箱")
    private String isInnerBox;

    /** 内盒备注 */
    @Excel(name = "内盒备注")
    private String innerBoxRemark;

    /** 外箱长 */
    @Excel(name = "外箱长")
    private BigDecimal outerBoxLength;

    /** 外箱宽 */
    @Excel(name = "外箱宽")
    private BigDecimal outerBoxWidth;

    /** 外箱高 */
    @Excel(name = "外箱高")
    private BigDecimal outerBoxHeight;

    /** 外箱纸质 */
    @Excel(name = "外箱纸质")
    private String outerBoxPaperQuality;

    /** 外箱枝数 */
    @Excel(name = "外箱枝数")
    private Long outerBoxBranches;

    /** 外箱备注 */
    @Excel(name = "外箱备注")
    private String outerBoxRemark;

    /** 长度单位 */
    @Excel(name = "长度单位")
    private String lengthUnit;

    /** 立方尺 */
    @Excel(name = "立方尺")
    private BigDecimal cubicFeet;

    /** 毛重(KG) */
    @Excel(name = "毛重(KG)")
    private BigDecimal grossWeightKg;

    /** 净重(KG) */
    @Excel(name = "净重(KG)")
    private BigDecimal netWeightKg;

    /** 毛重(P) */
    @Excel(name = "毛重(P)")
    private BigDecimal grossWeightP;

    /** 净重(P) */
    @Excel(name = "净重(P)")
    private BigDecimal netWeightP;

    /** 每打净重 */
    @Excel(name = "每打净重")
    private BigDecimal netWeightPerDozen;

    /** 杂装 */
    @Excel(name = "杂装")
    private String mixedLoad;

    /** 彩图 */
    @Excel(name = "彩图")
    private String colorPicture;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 标签说明 */
    @Excel(name = "标签说明")
    private String labelInstructions;

    /** 物料成分 */
    @Excel(name = "物料成分")
    private String materialComposition;

    /** 备注1 */
    @Excel(name = "备注1")
    private String remark1;

    /** 备注2 */
    @Excel(name = "备注2")
    private String remark2;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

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

    /** 包装材料信息 */
    private List<PackagingMaterial> packagingMaterialList;
    /** 尺码簿的工序路线 */
    private List<SizeBookRoute> bomRouteList;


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

    public String getOldProductNo() {
        return oldProductNo;
    }

    public void setOldProductNo(String oldProductNo) {
        this.oldProductNo = oldProductNo;
    }

    public String getSalesItemNumber() {
        return salesItemNumber;
    }

    public void setSalesItemNumber(String salesItemNumber) {
        this.salesItemNumber = salesItemNumber;
    }

    public void setMaterialMasterId(Long materialMasterId)
    {
        this.materialMasterId = materialMasterId;
    }

    public Long getMaterialMasterId() 
    {
        return materialMasterId;
    }
    public void setProductNo(String productNo) 
    {
        this.productNo = productNo;
    }

    public String getProductNo() 
    {
        return productNo;
    }
    public void setForeignConfigurationId(Long foreignConfigurationId) 
    {
        this.foreignConfigurationId = foreignConfigurationId;
    }

    public Long getForeignConfigurationId() 
    {
        return foreignConfigurationId;
    }
    public void setForeignCode(String foreignCode) 
    {
        this.foreignCode = foreignCode;
    }

    public String getForeignCode() 
    {
        return foreignCode;
    }
    public void setForeignName(String foreignName) 
    {
        this.foreignName = foreignName;
    }

    public String getForeignName() 
    {
        return foreignName;
    }
    public void setForeignEnglishName(String foreignEnglishName) 
    {
        this.foreignEnglishName = foreignEnglishName;
    }

    public String getForeignEnglishName() 
    {
        return foreignEnglishName;
    }
    public void setCustomerId(Long customerId) 
    {
        this.customerId = customerId;
    }

    public Long getCustomerId() 
    {
        return customerId;
    }
    public void setCustomerCode(String customerCode) 
    {
        this.customerCode = customerCode;
    }

    public String getCustomerCode()
    {
        return customerCode;
    }
    public void setCustomerChineseName(String customerChineseName) 
    {
        this.customerChineseName = customerChineseName;
    }

    public String getCustomerChineseName() 
    {
        return customerChineseName;
    }
    public void setSpecialPackaging(String specialPackaging) 
    {
        this.specialPackaging = specialPackaging;
    }

    public String getSpecialPackaging() 
    {
        return specialPackaging;
    }

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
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
    public void setInnerBoxBranches(Long innerBoxBranches) 
    {
        this.innerBoxBranches = innerBoxBranches;
    }

    public Long getInnerBoxBranches() 
    {
        return innerBoxBranches;
    }
    public void setBoxesPerInnerBox(Long boxesPerInnerBox) 
    {
        this.boxesPerInnerBox = boxesPerInnerBox;
    }

    public Long getBoxesPerInnerBox() 
    {
        return boxesPerInnerBox;
    }
    public void setInnerBoxPaperQualityGround(String innerBoxPaperQualityGround) 
    {
        this.innerBoxPaperQualityGround = innerBoxPaperQualityGround;
    }

    public String getInnerBoxPaperQualityGround() 
    {
        return innerBoxPaperQualityGround;
    }
    public void setInnerBoxPaperQualityTop(String innerBoxPaperQualityTop) 
    {
        this.innerBoxPaperQualityTop = innerBoxPaperQualityTop;
    }

    public String getInnerBoxPaperQualityTop() 
    {
        return innerBoxPaperQualityTop;
    }
    public void setInnerBoxHasOuterBox(String innerBoxHasOuterBox) 
    {
        this.innerBoxHasOuterBox = innerBoxHasOuterBox;
    }

    public String getInnerBoxHasOuterBox() 
    {
        return innerBoxHasOuterBox;
    }
    public void setIsInnerBox(String isInnerBox) 
    {
        this.isInnerBox = isInnerBox;
    }

    public String getIsInnerBox() 
    {
        return isInnerBox;
    }
    public void setInnerBoxRemark(String innerBoxRemark) 
    {
        this.innerBoxRemark = innerBoxRemark;
    }

    public String getInnerBoxRemark() 
    {
        return innerBoxRemark;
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
    public void setOuterBoxPaperQuality(String outerBoxPaperQuality) 
    {
        this.outerBoxPaperQuality = outerBoxPaperQuality;
    }

    public String getOuterBoxPaperQuality() 
    {
        return outerBoxPaperQuality;
    }
    public void setOuterBoxBranches(Long outerBoxBranches) 
    {
        this.outerBoxBranches = outerBoxBranches;
    }

    public Long getOuterBoxBranches() 
    {
        return outerBoxBranches;
    }
    public void setOuterBoxRemark(String outerBoxRemark) 
    {
        this.outerBoxRemark = outerBoxRemark;
    }

    public String getOuterBoxRemark() 
    {
        return outerBoxRemark;
    }
    public void setLengthUnit(String lengthUnit) 
    {
        this.lengthUnit = lengthUnit;
    }

    public String getLengthUnit() 
    {
        return lengthUnit;
    }
    public void setCubicFeet(BigDecimal cubicFeet) 
    {
        this.cubicFeet = cubicFeet;
    }

    public BigDecimal getCubicFeet() 
    {
        return cubicFeet;
    }
    public void setGrossWeightKg(BigDecimal grossWeightKg) 
    {
        this.grossWeightKg = grossWeightKg;
    }

    public BigDecimal getGrossWeightKg() 
    {
        return grossWeightKg;
    }
    public void setNetWeightKg(BigDecimal netWeightKg) 
    {
        this.netWeightKg = netWeightKg;
    }

    public BigDecimal getNetWeightKg() 
    {
        return netWeightKg;
    }
    public void setGrossWeightP(BigDecimal grossWeightP) 
    {
        this.grossWeightP = grossWeightP;
    }

    public BigDecimal getGrossWeightP() 
    {
        return grossWeightP;
    }
    public void setNetWeightP(BigDecimal netWeightP) 
    {
        this.netWeightP = netWeightP;
    }

    public BigDecimal getNetWeightP() 
    {
        return netWeightP;
    }
    public void setNetWeightPerDozen(BigDecimal netWeightPerDozen) 
    {
        this.netWeightPerDozen = netWeightPerDozen;
    }

    public BigDecimal getNetWeightPerDozen() 
    {
        return netWeightPerDozen;
    }
    public void setMixedLoad(String mixedLoad) 
    {
        this.mixedLoad = mixedLoad;
    }

    public String getMixedLoad() 
    {
        return mixedLoad;
    }
    public void setColorPicture(String colorPicture) 
    {
        this.colorPicture = colorPicture;
    }

    public String getColorPicture() 
    {
        return colorPicture;
    }
    public void setRemark1(String remark1) 
    {
        this.remark1 = remark1;
    }

    public String getRemark1() 
    {
        return remark1;
    }
    public void setRemark2(String remark2) 
    {
        this.remark2 = remark2;
    }

    public String getRemark2() 
    {
        return remark2;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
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

    public List<PackagingMaterial> getPackagingMaterialList()
    {
        return packagingMaterialList;
    }

    public void setPackagingMaterialList(List<PackagingMaterial> packagingMaterialList)
    {
        this.packagingMaterialList = packagingMaterialList;
    }

    public String getMaterialComposition() {
        return materialComposition;
    }

    public void setMaterialComposition(String materialComposition) {
        this.materialComposition = materialComposition;
    }

    public List<SizeBookRoute> getBomRouteList() {
        return bomRouteList;
    }

    public void setBomRouteList(List<SizeBookRoute> bomRouteList) {
        this.bomRouteList = bomRouteList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("materialMasterId", getMaterialMasterId())
            .append("productNo", getProductNo())
            .append("foreignConfigurationId", getForeignConfigurationId())
            .append("foreignCode", getForeignCode())
            .append("foreignName", getForeignName())
            .append("foreignEnglishName", getForeignEnglishName())
            .append("customerId", getCustomerId())
            .append("customerCode", getCustomerCode())
            .append("customerChineseName", getCustomerChineseName())
            .append("specialPackaging", getSpecialPackaging())
            .append("sequenceNumber", getSequenceNumber())
            .append("innerBoxLength", getInnerBoxLength())
            .append("innerBoxWidth", getInnerBoxWidth())
            .append("innerBoxHeight", getInnerBoxHeight())
            .append("innerBoxBranches", getInnerBoxBranches())
            .append("boxesPerInnerBox", getBoxesPerInnerBox())
            .append("innerBoxPaperQualityGround", getInnerBoxPaperQualityGround())
            .append("innerBoxPaperQualityTop", getInnerBoxPaperQualityTop())
            .append("innerBoxHasOuterBox", getInnerBoxHasOuterBox())
            .append("isInnerBox", getIsInnerBox())
            .append("innerBoxRemark", getInnerBoxRemark())
            .append("outerBoxLength", getOuterBoxLength())
            .append("outerBoxWidth", getOuterBoxWidth())
            .append("outerBoxHeight", getOuterBoxHeight())
            .append("outerBoxPaperQuality", getOuterBoxPaperQuality())
            .append("outerBoxBranches", getOuterBoxBranches())
            .append("outerBoxRemark", getOuterBoxRemark())
            .append("lengthUnit", getLengthUnit())
            .append("cubicFeet", getCubicFeet())
            .append("grossWeightKg", getGrossWeightKg())
            .append("netWeightKg", getNetWeightKg())
            .append("grossWeightP", getGrossWeightP())
            .append("netWeightP", getNetWeightP())
            .append("netWeightPerDozen", getNetWeightPerDozen())
            .append("mixedLoad", getMixedLoad())
            .append("colorPicture", getColorPicture())
            .append("remark", getRemark())
            .append("remark1", getRemark1())
            .append("remark2", getRemark2())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .append("packagingMaterialList", getPackagingMaterialList())
            .toString();
    }
}

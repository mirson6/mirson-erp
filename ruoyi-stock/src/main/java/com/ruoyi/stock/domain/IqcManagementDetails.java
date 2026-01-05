package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * IQC管理明细对象 iqc_management_details
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
public class IqcManagementDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** IQC管理表ID */
    private Long iqcManagementId;

    /** IQC单据号 */
    @Excel(name = "IQC单据号")
    private String iqcNumber;

    /** 物料ID */
    private Long materialId;

    /**
     * 物料类别
     */
    private String materialCategory;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 采购数量 */
    @Excel(name = "采购数量")
    private BigDecimal purchaseQuantity;

    /** 送检数 */
    @Excel(name = "送检数")
    private BigDecimal inspectionQuantity;

    /** 良品数 */
    @Excel(name = "良品数")
    private BigDecimal goodQuantity;

    /** 次品数 */
    @Excel(name = "次品数")
    private BigDecimal defectiveQuantity;

    /** 次品原因 */
    @Excel(name = "次品原因")
    private String defectReason;

    /** 良品率 */
    @Excel(name = "良品率")
    private BigDecimal yieldRate;

    /** 回厂数量 */
    @Excel(name = "回厂数量")
    private BigDecimal returnFactoryQuantity;

    /** 单重 */
    @Excel(name = "单重")
    private BigDecimal singleWeight;


    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 采购备注 */
    @Excel(name = "采购备注")
    private String purchaseRemarks;

    /** 录入人 */
    @Excel(name = "录入人")
    private String entryPerson;

    /** 录入日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "录入日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date entryDate;

    /** 次品原因数据信息 */
    private String defectReasonList;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 创建人 */
    private String creator;

    /** 创建时间 */
    private Date creationTime;

    /** 修改人 */
    private String modifier;

    /** 修改时间 */
    private Date modificationTime;

    /** 质检颜色(打印) */
    private String qualityColor;

    /** 质检大小(打印) */
    private String qualitySize;

    /** 质检尺寸(打印) */
    private String qualityInch;

    /** 质检气味(打印) */
    private String qualitySmell;

    /** 质检稀稠度(打印) */
    private String qualityConsistency;

    /** 质检铁线切口(打印) */
    private String qualityIron;

    public BigDecimal getReturnFactoryQuantity() {
        return returnFactoryQuantity;
    }

    public void setReturnFactoryQuantity(BigDecimal returnFactoryQuantity) {
        this.returnFactoryQuantity = returnFactoryQuantity;
    }

    public BigDecimal getSingleWeight() {
        return singleWeight;
    }

    public void setSingleWeight(BigDecimal singleWeight) {
        this.singleWeight = singleWeight;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setIqcManagementId(Long iqcManagementId) 
    {
        this.iqcManagementId = iqcManagementId;
    }

    public Long getIqcManagementId() 
    {
        return iqcManagementId;
    }
    public void setIqcNumber(String iqcNumber) 
    {
        this.iqcNumber = iqcNumber;
    }

    public String getIqcNumber() 
    {
        return iqcNumber;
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
    public void setPurchaseQuantity(BigDecimal purchaseQuantity) 
    {
        this.purchaseQuantity = purchaseQuantity;
    }

    public BigDecimal getPurchaseQuantity() 
    {
        return purchaseQuantity;
    }
    public void setInspectionQuantity(BigDecimal inspectionQuantity) 
    {
        this.inspectionQuantity = inspectionQuantity;
    }

    public BigDecimal getInspectionQuantity() 
    {
        return inspectionQuantity;
    }
    public void setGoodQuantity(BigDecimal goodQuantity) 
    {
        this.goodQuantity = goodQuantity;
    }

    public BigDecimal getGoodQuantity() 
    {
        return goodQuantity;
    }
    public void setDefectiveQuantity(BigDecimal defectiveQuantity) 
    {
        this.defectiveQuantity = defectiveQuantity;
    }

    public BigDecimal getDefectiveQuantity() 
    {
        return defectiveQuantity;
    }
    public void setDefectReason(String defectReason) 
    {
        this.defectReason = defectReason;
    }

    public String getDefectReason() 
    {
        return defectReason;
    }
    public void setYieldRate(BigDecimal yieldRate) 
    {
        this.yieldRate = yieldRate;
    }

    public String getDefectReasonList() {
        return defectReasonList;
    }

    public void setDefectReasonList(String defectReasonList) {
        this.defectReasonList = defectReasonList;
    }

    public BigDecimal getYieldRate()
    {
        return yieldRate;
    }
    public void setDeliveryDate(Date deliveryDate) 
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate() 
    {
        return deliveryDate;
    }
    public void setPurchaseRemarks(String purchaseRemarks) 
    {
        this.purchaseRemarks = purchaseRemarks;
    }

    public String getPurchaseRemarks() 
    {
        return purchaseRemarks;
    }
    public void setEntryPerson(String entryPerson) 
    {
        this.entryPerson = entryPerson;
    }

    public String getEntryPerson() 
    {
        return entryPerson;
    }
    public void setEntryDate(Date entryDate) 
    {
        this.entryDate = entryDate;
    }

    public Date getEntryDate() 
    {
        return entryDate;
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

    public String getMaterialCategory() {
        return materialCategory;
    }

    public void setMaterialCategory(String materialCategory) {
        this.materialCategory = materialCategory;
    }


    public String getQualityColor() {
        return qualityColor;
    }

    public void setQualityColor(String qualityColor) {
        this.qualityColor = qualityColor;
    }

    public String getQualitySize() {
        return qualitySize;
    }

    public void setQualitySize(String qualitySize) {
        this.qualitySize = qualitySize;
    }

    public String getQualityInch() {
        return qualityInch;
    }

    public void setQualityInch(String qualityInch) {
        this.qualityInch = qualityInch;
    }

    public String getQualitySmell() {
        return qualitySmell;
    }

    public void setQualitySmell(String qualitySmell) {
        this.qualitySmell = qualitySmell;
    }

    public String getQualityConsistency() {
        return qualityConsistency;
    }

    public void setQualityConsistency(String qualityConsistency) {
        this.qualityConsistency = qualityConsistency;
    }

    public String getQualityIron() {
        return qualityIron;
    }

    public void setQualityIron(String qualityIron) {
        this.qualityIron = qualityIron;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("iqcManagementId", getIqcManagementId())
            .append("iqcNumber", getIqcNumber())
            .append("materialId", getMaterialId())
            .append("materialType", getMaterialType())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("purchaseQuantity", getPurchaseQuantity())
            .append("inspectionQuantity", getInspectionQuantity())
            .append("goodQuantity", getGoodQuantity())
            .append("defectiveQuantity", getDefectiveQuantity())
            .append("defectReason", getDefectReason())
            .append("yieldRate", getYieldRate())
            .append("deliveryDate", getDeliveryDate())
            .append("purchaseRemarks", getPurchaseRemarks())
            .append("entryPerson", getEntryPerson())
            .append("entryDate", getEntryDate())
            .append("remarks", getRemarks())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 样品信息对象 sample_info
 * 
 * @author admin
 * @date 2023-12-04
 */
public class SampleInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNo;

    /** 审批单号 */
    @Excel(name = "审批单号")
    private String approvalNumber;


    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;


    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    /** 毛重 */
    @Excel(name = "毛重")
    private BigDecimal grossWeight;

    /** 净重 */
    @Excel(name = "净重")
    private BigDecimal netWeight;

    /** 重量单位ID */
    @Excel(name = "重量单位ID")
    private Long weightUnitId;

    /** 重量单位 */
    @Excel(name = "重量单位")
    private String weightUnit;

    /** 旧物料编号 */
    @Excel(name = "旧物料编号")
    private String oldMaterialNumber;

    /** 产品色号 */
    @Excel(name = "产品色号")
    private String productColorNumber;

    /** 附加描述 */
    @Excel(name = "附加描述")
    private String additionalDescription;

    /** 基本单位ID */
    @Excel(name = "基本单位ID")
    private Long basicUnitId;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 生产单位ID */
    @Excel(name = "生产单位ID")
    private Long productionUnitId;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 生产部门 */
    @Excel(name = "生产部门")
    private String productionDepartment;

    /** 前期部门资料完成日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "前期部门资料完成日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date earlyDepartmentDataCompleteDate;

    /** 后期部门资料完成日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "后期部门资料完成日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lateDepartmentDataCompleteDate;

    /** 是否开单 */
    @Excel(name = "是否开单")
    private Integer billing;

    /** 是否转仓 */
    @Excel(name = "是否转仓")
    private Integer transfer;

    /** 物料默认仓库ID */
    @Excel(name = "物料默认仓库ID")
    private Long defaultWarehouseId;

    /** 物料默认仓库 */
    @Excel(name = "物料默认仓库")
    private String defaultWarehouse;

    /** 使用状态 */
    @Excel(name = "使用状态")
    private String usageStatus;

    /** MRMID */
    @Excel(name = "MRMID")
    private Long mrmid;

    /** 物料运作模式 */
    @Excel(name = "物料运作模式")
    private String materialOperationMode;

    /** 物料类别ID */
    @Excel(name = "物料类别ID")
    private Long materialCategoryId;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 物料子类别ID */
    @Excel(name = "物料子类别ID")
    private Long materialSubcategoryId;

    /** 物料子类别 */
    @Excel(name = "物料子类别")
    private String materialSubcategory;

    /** 物料组ID */
    @Excel(name = "物料组ID")
    private Long materialGroupId;

    /** 物料组 */
    @Excel(name = "物料组")
    private String materialGroup;

    /** MRP控制 */
    @Excel(name = "MRP控制")
    private String mrpControl;

    /** 批量 */
    @Excel(name = "批量")
    private String batchNumber;

    /** 特殊处理 */
    @Excel(name = "特殊处理")
    private String specialTreatment;

    /** 自制生产时间 */
    @Excel(name = "自制生产时间")
    private Date selfProductionTime;

    /** 计划交货时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划交货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date plannedDeliveryTime;

    /** 报关物料分类ID */
    @Excel(name = "报关物料分类ID")
    private Long customsMaterialClassificationId;

    /** 报关物料分类 */
    @Excel(name = "报关物料分类")
    private String customsMaterialClassification;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 产品图片路径 */
    @Excel(name = "产品图片路径")
    private String productImagePath;

    /** 体积 */
    @Excel(name = "体积")
    private BigDecimal volume;

    /** 体积单位ID */
    @Excel(name = "体积单位ID")
    private Long volumeUnitId;

    /** 体积单位 */
    @Excel(name = "体积单位")
    private String volumeUnit;

    /** 长 */
    @Excel(name = "长")
    private BigDecimal length;

    /** 宽 */
    @Excel(name = "宽")
    private BigDecimal width;

    /** 高 */
    @Excel(name = "高")
    private BigDecimal height;

    /** 长度单位ID */
    @Excel(name = "长度单位ID")
    private Long lengthUnitId;

    /** 长度单位 */
    @Excel(name = "长度单位")
    private String lengthUnit;

    /** 半径 */
    @Excel(name = "半径")
    private BigDecimal radius;

    /** 半径单位ID */
    @Excel(name = "半径单位ID")
    private Long radiusUnitId;

    /** 半径单位 */
    @Excel(name = "半径单位")
    private String radiusUnit;

    /** 预估总成本 */
    @Excel(name = "预估总成本")
    private BigDecimal estimatedTotalCost;

    /** 销售单价 */
    @Excel(name = "销售单价")
    private BigDecimal salesPrice;

    /** 销售单位 */
    @Excel(name = "销售单位")
    private String salesUnit;

    /** 折扣 */
    @Excel(name = "折扣")
    private BigDecimal discount;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String billStatus;

    /** 开单状态 */
    @Excel(name = "开单状态")
    private String billingStatus;

    /** 附件地址 */
    @Excel(name = "附件地址")
    private String attachmentUrl;

    /** 审核 */
    @Excel(name = "审核")
    private Integer approval;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 行号 */
    @Excel(name = "行号")
    private Long lineNumber;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductNo(String productNo) 
    {
        this.productNo = productNo;
    }

    public String getProductNo() 
    {
        return productNo;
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
    public void setEnglishDescription(String englishDescription) 
    {
        this.englishDescription = englishDescription;
    }

    public String getEnglishDescription() 
    {
        return englishDescription;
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

    public String getProductionDepartment() {
        return productionDepartment;
    }

    public void setProductionDepartment(String productionDepartment) {
        this.productionDepartment = productionDepartment;
    }

    public BigDecimal getNetWeight()
    {
        return netWeight;
    }
    public void setWeightUnitId(Long weightUnitId) 
    {
        this.weightUnitId = weightUnitId;
    }

    public Long getWeightUnitId() 
    {
        return weightUnitId;
    }
    public void setWeightUnit(String weightUnit) 
    {
        this.weightUnit = weightUnit;
    }

    public String getWeightUnit() 
    {
        return weightUnit;
    }
    public void setOldMaterialNumber(String oldMaterialNumber) 
    {
        this.oldMaterialNumber = oldMaterialNumber;
    }

    public String getOldMaterialNumber() 
    {
        return oldMaterialNumber;
    }
    public void setProductColorNumber(String productColorNumber) 
    {
        this.productColorNumber = productColorNumber;
    }

    public String getProductColorNumber() 
    {
        return productColorNumber;
    }
    public void setAdditionalDescription(String additionalDescription) 
    {
        this.additionalDescription = additionalDescription;
    }

    public String getBillingStatus() {
        return billingStatus;
    }

    public void setBillingStatus(String billingStatus) {
        this.billingStatus = billingStatus;
    }

    public String getAdditionalDescription()
    {
        return additionalDescription;
    }
    public void setBasicUnitId(Long basicUnitId) 
    {
        this.basicUnitId = basicUnitId;
    }

    public Long getBasicUnitId() 
    {
        return basicUnitId;
    }
    public void setBasicUnit(String basicUnit) 
    {
        this.basicUnit = basicUnit;
    }

    public String getBasicUnit() 
    {
        return basicUnit;
    }
    public void setProductionUnitId(Long productionUnitId) 
    {
        this.productionUnitId = productionUnitId;
    }

    public Long getProductionUnitId() 
    {
        return productionUnitId;
    }
    public void setProductionUnit(String productionUnit) 
    {
        this.productionUnit = productionUnit;
    }

    public String getProductionUnit() 
    {
        return productionUnit;
    }
    public void setEarlyDepartmentDataCompleteDate(Date earlyDepartmentDataCompleteDate) 
    {
        this.earlyDepartmentDataCompleteDate = earlyDepartmentDataCompleteDate;
    }

    public Date getEarlyDepartmentDataCompleteDate() 
    {
        return earlyDepartmentDataCompleteDate;
    }
    public void setLateDepartmentDataCompleteDate(Date lateDepartmentDataCompleteDate) 
    {
        this.lateDepartmentDataCompleteDate = lateDepartmentDataCompleteDate;
    }

    public Date getLateDepartmentDataCompleteDate() 
    {
        return lateDepartmentDataCompleteDate;
    }
    public void setBilling(Integer billing) 
    {
        this.billing = billing;
    }

    public Integer getBilling() 
    {
        return billing;
    }
    public void setTransfer(Integer transfer) 
    {
        this.transfer = transfer;
    }

    public Integer getTransfer() 
    {
        return transfer;
    }
    public void setDefaultWarehouseId(Long defaultWarehouseId) 
    {
        this.defaultWarehouseId = defaultWarehouseId;
    }

    public Long getDefaultWarehouseId() 
    {
        return defaultWarehouseId;
    }
    public void setDefaultWarehouse(String defaultWarehouse) 
    {
        this.defaultWarehouse = defaultWarehouse;
    }

    public String getDefaultWarehouse() 
    {
        return defaultWarehouse;
    }
    public void setUsageStatus(String usageStatus) 
    {
        this.usageStatus = usageStatus;
    }

    public String getUsageStatus() 
    {
        return usageStatus;
    }
    public void setMrmid(Long mrmid) 
    {
        this.mrmid = mrmid;
    }

    public Long getMrmid() 
    {
        return mrmid;
    }
    public void setMaterialOperationMode(String materialOperationMode) 
    {
        this.materialOperationMode = materialOperationMode;
    }

    public String getMaterialOperationMode() 
    {
        return materialOperationMode;
    }
    public void setMaterialCategoryId(Long materialCategoryId) 
    {
        this.materialCategoryId = materialCategoryId;
    }

    public Long getMaterialCategoryId() 
    {
        return materialCategoryId;
    }
    public void setMaterialCategory(String materialCategory) 
    {
        this.materialCategory = materialCategory;
    }

    public String getMaterialCategory() 
    {
        return materialCategory;
    }
    public void setMaterialSubcategoryId(Long materialSubcategoryId) 
    {
        this.materialSubcategoryId = materialSubcategoryId;
    }

    public String getSalesUnit() {
        return salesUnit;
    }

    public void setSalesUnit(String salesUnit) {
        this.salesUnit = salesUnit;
    }

    public Long getMaterialSubcategoryId()
    {
        return materialSubcategoryId;
    }
    public void setMaterialSubcategory(String materialSubcategory)
    {
        this.materialSubcategory = materialSubcategory;
    }

    public String getMaterialSubcategory() 
    {
        return materialSubcategory;
    }
    public void setMaterialGroupId(Long materialGroupId) 
    {
        this.materialGroupId = materialGroupId;
    }

    public Long getMaterialGroupId() 
    {
        return materialGroupId;
    }
    public void setMaterialGroup(String materialGroup) 
    {
        this.materialGroup = materialGroup;
    }

    public String getMaterialGroup() 
    {
        return materialGroup;
    }
    public void setMrpControl(String mrpControl) 
    {
        this.mrpControl = mrpControl;
    }

    public String getMrpControl() 
    {
        return mrpControl;
    }
    public void setBatchNumber(String batchNumber) 
    {
        this.batchNumber = batchNumber;
    }

    public String getBatchNumber() 
    {
        return batchNumber;
    }
    public void setSpecialTreatment(String specialTreatment) 
    {
        this.specialTreatment = specialTreatment;
    }

    public String getSpecialTreatment() 
    {
        return specialTreatment;
    }

    public Date getSelfProductionTime() {
        return selfProductionTime;
    }

    public void setSelfProductionTime(Date selfProductionTime) {
        this.selfProductionTime = selfProductionTime;
    }

    public void setPlannedDeliveryTime(Date plannedDeliveryTime)
    {
        this.plannedDeliveryTime = plannedDeliveryTime;
    }

    public Date getPlannedDeliveryTime() 
    {
        return plannedDeliveryTime;
    }
    public void setCustomsMaterialClassificationId(Long customsMaterialClassificationId) 
    {
        this.customsMaterialClassificationId = customsMaterialClassificationId;
    }

    public Long getCustomsMaterialClassificationId() 
    {
        return customsMaterialClassificationId;
    }
    public void setCustomsMaterialClassification(String customsMaterialClassification) 
    {
        this.customsMaterialClassification = customsMaterialClassification;
    }

    public String getCustomsMaterialClassification() 
    {
        return customsMaterialClassification;
    }
    public void setBranchFactory(String branchFactory) 
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory() 
    {
        return branchFactory;
    }
    public void setProductImagePath(String productImagePath) 
    {
        this.productImagePath = productImagePath;
    }

    public String getProductImagePath() 
    {
        return productImagePath;
    }
    public void setVolume(BigDecimal volume) 
    {
        this.volume = volume;
    }

    public BigDecimal getVolume() 
    {
        return volume;
    }
    public void setVolumeUnitId(Long volumeUnitId) 
    {
        this.volumeUnitId = volumeUnitId;
    }

    public Long getVolumeUnitId() 
    {
        return volumeUnitId;
    }
    public void setVolumeUnit(String volumeUnit) 
    {
        this.volumeUnit = volumeUnit;
    }

    public String getVolumeUnit() 
    {
        return volumeUnit;
    }
    public void setLength(BigDecimal length) 
    {
        this.length = length;
    }

    public BigDecimal getLength() 
    {
        return length;
    }
    public void setWidth(BigDecimal width) 
    {
        this.width = width;
    }

    public BigDecimal getWidth() 
    {
        return width;
    }
    public void setHeight(BigDecimal height) 
    {
        this.height = height;
    }

    public BigDecimal getHeight() 
    {
        return height;
    }
    public void setLengthUnitId(Long lengthUnitId) 
    {
        this.lengthUnitId = lengthUnitId;
    }

    public Long getLengthUnitId() 
    {
        return lengthUnitId;
    }
    public void setLengthUnit(String lengthUnit) 
    {
        this.lengthUnit = lengthUnit;
    }

    public String getLengthUnit() 
    {
        return lengthUnit;
    }
    public void setRadius(BigDecimal radius) 
    {
        this.radius = radius;
    }

    public BigDecimal getRadius() 
    {
        return radius;
    }
    public void setRadiusUnitId(Long radiusUnitId) 
    {
        this.radiusUnitId = radiusUnitId;
    }

    public Long getRadiusUnitId() 
    {
        return radiusUnitId;
    }
    public void setRadiusUnit(String radiusUnit) 
    {
        this.radiusUnit = radiusUnit;
    }

    public String getRadiusUnit() 
    {
        return radiusUnit;
    }
    public void setEstimatedTotalCost(BigDecimal estimatedTotalCost) 
    {
        this.estimatedTotalCost = estimatedTotalCost;
    }

    public BigDecimal getEstimatedTotalCost() 
    {
        return estimatedTotalCost;
    }
    public void setSalesPrice(BigDecimal salesPrice) 
    {
        this.salesPrice = salesPrice;
    }

    public BigDecimal getSalesPrice() 
    {
        return salesPrice;
    }
    public void setDiscount(BigDecimal discount) 
    {
        this.discount = discount;
    }

    public BigDecimal getDiscount() 
    {
        return discount;
    }

    public String getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
    }

    public void setAttachmentUrl(String attachmentUrl)
    {
        this.attachmentUrl = attachmentUrl;
    }

    public String getAttachmentUrl() 
    {
        return attachmentUrl;
    }
    public void setApproval(Integer approval) 
    {
        this.approval = approval;
    }

    public Integer getApproval() 
    {
        return approval;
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
    public void setLineNumber(Long lineNumber) 
    {
        this.lineNumber = lineNumber;
    }

    public Long getLineNumber() 
    {
        return lineNumber;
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

    @Override
    public String getApprovalNumber() {
        return approvalNumber;
    }

    @Override
    public void setApprovalNumber(String approvalNumber) {
        this.approvalNumber = approvalNumber;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productNo", getProductNo())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("englishDescription", getEnglishDescription())
            .append("grossWeight", getGrossWeight())
            .append("netWeight", getNetWeight())
            .append("weightUnitId", getWeightUnitId())
            .append("weightUnit", getWeightUnit())
            .append("oldMaterialNumber", getOldMaterialNumber())
            .append("productColorNumber", getProductColorNumber())
            .append("additionalDescription", getAdditionalDescription())
            .append("basicUnitId", getBasicUnitId())
            .append("basicUnit", getBasicUnit())
            .append("productionUnitId", getProductionUnitId())
            .append("productionUnit", getProductionUnit())
            .append("earlyDepartmentDataCompleteDate", getEarlyDepartmentDataCompleteDate())
            .append("lateDepartmentDataCompleteDate", getLateDepartmentDataCompleteDate())
            .append("billing", getBilling())
            .append("transfer", getTransfer())
            .append("defaultWarehouseId", getDefaultWarehouseId())
            .append("defaultWarehouse", getDefaultWarehouse())
            .append("usageStatus", getUsageStatus())
            .append("mrmid", getMrmid())
            .append("materialOperationMode", getMaterialOperationMode())
            .append("materialCategoryId", getMaterialCategoryId())
            .append("materialCategory", getMaterialCategory())
            .append("materialSubcategoryId", getMaterialSubcategoryId())
            .append("materialSubcategory", getMaterialSubcategory())
            .append("materialGroupId", getMaterialGroupId())
            .append("materialGroup", getMaterialGroup())
            .append("mrpControl", getMrpControl())
            .append("batchNumber", getBatchNumber())
            .append("specialTreatment", getSpecialTreatment())
            .append("selfProductionTime", getSelfProductionTime())
            .append("plannedDeliveryTime", getPlannedDeliveryTime())
            .append("customsMaterialClassificationId", getCustomsMaterialClassificationId())
            .append("customsMaterialClassification", getCustomsMaterialClassification())
            .append("branchFactory", getBranchFactory())
            .append("productImagePath", getProductImagePath())
            .append("volume", getVolume())
            .append("volumeUnitId", getVolumeUnitId())
            .append("volumeUnit", getVolumeUnit())
            .append("length", getLength())
            .append("width", getWidth())
            .append("height", getHeight())
            .append("lengthUnitId", getLengthUnitId())
            .append("lengthUnit", getLengthUnit())
            .append("radius", getRadius())
            .append("radiusUnitId", getRadiusUnitId())
            .append("radiusUnit", getRadiusUnit())
            .append("estimatedTotalCost", getEstimatedTotalCost())
            .append("salesPrice", getSalesPrice())
            .append("discount", getDiscount())
            .append("billStatus", getBillStatus())
            .append("attachmentUrl", getAttachmentUrl())
            .append("approval", getApproval())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("lineNumber", getLineNumber())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

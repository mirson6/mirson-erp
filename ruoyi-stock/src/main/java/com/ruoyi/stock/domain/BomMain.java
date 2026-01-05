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
 * BOM表物料管理对象 bom_main
 * 
 * @author ruoyi
 * @date 2024-01-15
 */
public class BomMain extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "物料主键")
    private Long id;

    /** 销售货号ID */
    private Long salesId;

    /** 销售货号 */
    private String salesNumber;

    /** 产品类型 **/
    private String productCategory;

    /** 客户货号 */
    @Excel(name = "客户货号")
    private String customerItemNumber;

    /** 客户颜色 */
    @Excel(name = "客户颜色")
    private String customerColor;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 外箱枝数 */
    @Excel(name = "外箱枝数")
    private Long outerBoxBranches;

    /** 每箱内盒数 */
    @Excel(name = "每箱内盒数")
    private Long boxesPerInnerBox;

    /** 内盒枝数 */
    @Excel(name = "内盒枝数")
    private Long innerBoxBranches;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 子物料ID */
    @Excel(name = "子物料ID")
    private Long subMaterialId;

    /** 子物料编码 */
    @Excel(name = "子物料编码")
    private String subMaterialCode;

    /** 子物料类别 */
    @Excel(name = "子物料类别")
    private String subMaterialCategory;

    /** 组件名称 */
    private String componentName;

    /** 重量单位ID */
    @Excel(name = "重量单位ID")
    private Long weightUnitId;

    /** 重量单位 */
    @Excel(name = "重量单位")
    private String weightUnit;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 英文描述 */
    @Excel(name = "英文描述")
    private String englishDescription;

    @Excel(name = "标签说明")
    private String labelInstructions;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** BOM表类型(ALL:全部，PACK: 包装BOM，SEMI：半成品, FINISHED: 成品) */
    @Excel(name = "BOM表类型")
    private String bomTableType;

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

    /** 采购单位ID */
    @Excel(name = "采购单位ID")
    private Long purchaseUnitId;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 组件单位ID */
    @Excel(name = "组件单位ID")
    private Long componentUnitId;

    /** 组件单位 */
    @Excel(name = "组件单位")
    private String componentUnit;

    /** 发货单位ID */
    @Excel(name = "发货单位ID")
    private Long deliveryUnitId;

    /** 发货单位 */
    @Excel(name = "发货单位")
    private String deliveryUnit;

    /** 长度单位ID */
    @Excel(name = "长度单位ID")
    private Long lengthUnitId;

    /** 长度单位 */
    @Excel(name = "长度单位")
    private String lengthUnit;

    /** K3编码 */
    @Excel(name = "K3编码")
    private String k3Code;

    /** 长 */
    @Excel(name = "长")
    private BigDecimal length;

    /** 宽 */
    @Excel(name = "宽")
    private BigDecimal width;

    /** 高 */
    @Excel(name = "高")
    private BigDecimal height;

    /** 尺码ID */
    @Excel(name = "尺码簿ID")
    private Long sizeBookId;

    /** 尺码序号 */
    @Excel(name = "尺码序号")
    private String sizeSequence;

    /** 立方尺 */
    private BigDecimal cubicFeet;

    /** 产品色号 */
    @Excel(name = "色号")
    private String productColorNumber;

    /** 颜色 */
    @Excel(name = "颜色")
    private String salesColor;

    /** 双色 */
    @Excel(name = "单双色")
    private String doubleColor;

    /** 基础数量 */
    @Excel(name = "基础数量")
    private BigDecimal baseQuantity;

    /** 库存数量 */
    private BigDecimal inventoryQuantity;

    /** 转换数量 */
    @Excel(name = "转换数量")
    private BigDecimal conversionQuantity;

    /** 旧物料编码 */
    @Excel(name = "旧物料编码")
    private String oldMaterialCode;

    /** 模号 */
    @Excel(name = "工模号")
    private String moldNo;

    /** 旧模号 */
    @Excel(name = "旧模号")
    private String oldMoldNo;

    /** 分厂名称 */
    @Excel(name = "分厂名称")
    private String factoryName;

    /** 附件地址 */
    @Excel(name = "附件地址")
    private String attachmentUrl;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String billStatus;

    /** 单据生成来源标识 */
    @Excel(name = "单据生成来源标识")
    private String sourceFrom;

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
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    /** 转换率 */
    @Excel(name = "转换率")
    private String conversionRate;

    /** 转换单位 */
    @Excel(name = "转换单位")
    private String conversionUnit;

    /** 物料动作模式 */
    @Excel(name = "物料动作模式")
    private String materialActionMode;

    /** 使用状态 */
    @Excel(name = "使用状态")
    private String useStatus;

    /** BOM明细信息 */
    private List<BomDetail> bomDetailList;

    @Excel(name = "货号编码")
    private String productCode;             // 货号编码
    @Excel(name = "毛重")
    private BigDecimal grossWeight;          // 毛重
    @Excel(name = "净重")
    private BigDecimal netWeight;            // 净重
    @Excel(name = "体积单位")
    private String volumeUnit;               // 体积单位
    @Excel(name = "体积")
    private BigDecimal volume;                // 体积
    @Excel(name = "开单")
    private String billing;                  // 开单
    @Excel(name = "成品编码")
    private String finishedProductCode;      // 成品编码
    @Excel(name = "旧货号编码")
    private String oldProductCode;           // 旧货号编码
    @Excel(name = "旧物料名称")
    private String oldMaterialName;          // 旧物料名称
    @Excel(name="布料编码")
    private String fabricCode;               // 布料编码
    @Excel(name = "布料描述")
    private String fabricDescription;         // 布料描述
    @Excel(name = "组件色号")
    private String componentColorNumber;     // 组件色号
    @Excel(name = "色方编码")
    private String colorNumberCode;          // 色方编码
    @Excel(name = "色方描述")
    private String colorNumberDescription;   // 色方描述
    @Excel(name = "内盒长")
    private BigDecimal innerBoxLength;       // 内盒长
    @Excel(name = "内盒宽")
    private BigDecimal innerBoxWidth;         // 内盒宽
    @Excel(name = "内盒高")
    private BigDecimal innerBoxHeight;        // 内盒高
    @Excel(name = "外箱长")
    private BigDecimal outerBoxLength;       // 外箱长
    @Excel(name = "外箱宽")
    private BigDecimal outerBoxWidth;        // 外箱宽
    @Excel(name = "外箱高")
    private BigDecimal outerBoxHeight;       // 外箱高

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remark;

    /**
     * BOM工序信息
     */
    private List<BomOperationRoute> bomRouteList;

    // 工模编号
    private String moldCode;

    public String getLabelInstructions() {
        return labelInstructions;
    }

    public void setLabelInstructions(String labelInstructions) {
        this.labelInstructions = labelInstructions;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public BigDecimal getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(BigDecimal grossWeight) {
        this.grossWeight = grossWeight;
    }

    public BigDecimal getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(BigDecimal netWeight) {
        this.netWeight = netWeight;
    }

    public String getVolumeUnit() {
        return volumeUnit;
    }

    public void setVolumeUnit(String volumeUnit) {
        this.volumeUnit = volumeUnit;
    }

    public BigDecimal getVolume() {
        return volume;
    }

    public void setVolume(BigDecimal volume) {
        this.volume = volume;
    }

    public String getBilling() {
        return billing;
    }

    public void setBilling(String billing) {
        this.billing = billing;
    }

    public String getFinishedProductCode() {
        return finishedProductCode;
    }

    public void setFinishedProductCode(String finishedProductCode) {
        this.finishedProductCode = finishedProductCode;
    }

    public String getOldProductCode() {
        return oldProductCode;
    }

    public void setOldProductCode(String oldProductCode) {
        this.oldProductCode = oldProductCode;
    }

    public String getOldMaterialName() {
        return oldMaterialName;
    }

    public void setOldMaterialName(String oldMaterialName) {
        this.oldMaterialName = oldMaterialName;
    }

    public String getFabricCode() {
        return fabricCode;
    }

    public void setFabricCode(String fabricCode) {
        this.fabricCode = fabricCode;
    }

    public String getFabricDescription() {
        return fabricDescription;
    }

    public void setFabricDescription(String fabricDescription) {
        this.fabricDescription = fabricDescription;
    }

    public String getComponentColorNumber() {
        return componentColorNumber;
    }

    public void setComponentColorNumber(String componentColorNumber) {
        this.componentColorNumber = componentColorNumber;
    }

    public String getColorNumberCode() {
        return colorNumberCode;
    }

    public void setColorNumberCode(String colorNumberCode) {
        this.colorNumberCode = colorNumberCode;
    }

    public String getColorNumberDescription() {
        return colorNumberDescription;
    }

    public void setColorNumberDescription(String colorNumberDescription) {
        this.colorNumberDescription = colorNumberDescription;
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

    public BigDecimal getInnerBoxLength() {
        return innerBoxLength;
    }

    public void setInnerBoxLength(BigDecimal innerBoxLength) {
        this.innerBoxLength = innerBoxLength;
    }

    public BigDecimal getInnerBoxWidth() {
        return innerBoxWidth;
    }

    public void setInnerBoxWidth(BigDecimal innerBoxWidth) {
        this.innerBoxWidth = innerBoxWidth;
    }

    public BigDecimal getInnerBoxHeight() {
        return innerBoxHeight;
    }

    public void setInnerBoxHeight(BigDecimal innerBoxHeight) {
        this.innerBoxHeight = innerBoxHeight;
    }

    public BigDecimal getOuterBoxLength() {
        return outerBoxLength;
    }

    public void setOuterBoxLength(BigDecimal outerBoxLength) {
        this.outerBoxLength = outerBoxLength;
    }

    public BigDecimal getOuterBoxWidth() {
        return outerBoxWidth;
    }

    public void setOuterBoxWidth(BigDecimal outerBoxWidth) {
        this.outerBoxWidth = outerBoxWidth;
    }

    public BigDecimal getOuterBoxHeight() {
        return outerBoxHeight;
    }

    public void setOuterBoxHeight(BigDecimal outerBoxHeight) {
        this.outerBoxHeight = outerBoxHeight;
    }

    public String getSourceFrom() {
        return sourceFrom;
    }

    public void setSourceFrom(String sourceFrom) {
        this.sourceFrom = sourceFrom;
    }

    public Long getWeightUnitId() {
        return weightUnitId;
    }

    public void setWeightUnitId(Long weightUnitId) {
        this.weightUnitId = weightUnitId;
    }

    public String getWeightUnit() {
        return weightUnit;
    }

    public void setWeightUnit(String weightUnit) {
        this.weightUnit = weightUnit;
    }

    public String getSalesNumber() {
        return salesNumber;
    }

    public void setSalesNumber(String salesNumber) {
        this.salesNumber = salesNumber;
    }

    public List<BomOperationRoute> getBomRouteList() {
        return bomRouteList;
    }

    public void setBomRouteList(List<BomOperationRoute> bomRouteList) {
        this.bomRouteList = bomRouteList;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public Long getOuterBoxBranches() {
        return outerBoxBranches;
    }

    public void setOuterBoxBranches(Long outerBoxBranches) {
        this.outerBoxBranches = outerBoxBranches;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getDoubleColor() {
        return doubleColor;
    }

    public void setDoubleColor(String doubleColor) {
        this.doubleColor = doubleColor;
    }

    public Long getId()
    {
        return id;
    }
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }
    public void setMaterialName(String materialName) 
    {
        this.materialName = materialName;
    }

    public String getMaterialName() 
    {
        return materialName;
    }
    public void setMaterialImagePath(String materialImagePath) 
    {
        this.materialImagePath = materialImagePath;
    }

    public String getMaterialImagePath() 
    {
        return materialImagePath;
    }
    public void setSubMaterialId(Long subMaterialId)
    {
        this.subMaterialId = subMaterialId;
    }

    public Long getSubMaterialId()
    {
        return subMaterialId;
    }
    public void setSubMaterialCode(String subMaterialCode)
    {
        this.subMaterialCode = subMaterialCode;
    }

    public String getSubMaterialCode()
    {
        return subMaterialCode;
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

    public void setMaterialType(String materialType)
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
    }
    public void setMaterialCategory(String materialCategory) 
    {
        this.materialCategory = materialCategory;
    }

    public String getMaterialCategory() 
    {
        return materialCategory;
    }
    public void setBomTableType(String bomTableType) 
    {
        this.bomTableType = bomTableType;
    }

    public String getBomTableType() 
    {
        return bomTableType;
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
    public void setPurchaseUnitId(Long purchaseUnitId) 
    {
        this.purchaseUnitId = purchaseUnitId;
    }

    public Long getPurchaseUnitId() 
    {
        return purchaseUnitId;
    }
    public void setPurchaseUnit(String purchaseUnit) 
    {
        this.purchaseUnit = purchaseUnit;
    }

    public String getPurchaseUnit() 
    {
        return purchaseUnit;
    }
    public void setComponentUnitId(Long componentUnitId) 
    {
        this.componentUnitId = componentUnitId;
    }

    public Long getComponentUnitId() 
    {
        return componentUnitId;
    }
    public void setComponentUnit(String componentUnit) 
    {
        this.componentUnit = componentUnit;
    }

    public String getComponentUnit() 
    {
        return componentUnit;
    }
    public void setDeliveryUnitId(Long deliveryUnitId) 
    {
        this.deliveryUnitId = deliveryUnitId;
    }

    public Long getDeliveryUnitId() 
    {
        return deliveryUnitId;
    }
    public void setDeliveryUnit(String deliveryUnit) 
    {
        this.deliveryUnit = deliveryUnit;
    }

    public String getDeliveryUnit() 
    {
        return deliveryUnit;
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
    public void setK3Code(String k3Code) 
    {
        this.k3Code = k3Code;
    }

    public String getK3Code() 
    {
        return k3Code;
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

    public String getSizeSequence() {
        return sizeSequence;
    }

    public void setSizeSequence(String sizeSequence) {
        this.sizeSequence = sizeSequence;
    }

    public void setProductColorNumber(String productColorNumber)
    {
        this.productColorNumber = productColorNumber;
    }

    public String getProductColorNumber() 
    {
        return productColorNumber;
    }
    public void setSalesColor(String salesColor) 
    {
        this.salesColor = salesColor;
    }

    public String getSalesColor() 
    {
        return salesColor;
    }

    public BigDecimal getInventoryQuantity() {
        return inventoryQuantity;
    }

    public void setInventoryQuantity(BigDecimal inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    public void setBaseQuantity(BigDecimal baseQuantity)
    {
        this.baseQuantity = baseQuantity;
    }

    public BigDecimal getBaseQuantity() 
    {
        return baseQuantity;
    }
    public void setConversionQuantity(BigDecimal conversionQuantity) 
    {
        this.conversionQuantity = conversionQuantity;
    }

    public BigDecimal getConversionQuantity() 
    {
        return conversionQuantity;
    }
    public void setOldMaterialCode(String oldMaterialCode) 
    {
        this.oldMaterialCode = oldMaterialCode;
    }

    public Long getSizeBookId() {
        return sizeBookId;
    }

    public void setSizeBookId(Long sizeBookId) {
        this.sizeBookId = sizeBookId;
    }

    public String getOldMaterialCode()
    {
        return oldMaterialCode;
    }
    public void setFactoryName(String factoryName) 
    {
        this.factoryName = factoryName;
    }

    public String getFactoryName() 
    {
        return factoryName;
    }
    public void setAttachmentUrl(String attachmentUrl) 
    {
        this.attachmentUrl = attachmentUrl;
    }

    public String getAttachmentUrl() 
    {
        return attachmentUrl;
    }

    public String getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(String billStatus) {
        this.billStatus = billStatus;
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

    public List<BomDetail> getBomDetailList()
    {
        return bomDetailList;
    }

    public void setBomDetailList(List<BomDetail> bomDetailList)
    {
        this.bomDetailList = bomDetailList;
    }

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }

    public String getSubMaterialCategory() {
        return subMaterialCategory;
    }

    public void setSubMaterialCategory(String subMaterialCategory) {
        this.subMaterialCategory = subMaterialCategory;
    }

    public String getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(String conversionRate) {
        this.conversionRate = conversionRate;
    }

    public String getConversionUnit() {
        return conversionUnit;
    }

    public void setConversionUnit(String conversionUnit) {
        this.conversionUnit = conversionUnit;
    }

    public String getMaterialActionMode() {
        return materialActionMode;
    }

    public void setMaterialActionMode(String materialActionMode) {
        this.materialActionMode = materialActionMode;
    }

    public String getUseStatus() {
        return useStatus;
    }

    public void setUseStatus(String useStatus) {
        this.useStatus = useStatus;
    }

    public Long getBoxesPerInnerBox() {
        return boxesPerInnerBox;
    }

    public void setBoxesPerInnerBox(Long boxesPerInnerBox) {
        this.boxesPerInnerBox = boxesPerInnerBox;
    }

    public Long getInnerBoxBranches() {
        return innerBoxBranches;
    }

    public void setInnerBoxBranches(Long innerBoxBranches) {
        this.innerBoxBranches = innerBoxBranches;
    }

    public BigDecimal getCubicFeet() {
        return cubicFeet;
    }

    public void setCubicFeet(BigDecimal cubicFeet) {
        this.cubicFeet = cubicFeet;
    }

    public String getMoldNo() {
        return moldNo;
    }

    public void setMoldNo(String moldNo) {
        this.moldNo = moldNo;
    }

    public String getOldMoldNo() {
        return oldMoldNo;
    }

    public void setOldMoldNo(String oldMoldNo) {
        this.oldMoldNo = oldMoldNo;
    }

    public Long getSalesId() {
        return salesId;
    }

    public void setSalesId(Long salesId) {
        this.salesId = salesId;
    }

    public String getMoldCode() {
        return moldCode;
    }

    public void setMoldCode(String moldCode) {
        this.moldCode = moldCode;
    }

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("materialCode", getMaterialCode())
            .append("materialName", getMaterialName())
            .append("materialImagePath", getMaterialImagePath())
            .append("subMaterialId", getSubMaterialId())
            .append("subMaterialCode", getSubMaterialCode())
            .append("subMaterialCategory", getSubMaterialCategory())
            .append("materialDescription", getMaterialDescription())
            .append("englishDescription", getEnglishDescription())
            .append("materialType", getMaterialType())
            .append("materialCategory", getMaterialCategory())
            .append("bomTableType", getBomTableType())
            .append("basicUnitId", getBasicUnitId())
            .append("basicUnit", getBasicUnit())
            .append("productionUnitId", getProductionUnitId())
            .append("productionUnit", getProductionUnit())
            .append("purchaseUnitId", getPurchaseUnitId())
            .append("purchaseUnit", getPurchaseUnit())
            .append("componentUnitId", getComponentUnitId())
            .append("componentUnit", getComponentUnit())
            .append("deliveryUnitId", getDeliveryUnitId())
            .append("deliveryUnit", getDeliveryUnit())
            .append("lengthUnitId", getLengthUnitId())
            .append("lengthUnit", getLengthUnit())
            .append("k3Code", getK3Code())
            .append("length", getLength())
            .append("width", getWidth())
            .append("height", getHeight())
            .append("sizeSequence", getSizeSequence())
            .append("productColorNumber", getProductColorNumber())
            .append("salesColor", getSalesColor())
            .append("baseQuantity", getBaseQuantity())
            .append("conversionQuantity", getConversionQuantity())
            .append("oldMaterialCode", getOldMaterialCode())
            .append("factoryName", getFactoryName())
            .append("attachmentUrl", getAttachmentUrl())
            .append("billStatus", getBillStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("conversionRate", getConversionRate())
            .append("conversionUnit", getConversionUnit())
            .append("materialActionMode", getMaterialActionMode())
            .append("useStatus", getUseStatus())
            .append("bomDetailList", getBomDetailList())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 资产管理对象 asset_management
 *
 * @author ruoyi
 * @date 2024-04-25
 */
public class AssetManagement extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 资产编码
     */
    @Excel(name = "资产编码")
    private String assetCode;

    /**
     * 资产名称
     */
    @Excel(name = "资产名称")
    private String assetName;

    /** 库存数量 */
    private BigDecimal inventoryQuantity;

    /**
     * 旧资产编码
     */
    @Excel(name = "旧资产编码")
    private String oldAssetCode;

    /**
     * 资产图片路径
     */
    @Excel(name = "资产图片路径")
    private String assetImagePath;

    /**
     * 工作中心
     */
    @Excel(name = "工作中心")
    private String workCenter;

    /**
     * 所属分厂
     */
    @Excel(name = "所属分厂")
    private String factory;

    /**
     * 使用状态
     */
    @Excel(name = "使用状态")
    private String usageStatus;

    /**
     * 资产类型
     */
    @Excel(name = "资产类型")
    private String assetType;

    /**
     * 资产当前位置
     */
    @Excel(name = "资产当前位置")
    private String currentLocation;

    /**
     * 单位
     */
    @Excel(name = "单位")
    private String unit;

    /**
     * 规格型号
     */
    @Excel(name = "规格型号")
    private String specifications;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remarks;

    /**
     * 表单状态
     */
    @Excel(name = "表单状态")
    private String formStatus;

    /**
     * 审核人
     */
    @Excel(name = "审核人")
    private String approver;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /**
     * 创建人
     */
    @Excel(name = "创建人")
    private String creator;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /**
     * 修改人
     */
    @Excel(name = "修改人")
    private String modifier;

    /**
     * 修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    public BigDecimal getInventoryQuantity() {
        return inventoryQuantity;
    }

    public void setInventoryQuantity(BigDecimal inventoryQuantity) {
        this.inventoryQuantity = inventoryQuantity;
    }

    public String getAssetImagePath() {
        return assetImagePath;
    }

    public void setAssetImagePath(String assetImagePath) {
        this.assetImagePath = assetImagePath;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setOldAssetCode(String oldAssetCode) {
        this.oldAssetCode = oldAssetCode;
    }

    public String getOldAssetCode() {
        return oldAssetCode;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() {
        return workCenter;
    }

    public void setFactory(String factory) {
        this.factory = factory;
    }

    public String getFactory() {
        return factory;
    }

    public void setUsageStatus(String usageStatus) {
        this.usageStatus = usageStatus;
    }

    public String getUsageStatus() {
        return usageStatus;
    }

    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }

    public String getAssetType() {
        return assetType;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus;
    }

    public String getFormStatus() {
        return formStatus;
    }

    public void setApprover(String approver) {
        this.approver = approver;
    }

    public String getApprover() {
        return approver;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreationTime(Date creationTime) {
        this.creationTime = creationTime;
    }

    public Date getCreationTime() {
        return creationTime;
    }

    public void setModifier(String modifier) {
        this.modifier = modifier;
    }

    public String getModifier() {
        return modifier;
    }

    public void setModificationTime(Date modificationTime) {
        this.modificationTime = modificationTime;
    }

    public Date getModificationTime() {
        return modificationTime;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getSpecifications() {
        return specifications;
    }

    public void setSpecifications(String specifications) {
        this.specifications = specifications;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("assetCode", getAssetCode())
                .append("assetName", getAssetName())
                .append("oldAssetCode", getOldAssetCode())
                .append("workCenter", getWorkCenter())
                .append("factory", getFactory())
                .append("usageStatus", getUsageStatus())
                .append("assetType", getAssetType())
                .append("currentLocation", getCurrentLocation())
                .append("remarks", getRemarks())
                .append("formStatus", getFormStatus())
                .append("approver", getApprover())
                .append("approvalDate", getApprovalDate())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购单价维护对象 purchase_price_maintenance
 * 
 * @author ruoyi
 * @date 2024-04-22
 */
public class PurchasePriceMaintenance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 物料ID */
    private Long materialId;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 供应商物料描述 */
    @Excel(name = "供应商物料描述")
    private String supplierMaterialCode;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;


    /** 目标采购单价 */
    @Excel(name = "目标采购单价")
    private BigDecimal targetPurchasePrice;

    /** 税率 */
    @Excel(name = "税率")
    private BigDecimal taxRate;

    /** 最近采购单价 */
    @Excel(name = "最近采购单价")
    private BigDecimal latestPurchasePrice;

    /** 物料最低采购价 */
    @Excel(name = "物料最低采购价")
    private BigDecimal minimumPurchasePrice;

    /** 供应商最低采购价 */
    @Excel(name = "供应商最低采购价")
    private BigDecimal supplierMinimumPurchasePrice;

    /** 最近采购日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最近采购日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date latestPurchaseDate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
    public void setSupplierCode(String supplierCode) 
    {
        this.supplierCode = supplierCode;
    }

    public String getSupplierCode() 
    {
        return supplierCode;
    }
    public void setSupplierName(String supplierName) 
    {
        this.supplierName = supplierName;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getSupplierName()
    {
        return supplierName;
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
    public void setCurrency(String currency) 
    {
        this.currency = currency;
    }

    public String getCurrency() 
    {
        return currency;
    }
    public void setPurchaseUnit(String purchaseUnit) 
    {
        this.purchaseUnit = purchaseUnit;
    }

    public String getPurchaseUnit() 
    {
        return purchaseUnit;
    }
    public void setTargetPurchasePrice(BigDecimal targetPurchasePrice) 
    {
        this.targetPurchasePrice = targetPurchasePrice;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getBasicUnit() {
        return basicUnit;
    }

    public void setBasicUnit(String basicUnit) {
        this.basicUnit = basicUnit;
    }

    public String getSupplierMaterialCode() {
        return supplierMaterialCode;
    }

    public void setSupplierMaterialCode(String supplierMaterialCode) {
        this.supplierMaterialCode = supplierMaterialCode;
    }

    public BigDecimal getTargetPurchasePrice()
    {
        return targetPurchasePrice;
    }
    public void setTaxRate(BigDecimal taxRate) 
    {
        this.taxRate = taxRate;
    }

    public BigDecimal getTaxRate() 
    {
        return taxRate;
    }
    public void setLatestPurchasePrice(BigDecimal latestPurchasePrice) 
    {
        this.latestPurchasePrice = latestPurchasePrice;
    }

    public BigDecimal getLatestPurchasePrice() 
    {
        return latestPurchasePrice;
    }
    public void setMinimumPurchasePrice(BigDecimal minimumPurchasePrice) 
    {
        this.minimumPurchasePrice = minimumPurchasePrice;
    }

    public BigDecimal getMinimumPurchasePrice() 
    {
        return minimumPurchasePrice;
    }
    public void setSupplierMinimumPurchasePrice(BigDecimal supplierMinimumPurchasePrice) 
    {
        this.supplierMinimumPurchasePrice = supplierMinimumPurchasePrice;
    }

    public BigDecimal getSupplierMinimumPurchasePrice() 
    {
        return supplierMinimumPurchasePrice;
    }
    public void setLatestPurchaseDate(Date latestPurchaseDate) 
    {
        this.latestPurchaseDate = latestPurchaseDate;
    }

    public Date getLatestPurchaseDate() 
    {
        return latestPurchaseDate;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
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
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("materialId", getMaterialId())
            .append("materialType", getMaterialType())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("currency", getCurrency())
            .append("purchaseUnit", getPurchaseUnit())
            .append("targetPurchasePrice", getTargetPurchasePrice())
            .append("taxRate", getTaxRate())
            .append("latestPurchasePrice", getLatestPurchasePrice())
            .append("minimumPurchasePrice", getMinimumPurchasePrice())
            .append("supplierMinimumPurchasePrice", getSupplierMinimumPurchasePrice())
            .append("latestPurchaseDate", getLatestPurchaseDate())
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

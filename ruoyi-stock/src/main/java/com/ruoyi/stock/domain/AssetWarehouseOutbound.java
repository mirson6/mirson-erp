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
 * 资产出库对象 asset_warehouse_outbound
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
public class AssetWarehouseOutbound extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 出库单号 */
    @Excel(name = "出库单号")
    private String outboundNumber;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 仓库代码 */
    @Excel(name = "仓库代码")
    private String warehouseCode;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String warehouseName;

    /** 出库类型 */
    @Excel(name = "出库类型")
    private String outboundType;

    /** 出库数 */
    @Excel(name = "出库数")
    private Long outboundQuantity;

    /** 资产采购订单ID */
    @Excel(name = "资产采购订单ID")
    private Long assetPurchaseOrderId;

    /** 资产采购订单号 */
    @Excel(name = "资产采购订单号")
    private String assetPurchaseOrderNumber;

    /** 供应商编码 */
    @Excel(name = "供应商编码")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 资产ID */
    @Excel(name = "资产ID")
    private Long assetId;

    /** 资产编码 */
    @Excel(name = "资产编码")
    private String assetCode;

    /** 资产名称 */
    @Excel(name = "资产名称")
    private String assetName;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 资料规格 */
    @Excel(name = "资料规格")
    private String materialSpecification;

    /** 装料数量 */
    @Excel(name = "装料数量")
    private BigDecimal loadingQuantity;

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

    /** 资产出库明细信息 */
    private List<AssetWarehouseOutboundDetail> assetWarehouseOutboundDetailList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setOutboundNumber(String outboundNumber) 
    {
        this.outboundNumber = outboundNumber;
    }

    public String getOutboundNumber() 
    {
        return outboundNumber;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setWarehouseCode(String warehouseCode) 
    {
        this.warehouseCode = warehouseCode;
    }

    public String getWarehouseCode() 
    {
        return warehouseCode;
    }
    public void setWarehouseName(String warehouseName) 
    {
        this.warehouseName = warehouseName;
    }

    public String getWarehouseName() 
    {
        return warehouseName;
    }
    public void setOutboundType(String outboundType) 
    {
        this.outboundType = outboundType;
    }

    public String getOutboundType() 
    {
        return outboundType;
    }
    public void setOutboundQuantity(Long outboundQuantity) 
    {
        this.outboundQuantity = outboundQuantity;
    }

    public Long getOutboundQuantity() 
    {
        return outboundQuantity;
    }
    public void setAssetPurchaseOrderId(Long assetPurchaseOrderId) 
    {
        this.assetPurchaseOrderId = assetPurchaseOrderId;
    }

    public Long getAssetPurchaseOrderId() 
    {
        return assetPurchaseOrderId;
    }
    public void setAssetPurchaseOrderNumber(String assetPurchaseOrderNumber) 
    {
        this.assetPurchaseOrderNumber = assetPurchaseOrderNumber;
    }

    public String getAssetPurchaseOrderNumber() 
    {
        return assetPurchaseOrderNumber;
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

    public String getSupplierName() 
    {
        return supplierName;
    }
    public void setAssetId(Long assetId) 
    {
        this.assetId = assetId;
    }

    public Long getAssetId() 
    {
        return assetId;
    }
    public void setAssetCode(String assetCode) 
    {
        this.assetCode = assetCode;
    }

    public String getAssetCode() 
    {
        return assetCode;
    }
    public void setAssetName(String assetName) 
    {
        this.assetName = assetName;
    }

    public String getAssetName() 
    {
        return assetName;
    }
    public void setOutboundDate(Date outboundDate) 
    {
        this.outboundDate = outboundDate;
    }

    public Date getOutboundDate() 
    {
        return outboundDate;
    }
    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setMaterialSpecification(String materialSpecification) 
    {
        this.materialSpecification = materialSpecification;
    }

    public String getMaterialSpecification() 
    {
        return materialSpecification;
    }
    public void setLoadingQuantity(BigDecimal loadingQuantity) 
    {
        this.loadingQuantity = loadingQuantity;
    }

    public BigDecimal getLoadingQuantity() 
    {
        return loadingQuantity;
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

    public List<AssetWarehouseOutboundDetail> getAssetWarehouseOutboundDetailList()
    {
        return assetWarehouseOutboundDetailList;
    }

    public void setAssetWarehouseOutboundDetailList(List<AssetWarehouseOutboundDetail> assetWarehouseOutboundDetailList)
    {
        this.assetWarehouseOutboundDetailList = assetWarehouseOutboundDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("outboundNumber", getOutboundNumber())
            .append("workCenter", getWorkCenter())
            .append("factory", getFactory())
            .append("warehouseCode", getWarehouseCode())
            .append("warehouseName", getWarehouseName())
            .append("outboundType", getOutboundType())
            .append("outboundQuantity", getOutboundQuantity())
            .append("assetPurchaseOrderId", getAssetPurchaseOrderId())
            .append("assetPurchaseOrderNumber", getAssetPurchaseOrderNumber())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("assetId", getAssetId())
            .append("assetCode", getAssetCode())
            .append("assetName", getAssetName())
            .append("outboundDate", getOutboundDate())
            .append("documentDate", getDocumentDate())
            .append("remarks", getRemarks())
            .append("materialSpecification", getMaterialSpecification())
            .append("loadingQuantity", getLoadingQuantity())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("assetWarehouseOutboundDetailList", getAssetWarehouseOutboundDetailList())
            .toString();
    }
}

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
 * 出库对象 warehouse_outbound
 *
 * @author ruoyi
 * @date 2024-04-25
 */
public class WarehouseOutbound extends BaseEntity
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

    /** 销售明细表ID */
    @Excel(name = "销售明细表ID")
    private Long salesDetailId;

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrderNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String documentStatus;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** 供应商编码 */
    @Excel(name = "供应商编码")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outboundDate;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 委外加工单ID */
    @Excel(name = "委外加工单ID")
    private Long outsourcingProcessingOrdersId;

    /** 委外订单号 */
    @Excel(name = "委外订单号")
    private String outsourcedOrderNumber;

    /** 资产编码 */
    @Excel(name = "资产编码")
    private String assetCode;

    /** 资产名称 */
    @Excel(name = "资产名称")
    private String assetName;

    /** 资料规格 */
    @Excel(name = "资料规格")
    private String materialSpecification;

    /** 装料数量 */
    @Excel(name = "装料数量")
    private BigDecimal loadingQuantity;

    /** 合计数量 */
    private BigDecimal totalQuantity;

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

    /** 出库明细信息 */
    private List<WarehouseOutboundDetail> warehouseOutboundDetailList;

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

    public Long getSalesDetailId() {
        return salesDetailId;
    }

    public void setSalesDetailId(Long salesDetailId) {
        this.salesDetailId = salesDetailId;
    }

    public void setStandardOrderNumber(String standardOrderNumber)
    {
        this.standardOrderNumber = standardOrderNumber;
    }

    public String getStandardOrderNumber()
    {
        return standardOrderNumber;
    }
    public void setSalesItemNumber(String salesItemNumber)
    {
        this.salesItemNumber = salesItemNumber;
    }

    public String getSalesItemNumber()
    {
        return salesItemNumber;
    }
    public void setProductNumber(String productNumber)
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber()
    {
        return productNumber;
    }
    public void setDocumentStatus(String documentStatus)
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus()
    {
        return documentStatus;
    }
    public void setPurchaseOrderNumber(String purchaseOrderNumber)
    {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public String getPurchaseOrderNumber()
    {
        return purchaseOrderNumber;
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
    public void setOutsourcingProcessingOrdersId(Long outsourcingProcessingOrdersId)
    {
        this.outsourcingProcessingOrdersId = outsourcingProcessingOrdersId;
    }

    public Long getOutsourcingProcessingOrdersId()
    {
        return outsourcingProcessingOrdersId;
    }
    public void setOutsourcedOrderNumber(String outsourcedOrderNumber)
    {
        this.outsourcedOrderNumber = outsourcedOrderNumber;
    }

    public String getOutsourcedOrderNumber()
    {
        return outsourcedOrderNumber;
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

    public List<WarehouseOutboundDetail> getWarehouseOutboundDetailList()
    {
        return warehouseOutboundDetailList;
    }

    public void setWarehouseOutboundDetailList(List<WarehouseOutboundDetail> warehouseOutboundDetailList)
    {
        this.warehouseOutboundDetailList = warehouseOutboundDetailList;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    public BigDecimal getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(BigDecimal totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("outboundNumber", getOutboundNumber())
                .append("workCenter", getWorkCenter())
                .append("factory", getFactory())
                .append("warehouseName", getWarehouseName())
                .append("outboundType", getOutboundType())
                .append("outboundQuantity", getOutboundQuantity())
                .append("salesDetailId", getSalesDetailId())
                .append("standardOrderNumber", getStandardOrderNumber())
                .append("salesItemNumber", getSalesItemNumber())
                .append("productNumber", getProductNumber())
                .append("documentStatus", getDocumentStatus())
                .append("purchaseOrderNumber", getPurchaseOrderNumber())
                .append("supplierCode", getSupplierCode())
                .append("supplierName", getSupplierName())
                .append("materialId", getMaterialId())
                .append("materialType", getMaterialType())
                .append("materialCode", getMaterialCode())
                .append("materialDescription", getMaterialDescription())
                .append("outboundDate", getOutboundDate())
                .append("documentDate", getDocumentDate())
                .append("remarks", getRemarks())
                .append("outsourcingProcessingOrdersId", getOutsourcingProcessingOrdersId())
                .append("outsourcedOrderNumber", getOutsourcedOrderNumber())
                .append("assetCode", getAssetCode())
                .append("assetName", getAssetName())
                .append("materialSpecification", getMaterialSpecification())
                .append("loadingQuantity", getLoadingQuantity())
                .append("formStatus", getFormStatus())
                .append("approver", getApprover())
                .append("approvalDate", getApprovalDate())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .append("warehouseOutboundDetailList", getWarehouseOutboundDetailList())
                .toString();
    }
}

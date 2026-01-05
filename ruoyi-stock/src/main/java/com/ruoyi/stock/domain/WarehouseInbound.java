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
 * 入库对象 warehouse_inbound
 * 
 * @author ruoyi
 * @date 2024-04-18
 */
public class WarehouseInbound extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 采购订单ID */
    @Excel(name = "采购订单ID")
    private Long purchaseOrderId;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商电话  */
    private String supplierTelephone;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 入库单号 */
    @Excel(name = "入库单号")
    private String inboundNumber;

    /** 入库类型 */
    @Excel(name = "入库类型")
    private String inboundType;

    /** 入库仓库 */
    @Excel(name = "入库仓库")
    private String warehouse;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 仓库 */
    @Excel(name = "仓库")
    private String warehouseName;

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrder;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesItemNumber;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 入库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "入库日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inboundDate;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 入库总数量 */
    @Excel(name = "入库总数量")
    private BigDecimal totalQuantity;

    /** 总金额 */
    private BigDecimal totalAmount;

    /** 采购数量 */
    @Excel(name = "采购数量")
    private Long purchaseQuantity;

    /** 本次入库数量 */
    @Excel(name = "本次入库数量")
    private Long currentInboundQuantity;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 是否按生产单位入库 */
    @Excel(name = "是否按生产单位入库")
    private String useProductionUnitForInbound;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 单据生成来源标识 */
    @Excel(name = "单据生成来源标识")
    private String sourceFrom;

    /** 入库时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "入库时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inboundTime;

    /** 入库人 */
    @Excel(name = "入库人")
    private String inboundPerson;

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

    /** 物料编码 */
    private String materialCode;

    /** 入库明细信息 */
    private List<WarehouseInboundDetail> warehouseInboundDetailList;

    /** 关键词 */
    private String keyword;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public Long getPurchaseOrderId() {
        return purchaseOrderId;
    }

    public String getSupplierTelephone() {
        return supplierTelephone;
    }

    public void setSupplierTelephone(String supplierTelephone) {
        this.supplierTelephone = supplierTelephone;
    }

    public void setPurchaseOrderId(Long purchaseOrderId) {
        this.purchaseOrderId = purchaseOrderId;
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
    public void setInboundNumber(String inboundNumber) 
    {
        this.inboundNumber = inboundNumber;
    }

    public String getInboundNumber() 
    {
        return inboundNumber;
    }
    public void setInboundType(String inboundType) 
    {
        this.inboundType = inboundType;
    }

    public String getInboundType() 
    {
        return inboundType;
    }
    public void setWarehouse(String warehouse) 
    {
        this.warehouse = warehouse;
    }

    public String getWarehouse() 
    {
        return warehouse;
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
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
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
    public void setInboundDate(Date inboundDate) 
    {
        this.inboundDate = inboundDate;
    }

    public Date getInboundDate() 
    {
        return inboundDate;
    }
    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }

    public BigDecimal getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(BigDecimal totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public void setPurchaseQuantity(Long purchaseQuantity)
    {
        this.purchaseQuantity = purchaseQuantity;
    }

    public Long getPurchaseQuantity() 
    {
        return purchaseQuantity;
    }
    public void setCurrentInboundQuantity(Long currentInboundQuantity) 
    {
        this.currentInboundQuantity = currentInboundQuantity;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getCurrentInboundQuantity()
    {
        return currentInboundQuantity;
    }
    public void setPurchaseUnit(String purchaseUnit) 
    {
        this.purchaseUnit = purchaseUnit;
    }

    public String getPurchaseUnit() 
    {
        return purchaseUnit;
    }
    public void setUseProductionUnitForInbound(String useProductionUnitForInbound) 
    {
        this.useProductionUnitForInbound = useProductionUnitForInbound;
    }

    public String getUseProductionUnitForInbound() 
    {
        return useProductionUnitForInbound;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setSourceFrom(String sourceFrom) 
    {
        this.sourceFrom = sourceFrom;
    }

    public String getSourceFrom() 
    {
        return sourceFrom;
    }
    public void setInboundTime(Date inboundTime) 
    {
        this.inboundTime = inboundTime;
    }

    public Date getInboundTime() 
    {
        return inboundTime;
    }
    public void setInboundPerson(String inboundPerson) 
    {
        this.inboundPerson = inboundPerson;
    }

    public String getInboundPerson() 
    {
        return inboundPerson;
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

    public List<WarehouseInboundDetail> getWarehouseInboundDetailList()
    {
        return warehouseInboundDetailList;
    }

    public void setWarehouseInboundDetailList(List<WarehouseInboundDetail> warehouseInboundDetailList)
    {
        this.warehouseInboundDetailList = warehouseInboundDetailList;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderNumber", getPurchaseOrderNumber())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("inboundNumber", getInboundNumber())
            .append("inboundType", getInboundType())
            .append("warehouse", getWarehouse())
            .append("factory", getFactory())
            .append("warehouseName", getWarehouseName())
            .append("standardOrder", getStandardOrder())
            .append("salesItemNumber", getSalesItemNumber())
            .append("productNumber", getProductNumber())
            .append("inboundDate", getInboundDate())
            .append("documentDate", getDocumentDate())
            .append("workCenter", getWorkCenter())
            .append("totalQuantity", getTotalQuantity())
            .append("purchaseQuantity", getPurchaseQuantity())
            .append("currentInboundQuantity", getCurrentInboundQuantity())
            .append("purchaseUnit", getPurchaseUnit())
            .append("useProductionUnitForInbound", getUseProductionUnitForInbound())
            .append("remarks", getRemarks())
            .append("sourceFrom", getSourceFrom())
            .append("inboundTime", getInboundTime())
            .append("inboundPerson", getInboundPerson())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("warehouseInboundDetailList", getWarehouseInboundDetailList())
            .toString();
    }
}

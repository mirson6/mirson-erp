package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采购任务对象 purchase_task
 *
 * @author ruoyi
 * @date 2024-05-25
 */
public class PurchaseTask extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 采购任务单号 */
    @Excel(name = "采购任务单号", sort = 1)
    private String purchaseTaskNumber;

    /** 生产计划ID */
    private Long productionPlanId;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 标准定单(用于多订单查询) */
    private List multiStandardOrder;

    /** 生产物料ID */
    private Long productionMaterialId;

    /** 销售明细ID */
    private Long salesDetailId;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 物料ID */
    private Long materialId;

    /** 物料类型 */
//    @Excel(name = "物料类型")
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 物料子类别 */
    @Excel(name = "物料子类别")
    private String subMaterialCategory;

    /** 上层物料编码 */
    @Excel(name = "上层物料编码")
    private String parentMaterialCode;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 旧编码 */
    @Excel(name = "旧编码")
    private String oldBomCode;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 申请日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applicationDate;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** 发货数 */
    @Excel(name = "发货数")
    private BigDecimal shippedQuantity;

    /** 返料号 */
    @Excel(name = "返料号")
    private String returnMaterialCode;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 仓库代码 */
    @Excel(name = "仓库代码")
    private String warehouseCode;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String warehouseName;

    /** 原需求数量 */
    @Excel(name = "原需求数量")
    private BigDecimal originalDemandQuantity;

    /** 原单位 */
    @Excel(name = "原单位")
    private String originalUnit;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 生产需求数 */
    @Excel(name = "生产需求数")
    private BigDecimal productionDemandQuantity;

    /** 库存数 */
    @Excel(name = "库存数")
    private BigDecimal inventoryQuantity;

    /** 已采购需求数 */
    @Excel(name = "已采购需求数")
    private BigDecimal purchasedDemand;

    /** 已入库数量 */
    @Excel(name = "已入库数量")
    private BigDecimal receivedQuantity;

    /** 验货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "验货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignTradeCode;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignTradeName;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 序号 */
    @Excel(name = "序号")
    private Long sequenceNumber;

    /** ACT */
    @Excel(name = "ACT")
    private String act;

    /** 任务状态 */
    @Excel(name = "任务状态")
    private String taskStatus;

    /** 是否有采购任务单 */
    @Excel(name = "是否有采购任务单")
    private String hasProcurementTaskNumber;

    /** 是否合并 */
    @Excel(name = "是否合并")
    private String isCombined;

    /** 表单状态 */
    private String formStatus;

    /** 审核人 */
    private String approver;

    /** 审核时间 */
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

    // 新增内部订单号字段
    private String innerOrder;
    
    /**
     * 备注
     */
    private String remark;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setPurchaseTaskNumber(String purchaseTaskNumber)
    {
        this.purchaseTaskNumber = purchaseTaskNumber;
    }

    public BigDecimal getPurchasedDemand() {
        return purchasedDemand;
    }

    public void setPurchasedDemand(BigDecimal purchasedDemand) {
        this.purchasedDemand = purchasedDemand;
    }

    public BigDecimal getReceivedQuantity() {
        return receivedQuantity;
    }

    public void setReceivedQuantity(BigDecimal receivedQuantity) {
        this.receivedQuantity = receivedQuantity;
    }

    public String getPurchaseTaskNumber()
    {
        return purchaseTaskNumber;
    }
    public void setProductionPlanId(Long productionPlanId)
    {
        this.productionPlanId = productionPlanId;
    }

    public Long getProductionPlanId()
    {
        return productionPlanId;
    }
    public void setStandardOrder(String standardOrder)
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder()
    {
        return standardOrder;
    }
    public void setProductionMaterialId(Long productionMaterialId)
    {
        this.productionMaterialId = productionMaterialId;
    }

    public Long getProductionMaterialId()
    {
        return productionMaterialId;
    }
    public void setProductionOrder(String productionOrder)
    {
        this.productionOrder = productionOrder;
    }

    public String getProductionOrder()
    {
        return productionOrder;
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
    public void setMaterialCategory(String materialCategory)
    {
        this.materialCategory = materialCategory;
    }

    public String getPurchaseUnit() {
        return purchaseUnit;
    }

    public void setPurchaseUnit(String purchaseUnit) {
        this.purchaseUnit = purchaseUnit;
    }

    public String getMaterialCategory()
    {
        return materialCategory;
    }
    public void setSubMaterialCategory(String subMaterialCategory)
    {
        this.subMaterialCategory = subMaterialCategory;
    }

    public String getSubMaterialCategory()
    {
        return subMaterialCategory;
    }
    public void setParentMaterialCode(String parentMaterialCode)
    {
        this.parentMaterialCode = parentMaterialCode;
    }

    public String getParentMaterialCode()
    {
        return parentMaterialCode;
    }
    public void setProductNumber(String productNumber)
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber()
    {
        return productNumber;
    }
    public void setOldBomCode(String oldBomCode)
    {
        this.oldBomCode = oldBomCode;
    }

    public String getOldBomCode()
    {
        return oldBomCode;
    }
    public void setWorkCenter(String workCenter)
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter()
    {
        return workCenter;
    }
    public void setApplicationDate(Date applicationDate)
    {
        this.applicationDate = applicationDate;
    }

    public Date getApplicationDate()
    {
        return applicationDate;
    }
    public void setPurchaseOrderNumber(String purchaseOrderNumber)
    {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public String getPurchaseOrderNumber()
    {
        return purchaseOrderNumber;
    }
    public void setReturnMaterialCode(String returnMaterialCode)
    {
        this.returnMaterialCode = returnMaterialCode;
    }

    public String getReturnMaterialCode()
    {
        return returnMaterialCode;
    }
    public void setBranchFactory(String branchFactory)
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory()
    {
        return branchFactory;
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
    public void setOriginalDemandQuantity(BigDecimal originalDemandQuantity)
    {
        this.originalDemandQuantity = originalDemandQuantity;
    }

    public BigDecimal getOriginalDemandQuantity()
    {
        return originalDemandQuantity;
    }
    public void setOriginalUnit(String originalUnit)
    {
        this.originalUnit = originalUnit;
    }

    public String getOriginalUnit()
    {
        return originalUnit;
    }
    public void setProductionDemandQuantity(BigDecimal productionDemandQuantity)
    {
        this.productionDemandQuantity = productionDemandQuantity;
    }

    public List getMultiStandardOrder() {
        return multiStandardOrder;
    }

    public void setMultiStandardOrder(List multiStandardOrder) {
        this.multiStandardOrder = multiStandardOrder;
    }

    public BigDecimal getProductionDemandQuantity()
    {
        return productionDemandQuantity;
    }
    public void setInventoryQuantity(BigDecimal inventoryQuantity)
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity()
    {
        return inventoryQuantity;
    }
    public void setInspectionDate(Date inspectionDate)
    {
        this.inspectionDate = inspectionDate;
    }

    public Date getInspectionDate()
    {
        return inspectionDate;
    }
    public void setForeignTradeCode(String foreignTradeCode)
    {
        this.foreignTradeCode = foreignTradeCode;
    }

    public String getForeignTradeCode()
    {
        return foreignTradeCode;
    }
    public void setForeignTradeName(String foreignTradeName)
    {
        this.foreignTradeName = foreignTradeName;
    }

    public String getForeignTradeName()
    {
        return foreignTradeName;
    }
    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public String getCustomerName()
    {
        return customerName;
    }
    public void setCustomerNumber(String customerNumber)
    {
        this.customerNumber = customerNumber;
    }

    public String getCustomerNumber()
    {
        return customerNumber;
    }
    public void setSequenceNumber(Long sequenceNumber)
    {
        this.sequenceNumber = sequenceNumber;
    }

    public Long getSequenceNumber()
    {
        return sequenceNumber;
    }
    public void setAct(String act)
    {
        this.act = act;
    }

    public String getAct()
    {
        return act;
    }
    public void setTaskStatus(String taskStatus)
    {
        this.taskStatus = taskStatus;
    }

    public String getTaskStatus()
    {
        return taskStatus;
    }
    public void setHasProcurementTaskNumber(String hasProcurementTaskNumber)
    {
        this.hasProcurementTaskNumber = hasProcurementTaskNumber;
    }

    public String getHasProcurementTaskNumber()
    {
        return hasProcurementTaskNumber;
    }
    public void setIsCombined(String isCombined)
    {
        this.isCombined = isCombined;
    }

    public String getIsCombined()
    {
        return isCombined;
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

    public BigDecimal getShippedQuantity() {
        return shippedQuantity;
    }

    public void setShippedQuantity(BigDecimal shippedQuantity) {
        this.shippedQuantity = shippedQuantity;
    }

    public Long getSalesDetailId() {
        return salesDetailId;
    }

    public void setSalesDetailId(Long salesDetailId) {
        this.salesDetailId = salesDetailId;
    }

    @Override
    public String getRemark() {
        return remark;
    }

    @Override
    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getInnerOrder() {
        return innerOrder;
    }

    public void setInnerOrder(String innerOrder) {
        this.innerOrder = innerOrder;
    }
    
    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("purchaseTaskNumber", getPurchaseTaskNumber())
                .append("productionPlanId", getProductionPlanId())
                .append("standardOrder", getStandardOrder())
                .append("productionMaterialId", getProductionMaterialId())
                .append("productionOrder", getProductionOrder())
                .append("materialId", getMaterialId())
                .append("materialType", getMaterialType())
                .append("materialCode", getMaterialCode())
                .append("materialDescription", getMaterialDescription())
                .append("materialCategory", getMaterialCategory())
                .append("subMaterialCategory", getSubMaterialCategory())
                .append("parentMaterialCode", getParentMaterialCode())
                .append("productNumber", getProductNumber())
                .append("oldBomCode", getOldBomCode())
                .append("workCenter", getWorkCenter())
                .append("applicationDate", getApplicationDate())
                .append("purchaseOrderNumber", getPurchaseOrderNumber())
                .append("returnMaterialCode", getReturnMaterialCode())
                .append("branchFactory", getBranchFactory())
                .append("warehouseCode", getWarehouseCode())
                .append("warehouseName", getWarehouseName())
                .append("originalDemandQuantity", getOriginalDemandQuantity())
                .append("originalUnit", getOriginalUnit())
                .append("productionDemandQuantity", getProductionDemandQuantity())
                .append("inventoryQuantity", getInventoryQuantity())
                .append("inspectionDate", getInspectionDate())
                .append("foreignTradeCode", getForeignTradeCode())
                .append("foreignTradeName", getForeignTradeName())
                .append("customerName", getCustomerName())
                .append("customerNumber", getCustomerNumber())
                .append("sequenceNumber", getSequenceNumber())
                .append("act", getAct())
                .append("taskStatus", getTaskStatus())
                .append("hasProcurementTaskNumber", getHasProcurementTaskNumber())
                .append("isCombined", getIsCombined())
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

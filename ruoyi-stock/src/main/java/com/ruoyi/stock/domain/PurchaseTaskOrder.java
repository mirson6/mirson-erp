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
 * 采购任务下单对象 purchase_task_order
 * 
 * @author ruoyi
 * @date 2024-05-27
 */
public class PurchaseTaskOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 采购任务ID */
    @Excel(name = "采购任务ID")
    private Long purchaseTaskId;

    /** 生产计划ID */
    @Excel(name = "生产计划ID")
    private Long productionPlanId;

    /** 生产物料ID */
    @Excel(name = "生产物料ID")
    private Long productionMaterialId;

    /** 采购任务单号 */
    @Excel(name = "采购任务单号")
    private String purchaseTaskNumber;

    /** 采购订单ID */
    @Excel(name = "采购订单ID")
    private Long purchaseOrderId;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 标准定单(用于多订单查询) */
    private List multiStandardOrder;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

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

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 原需求数量 */
    @Excel(name = "原需求数量")
    private BigDecimal originalDemandQuantity;

    /** 原单位 */
    @Excel(name = "原单位")
    private String originalUnit;

    /** 生产需求数 */
    @Excel(name = "生产需求数")
    private BigDecimal productionDemandQuantity;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 采购需求 */
    @Excel(name = "采购需求")
    private BigDecimal purchaseDemand;

    /** 已采购需求数 */
    @Excel(name = "已采购需求数")
    private BigDecimal purchasedDemand;

    /** 未采购需求数 */
    @Excel(name = "未采购需求数")
    private BigDecimal nonPurchasedDemand;

    /** 已入库数量 */
    @Excel(name = "已入库数量")
    private BigDecimal receivedQuantity;
    /** 未入库数量 */
    @Excel(name = "未入库数量")
    private BigDecimal unreceivedQuantity;

    /** 库存数 */
    @Excel(name = "库存数")
    private BigDecimal inventoryQuantity;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 任务时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "任务时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date taskDate;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPurchaseTaskId(Long purchaseTaskId) 
    {
        this.purchaseTaskId = purchaseTaskId;
    }

    public Long getPurchaseTaskId() 
    {
        return purchaseTaskId;
    }
    public void setProductionPlanId(Long productionPlanId) 
    {
        this.productionPlanId = productionPlanId;
    }

    public Long getProductionPlanId() 
    {
        return productionPlanId;
    }
    public void setProductionMaterialId(Long productionMaterialId) 
    {
        this.productionMaterialId = productionMaterialId;
    }

    public Long getProductionMaterialId() 
    {
        return productionMaterialId;
    }
    public void setPurchaseTaskNumber(String purchaseTaskNumber) 
    {
        this.purchaseTaskNumber = purchaseTaskNumber;
    }

    public String getPurchaseTaskNumber() 
    {
        return purchaseTaskNumber;
    }
    public void setPurchaseOrderId(Long purchaseOrderId) 
    {
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId() 
    {
        return purchaseOrderId;
    }
    public void setPurchaseOrderNumber(String purchaseOrderNumber) 
    {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public String getPurchaseOrderNumber() 
    {
        return purchaseOrderNumber;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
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
    public void setBranchFactory(String branchFactory) 
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory() 
    {
        return branchFactory;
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

    public BigDecimal getReceivedQuantity() {
        return receivedQuantity;
    }

    public void setReceivedQuantity(BigDecimal receivedQuantity) {
        this.receivedQuantity = receivedQuantity;
    }

    public BigDecimal getUnreceivedQuantity() {
        return unreceivedQuantity;
    }

    public void setUnreceivedQuantity(BigDecimal unreceivedQuantity) {
        this.unreceivedQuantity = unreceivedQuantity;
    }

    public BigDecimal getProductionDemandQuantity()
    {
        return productionDemandQuantity;
    }
    public void setProductionUnit(String productionUnit) 
    {
        this.productionUnit = productionUnit;
    }

    public String getProductionUnit() 
    {
        return productionUnit;
    }
    public void setPurchaseDemand(BigDecimal purchaseDemand) 
    {
        this.purchaseDemand = purchaseDemand;
    }

    public BigDecimal getPurchaseDemand() 
    {
        return purchaseDemand;
    }
    public void setPurchasedDemand(BigDecimal purchasedDemand) 
    {
        this.purchasedDemand = purchasedDemand;
    }

    public BigDecimal getPurchasedDemand() 
    {
        return purchasedDemand;
    }
    public void setNonPurchasedDemand(BigDecimal nonPurchasedDemand) 
    {
        this.nonPurchasedDemand = nonPurchasedDemand;
    }

    public BigDecimal getNonPurchasedDemand() 
    {
        return nonPurchasedDemand;
    }
    public void setInventoryQuantity(BigDecimal inventoryQuantity) 
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity() 
    {
        return inventoryQuantity;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
    }
    public void setTaskDate(Date taskDate) 
    {
        this.taskDate = taskDate;
    }

    public Date getTaskDate() 
    {
        return taskDate;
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
            .append("purchaseTaskId", getPurchaseTaskId())
            .append("productionPlanId", getProductionPlanId())
            .append("productionMaterialId", getProductionMaterialId())
            .append("purchaseTaskNumber", getPurchaseTaskNumber())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderNumber", getPurchaseOrderNumber())
            .append("standardOrder", getStandardOrder())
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
            .append("branchFactory", getBranchFactory())
            .append("originalDemandQuantity", getOriginalDemandQuantity())
            .append("originalUnit", getOriginalUnit())
            .append("productionDemandQuantity", getProductionDemandQuantity())
            .append("productionUnit", getProductionUnit())
            .append("purchaseDemand", getPurchaseDemand())
            .append("purchasedDemand", getPurchasedDemand())
            .append("nonPurchasedDemand", getNonPurchasedDemand())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("formStatus", getFormStatus())
            .append("taskDate", getTaskDate())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

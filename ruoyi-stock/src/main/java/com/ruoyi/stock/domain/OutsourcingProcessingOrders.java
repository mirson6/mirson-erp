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
 * 委外加工单对象 outsourcing_processing_orders
 *
 * @author ruoyi
 * @date 2024-04-14
 */
public class OutsourcingProcessingOrders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 委外订单号 */
    @Excel(name = "委外订单号")
    private String outsourcingOrderNumber;

    /** 生产任务明细ID */
    @Excel(name = "生产任务明细ID")
    private Long productionTaskDetailId;

    /** 供应商编码 */
    @Excel(name = "供应商编码")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 下单日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "下单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderDate;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 是否月结 */
    @Excel(name = "是否月结")
    private String supplierSettlementFlag;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 采购类型 */
    @Excel(name = "采购类型")
    private String purchaseType;

    /** 外发加工点 */
    @Excel(name = "外发加工点")
    private String outsourcedProcessingPoint;

    /** 标准订单号 */
    @Excel(name = "标准订单号")
    private String standardOrder;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 工序编码 */
    @Excel(name = "工序编码")
    private String processCode;

    /** 工序描述 */
    @Excel(name = "工序描述")
    private String processDescription;

    /** 加工数量 */
    @Excel(name = "加工数量")
    private BigDecimal processingQuantity;

    /** 加工单价 */
    @Excel(name = "加工单价")
    private BigDecimal processingUnitPrice;

    /** 总加工金额 */
    @Excel(name = "总加工金额")
    private BigDecimal totalProcessingAmount;

    /** 未入库数量 */
    @Excel(name = "未入库数量")
    private BigDecimal unreceivedQuantity;

    /** 已入库数量 */
    @Excel(name = "已入库数量")
    private BigDecimal receivedQuantity;

    /** 付款数 */
    @Excel(name = "已付款数")
    private BigDecimal paymentedQuantity;

    /** 付款金额 */
    @Excel(name = "已付款金额")
    private BigDecimal paymentedAmount;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 发料状态 */
    @Excel(name = "发料状态")
    private String productionStatus;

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

    /** 委外加工明细信息 */
    private List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setOutsourcingOrderNumber(String outsourcingOrderNumber)
    {
        this.outsourcingOrderNumber = outsourcingOrderNumber;
    }

    public String getSupplierSettlementFlag() {
        return supplierSettlementFlag;
    }

    public void setSupplierSettlementFlag(String supplierSettlementFlag) {
        this.supplierSettlementFlag = supplierSettlementFlag;
    }

    public String getOutsourcingOrderNumber()
    {
        return outsourcingOrderNumber;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId)
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public Long getProductionTaskDetailId()
    {
        return productionTaskDetailId;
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
    public void setOrderDate(Date orderDate)
    {
        this.orderDate = orderDate;
    }

    public String getProductionStatus() {
        return productionStatus;
    }

    public void setProductionStatus(String productionStatus) {
        this.productionStatus = productionStatus;
    }

    public Date getOrderDate()
    {
        return orderDate;
    }
    public void setDeliveryDate(Date deliveryDate)
    {
        this.deliveryDate = deliveryDate;
    }

    public Date getDeliveryDate()
    {
        return deliveryDate;
    }
    public void setFactory(String factory)
    {
        this.factory = factory;
    }

    public String getFactory()
    {
        return factory;
    }
    public void setWorkCenter(String workCenter)
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter()
    {
        return workCenter;
    }
    public void setPurchaseType(String purchaseType)
    {
        this.purchaseType = purchaseType;
    }

    public String getPurchaseType()
    {
        return purchaseType;
    }
    public void setOutsourcedProcessingPoint(String outsourcedProcessingPoint)
    {
        this.outsourcedProcessingPoint = outsourcedProcessingPoint;
    }

    public String getOutsourcedProcessingPoint()
    {
        return outsourcedProcessingPoint;
    }
    public void setStandardOrder(String standardOrder)
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder()
    {
        return standardOrder;
    }
    public void setMaterialCode(String materialCode)
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode()
    {
        return materialCode;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public void setMaterialDescription(String materialDescription)
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription()
    {
        return materialDescription;
    }
    public void setProcessCode(String processCode)
    {
        this.processCode = processCode;
    }

    public String getProcessCode()
    {
        return processCode;
    }
    public void setProcessDescription(String processDescription)
    {
        this.processDescription = processDescription;
    }

    public String getProcessDescription()
    {
        return processDescription;
    }
    public void setProcessingQuantity(BigDecimal processingQuantity)
    {
        this.processingQuantity = processingQuantity;
    }

    public BigDecimal getProcessingQuantity()
    {
        return processingQuantity;
    }
    public void setProcessingUnitPrice(BigDecimal processingUnitPrice)
    {
        this.processingUnitPrice = processingUnitPrice;
    }

    public BigDecimal getProcessingUnitPrice()
    {
        return processingUnitPrice;
    }
    public void setTotalProcessingAmount(BigDecimal totalProcessingAmount)
    {
        this.totalProcessingAmount = totalProcessingAmount;
    }

    public BigDecimal getTotalProcessingAmount()
    {
        return totalProcessingAmount;
    }
    public void setUnreceivedQuantity(BigDecimal unreceivedQuantity)
    {
        this.unreceivedQuantity = unreceivedQuantity;
    }

    public BigDecimal getUnreceivedQuantity()
    {
        return unreceivedQuantity;
    }
    public void setReceivedQuantity(BigDecimal receivedQuantity)
    {
        this.receivedQuantity = receivedQuantity;
    }

    public BigDecimal getReceivedQuantity()
    {
        return receivedQuantity;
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

    public List<OutsourcingProcessingOrdersDetails> getOutsourcingProcessingOrdersDetailsList()
    {
        return outsourcingProcessingOrdersDetailsList;
    }

    public void setOutsourcingProcessingOrdersDetailsList(List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList)
    {
        this.outsourcingProcessingOrdersDetailsList = outsourcingProcessingOrdersDetailsList;
    }


    public BigDecimal getPaymentedQuantity() {
        return paymentedQuantity;
    }

    public void setPaymentedQuantity(BigDecimal paymentedQuantity) {
        this.paymentedQuantity = paymentedQuantity;
    }

    public BigDecimal getPaymentedAmount() {
        return paymentedAmount;
    }

    public void setPaymentedAmount(BigDecimal paymentedAmount) {
        this.paymentedAmount = paymentedAmount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("outsourcingOrderNumber", getOutsourcingOrderNumber())
                .append("productionTaskDetailId", getProductionTaskDetailId())
                .append("supplierCode", getSupplierCode())
                .append("supplierName", getSupplierName())
                .append("orderDate", getOrderDate())
                .append("deliveryDate", getDeliveryDate())
                .append("factory", getFactory())
                .append("workCenter", getWorkCenter())
                .append("purchaseType", getPurchaseType())
                .append("outsourcedProcessingPoint", getOutsourcedProcessingPoint())
                .append("standardOrder", getStandardOrder())
                .append("materialCode", getMaterialCode())
                .append("materialId", getMaterialId())
                .append("materialDescription", getMaterialDescription())
                .append("processCode", getProcessCode())
                .append("processDescription", getProcessDescription())
                .append("processingQuantity", getProcessingQuantity())
                .append("processingUnitPrice", getProcessingUnitPrice())
                .append("totalProcessingAmount", getTotalProcessingAmount())
                .append("unreceivedQuantity", getUnreceivedQuantity())
                .append("receivedQuantity", getReceivedQuantity())
                .append("remarks", getRemarks())
                .append("formStatus", getFormStatus())
                .append("approver", getApprover())
                .append("approvalDate", getApprovalDate())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .append("outsourcingProcessingOrdersDetailsList", getOutsourcingProcessingOrdersDetailsList())
                .toString();
    }
}

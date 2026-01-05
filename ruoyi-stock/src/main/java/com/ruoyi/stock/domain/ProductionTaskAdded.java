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
 * 生产任务新增记录对象 production_task_added
 * 
 * @author ruoyi
 * @date 2024-03-31
 */
public class ProductionTaskAdded extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售合同ID */
    @Excel(name = "销售合同ID")
    private Long salesMainId;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 生产计划ID */
    @Excel(name = "生产计划ID")
    private Long productionPlanId;

    /** 工序ID */
    @Excel(name = "工序ID")
    private Long productionRouteId;

    /** 工序类型(生产、包装) */
    @Excel(name = "工序类型(生产、包装)")
    private String productionRouteType;

    /** 生产任务明细ID  */
    private Long productionTaskDetailId;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 生产订单号 */
    @Excel(name = "生产订单号")
    private String productionOrderNo;

    /** 铁定船期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "铁定船期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ironFixedShipDate;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNo;

    /** 工序编号 */
    @Excel(name = "工序编号")
    private String processCode;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 色号 */
    @Excel(name = "色号")
    private String colorNumber;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldCode;

    /** 生产数 */
    @Excel(name = "生产数")
    private BigDecimal productionNumber;

    /** 已生产数 */
    @Excel(name = "已生产数")
    private Long producedQuantity;

    /** 未生产数 */
    @Excel(name = "未生产数")
    private Long remainingQuantity;

    /** 生产PC数 */
    @Excel(name = "生产PC数")
    private BigDecimal productionPcNumber;

    /** 定单原数量 */
    @Excel(name = "定单原数量")
    private Long originalOrderQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 下部门 */
    @Excel(name = "下部门")
    private String nextDepartment;

    /** 是否临时新增任务 */
    @Excel(name = "是否临时新增任务")
    private String temporaryTask;

    /** 单据状态 */
    @Excel(name = "单据状态")
    private String documentStatus;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    /** 生产任务物料明细 **/
    private List<ProductionTaskMaterial> productionTaskMaterialList;

    /** 生产任务工序明细 **/
    private List<ProductionTaskRoute> productionTaskRouteList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }


    public Long getProductionTaskDetailId() {
        return productionTaskDetailId;
    }

    public void setProductionTaskDetailId(Long productionTaskDetailId) {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    public void setSalesMainId(Long salesMainId)
    {
        this.salesMainId = salesMainId;
    }

    public Long getSalesMainId() 
    {
        return salesMainId;
    }
    public void setSalesDetailId(Long salesDetailId) 
    {
        this.salesDetailId = salesDetailId;
    }

    public Long getSalesDetailId() 
    {
        return salesDetailId;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setProductionOrderNo(String productionOrderNo) 
    {
        this.productionOrderNo = productionOrderNo;
    }

    public String getProductionOrderNo() 
    {
        return productionOrderNo;
    }
    public void setIronFixedShipDate(Date ironFixedShipDate) 
    {
        this.ironFixedShipDate = ironFixedShipDate;
    }

    public Date getIronFixedShipDate() 
    {
        return ironFixedShipDate;
    }
    public void setProductNo(String productNo) 
    {
        this.productNo = productNo;
    }

    public String getProductNo() 
    {
        return productNo;
    }
    public void setProcessCode(String processCode) 
    {
        this.processCode = processCode;
    }

    public String getProcessCode() 
    {
        return processCode;
    }
    public void setProcessName(String processName) 
    {
        this.processName = processName;
    }

    public String getProcessName() 
    {
        return processName;
    }
    public void setColorNumber(String colorNumber) 
    {
        this.colorNumber = colorNumber;
    }

    public String getColorNumber() 
    {
        return colorNumber;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setMoldCode(String moldCode) 
    {
        this.moldCode = moldCode;
    }

    public String getMoldCode() 
    {
        return moldCode;
    }
    public void setProductionNumber(BigDecimal productionNumber) 
    {
        this.productionNumber = productionNumber;
    }

    public BigDecimal getProductionNumber() 
    {
        return productionNumber;
    }
    public void setProducedQuantity(Long producedQuantity) 
    {
        this.producedQuantity = producedQuantity;
    }

    public Long getProducedQuantity() 
    {
        return producedQuantity;
    }
    public void setRemainingQuantity(Long remainingQuantity) 
    {
        this.remainingQuantity = remainingQuantity;
    }

    public Long getRemainingQuantity() 
    {
        return remainingQuantity;
    }
    public void setProductionPcNumber(BigDecimal productionPcNumber) 
    {
        this.productionPcNumber = productionPcNumber;
    }

    public BigDecimal getProductionPcNumber() 
    {
        return productionPcNumber;
    }
    public void setOriginalOrderQuantity(Long originalOrderQuantity) 
    {
        this.originalOrderQuantity = originalOrderQuantity;
    }

    public Long getOriginalOrderQuantity() 
    {
        return originalOrderQuantity;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setNextDepartment(String nextDepartment) 
    {
        this.nextDepartment = nextDepartment;
    }

    public String getNextDepartment() 
    {
        return nextDepartment;
    }
    public void setTemporaryTask(String temporaryTask) 
    {
        this.temporaryTask = temporaryTask;
    }

    public String getTemporaryTask() 
    {
        return temporaryTask;
    }
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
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

    public List<ProductionTaskMaterial> getProductionTaskMaterialList() {
        return productionTaskMaterialList;
    }

    public void setProductionTaskMaterialList(List<ProductionTaskMaterial> productionTaskMaterialList) {
        this.productionTaskMaterialList = productionTaskMaterialList;
    }

    public List<ProductionTaskRoute> getProductionTaskRouteList() {
        return productionTaskRouteList;
    }

    public void setProductionTaskRouteList(List<ProductionTaskRoute> productionTaskRouteList) {
        this.productionTaskRouteList = productionTaskRouteList;
    }

    public Long getProductionPlanId() {
        return productionPlanId;
    }

    public void setProductionPlanId(Long productionPlanId) {
        this.productionPlanId = productionPlanId;
    }

    public Long getProductionRouteId() {
        return productionRouteId;
    }

    public void setProductionRouteId(Long productionRouteId) {
        this.productionRouteId = productionRouteId;
    }

    public String getProductionRouteType() {
        return productionRouteType;
    }

    public void setProductionRouteType(String productionRouteType) {
        this.productionRouteType = productionRouteType;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesMainId", getSalesMainId())
            .append("salesDetailId", getSalesDetailId())
            .append("standardOrder", getStandardOrder())
            .append("factory", getFactory())
            .append("productionOrderNo", getProductionOrderNo())
            .append("ironFixedShipDate", getIronFixedShipDate())
            .append("productNo", getProductNo())
            .append("processCode", getProcessCode())
            .append("processName", getProcessName())
            .append("colorNumber", getColorNumber())
            .append("workCenter", getWorkCenter())
            .append("moldCode", getMoldCode())
            .append("productionNumber", getProductionNumber())
            .append("producedQuantity", getProducedQuantity())
            .append("remainingQuantity", getRemainingQuantity())
            .append("productionPcNumber", getProductionPcNumber())
            .append("originalOrderQuantity", getOriginalOrderQuantity())
            .append("unit", getUnit())
            .append("nextDepartment", getNextDepartment())
            .append("temporaryTask", getTemporaryTask())
            .append("documentStatus", getDocumentStatus())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

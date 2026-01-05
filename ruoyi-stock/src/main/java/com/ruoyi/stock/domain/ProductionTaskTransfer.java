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
 * 生产任务转单对象 production_task_transfer
 * 
 * @author ruoyi
 * @date 2024-04-07
 */
public class ProductionTaskTransfer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 生产计划ID */
    private Long productionPlanId;

    /** 生产任务明细表ID */
    private Long productionTaskDetailId;

    /** 审批单号 */
    @Excel(name = "审批单号")
    private String approvalNumber;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 物料ID */
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 工序ID */
    private Long bomRouteId;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String bomRouteName;

    /** 分单工序 */
    @Excel(name = "分单工序")
    private String splittingProcess;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 转单工作中心 */
    @Excel(name = "转单工作中心")
    private String transferWorkCenter;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldNumber;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 转单分厂 */
    @Excel(name = "转单分厂")
    private String transferFactory;

    /** 订单总数量 */
    @Excel(name = "订单总数量")
    private BigDecimal totalOrderQuantity;

    /** 未生产数 */
    @Excel(name = "未生产数")
    private BigDecimal unproducedQuantity;

    /** 转单数量 */
    @Excel(name = "转单数量")
    private BigDecimal transferQuantity;

    /** 转单单价 */
    @Excel(name = "转单单价")
    private BigDecimal transferUnitPrice;

    /** 转单金额 */
    @Excel(name = "转单金额")
    private BigDecimal transferAmount;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    /** 色号 */
    @Excel(name = "色号")
    private String color;


    /** 转单物料明细信息 */
    private List<ProductionTaskTransferMaterial> productionTaskTransferMaterialList;

    /** 转单工序信息 */
    private List<ProductionTaskTransferRoute> productionTaskTransferRouteList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setProductionPlanId(Long productionPlanId) 
    {
        this.productionPlanId = productionPlanId;
    }

    public Long getProductionPlanId() 
    {
        return productionPlanId;
    }
    public void setProductionTaskDetailId(Long productionTaskDetailId) 
    {
        this.productionTaskDetailId = productionTaskDetailId;
    }

    @Override
    public String getApprovalNumber() {
        return approvalNumber;
    }

    @Override
    public void setApprovalNumber(String approvalNumber) {
        this.approvalNumber = approvalNumber;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Long getProductionTaskDetailId()
    {
        return productionTaskDetailId;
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
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }
    public void setMaterialType(String materialType) 
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
    }

    public Long getBomRouteId() {
        return bomRouteId;
    }

    public void setBomRouteId(Long bomRouteId) {
        this.bomRouteId = bomRouteId;
    }

    public void setBomRouteName(String bomRouteName)
    {
        this.bomRouteName = bomRouteName;
    }

    public String getBomRouteName() 
    {
        return bomRouteName;
    }
    public void setSplittingProcess(String splittingProcess) 
    {
        this.splittingProcess = splittingProcess;
    }

    public String getSplittingProcess() 
    {
        return splittingProcess;
    }
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setTransferWorkCenter(String transferWorkCenter) 
    {
        this.transferWorkCenter = transferWorkCenter;
    }

    public String getTransferWorkCenter() 
    {
        return transferWorkCenter;
    }
    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
    }
    public void setMoldNumber(String moldNumber) 
    {
        this.moldNumber = moldNumber;
    }

    public String getMoldNumber() 
    {
        return moldNumber;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setTransferFactory(String transferFactory) 
    {
        this.transferFactory = transferFactory;
    }

    public String getTransferFactory() 
    {
        return transferFactory;
    }
    public void setTotalOrderQuantity(BigDecimal totalOrderQuantity) 
    {
        this.totalOrderQuantity = totalOrderQuantity;
    }

    public BigDecimal getTotalOrderQuantity() 
    {
        return totalOrderQuantity;
    }
    public void setUnproducedQuantity(BigDecimal unproducedQuantity) 
    {
        this.unproducedQuantity = unproducedQuantity;
    }

    public BigDecimal getUnproducedQuantity() 
    {
        return unproducedQuantity;
    }
    public void setTransferQuantity(BigDecimal transferQuantity) 
    {
        this.transferQuantity = transferQuantity;
    }

    public BigDecimal getTransferQuantity() 
    {
        return transferQuantity;
    }

    public BigDecimal getTransferUnitPrice() {
        return transferUnitPrice;
    }

    public void setTransferUnitPrice(BigDecimal transferUnitPrice) {
        this.transferUnitPrice = transferUnitPrice;
    }

    public BigDecimal getTransferAmount() {
        return transferAmount;
    }

    public void setTransferAmount(BigDecimal transferAmount) {
        this.transferAmount = transferAmount;
    }

    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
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

    public List<ProductionTaskTransferRoute> getProductionTaskTransferRouteList() {
        return productionTaskTransferRouteList;
    }

    public void setProductionTaskTransferRouteList(List<ProductionTaskTransferRoute> productionTaskTransferRouteList) {
        this.productionTaskTransferRouteList = productionTaskTransferRouteList;
    }

    public List<ProductionTaskTransferMaterial> getProductionTaskTransferMaterialList()
    {
        return productionTaskTransferMaterialList;
    }

    public void setProductionTaskTransferMaterialList(List<ProductionTaskTransferMaterial> productionTaskTransferMaterialList)
    {
        this.productionTaskTransferMaterialList = productionTaskTransferMaterialList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionPlanId", getProductionPlanId())
            .append("productionTaskDetailId", getProductionTaskDetailId())
            .append("standardOrder", getStandardOrder())
            .append("productionOrder", getProductionOrder())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialType", getMaterialType())
            .append("bomRouteId", getBomRouteId())
            .append("bomRouteName", getBomRouteName())
            .append("splittingProcess", getSplittingProcess())
            .append("materialDescription", getMaterialDescription())
            .append("workCenter", getWorkCenter())
            .append("transferWorkCenter", getTransferWorkCenter())
            .append("productNumber", getProductNumber())
            .append("moldNumber", getMoldNumber())
            .append("factory", getFactory())
            .append("transferFactory", getTransferFactory())
            .append("totalOrderQuantity", getTotalOrderQuantity())
            .append("unproducedQuantity", getUnproducedQuantity())
            .append("transferQuantity", getTransferQuantity())
            .append("transferUnitPrice", getTransferUnitPrice())
            .append("transferAmount", getTransferAmount())
            .append("remark", getRemark())
            .append("documentStatus", getDocumentStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .append("productionTaskTransferMaterialList", getProductionTaskTransferMaterialList())
            .toString();
    }
}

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
 * 生产任务管理对象 production_plan_management
 * 
 * @author ruoyi
 * @date 2024-03-09
 */
public class ProductionPlanManagement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售合同ID */
    @Excel(name = "销售合同ID")
    private Long salesContractId;

    /** 销售合同编号 */
    @Excel(name = "销售合同编号")
    private String contractNumber;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 尺码簿ID */
    @Excel(name = "尺码簿ID")
    private Long sizeBookId;

    /** 尺码簿序号 */
    @Excel(name = "尺码簿序号")
    private String sizeBookNumber;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNo;

    /** 项目号 */
    @Excel(name = "项目号")
    private String projectNumber;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 唛名 */
    @Excel(name = "唛名")
    private String marking;

    /** 订单状态 */
    @Excel(name = "订单状态")
    private String orderStatus;

    /** 厂号资料是否审核 */
    @Excel(name = "厂号资料是否审核")
    private String factoryDataAuditStatus;

    /** 验货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "验货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 洋行 */
    @Excel(name = "洋行")
    private String foreignTrade;

    /** 铁定日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "铁定日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date firmDate;

    /** 出总排日期 （任务下发日期）*/
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出总排日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outPlanDate;

    /** 定单数量 */
    @Excel(name = "定单数量")
    private BigDecimal orderQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 成品采购 */
    @Excel(name = "成品采购")
    private String finishedProduct;

    /** 成品包装采购 */
    @Excel(name = "成品包装采购")
    private String finishedPackagedProduct;

    /** 币种 */
    private String currency;

    /** 开单人 */
    @Excel(name = "开单人")
    private String operator;

    /** 开单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开单时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operatorDate;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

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

    // 新增内部订单号字段
    private String innerOrder;
    /**
     * 溯源需求编码(查询)
     */
    private String parentMaterialCode;

    /**
     * 生产订单(查询)
     */
    private String productionOrderNo;

    /**
     * 工序生产订单(查询)
     */
    private String routeProductionOrderNo;

    /**
     * 工序物料编码(查询)
     */
    private String routeMaterialCode;

    /**
     * 生产物料编码(查询)
     */
    private String materialCode;


    /** 生产计划工序明细信息 */
    private List<ProductionPlanProcessDetail> productionPlanProcessDetailList;

    /** 生产计划物料清单信息 */
    private List<ProductionPlanMaterial> productionPlanMaterialList;

    /** 生产计划包装物料清单信息 */
    private List<ProductionPlanPackagingMaterial> productionPlanPackagingMaterialList;

    /** 生产计划包装工序信息 */
    private List<ProductionPlanPackagingRoute> productionPlanPackagingRouteList;


    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public Long getSizeBookId() {
        return sizeBookId;
    }

    public void setSizeBookId(Long sizeBookId) {
        this.sizeBookId = sizeBookId;
    }

    public String getSizeBookNumber() {
        return sizeBookNumber;
    }

    public void setSizeBookNumber(String sizeBookNumber) {
        this.sizeBookNumber = sizeBookNumber;
    }

    public String getSalesNumber() {
        return salesNumber;
    }

    public void setSalesNumber(String salesNumber) {
        this.salesNumber = salesNumber;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSalesContractId(Long salesContractId) 
    {
        this.salesContractId = salesContractId;
    }

    public String getProjectNumber() {
        return projectNumber;
    }

    public void setProjectNumber(String projectNumber) {
        this.projectNumber = projectNumber;
    }

    public String getFactoryDataAuditStatus() {
        return factoryDataAuditStatus;
    }

    public void setFactoryDataAuditStatus(String factoryDataAuditStatus) {
        this.factoryDataAuditStatus = factoryDataAuditStatus;
    }

    public List<ProductionPlanMaterial> getProductionPlanMaterialList() {
        return productionPlanMaterialList;
    }

    public void setProductionPlanMaterialList(List<ProductionPlanMaterial> productionPlanMaterialList) {
        this.productionPlanMaterialList = productionPlanMaterialList;
    }

    public String getRouteProductionOrderNo() {
        return routeProductionOrderNo;
    }

    public void setRouteProductionOrderNo(String routeProductionOrderNo) {
        this.routeProductionOrderNo = routeProductionOrderNo;
    }

    public List<ProductionPlanPackagingMaterial> getProductionPlanPackagingMaterialList() {
        return productionPlanPackagingMaterialList;
    }

    public void setProductionPlanPackagingMaterialList(List<ProductionPlanPackagingMaterial> productionPlanPackagingMaterialList) {
        this.productionPlanPackagingMaterialList = productionPlanPackagingMaterialList;
    }

    public List<ProductionPlanPackagingRoute> getProductionPlanPackagingRouteList() {
        return productionPlanPackagingRouteList;
    }

    public void setProductionPlanPackagingRouteList(List<ProductionPlanPackagingRoute> productionPlanPackagingRouteList) {
        this.productionPlanPackagingRouteList = productionPlanPackagingRouteList;
    }

    public Long getSalesContractId()
    {
        return salesContractId;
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
    public void setProductNo(String productNo) 
    {
        this.productNo = productNo;
    }

    public String getProductNo() 
    {
        return productNo;
    }
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setMarking(String marking) 
    {
        this.marking = marking;
    }

    public String getMarking() 
    {
        return marking;
    }
    public void setOrderStatus(String orderStatus) 
    {
        this.orderStatus = orderStatus;
    }

    public String getOrderStatus() 
    {
        return orderStatus;
    }
    public void setInspectionDate(Date inspectionDate) 
    {
        this.inspectionDate = inspectionDate;
    }

    public Date getInspectionDate() 
    {
        return inspectionDate;
    }
    public void setBranchFactory(String branchFactory) 
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory() 
    {
        return branchFactory;
    }
    public void setForeignTrade(String foreignTrade) 
    {
        this.foreignTrade = foreignTrade;
    }

    public String getForeignTrade() 
    {
        return foreignTrade;
    }
    public void setFirmDate(Date firmDate) 
    {
        this.firmDate = firmDate;
    }

    public Date getFirmDate() 
    {
        return firmDate;
    }
    public void setOutPlanDate(Date outPlanDate) 
    {
        this.outPlanDate = outPlanDate;
    }

    public Date getOutPlanDate() 
    {
        return outPlanDate;
    }
    public void setOrderQuantity(BigDecimal orderQuantity) 
    {
        this.orderQuantity = orderQuantity;
    }

    public BigDecimal getOrderQuantity() 
    {
        return orderQuantity;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setOperator(String operator) 
    {
        this.operator = operator;
    }

    public String getOperator() 
    {
        return operator;
    }
    public void setOperatorDate(Date operatorDate) 
    {
        this.operatorDate = operatorDate;
    }

    public Date getOperatorDate() 
    {
        return operatorDate;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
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

    public List<ProductionPlanProcessDetail> getProductionPlanProcessDetailList()
    {
        return productionPlanProcessDetailList;
    }

    public void setProductionPlanProcessDetailList(List<ProductionPlanProcessDetail> productionPlanProcessDetailList)
    {
        this.productionPlanProcessDetailList = productionPlanProcessDetailList;
    }

    public String getParentMaterialCode() {
        return parentMaterialCode;
    }

    public void setParentMaterialCode(String parentMaterialCode) {
        this.parentMaterialCode = parentMaterialCode;
    }

    public String getProductionOrderNo() {
        return productionOrderNo;
    }

    public void setProductionOrderNo(String productionOrderNo) {
        this.productionOrderNo = productionOrderNo;
    }

    public String getRouteMaterialCode() {
        return routeMaterialCode;
    }

    public void setRouteMaterialCode(String routeMaterialCode) {
        this.routeMaterialCode = routeMaterialCode;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getFinishedProduct() {
        return finishedProduct;
    }

    public void setFinishedProduct(String finishedProduct) {
        this.finishedProduct = finishedProduct;
    }

    public String getFinishedPackagedProduct() {
        return finishedPackagedProduct;
    }

    public void setFinishedPackagedProduct(String finishedPackagedProduct) {
        this.finishedPackagedProduct = finishedPackagedProduct;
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
            .append("salesContractId", getSalesContractId())
            .append("salesDetailId", getSalesDetailId())
            .append("standardOrder", getStandardOrder())
            .append("productNo", getProductNo())
            .append("materialDescription", getMaterialDescription())
            .append("marking", getMarking())
            .append("orderStatus", getOrderStatus())
            .append("inspectionDate", getInspectionDate())
            .append("branchFactory", getBranchFactory())
            .append("foreignTrade", getForeignTrade())
            .append("firmDate", getFirmDate())
            .append("outPlanDate", getOutPlanDate())
            .append("orderQuantity", getOrderQuantity())
            .append("unit", getUnit())
            .append("operator", getOperator())
            .append("operatorDate", getOperatorDate())
            .append("formStatus", getFormStatus())
            .append("approvalDate", getApprovalDate())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .append("productionPlanProcessDetailList", getProductionPlanProcessDetailList())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产任务明细对象 production_task_detail
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public class ProductionTaskDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 生产计划ID */
    private Long productionPlanId;

    /** 生产计划工序ID */
    private Long productionPlanProcessId;

    /** 生产计划包装工序ID */
    private Long productionPlanPackagingProcessId;

    /** 生产任务转单ID */
    private Long productionTaskTransferId;

    /** 任务状态(发单、任务完成) */
    private String taskStatus;

    /** 分厂 */
    @Excel(name = "分厂")
    private String factory;

    /** 铁定船期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "铁定船期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date ironFixedShipDate;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productCode;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    private String materialType;

    /** 物料名称 */
    private String materialName;

    /** 物料图片路径 */
    private String materialImagePath;

    /** 色号 */
    @Excel(name = "色号")
    private String color;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    @Excel(name = "物料描述")
    private String materialDescription;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String toolingNumber;

    /** 铁线 */
    @Excel(name = "铁线")
    private String ironWire;

    /**
     * 订单需求数
     */
    private BigDecimal orderProductionRequirement;

    /** 生产数 */
    @Excel(name = "生产数")
    private BigDecimal productionQuantity;

    /** 已生产数 */
    @Excel(name = "已生产数")
    private BigDecimal producedQuantity;

    /** 已生产报工数 */
    private BigDecimal producedReportQuantity;

    /** 未生产数 */
    @Excel(name = "未生产数")
    private BigDecimal remainingQuantity;

    /** 生产PC数 */
    @Excel(name = "生产PC数")
    private Long productionPcQuantity;

    /** 定单原数量 */
    @Excel(name = "定单原数量")
    private Long originalOrderQuantity;

    /** 定单原数量 */
    @Excel(name = "定单原PC数量")
    private Long originalPcOrderQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /** 币种 */
    private String currency;

    /** 可超数量 */
    @Excel(name = "可超数量")
    private Integer excessQuantity;

    /** 丝印印网次数 */
    @Excel(name = "丝印印网次数")
    private Integer silkScreenCount;

    /** 生产定单进度 */
    @Excel(name = "生产定单进度")
    private String productionOrderProgress;

    /** 超期预警 */
    @Excel(name = "超期预警")
    private String overdueWarning;

    /** 货期号 */
    @Excel(name = "货期号")
    private String deliveryScheduleNumber;

    /** 需求单号 */
    @Excel(name = "需求单号")
    private String requisitionNumber;

    /** 机号 */
    @Excel(name = "机号")
    private String deviceNumber;

    /** 机器类型 */
    @Excel(name = "机器类型")
    private String machineType;

    /** 日产量 */
    @Excel(name = "日产量")
    private String dailyProduction;

    /** 单双色 */
    @Excel(name = "单双色")
    private String singleDoubleColor;

    /** 工序ID */
    private Long bomRouteId;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String bomRouteName;

    /** 工序编码 */
    private String bomRouteCode;

    /** 注 */
    @Excel(name = "注")
    private BigDecimal pour;

    /** 手数 */
    @Excel(name = "手数")
    private BigDecimal numberHands;

    /** 下部门 */
    @Excel(name = "下部门")
    private String nextDepartment;

    /** 印单日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "印单日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date printDate;

    /** 需时 */
    @Excel(name = "需时")
    private BigDecimal takeTime;

    /** 配套要求日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "配套要求日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date matchingRequestDate;

    /** 配套最晚日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "配套最晚日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date matchingLatestDate;

    /** 色号 */
    @Excel(name = "色号")
    private String colorNumber;

    /** 领料状态 */
    @Excel(name = "领料状态")
    private String materialRequisitionStatus;

    /** 排产日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "排产日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date schedulingDate;

    /** 验货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "验货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 目的地 */
    @Excel(name = "目的地")
    private String destination;

    /** 模具所属分厂 */
    @Excel(name = "模具所属分厂")
    private String factoryOfMold;

    /** 模具当前位置 */
    @Excel(name = "模具当前位置")
    private String moldLocation;

    /** 啤机出数 */
    @Excel(name = "啤机出数")
    private BigDecimal blowoutPerOutputCount;

    /** 每啤时间 */
    @Excel(name = "每啤时间")
    private BigDecimal blowoutPerBlowTime;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignFirmName;

    /** 唛名 */
    @Excel(name = "唛名")
    private String markName;

    /** 工序顺序号 */
    @Excel(name = "工序顺序号")
    private String routeProcessCode;

    /** 分单序号 */
    @Excel(name = "分单序号")
    private String subOrderNumber;

    /** Act */
    @Excel(name = "Act")
    private String act;

    /** 附件路径 */
    @Excel(name = "附件路径")
    private String attachmentPath;

    /** 模具类型 */
    @Excel(name = "模具类型")
    private String moldType;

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

    /** 关键词 */
    private String keyword;

    // 新增内部订单号字段
    private String innerOrder;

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
    public void setProductionPlanProcessId(Long productionPlanProcessId) 
    {
        this.productionPlanProcessId = productionPlanProcessId;
    }

    public BigDecimal getOrderProductionRequirement() {
        return orderProductionRequirement;
    }

    public void setOrderProductionRequirement(BigDecimal orderProductionRequirement) {
        this.orderProductionRequirement = orderProductionRequirement;
    }

    public Long getProductionPlanProcessId()
    {
        return productionPlanProcessId;
    }
    public void setProductionPlanPackagingProcessId(Long productionPlanPackagingProcessId) 
    {
        this.productionPlanPackagingProcessId = productionPlanPackagingProcessId;
    }

    public Long getProductionPlanPackagingProcessId() 
    {
        return productionPlanPackagingProcessId;
    }
    public void setTaskStatus(String taskStatus) 
    {
        this.taskStatus = taskStatus;
    }

    public Long getProductionTaskTransferId() {
        return productionTaskTransferId;
    }

    public void setProductionTaskTransferId(Long productionTaskTransferId) {
        this.productionTaskTransferId = productionTaskTransferId;
    }

    public String getTaskStatus()
    {
        return taskStatus;
    }
    public void setFactory(String factory) 
    {
        this.factory = factory;
    }

    public String getFactory() 
    {
        return factory;
    }
    public void setIronFixedShipDate(Date ironFixedShipDate) 
    {
        this.ironFixedShipDate = ironFixedShipDate;
    }

    public Date getIronFixedShipDate() 
    {
        return ironFixedShipDate;
    }
    public void setStandardOrder(String standardOrder) 
    {
        this.standardOrder = standardOrder;
    }

    public String getStandardOrder() 
    {
        return standardOrder;
    }
    public void setProductCode(String productCode) 
    {
        this.productCode = productCode;
    }

    public String getProductCode() 
    {
        return productCode;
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

    public String getAttachmentPath() {
        return attachmentPath;
    }

    public void setAttachmentPath(String attachmentPath) {
        this.attachmentPath = attachmentPath;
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
    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setToolingNumber(String toolingNumber) 
    {
        this.toolingNumber = toolingNumber;
    }

    public String getToolingNumber() 
    {
        return toolingNumber;
    }
    public void setIronWire(String ironWire) 
    {
        this.ironWire = ironWire;
    }

    public String getIronWire() 
    {
        return ironWire;
    }
    public void setProductionPcQuantity(Long productionPcQuantity)
    {
        this.productionPcQuantity = productionPcQuantity;
    }

    public Long getProductionPcQuantity() 
    {
        return productionPcQuantity;
    }
    public void setOriginalOrderQuantity(Long originalOrderQuantity) 
    {
        this.originalOrderQuantity = originalOrderQuantity;
    }

    public BigDecimal getProductionQuantity() {
        return productionQuantity;
    }

    public void setProductionQuantity(BigDecimal productionQuantity) {
        this.productionQuantity = productionQuantity;
    }

    public BigDecimal getProducedQuantity() {
        return producedQuantity;
    }

    public void setProducedQuantity(BigDecimal producedQuantity) {
        this.producedQuantity = producedQuantity;
    }

    public BigDecimal getProducedReportQuantity() {
        return producedReportQuantity;
    }

    public void setProducedReportQuantity(BigDecimal producedReportQuantity) {
        this.producedReportQuantity = producedReportQuantity;
    }

    public BigDecimal getRemainingQuantity() {
        return remainingQuantity;
    }

    public void setRemainingQuantity(BigDecimal remainingQuantity) {
        this.remainingQuantity = remainingQuantity;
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
    public void setProductionOrderProgress(String productionOrderProgress) 
    {
        this.productionOrderProgress = productionOrderProgress;
    }

    public String getProductionOrderProgress() 
    {
        return productionOrderProgress;
    }
    public void setOverdueWarning(String overdueWarning) 
    {
        this.overdueWarning = overdueWarning;
    }

    public String getOverdueWarning() 
    {
        return overdueWarning;
    }
    public void setDeliveryScheduleNumber(String deliveryScheduleNumber) 
    {
        this.deliveryScheduleNumber = deliveryScheduleNumber;
    }

    public String getMaterialImagePath() {
        return materialImagePath;
    }

    public void setMaterialImagePath(String materialImagePath) {
        this.materialImagePath = materialImagePath;
    }

    public String getDeliveryScheduleNumber()
    {
        return deliveryScheduleNumber;
    }
    public void setRequisitionNumber(String requisitionNumber) 
    {
        this.requisitionNumber = requisitionNumber;
    }

    public String getRequisitionNumber() 
    {
        return requisitionNumber;
    }
    public void setDeviceNumber(String deviceNumber) 
    {
        this.deviceNumber = deviceNumber;
    }

    public String getDeviceNumber() 
    {
        return deviceNumber;
    }
    public void setMachineType(String machineType) 
    {
        this.machineType = machineType;
    }

    public String getMachineType() 
    {
        return machineType;
    }
    public void setDailyProduction(String dailyProduction) 
    {
        this.dailyProduction = dailyProduction;
    }

    public String getDailyProduction() 
    {
        return dailyProduction;
    }
    public void setSingleDoubleColor(String singleDoubleColor) 
    {
        this.singleDoubleColor = singleDoubleColor;
    }

    public String getSingleDoubleColor() 
    {
        return singleDoubleColor;
    }
    public void setBomRouteName(String bomRouteName)
    {
        this.bomRouteName = bomRouteName;
    }

    public Long getBomRouteId() {
        return bomRouteId;
    }

    public void setBomRouteId(Long bomRouteId) {
        this.bomRouteId = bomRouteId;
    }

    public Long getOriginalPcOrderQuantity() {
        return originalPcOrderQuantity;
    }

    public void setOriginalPcOrderQuantity(Long originalPcOrderQuantity) {
        this.originalPcOrderQuantity = originalPcOrderQuantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public Integer getExcessQuantity() {
        return excessQuantity;
    }

    public void setExcessQuantity(Integer excessQuantity) {
        this.excessQuantity = excessQuantity;
    }

    public Integer getSilkScreenCount() {
        return silkScreenCount;
    }

    public void setSilkScreenCount(Integer silkScreenCount) {
        this.silkScreenCount = silkScreenCount;
    }

    public String getBomRouteName()
    {
        return bomRouteName;
    }
    public void setPour(BigDecimal pour) 
    {
        this.pour = pour;
    }

    public BigDecimal getPour() 
    {
        return pour;
    }
    public void setNumberHands(BigDecimal numberHands) 
    {
        this.numberHands = numberHands;
    }

    public BigDecimal getNumberHands() 
    {
        return numberHands;
    }
    public void setNextDepartment(String nextDepartment) 
    {
        this.nextDepartment = nextDepartment;
    }

    public String getNextDepartment() 
    {
        return nextDepartment;
    }
    public void setPrintDate(Date printDate) 
    {
        this.printDate = printDate;
    }

    public Date getPrintDate() 
    {
        return printDate;
    }
    public void setTakeTime(BigDecimal takeTime) 
    {
        this.takeTime = takeTime;
    }

    public BigDecimal getTakeTime() 
    {
        return takeTime;
    }
    public void setMatchingRequestDate(Date matchingRequestDate) 
    {
        this.matchingRequestDate = matchingRequestDate;
    }

    public Date getMatchingRequestDate() 
    {
        return matchingRequestDate;
    }
    public void setMatchingLatestDate(Date matchingLatestDate) 
    {
        this.matchingLatestDate = matchingLatestDate;
    }

    public Date getMatchingLatestDate() 
    {
        return matchingLatestDate;
    }
    public void setColorNumber(String colorNumber) 
    {
        this.colorNumber = colorNumber;
    }

    public String getColorNumber() 
    {
        return colorNumber;
    }
    public void setMaterialRequisitionStatus(String materialRequisitionStatus) 
    {
        this.materialRequisitionStatus = materialRequisitionStatus;
    }

    public String getMaterialRequisitionStatus()
    {
        return materialRequisitionStatus;
    }
    public void setSchedulingDate(Date schedulingDate) 
    {
        this.schedulingDate = schedulingDate;
    }

    public Date getSchedulingDate() 
    {
        return schedulingDate;
    }
    public void setDestination(String destination) 
    {
        this.destination = destination;
    }

    public String getDestination() 
    {
        return destination;
    }
    public void setFactoryOfMold(String factoryOfMold) 
    {
        this.factoryOfMold = factoryOfMold;
    }

    public String getFactoryOfMold() 
    {
        return factoryOfMold;
    }
    public void setMoldLocation(String moldLocation) 
    {
        this.moldLocation = moldLocation;
    }

    public String getMoldLocation() 
    {
        return moldLocation;
    }
    public void setBlowoutPerOutputCount(BigDecimal blowoutPerOutputCount) 
    {
        this.blowoutPerOutputCount = blowoutPerOutputCount;
    }

    public String getSalesNumber() {
        return salesNumber;
    }

    public void setSalesNumber(String salesNumber) {
        this.salesNumber = salesNumber;
    }

    public BigDecimal getBlowoutPerOutputCount()
    {
        return blowoutPerOutputCount;
    }
    public void setBlowoutPerBlowTime(BigDecimal blowoutPerBlowTime) 
    {
        this.blowoutPerBlowTime = blowoutPerBlowTime;
    }

    public BigDecimal getBlowoutPerBlowTime() 
    {
        return blowoutPerBlowTime;
    }
    public void setForeignFirmName(String foreignFirmName) 
    {
        this.foreignFirmName = foreignFirmName;
    }

    public String getForeignFirmName() 
    {
        return foreignFirmName;
    }
    public void setMarkName(String markName) 
    {
        this.markName = markName;
    }

    public String getMarkName() 
    {
        return markName;
    }
    public void setRouteProcessCode(String routeProcessCode) 
    {
        this.routeProcessCode = routeProcessCode;
    }

    public String getRouteProcessCode() 
    {
        return routeProcessCode;
    }
    public void setSubOrderNumber(String subOrderNumber) 
    {
        this.subOrderNumber = subOrderNumber;
    }

    public String getSubOrderNumber() 
    {
        return subOrderNumber;
    }
    public void setAct(String act) 
    {
        this.act = act;
    }

    public String getAct() 
    {
        return act;
    }
    public void setMoldType(String moldType) 
    {
        this.moldType = moldType;
    }

    public String getMoldType() 
    {
        return moldType;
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

    public Date getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(Date inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public List<ProductionTaskRoute> getProductionTaskRouteList() {
        return productionTaskRouteList;
    }

    public void setProductionTaskRouteList(List<ProductionTaskRoute> productionTaskRouteList) {
        this.productionTaskRouteList = productionTaskRouteList;
    }

    public String getBomRouteCode() {
        return bomRouteCode;
    }

    public void setBomRouteCode(String bomRouteCode) {
        this.bomRouteCode = bomRouteCode;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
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
            .append("productionPlanId", getProductionPlanId())
            .append("productionPlanProcessId", getProductionPlanProcessId())
            .append("productionPlanPackagingProcessId", getProductionPlanPackagingProcessId())
            .append("taskStatus", getTaskStatus())
            .append("factory", getFactory())
            .append("ironFixedShipDate", getIronFixedShipDate())
            .append("standardOrder", getStandardOrder())
            .append("productCode", getProductCode())
            .append("productionOrder", getProductionOrder())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("color", getColor())
            .append("workCenter", getWorkCenter())
            .append("materialDescription", getMaterialDescription())
            .append("toolingNumber", getToolingNumber())
            .append("ironWire", getIronWire())
            .append("productionQuantity", getProductionQuantity())
            .append("producedQuantity", getProducedQuantity())
            .append("remainingQuantity", getRemainingQuantity())
            .append("productionPcQuantity", getProductionPcQuantity())
            .append("originalOrderQuantity", getOriginalOrderQuantity())
            .append("unit", getUnit())
            .append("productionOrderProgress", getProductionOrderProgress())
            .append("overdueWarning", getOverdueWarning())
            .append("deliveryScheduleNumber", getDeliveryScheduleNumber())
            .append("requisitionNumber", getRequisitionNumber())
            .append("deviceNumber", getDeviceNumber())
            .append("machineType", getMachineType())
            .append("dailyProduction", getDailyProduction())
            .append("singleDoubleColor", getSingleDoubleColor())
            .append("bomRouteId", getBomRouteId())
            .append("bomRouteName", getBomRouteName())
            .append("pour", getPour())
            .append("numberHands", getNumberHands())
            .append("nextDepartment", getNextDepartment())
            .append("printDate", getPrintDate())
            .append("takeTime", getTakeTime())
            .append("matchingRequestDate", getMatchingRequestDate())
            .append("matchingLatestDate", getMatchingLatestDate())
            .append("colorNumber", getColorNumber())
            .append("materialRequisitionStatus", getMaterialRequisitionStatus())
            .append("schedulingDate", getSchedulingDate())
            .append("destination", getDestination())
            .append("factoryOfMold", getFactoryOfMold())
            .append("moldLocation", getMoldLocation())
            .append("blowoutPerOutputCount", getBlowoutPerOutputCount())
            .append("blowoutPerBlowTime", getBlowoutPerBlowTime())
            .append("foreignFirmName", getForeignFirmName())
            .append("markName", getMarkName())
            .append("routeProcessCode", getRouteProcessCode())
            .append("subOrderNumber", getSubOrderNumber())
            .append("act", getAct())
            .append("moldType", getMoldType())
            .append("temporaryTask", getTemporaryTask())
            .append("documentStatus", getDocumentStatus())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

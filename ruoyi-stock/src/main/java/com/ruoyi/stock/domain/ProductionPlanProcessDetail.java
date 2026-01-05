package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产计划工序明细对象 production_plan_process_detail
 * 
 * @author ruoyi
 * @date 2024-03-09
 */
public class ProductionPlanProcessDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 生产计划ID */
    @Excel(name = "生产计划ID")
    private Long productionPlanId;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 生产订单号 */
    @Excel(name = "生产订单号")
    private String productionOrderNo;

    private String standardOrder;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 产品货号 */
    private String productNo;

    /** 物料ID */
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    private String materialType;

    /** 物料名称 */
    private String materialName;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 生产工作中心 */
    @Excel(name = "生产工作中心")
    private String productionWorkCenter;

    /** 下部门 */
    @Excel(name = "下部门")
    private String lowerDepartment;

    /** 生产顺序 */
    @Excel(name = "生产顺序")
    private String productionSequence;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String toolingNumber;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String toolingName;

    /** BOM工序ID */
    @Excel(name = "BOM工序ID")
    private Long bomProcessId;

    /** 工序编号 */
    @Excel(name = "工序编号")
    private String processCode;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 色号编码 */
    @Excel(name = "色号编码")
    private String colorCode;

    /** 色号 */
    @Excel(name = "色号")
    private String color;

    /** 订单生产需求数 */
    @Excel(name = "订单生产需求数")
    private BigDecimal orderProductionRequirement;

    /** 生产PC数 */
    @Excel(name = "生产PC数")
    private BigDecimal productionPcNumber;

    /** 生产数 */
    @Excel(name = "生产数")
    private BigDecimal productionNumber;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 配套日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "配套日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date matchingDate;

    /** 最晚配套日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "最晚配套日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date latestMatchingDate;

    /** 货期号 */
    @Excel(name = "货期号")
    private String deliveryDateNumber;

    /** 需时 */
    @Excel(name = "需时")
    private BigDecimal takeTime;

    /** 日产量 */
    @Excel(name = "日产量")
    private BigDecimal dayProductionQuantity;

    /** 啤机出数 */
    @Excel(name = "啤机出数")
    private BigDecimal blowoutPerOutputCount;

    /** 啤机每啤时间 */
    @Excel(name = "啤机每啤时间")
    private BigDecimal blowoutPerBlowTime;

    /** 丝印印网次数 */
    @Excel(name = "丝印印网次数")
    private Integer silkScreenCount;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    public String getSalesNumber() {
        return salesNumber;
    }

    public void setSalesNumber(String salesNumber) {
        this.salesNumber = salesNumber;
    }

    public String getProductNo() {
        return productNo;
    }

    public void setProductNo(String productNo) {
        this.productNo = productNo;
    }

    public String getStandardOrder() {
        return standardOrder;
    }

    public void setStandardOrder(String standardOrder) {
        this.standardOrder = standardOrder;
    }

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

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public Long getProductionPlanId()
    {
        return productionPlanId;
    }
    public void setSalesDetailId(Long salesDetailId) 
    {
        this.salesDetailId = salesDetailId;
    }

    public Long getSalesDetailId() 
    {
        return salesDetailId;
    }
    public void setBomProcessId(Long bomProcessId) 
    {
        this.bomProcessId = bomProcessId;
    }

    public Long getBomProcessId() 
    {
        return bomProcessId;
    }
    public void setProductionOrderNo(String productionOrderNo) 
    {
        this.productionOrderNo = productionOrderNo;
    }

    public String getProductionOrderNo() 
    {
        return productionOrderNo;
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
    public void setBranchFactory(String branchFactory) 
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory() 
    {
        return branchFactory;
    }
    public void setProductionWorkCenter(String productionWorkCenter) 
    {
        this.productionWorkCenter = productionWorkCenter;
    }

    public Integer getSilkScreenCount() {
        return silkScreenCount;
    }

    public void setSilkScreenCount(Integer silkScreenCount) {
        this.silkScreenCount = silkScreenCount;
    }

    public Date getMatchingDate() {
        return matchingDate;
    }

    public void setMatchingDate(Date matchingDate) {
        this.matchingDate = matchingDate;
    }

    public Date getLatestMatchingDate() {
        return latestMatchingDate;
    }

    public void setLatestMatchingDate(Date latestMatchingDate) {
        this.latestMatchingDate = latestMatchingDate;
    }

    public String getDeliveryDateNumber() {
        return deliveryDateNumber;
    }

    public void setDeliveryDateNumber(String deliveryDateNumber) {
        this.deliveryDateNumber = deliveryDateNumber;
    }

    public BigDecimal getTakeTime() {
        return takeTime;
    }

    public void setTakeTime(BigDecimal takeTime) {
        this.takeTime = takeTime;
    }

    public String getProductionWorkCenter()
    {
        return productionWorkCenter;
    }
    public void setLowerDepartment(String lowerDepartment) 
    {
        this.lowerDepartment = lowerDepartment;
    }

    public String getLowerDepartment() 
    {
        return lowerDepartment;
    }
    public void setToolingNumber(String toolingNumber)
    {
        this.toolingNumber = toolingNumber;
    }

    public String getProductionSequence() {
        return productionSequence;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public void setProductionSequence(String productionSequence) {
        this.productionSequence = productionSequence;
    }

    public String getProcessName()
    {
        return processName;
    }
    public void setColorCode(String colorCode) 
    {
        this.colorCode = colorCode;
    }

    public String getColorCode() 
    {
        return colorCode;
    }
    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }
    public void setOrderProductionRequirement(BigDecimal orderProductionRequirement) 
    {
        this.orderProductionRequirement = orderProductionRequirement;
    }

    public BigDecimal getProductionPcNumber() {
        return productionPcNumber;
    }

    public void setProductionPcNumber(BigDecimal productionPcNumber) {
        this.productionPcNumber = productionPcNumber;
    }

    public BigDecimal getProductionNumber() {
        return productionNumber;
    }

    public void setProductionNumber(BigDecimal productionNumber) {
        this.productionNumber = productionNumber;
    }

    public String getProductionUnit() {
        return productionUnit;
    }

    public void setProductionUnit(String productionUnit) {
        this.productionUnit = productionUnit;
    }

    public BigDecimal getOrderProductionRequirement()
    {
        return orderProductionRequirement;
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

    public BigDecimal getDayProductionQuantity() {
        return dayProductionQuantity;
    }

    public void setDayProductionQuantity(BigDecimal dayProductionQuantity) {
        this.dayProductionQuantity = dayProductionQuantity;
    }

    public String getToolingNumber() {
        return toolingNumber;
    }

    public String getToolingName() {
        return toolingName;
    }

    public void setToolingName(String toolingName) {
        this.toolingName = toolingName;
    }

    public String getProcessCode() {
        return processCode;
    }

    public void setProcessCode(String processCode) {
        this.processCode = processCode;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public BigDecimal getBlowoutPerOutputCount() {
        return blowoutPerOutputCount;
    }

    public void setBlowoutPerOutputCount(BigDecimal blowoutPerOutputCount) {
        this.blowoutPerOutputCount = blowoutPerOutputCount;
    }

    public BigDecimal getBlowoutPerBlowTime() {
        return blowoutPerBlowTime;
    }

    public void setBlowoutPerBlowTime(BigDecimal blowoutPerBlowTime) {
        this.blowoutPerBlowTime = blowoutPerBlowTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionPlanId", getProductionPlanId())
            .append("salesDetailId", getSalesDetailId())
            .append("bomProcessId", getBomProcessId())
            .append("productionOrderNo", getProductionOrderNo())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("branchFactory", getBranchFactory())
            .append("productionWorkCenter", getProductionWorkCenter())
            .append("lowerDepartment", getLowerDepartment())
            .append("productionSequence", getProductionSequence())
            .append("processName", getProcessName())
            .append("colorCode", getColorCode())
            .append("color", getColor())
            .append("orderProductionRequirement", getOrderProductionRequirement())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

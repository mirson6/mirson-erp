package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产计划包装工序对象 production_plan_packaging_route
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
public class ProductionPlanPackagingRoute extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 工序ID **/
    private Long bomRouteId;

    /** 工序编码 **/
    private String bomRouteCode;

    /** 工序名称 **/
    private String bomRouteName;

    /** 生产计划ID */
    @Excel(name = "生产计划ID")
    private Long productionPlanId;

    /** 销售明细ID */
    @Excel(name = "销售明细ID")
    private Long salesDetailId;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    private String standardOrder;

    /** 产品货号 */
    private String productNo;

    /** 生产订单号 */
    @Excel(name = "生产订单号")
    private String productionOrderNo;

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

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 尺码簿序号 */
    @Excel(name = "尺码簿序号")
    private String sizeBookNo;

    /** 包装工序 */
    @Excel(name = "包装工序")
    private String packagingProcess;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 生产工作中心 */
    @Excel(name = "生产工作中心")
    private String productionWorkCenter;

    /** 订单需求数 */
    @Excel(name = "订单需求数")
    private BigDecimal orderRequirement;

    /** 生产PC数 */
    @Excel(name = "生产PC数")
    private BigDecimal productionPcNumber;

    /** 生产数 */
    @Excel(name = "生产数")
    private BigDecimal productionNumber;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 原定单数量 */
    @Excel(name = "原定单数量")
    private BigDecimal originalOrderQuantity;

    /** 丝印印网次数 */
    @Excel(name = "丝印印网次数")
    private Integer silkScreenCount;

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

    public Long getBomRouteId() {
        return bomRouteId;
    }

    public void setBomRouteId(Long bomRouteId) {
        this.bomRouteId = bomRouteId;
    }

    public String getBomRouteCode() {
        return bomRouteCode;
    }

    public void setBomRouteCode(String bomRouteCode) {
        this.bomRouteCode = bomRouteCode;
    }

    public String getBomRouteName() {
        return bomRouteName;
    }

    public void setBomRouteName(String bomRouteName) {
        this.bomRouteName = bomRouteName;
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
    public void setProductionOrderNo(String productionOrderNo) 
    {
        this.productionOrderNo = productionOrderNo;
    }

    public String getProductionOrderNo() 
    {
        return productionOrderNo;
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
    public void setMaterialDescription(String materialDescription) 
    {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() 
    {
        return materialDescription;
    }
    public void setSizeBookNo(String sizeBookNo) 
    {
        this.sizeBookNo = sizeBookNo;
    }

    public String getSizeBookNo() 
    {
        return sizeBookNo;
    }
    public void setPackagingProcess(String packagingProcess) 
    {
        this.packagingProcess = packagingProcess;
    }

    public String getPackagingProcess() 
    {
        return packagingProcess;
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

    public String getProductionWorkCenter()
    {
        return productionWorkCenter;
    }
    public void setOrderRequirement(BigDecimal orderRequirement) 
    {
        this.orderRequirement = orderRequirement;
    }

    public BigDecimal getOrderRequirement() 
    {
        return orderRequirement;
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

    public String getBasicUnit() {
        return basicUnit;
    }

    public void setBasicUnit(String basicUnit) {
        this.basicUnit = basicUnit;
    }

    public String getProductionUnit() {
        return productionUnit;
    }

    public void setProductionUnit(String productionUnit) {
        this.productionUnit = productionUnit;
    }

    public String getPurchaseUnit() {
        return purchaseUnit;
    }

    public void setPurchaseUnit(String purchaseUnit) {
        this.purchaseUnit = purchaseUnit;
    }

    public BigDecimal getOriginalOrderQuantity() {
        return originalOrderQuantity;
    }

    public void setOriginalOrderQuantity(BigDecimal originalOrderQuantity) {
        this.originalOrderQuantity = originalOrderQuantity;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("productionPlanId", getProductionPlanId())
            .append("salesDetailId", getSalesDetailId())
            .append("productionOrderNo", getProductionOrderNo())
            .append("materialId", getMaterialId())
            .append("materialCode", getMaterialCode())
            .append("materialDescription", getMaterialDescription())
            .append("sizeBookNo", getSizeBookNo())
            .append("packagingProcess", getPackagingProcess())
            .append("branchFactory", getBranchFactory())
            .append("productionWorkCenter", getProductionWorkCenter())
            .append("orderRequirement", getOrderRequirement())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

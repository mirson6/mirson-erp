package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 尺码簿的工序路线对象 size_book_route
 * 
 * @author ruoyi
 * @date 2025-03-06
 */
public class SizeBookRoute extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 尺码簿主键 */
    @Excel(name = "尺码簿主键")
    private Long sizeBookId;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNo;

    /** 客户编码 */
    @Excel(name = "客户编码")
    private String customerCode;

    /** 顺序号 */
    @Excel(name = "顺序号")
    private String sequenceNumber;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 工序编码 */
    @Excel(name = "工序编码")
    private String processCode;

    /** 物料工序编码 */
    @Excel(name = "物料工序编码")
    private String materialProcessCode;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 工作中心 */
    @Excel(name = "生产工作中心")
    private String workCenter;

    /** 下部门 */
    @Excel(name = "下部门")
    private String nextDepartment;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldCode;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String moldName;

    /** 包胶线规格/色号 */
    @Excel(name = "包胶线规格/色号")
    private String colorNumber;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 工序详情 */
    @Excel(name = "工序详情")
    private String routeDetail;

    /** 是否成品 */
    @Excel(name = "是否成品")
    private String isFinishedProduct;

    /** 色方 */
    @Excel(name = "色方")
    private String colorFormula;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 每枝用量 */
    @Excel(name = "每枝用量")
    private Long perBranchNum;

    /** 配件数量 */
    @Excel(name = "配件数量")
    private Long partsNum;

    /** 配件单位 */
    @Excel(name = "配件单位")
    private String partsUnit;

    /** 操作顺序 */
    @Excel(name = "操作顺序")
    private String optOperation;

    /** 啤机出数 */
    @Excel(name = "啤机出数")
    private BigDecimal blowoutPerOutputCount;

    /** 啤机毛重 */
    @Excel(name = "啤机毛重")
    private BigDecimal blowoutGrossWeight;

    /** 啤机净重 */
    @Excel(name = "啤机净重")
    private BigDecimal blowoutNetWeight;

    /** 啤机净塑胶 */
    @Excel(name = "啤机净塑胶")
    private BigDecimal blowoutNetPlastic;

    /** 啤机每啤时间 */
    @Excel(name = "啤机每啤时间")
    private BigDecimal blowoutPerBlowTime;

    /** 定型每定片数 */
    @Excel(name = "定型每定片数")
    private Long shapingPerShapingPieceCount;

    /** 定型模具孔数 */
    @Excel(name = "定型模具孔数")
    private Long shapingMoldHoleCount;

    /** 定型每孔片数 */
    @Excel(name = "定型每孔片数")
    private Long shapingPerHolePieceCount;

    /** 定型大单时间 */
    @Excel(name = "定型大单时间")
    private BigDecimal shapingLargeOrderTime;

    /** 定型每定时间 */
    @Excel(name = "定型每定时间")
    private BigDecimal shapingPerOrderTime;

    /** 定型上模温度 */
    @Excel(name = "定型上模温度")
    private BigDecimal topTemperature;

    /** 定型下模温度 */
    @Excel(name = "定型下模温度")
    private BigDecimal downTemperature;

    /** 效果每枝用量 */
    @Excel(name = "效果每枝用量")
    private Long effectPerBranchUsage;

    /** 效果插位数量或出数 */
    @Excel(name = "效果插位数量或出数")
    private Long effectInsertionCountOutput;

    /** 效果手数或生产时间 */
    @Excel(name = "效果手数或生产时间")
    private BigDecimal effectHandsProductionTime;

    /** 效果大单手数或生产时间 */
    @Excel(name = "效果大单手数或生产时间")
    private BigDecimal effectLargeOrderProductionTime;

    /** 效果真实手数或生产时间 */
    @Excel(name = "效果真实手数或生产时间")
    private BigDecimal effectRealHandsProductionTime;

    /** 效果用胶量 */
    @Excel(name = "效果用胶量")
    private Long effectGlueAmount;

    /** 效果插位类别 */
    @Excel(name = "效果插位类别")
    private String effectInsertionCategory;

    /** 丝印每码平方寸 */
    @Excel(name = "丝印每码平方寸")
    private Long silkScreenPerSquareInch;

    /** 丝印每码片数 */
    @Excel(name = "丝印每码片数")
    private Long silkScreenPerPieceCount;

    /** 丝印每码用料 */
    @Excel(name = "丝印每码用料")
    private Long silkScreenPerPieceMaterial;

    /** 丝印每码时间 */
    @Excel(name = "丝印每码时间")
    private BigDecimal silkScreenPerPieceTime;

    /** 丝印大单时间 */
    @Excel(name = "丝印大单时间")
    private BigDecimal silkScreenLargeOrderTime;

    /** 丝印真实每板时间 */
    @Excel(name = "丝印真实每板时间")
    private BigDecimal silkScreenRealTimePerBoard;

    /** 丝印板尺寸 */
    @Excel(name = "丝印板尺寸")
    private String silkScreenBoardSize;

    /** 丝印新旧价 */
    @Excel(name = "丝印新旧价")
    private BigDecimal silkScreenPrice;

    /** 丝印印网次数 */
    @Excel(name = "丝印印网次数")
    private Long silkScreenCount;

    /** 冲床新模号 */
    @Excel(name = "冲床新模号")
    private String punchingNewToolingNumber;

    /** 冲床模具孔数 */
    @Excel(name = "冲床模具孔数")
    private Long punchingMoldHoleCount;

    /** 冲床每孔片数 */
    @Excel(name = "冲床每孔片数")
    private Long punchingPerHolePieceCount;

    /** 冲床每刀片数 */
    @Excel(name = "冲床每刀片数")
    private Long punchDieBladeCount;

    /** 冲床每孔重量 */
    @Excel(name = "冲床每孔重量")
    private Long punchingPerHoleWeight;

    /** 冲床每扎片数 */
    @Excel(name = "冲床每扎片数")
    private Long punchDiePiecesPerBatch;

    /** 冲床每码片数 */
    @Excel(name = "冲床每码片数")
    private Long punchingPerMeterPieceCount;

    /** 冲床色号 */
    @Excel(name = "冲床色号")
    private String punchingColorNumber;

    /** 冲床每刀时间 */
    @Excel(name = "冲床每刀时间")
    private BigDecimal punchingPerCutTime;

    /** 染色每扎片数 */
    @Excel(name = "染色每扎片数")
    private Long dyeingPerBalePieceCount;

    /** 染色色号编码 */
    @Excel(name = "染色色号编码")
    private String dyeingColorNumberCode;

    /** 染色色号 */
    @Excel(name = "染色色号")
    private String dyeingColorNumber;

    /** 包装每盒用量 */
    @Excel(name = "包装每盒用量")
    private BigDecimal packagingPerBoxUsage;

    /** 包装手数 */
    @Excel(name = "包装手数")
    private BigDecimal packagingManipulation;

    /** 包装外箱枝数 */
    @Excel(name = "包装部外箱枝数")
    private Long outerBoxBranches;

    /** 包装内盒枝数 */
    @Excel(name = "包装部内盒枝数")
    private Long innerBoxBranches;

    /** 射骨出数 */
    @Excel(name = "射骨出数")
    private Long bonePerOutputCount;

    /** 射骨毛重 */
    @Excel(name = "射骨毛重")
    private Long boneGrossWeight;

    /** 射骨净重 */
    @Excel(name = "射骨净重")
    private Long boneNetWeight;

    /** 射骨净塑胶 */
    @Excel(name = "射骨净塑胶")
    private Long boneNetPlastic;

    /** 射骨每啤时间 */
    @Excel(name = "射骨每啤时间")
    private BigDecimal bonePerBlowTime;

    /** 水口出数 */
    @Excel(name = "水口出数")
    private Long waterOutCount;

    /** 水口毛重 */
    @Excel(name = "水口毛重")
    private BigDecimal waterOutGrossWeight;

    /** 水口净重 */
    @Excel(name = "水口净重")
    private BigDecimal waterOutNetWeight;

    /** 水口料重 */
    @Excel(name = "水口料重")
    private BigDecimal waterOutMaterialWeight;

    /** 水口时间 */
    @Excel(name = "水口时间")
    private BigDecimal waterOutTime;

    /** 铁线手数或生产时间 */
    @Excel(name = "铁线手数或生产时间")
    private BigDecimal ironHandsProductionTime;

    /** 铁线大单手数或生产时间 */
    @Excel(name = "铁线大单手数或生产时间")
    private BigDecimal ironLargeOrderProductionTime;

    /** 铁线真实手数或生产时间 */
    @Excel(name = "铁线真实手数或生产时间")
    private BigDecimal ironRealHandsProductionTime;

    /** 铁线插位数量或出数 */
    @Excel(name = "铁线插位数量或出数")
    private Long ironInsertionCountOutput;

    /** 铁线重量/g */
    @Excel(name = "铁线重量/g")
    private Long ironWeight;

    /** 铁线数量/g */
    @Excel(name = "铁线数量/g")
    private Long ironQuantity;

    /** 组装每枝用量 */
    @Excel(name = "组装每枝用量")
    private Long assemPerBranchUsage;

    /** 组装插位数量或出数 */
    @Excel(name = "组装插位数量或出数")
    private Long assemInsertionCountOutput;

    /** 组装手数或生产时间 */
    @Excel(name = "组装手数或生产时间")
    private BigDecimal assemHandsProductionTime;

    /** 组装大单手数或生产时间 */
    @Excel(name = "组装大单手数或生产时间")
    private BigDecimal assemLargeOrderProductionTime;

    /** 组装真实手数或生产时间 */
    @Excel(name = "组装真实手数或生产时间")
    private BigDecimal assemRealHandsProductionTime;

    /** 组装用胶量 */
    @Excel(name = "组装用胶量")
    private BigDecimal assemGlueAmount;

    /** 组装插位类别 */
    @Excel(name = "组装插位类别")
    private String assemInsertionCategory;

    /** 配件名称 */
    @Excel(name = "配件名称")
    private String assemPartsName;

    /** 操作工序 */
    @Excel(name = "操作工序")
    private String assemOptSequence;

    /** 旧工模编号 */
    @Excel(name = "旧工模编号")
    private String oldToolingNumber;

    /** 损耗 */
    @Excel(name = "损耗")
    private BigDecimal loss;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setSizeBookId(Long sizeBookId) 
    {
        this.sizeBookId = sizeBookId;
    }

    public Long getSizeBookId() 
    {
        return sizeBookId;
    }
    public void setProductNo(String productNo) 
    {
        this.productNo = productNo;
    }

    public String getProductNo() 
    {
        return productNo;
    }
    public void setCustomerCode(String customerCode) 
    {
        this.customerCode = customerCode;
    }

    public String getCustomerCode() 
    {
        return customerCode;
    }
    public void setSequenceNumber(String sequenceNumber) 
    {
        this.sequenceNumber = sequenceNumber;
    }

    public String getSequenceNumber() 
    {
        return sequenceNumber;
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
    public void setMaterialProcessCode(String materialProcessCode) 
    {
        this.materialProcessCode = materialProcessCode;
    }

    public String getMaterialProcessCode() 
    {
        return materialProcessCode;
    }
    public void setMaterialName(String materialName) 
    {
        this.materialName = materialName;
    }

    public String getMaterialName() 
    {
        return materialName;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setNextDepartment(String nextDepartment) 
    {
        this.nextDepartment = nextDepartment;
    }

    public String getNextDepartment() 
    {
        return nextDepartment;
    }
    public void setMoldCode(String moldCode) 
    {
        this.moldCode = moldCode;
    }

    public String getMoldCode() 
    {
        return moldCode;
    }
    public void setMoldName(String moldName) 
    {
        this.moldName = moldName;
    }

    public String getMoldName() 
    {
        return moldName;
    }
    public void setColorNumber(String colorNumber) 
    {
        this.colorNumber = colorNumber;
    }

    public String getColorNumber() 
    {
        return colorNumber;
    }
    public void setProcessName(String processName) 
    {
        this.processName = processName;
    }

    public String getProcessName() 
    {
        return processName;
    }
    public void setRouteDetail(String routeDetail) 
    {
        this.routeDetail = routeDetail;
    }

    public String getRouteDetail() 
    {
        return routeDetail;
    }
    public void setIsFinishedProduct(String isFinishedProduct) 
    {
        this.isFinishedProduct = isFinishedProduct;
    }

    public String getIsFinishedProduct() 
    {
        return isFinishedProduct;
    }
    public void setColorFormula(String colorFormula) 
    {
        this.colorFormula = colorFormula;
    }

    public String getColorFormula() 
    {
        return colorFormula;
    }
    public void setUnit(String unit) 
    {
        this.unit = unit;
    }

    public String getUnit() 
    {
        return unit;
    }
    public void setPerBranchNum(Long perBranchNum) 
    {
        this.perBranchNum = perBranchNum;
    }

    public Long getPerBranchNum() 
    {
        return perBranchNum;
    }
    public void setPartsNum(Long partsNum) 
    {
        this.partsNum = partsNum;
    }

    public Long getPartsNum() 
    {
        return partsNum;
    }
    public void setPartsUnit(String partsUnit) 
    {
        this.partsUnit = partsUnit;
    }

    public String getPartsUnit() 
    {
        return partsUnit;
    }
    public void setOptOperation(String optOperation) 
    {
        this.optOperation = optOperation;
    }

    public String getOptOperation() 
    {
        return optOperation;
    }
    public void setBlowoutPerOutputCount(BigDecimal blowoutPerOutputCount) 
    {
        this.blowoutPerOutputCount = blowoutPerOutputCount;
    }

    public BigDecimal getBlowoutPerOutputCount() 
    {
        return blowoutPerOutputCount;
    }
    public void setBlowoutGrossWeight(BigDecimal blowoutGrossWeight) 
    {
        this.blowoutGrossWeight = blowoutGrossWeight;
    }

    public BigDecimal getBlowoutGrossWeight() 
    {
        return blowoutGrossWeight;
    }
    public void setBlowoutNetWeight(BigDecimal blowoutNetWeight) 
    {
        this.blowoutNetWeight = blowoutNetWeight;
    }

    public BigDecimal getBlowoutNetWeight() 
    {
        return blowoutNetWeight;
    }
    public void setBlowoutNetPlastic(BigDecimal blowoutNetPlastic) 
    {
        this.blowoutNetPlastic = blowoutNetPlastic;
    }

    public BigDecimal getBlowoutNetPlastic() 
    {
        return blowoutNetPlastic;
    }
    public void setBlowoutPerBlowTime(BigDecimal blowoutPerBlowTime) 
    {
        this.blowoutPerBlowTime = blowoutPerBlowTime;
    }

    public BigDecimal getBlowoutPerBlowTime() 
    {
        return blowoutPerBlowTime;
    }
    public void setShapingPerShapingPieceCount(Long shapingPerShapingPieceCount) 
    {
        this.shapingPerShapingPieceCount = shapingPerShapingPieceCount;
    }

    public Long getShapingPerShapingPieceCount() 
    {
        return shapingPerShapingPieceCount;
    }
    public void setShapingMoldHoleCount(Long shapingMoldHoleCount) 
    {
        this.shapingMoldHoleCount = shapingMoldHoleCount;
    }

    public Long getShapingMoldHoleCount() 
    {
        return shapingMoldHoleCount;
    }
    public void setShapingPerHolePieceCount(Long shapingPerHolePieceCount) 
    {
        this.shapingPerHolePieceCount = shapingPerHolePieceCount;
    }

    public Long getShapingPerHolePieceCount() 
    {
        return shapingPerHolePieceCount;
    }
    public void setShapingLargeOrderTime(BigDecimal shapingLargeOrderTime) 
    {
        this.shapingLargeOrderTime = shapingLargeOrderTime;
    }

    public BigDecimal getShapingLargeOrderTime() 
    {
        return shapingLargeOrderTime;
    }
    public void setShapingPerOrderTime(BigDecimal shapingPerOrderTime) 
    {
        this.shapingPerOrderTime = shapingPerOrderTime;
    }

    public BigDecimal getShapingPerOrderTime() 
    {
        return shapingPerOrderTime;
    }
    public void setTopTemperature(BigDecimal topTemperature) 
    {
        this.topTemperature = topTemperature;
    }

    public BigDecimal getTopTemperature() 
    {
        return topTemperature;
    }
    public void setDownTemperature(BigDecimal downTemperature) 
    {
        this.downTemperature = downTemperature;
    }

    public BigDecimal getDownTemperature() 
    {
        return downTemperature;
    }
    public void setEffectPerBranchUsage(Long effectPerBranchUsage) 
    {
        this.effectPerBranchUsage = effectPerBranchUsage;
    }

    public Long getEffectPerBranchUsage() 
    {
        return effectPerBranchUsage;
    }
    public void setEffectInsertionCountOutput(Long effectInsertionCountOutput) 
    {
        this.effectInsertionCountOutput = effectInsertionCountOutput;
    }

    public Long getEffectInsertionCountOutput() 
    {
        return effectInsertionCountOutput;
    }
    public void setEffectHandsProductionTime(BigDecimal effectHandsProductionTime) 
    {
        this.effectHandsProductionTime = effectHandsProductionTime;
    }

    public BigDecimal getEffectHandsProductionTime() 
    {
        return effectHandsProductionTime;
    }
    public void setEffectLargeOrderProductionTime(BigDecimal effectLargeOrderProductionTime) 
    {
        this.effectLargeOrderProductionTime = effectLargeOrderProductionTime;
    }

    public BigDecimal getEffectLargeOrderProductionTime() 
    {
        return effectLargeOrderProductionTime;
    }
    public void setEffectRealHandsProductionTime(BigDecimal effectRealHandsProductionTime) 
    {
        this.effectRealHandsProductionTime = effectRealHandsProductionTime;
    }

    public BigDecimal getEffectRealHandsProductionTime() 
    {
        return effectRealHandsProductionTime;
    }
    public void setEffectGlueAmount(Long effectGlueAmount) 
    {
        this.effectGlueAmount = effectGlueAmount;
    }

    public Long getEffectGlueAmount() 
    {
        return effectGlueAmount;
    }
    public void setEffectInsertionCategory(String effectInsertionCategory) 
    {
        this.effectInsertionCategory = effectInsertionCategory;
    }

    public String getEffectInsertionCategory() 
    {
        return effectInsertionCategory;
    }
    public void setSilkScreenPerSquareInch(Long silkScreenPerSquareInch) 
    {
        this.silkScreenPerSquareInch = silkScreenPerSquareInch;
    }

    public Long getSilkScreenPerSquareInch() 
    {
        return silkScreenPerSquareInch;
    }
    public void setSilkScreenPerPieceCount(Long silkScreenPerPieceCount) 
    {
        this.silkScreenPerPieceCount = silkScreenPerPieceCount;
    }

    public Long getSilkScreenPerPieceCount() 
    {
        return silkScreenPerPieceCount;
    }
    public void setSilkScreenPerPieceMaterial(Long silkScreenPerPieceMaterial) 
    {
        this.silkScreenPerPieceMaterial = silkScreenPerPieceMaterial;
    }

    public Long getSilkScreenPerPieceMaterial() 
    {
        return silkScreenPerPieceMaterial;
    }
    public void setSilkScreenPerPieceTime(BigDecimal silkScreenPerPieceTime) 
    {
        this.silkScreenPerPieceTime = silkScreenPerPieceTime;
    }

    public BigDecimal getSilkScreenPerPieceTime() 
    {
        return silkScreenPerPieceTime;
    }
    public void setSilkScreenLargeOrderTime(BigDecimal silkScreenLargeOrderTime) 
    {
        this.silkScreenLargeOrderTime = silkScreenLargeOrderTime;
    }

    public BigDecimal getSilkScreenLargeOrderTime() 
    {
        return silkScreenLargeOrderTime;
    }
    public void setSilkScreenRealTimePerBoard(BigDecimal silkScreenRealTimePerBoard) 
    {
        this.silkScreenRealTimePerBoard = silkScreenRealTimePerBoard;
    }

    public BigDecimal getSilkScreenRealTimePerBoard() 
    {
        return silkScreenRealTimePerBoard;
    }
    public void setSilkScreenBoardSize(String silkScreenBoardSize) 
    {
        this.silkScreenBoardSize = silkScreenBoardSize;
    }

    public String getSilkScreenBoardSize() 
    {
        return silkScreenBoardSize;
    }
    public void setSilkScreenPrice(BigDecimal silkScreenPrice) 
    {
        this.silkScreenPrice = silkScreenPrice;
    }

    public BigDecimal getSilkScreenPrice() 
    {
        return silkScreenPrice;
    }
    public void setSilkScreenCount(Long silkScreenCount) 
    {
        this.silkScreenCount = silkScreenCount;
    }

    public Long getSilkScreenCount() 
    {
        return silkScreenCount;
    }
    public void setPunchingNewToolingNumber(String punchingNewToolingNumber) 
    {
        this.punchingNewToolingNumber = punchingNewToolingNumber;
    }

    public String getPunchingNewToolingNumber() 
    {
        return punchingNewToolingNumber;
    }
    public void setPunchingMoldHoleCount(Long punchingMoldHoleCount) 
    {
        this.punchingMoldHoleCount = punchingMoldHoleCount;
    }

    public Long getPunchingMoldHoleCount() 
    {
        return punchingMoldHoleCount;
    }
    public void setPunchingPerHolePieceCount(Long punchingPerHolePieceCount) 
    {
        this.punchingPerHolePieceCount = punchingPerHolePieceCount;
    }

    public Long getPunchingPerHolePieceCount() 
    {
        return punchingPerHolePieceCount;
    }
    public void setPunchDieBladeCount(Long punchDieBladeCount) 
    {
        this.punchDieBladeCount = punchDieBladeCount;
    }

    public Long getPunchDieBladeCount() 
    {
        return punchDieBladeCount;
    }
    public void setPunchingPerHoleWeight(Long punchingPerHoleWeight) 
    {
        this.punchingPerHoleWeight = punchingPerHoleWeight;
    }

    public Long getPunchingPerHoleWeight() 
    {
        return punchingPerHoleWeight;
    }
    public void setPunchDiePiecesPerBatch(Long punchDiePiecesPerBatch) 
    {
        this.punchDiePiecesPerBatch = punchDiePiecesPerBatch;
    }

    public Long getPunchDiePiecesPerBatch() 
    {
        return punchDiePiecesPerBatch;
    }
    public void setPunchingPerMeterPieceCount(Long punchingPerMeterPieceCount) 
    {
        this.punchingPerMeterPieceCount = punchingPerMeterPieceCount;
    }

    public Long getPunchingPerMeterPieceCount() 
    {
        return punchingPerMeterPieceCount;
    }
    public void setPunchingColorNumber(String punchingColorNumber) 
    {
        this.punchingColorNumber = punchingColorNumber;
    }

    public String getPunchingColorNumber() 
    {
        return punchingColorNumber;
    }
    public void setPunchingPerCutTime(BigDecimal punchingPerCutTime) 
    {
        this.punchingPerCutTime = punchingPerCutTime;
    }

    public BigDecimal getPunchingPerCutTime() 
    {
        return punchingPerCutTime;
    }
    public void setDyeingPerBalePieceCount(Long dyeingPerBalePieceCount) 
    {
        this.dyeingPerBalePieceCount = dyeingPerBalePieceCount;
    }

    public Long getDyeingPerBalePieceCount() 
    {
        return dyeingPerBalePieceCount;
    }
    public void setDyeingColorNumberCode(String dyeingColorNumberCode) 
    {
        this.dyeingColorNumberCode = dyeingColorNumberCode;
    }

    public String getDyeingColorNumberCode() 
    {
        return dyeingColorNumberCode;
    }
    public void setDyeingColorNumber(String dyeingColorNumber) 
    {
        this.dyeingColorNumber = dyeingColorNumber;
    }

    public String getDyeingColorNumber() 
    {
        return dyeingColorNumber;
    }
    public void setPackagingPerBoxUsage(BigDecimal packagingPerBoxUsage) 
    {
        this.packagingPerBoxUsage = packagingPerBoxUsage;
    }

    public BigDecimal getPackagingPerBoxUsage() 
    {
        return packagingPerBoxUsage;
    }
    public void setPackagingManipulation(BigDecimal packagingManipulation) 
    {
        this.packagingManipulation = packagingManipulation;
    }

    public BigDecimal getPackagingManipulation() 
    {
        return packagingManipulation;
    }
    public void setOuterBoxBranches(Long outerBoxBranches) 
    {
        this.outerBoxBranches = outerBoxBranches;
    }

    public Long getOuterBoxBranches() 
    {
        return outerBoxBranches;
    }
    public void setInnerBoxBranches(Long innerBoxBranches) 
    {
        this.innerBoxBranches = innerBoxBranches;
    }

    public Long getInnerBoxBranches() 
    {
        return innerBoxBranches;
    }
    public void setBonePerOutputCount(Long bonePerOutputCount) 
    {
        this.bonePerOutputCount = bonePerOutputCount;
    }

    public Long getBonePerOutputCount() 
    {
        return bonePerOutputCount;
    }
    public void setBoneGrossWeight(Long boneGrossWeight) 
    {
        this.boneGrossWeight = boneGrossWeight;
    }

    public Long getBoneGrossWeight() 
    {
        return boneGrossWeight;
    }
    public void setBoneNetWeight(Long boneNetWeight) 
    {
        this.boneNetWeight = boneNetWeight;
    }

    public Long getBoneNetWeight() 
    {
        return boneNetWeight;
    }
    public void setBoneNetPlastic(Long boneNetPlastic) 
    {
        this.boneNetPlastic = boneNetPlastic;
    }

    public Long getBoneNetPlastic() 
    {
        return boneNetPlastic;
    }
    public void setBonePerBlowTime(BigDecimal bonePerBlowTime) 
    {
        this.bonePerBlowTime = bonePerBlowTime;
    }

    public BigDecimal getBonePerBlowTime() 
    {
        return bonePerBlowTime;
    }
    public void setWaterOutCount(Long waterOutCount) 
    {
        this.waterOutCount = waterOutCount;
    }

    public Long getWaterOutCount() 
    {
        return waterOutCount;
    }
    public void setWaterOutGrossWeight(BigDecimal waterOutGrossWeight) 
    {
        this.waterOutGrossWeight = waterOutGrossWeight;
    }

    public BigDecimal getWaterOutGrossWeight() 
    {
        return waterOutGrossWeight;
    }
    public void setWaterOutNetWeight(BigDecimal waterOutNetWeight) 
    {
        this.waterOutNetWeight = waterOutNetWeight;
    }

    public BigDecimal getWaterOutNetWeight() 
    {
        return waterOutNetWeight;
    }
    public void setWaterOutMaterialWeight(BigDecimal waterOutMaterialWeight) 
    {
        this.waterOutMaterialWeight = waterOutMaterialWeight;
    }

    public BigDecimal getWaterOutMaterialWeight() 
    {
        return waterOutMaterialWeight;
    }
    public void setWaterOutTime(BigDecimal waterOutTime) 
    {
        this.waterOutTime = waterOutTime;
    }

    public BigDecimal getWaterOutTime() 
    {
        return waterOutTime;
    }
    public void setIronHandsProductionTime(BigDecimal ironHandsProductionTime) 
    {
        this.ironHandsProductionTime = ironHandsProductionTime;
    }

    public BigDecimal getIronHandsProductionTime() 
    {
        return ironHandsProductionTime;
    }
    public void setIronLargeOrderProductionTime(BigDecimal ironLargeOrderProductionTime) 
    {
        this.ironLargeOrderProductionTime = ironLargeOrderProductionTime;
    }

    public BigDecimal getIronLargeOrderProductionTime() 
    {
        return ironLargeOrderProductionTime;
    }
    public void setIronRealHandsProductionTime(BigDecimal ironRealHandsProductionTime) 
    {
        this.ironRealHandsProductionTime = ironRealHandsProductionTime;
    }

    public BigDecimal getIronRealHandsProductionTime() 
    {
        return ironRealHandsProductionTime;
    }
    public void setIronInsertionCountOutput(Long ironInsertionCountOutput) 
    {
        this.ironInsertionCountOutput = ironInsertionCountOutput;
    }

    public Long getIronInsertionCountOutput() 
    {
        return ironInsertionCountOutput;
    }
    public void setIronWeight(Long ironWeight) 
    {
        this.ironWeight = ironWeight;
    }

    public Long getIronWeight() 
    {
        return ironWeight;
    }
    public void setIronQuantity(Long ironQuantity) 
    {
        this.ironQuantity = ironQuantity;
    }

    public Long getIronQuantity() 
    {
        return ironQuantity;
    }
    public void setAssemPerBranchUsage(Long assemPerBranchUsage) 
    {
        this.assemPerBranchUsage = assemPerBranchUsage;
    }

    public Long getAssemPerBranchUsage() 
    {
        return assemPerBranchUsage;
    }
    public void setAssemInsertionCountOutput(Long assemInsertionCountOutput) 
    {
        this.assemInsertionCountOutput = assemInsertionCountOutput;
    }

    public Long getAssemInsertionCountOutput() 
    {
        return assemInsertionCountOutput;
    }
    public void setAssemHandsProductionTime(BigDecimal assemHandsProductionTime) 
    {
        this.assemHandsProductionTime = assemHandsProductionTime;
    }

    public BigDecimal getAssemHandsProductionTime() 
    {
        return assemHandsProductionTime;
    }
    public void setAssemLargeOrderProductionTime(BigDecimal assemLargeOrderProductionTime) 
    {
        this.assemLargeOrderProductionTime = assemLargeOrderProductionTime;
    }

    public BigDecimal getAssemLargeOrderProductionTime() 
    {
        return assemLargeOrderProductionTime;
    }
    public void setAssemRealHandsProductionTime(BigDecimal assemRealHandsProductionTime) 
    {
        this.assemRealHandsProductionTime = assemRealHandsProductionTime;
    }

    public BigDecimal getAssemRealHandsProductionTime() 
    {
        return assemRealHandsProductionTime;
    }
    public void setAssemGlueAmount(BigDecimal assemGlueAmount) 
    {
        this.assemGlueAmount = assemGlueAmount;
    }

    public BigDecimal getAssemGlueAmount() 
    {
        return assemGlueAmount;
    }
    public void setAssemInsertionCategory(String assemInsertionCategory) 
    {
        this.assemInsertionCategory = assemInsertionCategory;
    }

    public String getAssemInsertionCategory() 
    {
        return assemInsertionCategory;
    }
    public void setAssemPartsName(String assemPartsName) 
    {
        this.assemPartsName = assemPartsName;
    }

    public String getAssemPartsName() 
    {
        return assemPartsName;
    }
    public void setAssemOptSequence(String assemOptSequence) 
    {
        this.assemOptSequence = assemOptSequence;
    }

    public String getAssemOptSequence() 
    {
        return assemOptSequence;
    }
    public void setOldToolingNumber(String oldToolingNumber) 
    {
        this.oldToolingNumber = oldToolingNumber;
    }

    public String getOldToolingNumber() 
    {
        return oldToolingNumber;
    }
    public void setLoss(BigDecimal loss) 
    {
        this.loss = loss;
    }

    public BigDecimal getLoss() 
    {
        return loss;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("sizeBookId", getSizeBookId())
            .append("productNo", getProductNo())
            .append("customerCode", getCustomerCode())
            .append("sequenceNumber", getSequenceNumber())
            .append("materialCode", getMaterialCode())
            .append("materialType", getMaterialType())
            .append("materialDescription", getMaterialDescription())
            .append("processCode", getProcessCode())
            .append("materialProcessCode", getMaterialProcessCode())
            .append("materialName", getMaterialName())
            .append("workCenter", getWorkCenter())
            .append("nextDepartment", getNextDepartment())
            .append("moldCode", getMoldCode())
            .append("moldName", getMoldName())
            .append("colorNumber", getColorNumber())
            .append("processName", getProcessName())
            .append("routeDetail", getRouteDetail())
            .append("isFinishedProduct", getIsFinishedProduct())
            .append("colorFormula", getColorFormula())
            .append("unit", getUnit())
            .append("perBranchNum", getPerBranchNum())
            .append("partsNum", getPartsNum())
            .append("partsUnit", getPartsUnit())
            .append("optOperation", getOptOperation())
            .append("blowoutPerOutputCount", getBlowoutPerOutputCount())
            .append("blowoutGrossWeight", getBlowoutGrossWeight())
            .append("blowoutNetWeight", getBlowoutNetWeight())
            .append("blowoutNetPlastic", getBlowoutNetPlastic())
            .append("blowoutPerBlowTime", getBlowoutPerBlowTime())
            .append("shapingPerShapingPieceCount", getShapingPerShapingPieceCount())
            .append("shapingMoldHoleCount", getShapingMoldHoleCount())
            .append("shapingPerHolePieceCount", getShapingPerHolePieceCount())
            .append("shapingLargeOrderTime", getShapingLargeOrderTime())
            .append("shapingPerOrderTime", getShapingPerOrderTime())
            .append("topTemperature", getTopTemperature())
            .append("downTemperature", getDownTemperature())
            .append("effectPerBranchUsage", getEffectPerBranchUsage())
            .append("effectInsertionCountOutput", getEffectInsertionCountOutput())
            .append("effectHandsProductionTime", getEffectHandsProductionTime())
            .append("effectLargeOrderProductionTime", getEffectLargeOrderProductionTime())
            .append("effectRealHandsProductionTime", getEffectRealHandsProductionTime())
            .append("effectGlueAmount", getEffectGlueAmount())
            .append("effectInsertionCategory", getEffectInsertionCategory())
            .append("silkScreenPerSquareInch", getSilkScreenPerSquareInch())
            .append("silkScreenPerPieceCount", getSilkScreenPerPieceCount())
            .append("silkScreenPerPieceMaterial", getSilkScreenPerPieceMaterial())
            .append("silkScreenPerPieceTime", getSilkScreenPerPieceTime())
            .append("silkScreenLargeOrderTime", getSilkScreenLargeOrderTime())
            .append("silkScreenRealTimePerBoard", getSilkScreenRealTimePerBoard())
            .append("silkScreenBoardSize", getSilkScreenBoardSize())
            .append("silkScreenPrice", getSilkScreenPrice())
            .append("silkScreenCount", getSilkScreenCount())
            .append("punchingNewToolingNumber", getPunchingNewToolingNumber())
            .append("punchingMoldHoleCount", getPunchingMoldHoleCount())
            .append("punchingPerHolePieceCount", getPunchingPerHolePieceCount())
            .append("punchDieBladeCount", getPunchDieBladeCount())
            .append("punchingPerHoleWeight", getPunchingPerHoleWeight())
            .append("punchDiePiecesPerBatch", getPunchDiePiecesPerBatch())
            .append("punchingPerMeterPieceCount", getPunchingPerMeterPieceCount())
            .append("punchingColorNumber", getPunchingColorNumber())
            .append("punchingPerCutTime", getPunchingPerCutTime())
            .append("dyeingPerBalePieceCount", getDyeingPerBalePieceCount())
            .append("dyeingColorNumberCode", getDyeingColorNumberCode())
            .append("dyeingColorNumber", getDyeingColorNumber())
            .append("packagingPerBoxUsage", getPackagingPerBoxUsage())
            .append("packagingManipulation", getPackagingManipulation())
            .append("outerBoxBranches", getOuterBoxBranches())
            .append("innerBoxBranches", getInnerBoxBranches())
            .append("bonePerOutputCount", getBonePerOutputCount())
            .append("boneGrossWeight", getBoneGrossWeight())
            .append("boneNetWeight", getBoneNetWeight())
            .append("boneNetPlastic", getBoneNetPlastic())
            .append("bonePerBlowTime", getBonePerBlowTime())
            .append("waterOutCount", getWaterOutCount())
            .append("waterOutGrossWeight", getWaterOutGrossWeight())
            .append("waterOutNetWeight", getWaterOutNetWeight())
            .append("waterOutMaterialWeight", getWaterOutMaterialWeight())
            .append("waterOutTime", getWaterOutTime())
            .append("ironHandsProductionTime", getIronHandsProductionTime())
            .append("ironLargeOrderProductionTime", getIronLargeOrderProductionTime())
            .append("ironRealHandsProductionTime", getIronRealHandsProductionTime())
            .append("ironInsertionCountOutput", getIronInsertionCountOutput())
            .append("ironWeight", getIronWeight())
            .append("ironQuantity", getIronQuantity())
            .append("assemPerBranchUsage", getAssemPerBranchUsage())
            .append("assemInsertionCountOutput", getAssemInsertionCountOutput())
            .append("assemHandsProductionTime", getAssemHandsProductionTime())
            .append("assemLargeOrderProductionTime", getAssemLargeOrderProductionTime())
            .append("assemRealHandsProductionTime", getAssemRealHandsProductionTime())
            .append("assemGlueAmount", getAssemGlueAmount())
            .append("assemInsertionCategory", getAssemInsertionCategory())
            .append("assemPartsName", getAssemPartsName())
            .append("assemOptSequence", getAssemOptSequence())
            .append("oldToolingNumber", getOldToolingNumber())
            .append("loss", getLoss())
            .append("remarks", getRemarks())
            .append("documentStatus", getDocumentStatus())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

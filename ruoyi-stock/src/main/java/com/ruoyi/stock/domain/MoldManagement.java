package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 工模管理对象 mold_management
 * 
 * @author ruoyi
 * @date 2024-01-06
 */
public class MoldManagement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    @Excel(name = "工模主键")
    private Long id;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldCode;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String moldName;

    /** 旧工模编号 */
    @Excel(name = "旧工模编号")
    private String oldMoldCode;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 模具所属分厂 */
    @Excel(name = "模具所属分厂")
    private String factoryOfMold;

    /** 使用状态 */
    @Excel(name = "使用状态")
    private String usageStatus;

    /** 模具类型 */
    @Excel(name = "模具类型")
    private String moldType;

    /** 模具出数 */
    @Excel(name = "模具出数")
    private BigDecimal moldOutCount;

    /** 模具孔数 */
    @Excel(name = "模具孔数")
    private BigDecimal moldHoldCount;

    /** 模架 */
    @Excel(name = "模架")
    private String moldFrame;

    /** 模具所属厂模架 */
    @Excel(name = "模具所属厂模架")
    private String moldBaseFactory;

    /** 模具当前分厂 */
    @Excel(name = "模具当前分厂")
    private String moldCurrentFactory;

    /** 60寸每码片数 */
    @Excel(name = "60寸每码片数")
    private Long piecesPerMeter60inch;

    /** 当前模架 */
    @Excel(name = "当前模架")
    private String destinationShelf;

    /** 总使用次数 */
    @Excel(name = "总使用次数")
    private Long totalUsageCount;

    /** 使用次数 */
    @Excel(name = "使用次数")
    private Long currentUsageCount;

    /** 机器类型 */
    @Excel(name = "机器类型")
    private String machineType;

    /** 模具当前位置 */
    @Excel(name = "模具当前位置")
    private String moldLocation;

    /** 修模地址 */
    @Excel(name = "修模地址")
    private String repairLocation;

    /** 修模总次数 */
    @Excel(name = "修模总次数")
    private String repairTotalCount;

    /** 修模时间 */
    @Excel(name = "修模时间")
    private String repairDate;

    /** 工模图片路径 */
    @Excel(name = "工模图片路径")
    private String moldImagePath;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 出借所属厂 */
    @Excel(name = "出借所属厂")
    private String lendFactory;

    /** 出借模架 */
    @Excel(name = "出借模架")
    private String lendMoldFrame;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;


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

    public BigDecimal getMoldOutCount() {
        return moldOutCount;
    }

    public void setMoldOutCount(BigDecimal moldOutCount) {
        this.moldOutCount = moldOutCount;
    }

    public BigDecimal getMoldHoldCount() {
        return moldHoldCount;
    }

    public void setMoldHoldCount(BigDecimal moldHoldCount) {
        this.moldHoldCount = moldHoldCount;
    }

    public String getMoldBaseFactory() {
        return moldBaseFactory;
    }

    public void setMoldBaseFactory(String moldBaseFactory) {
        this.moldBaseFactory = moldBaseFactory;
    }

    public String getMoldCurrentFactory() {
        return moldCurrentFactory;
    }

    public void setMoldCurrentFactory(String moldCurrentFactory) {
        this.moldCurrentFactory = moldCurrentFactory;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public String getLendFactory() {
        return lendFactory;
    }

    public void setLendFactory(String lendFactory) {
        this.lendFactory = lendFactory;
    }

    public String getLendMoldFrame() {
        return lendMoldFrame;
    }

    public void setLendMoldFrame(String lendMoldFrame) {
        this.lendMoldFrame = lendMoldFrame;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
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
    public void setOldMoldCode(String oldMoldCode) 
    {
        this.oldMoldCode = oldMoldCode;
    }

    public String getOldMoldCode() 
    {
        return oldMoldCode;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setFactoryOfMold(String factoryOfMold) 
    {
        this.factoryOfMold = factoryOfMold;
    }

    public String getFactoryOfMold() 
    {
        return factoryOfMold;
    }
    public void setUsageStatus(String usageStatus) 
    {
        this.usageStatus = usageStatus;
    }

    public String getUsageStatus() 
    {
        return usageStatus;
    }
    public void setMoldType(String moldType) 
    {
        this.moldType = moldType;
    }

    public String getMoldType() 
    {
        return moldType;
    }
    public void setMoldFrame(String moldFrame) 
    {
        this.moldFrame = moldFrame;
    }

    public String getMoldFrame() 
    {
        return moldFrame;
    }
    public void setPiecesPerMeter60inch(Long piecesPerMeter60inch) 
    {
        this.piecesPerMeter60inch = piecesPerMeter60inch;
    }

    public Long getPiecesPerMeter60inch() 
    {
        return piecesPerMeter60inch;
    }
    public void setDestinationShelf(String destinationShelf) 
    {
        this.destinationShelf = destinationShelf;
    }

    public String getDestinationShelf() 
    {
        return destinationShelf;
    }
    public void setTotalUsageCount(Long totalUsageCount) 
    {
        this.totalUsageCount = totalUsageCount;
    }

    public Long getTotalUsageCount() 
    {
        return totalUsageCount;
    }
    public void setCurrentUsageCount(Long currentUsageCount) 
    {
        this.currentUsageCount = currentUsageCount;
    }

    public Long getCurrentUsageCount() 
    {
        return currentUsageCount;
    }
    public void setMachineType(String machineType) 
    {
        this.machineType = machineType;
    }

    public String getMachineType() 
    {
        return machineType;
    }
    public void setMoldLocation(String moldLocation) 
    {
        this.moldLocation = moldLocation;
    }

    public String getMoldLocation() 
    {
        return moldLocation;
    }
    public void setRepairLocation(String repairLocation) 
    {
        this.repairLocation = repairLocation;
    }

    public String getRepairLocation() 
    {
        return repairLocation;
    }
    public void setRepairTotalCount(String repairTotalCount) 
    {
        this.repairTotalCount = repairTotalCount;
    }

    public String getRepairTotalCount() 
    {
        return repairTotalCount;
    }
    public void setRepairDate(String repairDate) 
    {
        this.repairDate = repairDate;
    }

    public String getRepairDate() 
    {
        return repairDate;
    }
    public void setMoldImagePath(String moldImagePath) 
    {
        this.moldImagePath = moldImagePath;
    }

    public String getMoldImagePath() 
    {
        return moldImagePath;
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
            .append("moldCode", getMoldCode())
            .append("moldName", getMoldName())
            .append("oldMoldCode", getOldMoldCode())
            .append("workCenter", getWorkCenter())
            .append("factoryOfMold", getFactoryOfMold())
            .append("usageStatus", getUsageStatus())
            .append("moldType", getMoldType())
            .append("moldFrame", getMoldFrame())
            .append("piecesPerMeter60inch", getPiecesPerMeter60inch())
            .append("destinationShelf", getDestinationShelf())
            .append("totalUsageCount", getTotalUsageCount())
            .append("currentUsageCount", getCurrentUsageCount())
            .append("machineType", getMachineType())
            .append("moldLocation", getMoldLocation())
            .append("repairLocation", getRepairLocation())
            .append("repairTotalCount", getRepairTotalCount())
            .append("repairDate", getRepairDate())
            .append("moldImagePath", getMoldImagePath())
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

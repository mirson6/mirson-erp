package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存管理对象 inventory_management
 *
 * @author ruoyi
 * @date 2024-05-31
 */
public class InventoryManagement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 仓库类型 */
    @Excel(name = "仓库类型")
    private String warehouseType;

    /** 仓库代码 */
    @Excel(name = "仓库代码")
    private String warehouseCode;

    /** 仓库名称 */
    @Excel(name = "仓库名称")
    private String warehouseName;

    /** 物料ID */
    @Excel(name = "物料ID")
    private Long materialId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 物料子类别 */
    @Excel(name = "物料子类别")
    private String subMaterialCategory;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private BigDecimal inventoryQuantity;

    /** 总入库数量 */
    @Excel(name = "总入库数量")
    private BigDecimal totalInboundQuantity;

    /** 总出库数量 */
    @Excel(name = "总出库数量")
    private BigDecimal totalOutboundQuantity;

    /** 调拨出库数量 */
    @Excel(name = "调拨出库数量")
    private BigDecimal transferOutboundQuantity;

    /** 调拨入库数量 */
    @Excel(name = "调拨入库数量")
    private BigDecimal transferInboundQuantity;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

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

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setBranchFactory(String branchFactory)
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory()
    {
        return branchFactory;
    }
    public void setWarehouseType(String warehouseType)
    {
        this.warehouseType = warehouseType;
    }

    public String getWarehouseType()
    {
        return warehouseType;
    }
    public void setWarehouseCode(String warehouseCode)
    {
        this.warehouseCode = warehouseCode;
    }

    public String getWarehouseCode()
    {
        return warehouseCode;
    }
    public void setWarehouseName(String warehouseName)
    {
        this.warehouseName = warehouseName;
    }

    public String getWarehouseName()
    {
        return warehouseName;
    }
    public void setMaterialId(Long materialId)
    {
        this.materialId = materialId;
    }


    public String getMaterialImagePath() {
        return materialImagePath;
    }

    public void setMaterialImagePath(String materialImagePath) {
        this.materialImagePath = materialImagePath;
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
    public void setMaterialType(String materialType)
    {
        this.materialType = materialType;
    }

    public String getMaterialType()
    {
        return materialType;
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
    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public String getUnit()
    {
        return unit;
    }
    public void setInventoryQuantity(BigDecimal inventoryQuantity)
    {
        this.inventoryQuantity = inventoryQuantity;
    }

    public BigDecimal getInventoryQuantity()
    {
        return inventoryQuantity;
    }
    public void setTotalInboundQuantity(BigDecimal totalInboundQuantity)
    {
        this.totalInboundQuantity = totalInboundQuantity;
    }

    public BigDecimal getTotalInboundQuantity()
    {
        return totalInboundQuantity;
    }
    public void setTotalOutboundQuantity(BigDecimal totalOutboundQuantity)
    {
        this.totalOutboundQuantity = totalOutboundQuantity;
    }

    public BigDecimal getTotalOutboundQuantity()
    {
        return totalOutboundQuantity;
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

    public BigDecimal getTransferOutboundQuantity() {
        return transferOutboundQuantity;
    }

    public void setTransferOutboundQuantity(BigDecimal transferOutboundQuantity) {
        this.transferOutboundQuantity = transferOutboundQuantity;
    }

    public BigDecimal getTransferInboundQuantity() {
        return transferInboundQuantity;
    }

    public void setTransferInboundQuantity(BigDecimal transferInboundQuantity) {
        this.transferInboundQuantity = transferInboundQuantity;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("branchFactory", getBranchFactory())
                .append("warehouseType", getWarehouseType())
                .append("warehouseCode", getWarehouseCode())
                .append("warehouseName", getWarehouseName())
                .append("materialId", getMaterialId())
                .append("materialCode", getMaterialCode())
                .append("materialDescription", getMaterialDescription())
                .append("materialType", getMaterialType())
                .append("materialCategory", getMaterialCategory())
                .append("subMaterialCategory", getSubMaterialCategory())
                .append("unit", getUnit())
                .append("inventoryQuantity", getInventoryQuantity())
                .append("totalInboundQuantity", getTotalInboundQuantity())
                .append("totalOutboundQuantity", getTotalOutboundQuantity())
                .append("remark", getRemark())
                .append("formStatus", getFormStatus())
                .append("approver", getApprover())
                .append("approvalDate", getApprovalDate())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

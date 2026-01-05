package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 资产库存对象 asset_management_inventory
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
public class AssetManagementInventory extends BaseEntity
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

    /** 资产ID */
    private Long assetId;

    /** 资产编码 */
    @Excel(name = "资产编码")
    private String assetCode;

    /** 资产名称 */
    @Excel(name = "资产名称")
    private String assetName;

    /** 旧资产编码 */
    @Excel(name = "旧资产编码")
    private String oldAssetCode;

    /** 资产图片路径 */
    @Excel(name = "资产图片路径")
    private String assetImagePath;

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

    /** 资产类型 */
    @Excel(name = "资产类型")
    private String assetType;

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
    public void setAssetCode(String assetCode) 
    {
        this.assetCode = assetCode;
    }

    public String getAssetCode() 
    {
        return assetCode;
    }
    public void setAssetName(String assetName) 
    {
        this.assetName = assetName;
    }

    public String getAssetName() 
    {
        return assetName;
    }
    public void setOldAssetCode(String oldAssetCode) 
    {
        this.oldAssetCode = oldAssetCode;
    }

    public String getOldAssetCode() 
    {
        return oldAssetCode;
    }
    public void setAssetImagePath(String assetImagePath) 
    {
        this.assetImagePath = assetImagePath;
    }

    public String getAssetImagePath() 
    {
        return assetImagePath;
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
    public void setAssetType(String assetType) 
    {
        this.assetType = assetType;
    }

    public String getAssetType() 
    {
        return assetType;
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

    public Long getAssetId() {
        return assetId;
    }

    public void setAssetId(Long assetId) {
        this.assetId = assetId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("branchFactory", getBranchFactory())
            .append("warehouseType", getWarehouseType())
            .append("warehouseCode", getWarehouseCode())
            .append("warehouseName", getWarehouseName())
            .append("assetCode", getAssetCode())
            .append("assetName", getAssetName())
            .append("oldAssetCode", getOldAssetCode())
            .append("assetImagePath", getAssetImagePath())
            .append("unit", getUnit())
            .append("inventoryQuantity", getInventoryQuantity())
            .append("totalInboundQuantity", getTotalInboundQuantity())
            .append("totalOutboundQuantity", getTotalOutboundQuantity())
            .append("assetType", getAssetType())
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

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
 * 调拨单对象 warehouse_transfer_order
 * 
 * @author ruoyi
 * @date 2024-06-09
 */
public class WarehouseTransferOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 调拨单号 */
    @Excel(name = "调拨单号")
    private String warehouseTransferOrderNumber;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "单据日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 调出厂 */
    @Excel(name = "调出厂")
    private String outFactory;

    /** 调入厂 */
    @Excel(name = "调入厂")
    private String inFactory;

    /** 调出仓库代码 */
    @Excel(name = "调出仓库代码")
    private String outWarehouseCode;

    /** 调出仓库名称 */
    @Excel(name = "调出仓库名称")
    private String outWarehouseName;

    /** 仓库代码 */
    @Excel(name = "仓库代码")
    private String inWarehouseCode;

    /** 调入仓库 */
    @Excel(name = "调入仓库")
    private String inWarehouseName;

    /** 资料规格 */
    @Excel(name = "资料规格")
    private String materialSpecification;

    /** 装料数量 */
    @Excel(name = "装料数量")
    private BigDecimal loadingQuantity;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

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

    /** 调拨单明细信息 */
    private List<WarehouseTransferOrderDetails> warehouseTransferOrderDetailsList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setWarehouseTransferOrderNumber(String warehouseTransferOrderNumber) 
    {
        this.warehouseTransferOrderNumber = warehouseTransferOrderNumber;
    }

    public String getWarehouseTransferOrderNumber() 
    {
        return warehouseTransferOrderNumber;
    }
    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }
    public void setOutFactory(String outFactory) 
    {
        this.outFactory = outFactory;
    }

    public String getOutFactory() 
    {
        return outFactory;
    }
    public void setInFactory(String inFactory) 
    {
        this.inFactory = inFactory;
    }

    public String getInFactory() 
    {
        return inFactory;
    }
    public void setOutWarehouseCode(String outWarehouseCode) 
    {
        this.outWarehouseCode = outWarehouseCode;
    }

    public String getOutWarehouseCode() 
    {
        return outWarehouseCode;
    }
    public void setOutWarehouseName(String outWarehouseName) 
    {
        this.outWarehouseName = outWarehouseName;
    }

    public String getOutWarehouseName() 
    {
        return outWarehouseName;
    }
    public void setInWarehouseCode(String inWarehouseCode) 
    {
        this.inWarehouseCode = inWarehouseCode;
    }

    public String getInWarehouseCode() 
    {
        return inWarehouseCode;
    }
    public void setInWarehouseName(String inWarehouseName) 
    {
        this.inWarehouseName = inWarehouseName;
    }

    public String getInWarehouseName() 
    {
        return inWarehouseName;
    }
    public void setMaterialSpecification(String materialSpecification) 
    {
        this.materialSpecification = materialSpecification;
    }

    public String getMaterialSpecification() 
    {
        return materialSpecification;
    }
    public void setLoadingQuantity(BigDecimal loadingQuantity) 
    {
        this.loadingQuantity = loadingQuantity;
    }

    public BigDecimal getLoadingQuantity() 
    {
        return loadingQuantity;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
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

    public List<WarehouseTransferOrderDetails> getWarehouseTransferOrderDetailsList()
    {
        return warehouseTransferOrderDetailsList;
    }

    public void setWarehouseTransferOrderDetailsList(List<WarehouseTransferOrderDetails> warehouseTransferOrderDetailsList)
    {
        this.warehouseTransferOrderDetailsList = warehouseTransferOrderDetailsList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("warehouseTransferOrderNumber", getWarehouseTransferOrderNumber())
            .append("documentDate", getDocumentDate())
            .append("outFactory", getOutFactory())
            .append("inFactory", getInFactory())
            .append("outWarehouseCode", getOutWarehouseCode())
            .append("outWarehouseName", getOutWarehouseName())
            .append("inWarehouseCode", getInWarehouseCode())
            .append("inWarehouseName", getInWarehouseName())
            .append("materialSpecification", getMaterialSpecification())
            .append("loadingQuantity", getLoadingQuantity())
            .append("remarks", getRemarks())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("warehouseTransferOrderDetailsList", getWarehouseTransferOrderDetailsList())
            .toString();
    }
}

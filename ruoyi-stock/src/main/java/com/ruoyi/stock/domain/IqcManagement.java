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
 * IQC管理对象 iqc_management
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
public class IqcManagement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 采购订单ID */
    private Long purchaseOrderId;

    /** 采购订单号 */
    @Excel(name = "采购订单号")
    private String purchaseOrderNumber;

    /** IQC单据号 */
    @Excel(name = "IQC单据号")
    private String iqcNumber;

    /** 采购类型 */
    @Excel(name = "采购类型")
    private String purchaseType;

    /** QC类型 */
    @Excel(name = "QC类型")
    private String qcType;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 采购总数量 */
    @Excel(name = "采购总数量")
    private BigDecimal totalPurchaseQuantity;

    /** 送检总数 */
    @Excel(name = "送检总数")
    private BigDecimal totalInspectionQuantity;

    /** 良品总数 */
    @Excel(name = "良品总数")
    private BigDecimal goodQuantity;

    /** 次品总数 */
    @Excel(name = "次品总数")
    private BigDecimal defectiveQuantity;

    /** 良品率 */
    @Excel(name = "良品率")
    private BigDecimal yieldRate;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 检验人 */
    @Excel(name = "检验人")
    private String inspector;

    /** 单据生成来源标识 */
    @Excel(name = "单据生成来源标识")
    private String sourceFrom;

    /** 检验日期 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "检验日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectorDate;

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

    /** IQC管理明细信息 */
    private List<IqcManagementDetails> iqcManagementDetailsList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPurchaseOrderId(Long purchaseOrderId) 
    {
        this.purchaseOrderId = purchaseOrderId;
    }

    public Long getPurchaseOrderId() 
    {
        return purchaseOrderId;
    }
    public void setPurchaseOrderNumber(String purchaseOrderNumber) 
    {
        this.purchaseOrderNumber = purchaseOrderNumber;
    }

    public String getPurchaseOrderNumber() 
    {
        return purchaseOrderNumber;
    }
    public void setIqcNumber(String iqcNumber) 
    {
        this.iqcNumber = iqcNumber;
    }

    public String getIqcNumber() 
    {
        return iqcNumber;
    }
    public void setPurchaseType(String purchaseType) 
    {
        this.purchaseType = purchaseType;
    }

    public String getPurchaseType() 
    {
        return purchaseType;
    }
    public void setQcType(String qcType) 
    {
        this.qcType = qcType;
    }

    public String getQcType() 
    {
        return qcType;
    }
    public void setSupplierCode(String supplierCode) 
    {
        this.supplierCode = supplierCode;
    }

    public String getSupplierCode() 
    {
        return supplierCode;
    }
    public void setSupplierName(String supplierName) 
    {
        this.supplierName = supplierName;
    }

    public String getSupplierName() 
    {
        return supplierName;
    }
    public void setTotalPurchaseQuantity(BigDecimal totalPurchaseQuantity) 
    {
        this.totalPurchaseQuantity = totalPurchaseQuantity;
    }

    public BigDecimal getTotalPurchaseQuantity() 
    {
        return totalPurchaseQuantity;
    }
    public void setTotalInspectionQuantity(BigDecimal totalInspectionQuantity) 
    {
        this.totalInspectionQuantity = totalInspectionQuantity;
    }

    public BigDecimal getTotalInspectionQuantity() 
    {
        return totalInspectionQuantity;
    }
    public void setGoodQuantity(BigDecimal goodQuantity) 
    {
        this.goodQuantity = goodQuantity;
    }

    public BigDecimal getGoodQuantity() 
    {
        return goodQuantity;
    }
    public void setDefectiveQuantity(BigDecimal defectiveQuantity) 
    {
        this.defectiveQuantity = defectiveQuantity;
    }

    public BigDecimal getDefectiveQuantity() 
    {
        return defectiveQuantity;
    }
    public void setYieldRate(BigDecimal yieldRate) 
    {
        this.yieldRate = yieldRate;
    }

    public BigDecimal getYieldRate() 
    {
        return yieldRate;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setInspector(String inspector) 
    {
        this.inspector = inspector;
    }

    public String getInspector() 
    {
        return inspector;
    }
    public void setSourceFrom(String sourceFrom) 
    {
        this.sourceFrom = sourceFrom;
    }

    public String getSourceFrom() 
    {
        return sourceFrom;
    }
    public void setInspectorDate(Date inspectorDate) 
    {
        this.inspectorDate = inspectorDate;
    }

    public Date getInspectorDate() 
    {
        return inspectorDate;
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

    public List<IqcManagementDetails> getIqcManagementDetailsList()
    {
        return iqcManagementDetailsList;
    }

    public void setIqcManagementDetailsList(List<IqcManagementDetails> iqcManagementDetailsList)
    {
        this.iqcManagementDetailsList = iqcManagementDetailsList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("purchaseOrderId", getPurchaseOrderId())
            .append("purchaseOrderNumber", getPurchaseOrderNumber())
            .append("iqcNumber", getIqcNumber())
            .append("purchaseType", getPurchaseType())
            .append("qcType", getQcType())
            .append("supplierCode", getSupplierCode())
            .append("supplierName", getSupplierName())
            .append("totalPurchaseQuantity", getTotalPurchaseQuantity())
            .append("totalInspectionQuantity", getTotalInspectionQuantity())
            .append("goodQuantity", getGoodQuantity())
            .append("defectiveQuantity", getDefectiveQuantity())
            .append("yieldRate", getYieldRate())
            .append("remarks", getRemarks())
            .append("inspector", getInspector())
            .append("sourceFrom", getSourceFrom())
            .append("inspectorDate", getInspectorDate())
            .append("formStatus", getFormStatus())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .append("iqcManagementDetailsList", getIqcManagementDetailsList())
            .toString();
    }
}

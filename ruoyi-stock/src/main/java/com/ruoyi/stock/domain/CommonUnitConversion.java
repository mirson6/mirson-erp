package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 常用单位转换对象 common_unit_conversion
 * 
 * @author ruoyi
 * @date 2024-03-22
 */
public class CommonUnitConversion extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 主单位 */
    @Excel(name = "主单位")
    private String mainUnit;

    /** 主单位描述 */
    @Excel(name = "主单位描述")
    private String mainUnitDescription;

    /** 主单位基础数量 */
    @Excel(name = "主单位基础数量")
    private BigDecimal mainUnitBaseQuantity;

    /** 转换单位 */
    @Excel(name = "转换单位")
    private String conversionUnit;

    /** 转换单位描述 */
    @Excel(name = "转换单位描述")
    private String conversionUnitDescription;

    /** 转换率 */
    @Excel(name = "转换率")
    private BigDecimal conversionRate;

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
    public void setMainUnit(String mainUnit) 
    {
        this.mainUnit = mainUnit;
    }

    public String getMainUnit() 
    {
        return mainUnit;
    }
    public void setMainUnitDescription(String mainUnitDescription) 
    {
        this.mainUnitDescription = mainUnitDescription;
    }

    public String getMainUnitDescription() 
    {
        return mainUnitDescription;
    }
    public void setMainUnitBaseQuantity(BigDecimal mainUnitBaseQuantity) 
    {
        this.mainUnitBaseQuantity = mainUnitBaseQuantity;
    }

    public BigDecimal getMainUnitBaseQuantity() 
    {
        return mainUnitBaseQuantity;
    }
    public void setConversionUnit(String conversionUnit) 
    {
        this.conversionUnit = conversionUnit;
    }

    public String getConversionUnit() 
    {
        return conversionUnit;
    }
    public void setConversionUnitDescription(String conversionUnitDescription) 
    {
        this.conversionUnitDescription = conversionUnitDescription;
    }

    public String getConversionUnitDescription() 
    {
        return conversionUnitDescription;
    }
    public void setConversionRate(BigDecimal conversionRate) 
    {
        this.conversionRate = conversionRate;
    }

    public BigDecimal getConversionRate() 
    {
        return conversionRate;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("mainUnit", getMainUnit())
            .append("mainUnitDescription", getMainUnitDescription())
            .append("mainUnitBaseQuantity", getMainUnitBaseQuantity())
            .append("conversionUnit", getConversionUnit())
            .append("conversionUnitDescription", getConversionUnitDescription())
            .append("conversionRate", getConversionRate())
            .append("formStatus", getFormStatus())
            .append("remark", getRemark())
            .append("approver", getApprover())
            .append("approvalDate", getApprovalDate())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

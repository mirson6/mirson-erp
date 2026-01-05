package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 计时单价对象 hourly_unit_price
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
public class HourlyUnitPrice extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 计时单价 */
    @Excel(name = "计时单价")
    private BigDecimal hourlyUnitPrice;

    /** 工模ID */
    @Excel(name = "工模ID")
    private Long moldId;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldCode;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String moldName;

    /** 换模单价 */
    @Excel(name = "换模单价")
    private BigDecimal replaceMoldPrice;

    /** 色号 */
    @Excel(name = "色号")
    private String colorNumber;

    /** 工作岗位 */
    @Excel(name = "工作岗位")
    private String workPosition;

    /** 人员ID */
    @Excel(name = "人员ID")
    private Long employeeId;

    /** 人员工号 */
    @Excel(name = "人员工号")
    private String employeeNo;

    /** 人员姓名 */
    @Excel(name = "人员姓名")
    private String employeeName;

    /** 表单状态 */
    private String formStatus;

    /** 审核人 */
    private String approver;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date approvalDate;

    /** 创建人 */
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date creationTime;

    /** 修改人 */
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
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
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setHourlyUnitPrice(BigDecimal hourlyUnitPrice) 
    {
        this.hourlyUnitPrice = hourlyUnitPrice;
    }

    public BigDecimal getHourlyUnitPrice() 
    {
        return hourlyUnitPrice;
    }
    public void setMoldId(Long moldId) 
    {
        this.moldId = moldId;
    }

    public Long getMoldId() 
    {
        return moldId;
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
    public void setReplaceMoldPrice(BigDecimal replaceMoldPrice) 
    {
        this.replaceMoldPrice = replaceMoldPrice;
    }

    public BigDecimal getReplaceMoldPrice() 
    {
        return replaceMoldPrice;
    }
    public void setColorNumber(String colorNumber) 
    {
        this.colorNumber = colorNumber;
    }

    public String getColorNumber() 
    {
        return colorNumber;
    }
    public void setWorkPosition(String workPosition) 
    {
        this.workPosition = workPosition;
    }

    public String getWorkPosition() 
    {
        return workPosition;
    }
    public void setEmployeeId(Long employeeId) 
    {
        this.employeeId = employeeId;
    }

    public Long getEmployeeId() 
    {
        return employeeId;
    }
    public void setEmployeeNo(String employeeNo) 
    {
        this.employeeNo = employeeNo;
    }

    public String getEmployeeNo() 
    {
        return employeeNo;
    }
    public void setEmployeeName(String employeeName) 
    {
        this.employeeName = employeeName;
    }

    public String getEmployeeName() 
    {
        return employeeName;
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
            .append("branchFactory", getBranchFactory())
            .append("workCenter", getWorkCenter())
            .append("hourlyUnitPrice", getHourlyUnitPrice())
            .append("moldId", getMoldId())
            .append("moldCode", getMoldCode())
            .append("moldName", getMoldName())
            .append("replaceMoldPrice", getReplaceMoldPrice())
            .append("colorNumber", getColorNumber())
            .append("workPosition", getWorkPosition())
            .append("employeeId", getEmployeeId())
            .append("employeeNo", getEmployeeNo())
            .append("employeeName", getEmployeeName())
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

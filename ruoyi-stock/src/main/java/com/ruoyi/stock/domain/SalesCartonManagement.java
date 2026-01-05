package com.ruoyi.stock.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.stock.domain.vo.carton.CartonData;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 纸箱管理对象 sales_carton_management
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
public class SalesCartonManagement extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售合同ID */
    @Excel(name = "销售合同ID")
    private Long salesMainId;

    /** 销售明细表ID */
    @Excel(name = "销售明细表ID")
    private Long salesDetailId;

    /** 排版样式 */
    @Excel(name = "排版样式")
    private String layoutStyle;

    /** 客户货号 */
    @Excel(name = "客户货号")
    private String customerItemNumber;

    /** 客户货号 */
    @Excel(name = "客户货号")
    private String customerNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 客户订单号 */
    @Excel(name = "客户订单号")
    private String customerOrderNumber;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productItemNumber;

    /** JSON参数值 */
    @Excel(name = "JSON参数值")
    private String jsonParameters;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    private CartonData cartonData;

    public String getFormStatus() {
        return formStatus;
    }

    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus;
    }

    public String getCustomerItemNumber() {
        return customerItemNumber;
    }

    public void setCustomerItemNumber(String customerItemNumber) {
        this.customerItemNumber = customerItemNumber;
    }

    public CartonData getCartonData() {
        return cartonData;
    }

    public void setCartonData(CartonData cartonData) {
        this.cartonData = cartonData;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public Long getSalesMainId() {
        return salesMainId;
    }

    public String getSalesNumber() {
        return salesNumber;
    }

    public void setSalesNumber(String salesNumber) {
        this.salesNumber = salesNumber;
    }

    public String getCustomerOrderNumber() {
        return customerOrderNumber;
    }

    public void setCustomerOrderNumber(String customerOrderNumber) {
        this.customerOrderNumber = customerOrderNumber;
    }

    public void setSalesMainId(Long salesMainId) {
        this.salesMainId = salesMainId;
    }

    public void setSalesDetailId(Long salesDetailId)
    {
        this.salesDetailId = salesDetailId;
    }

    public Long getSalesDetailId() 
    {
        return salesDetailId;
    }
    public void setLayoutStyle(String layoutStyle) 
    {
        this.layoutStyle = layoutStyle;
    }

    public String getLayoutStyle() 
    {
        return layoutStyle;
    }
    public void setCustomerNumber(String customerNumber) 
    {
        this.customerNumber = customerNumber;
    }

    public String getCustomerNumber() 
    {
        return customerNumber;
    }
    public void setContractNumber(String contractNumber) 
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber() 
    {
        return contractNumber;
    }
    public void setProductItemNumber(String productItemNumber) 
    {
        this.productItemNumber = productItemNumber;
    }

    public String getProductItemNumber() 
    {
        return productItemNumber;
    }
    public void setJsonParameters(String jsonParameters) 
    {
        this.jsonParameters = jsonParameters;
    }

    public String getJsonParameters() 
    {
        return jsonParameters;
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

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public String getApprover() {
        return approver;
    }

    public void setApprover(String approver) {
        this.approver = approver;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesDetailId", getSalesDetailId())
            .append("layoutStyle", getLayoutStyle())
            .append("customerNumber", getCustomerNumber())
            .append("contractNumber", getContractNumber())
            .append("productItemNumber", getProductItemNumber())
            .append("jsonParameters", getJsonParameters())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

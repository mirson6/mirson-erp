package com.ruoyi.stock.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 洋行配置对象 foreign_trade_config_table
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public class ForeignTradeConfigTable extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignTradeCode;

    /** 旧编码 */
    @Excel(name = "旧编码")
    private String oldCode;

    /** 英文名 */
    @Excel(name = "英文名")
    private String englishName;

    /** 中文名 */
    @Excel(name = "中文名")
    private String chineseName;

    /** 简称 */
    @Excel(name = "简称")
    private String abbreviation;

    /** 地址1 */
    @Excel(name = "地址1")
    private String address1;

    /** 地址2 */
    @Excel(name = "地址2")
    private String address2;

    /** 地址3 */
    @Excel(name = "地址3")
    private String address3;

    /** 国家ID */
    @Excel(name = "国家ID")
    private Long countryId;

    /** 国家中文名称 */
    @Excel(name = "国家中文名称")
    private String countryChineseName;

    /** 国家英文名称 */
    @Excel(name = "国家英文名称")
    private String countryEnglishName;

    /** 电话 */
    @Excel(name = "电话")
    private String phone;

    /** 传真 */
    @Excel(name = "传真")
    private String fax;

    /** 电邮 */
    @Excel(name = "电邮")
    private String email;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contactPerson;

    /** 付款方式 */
    @Excel(name = "付款方式")
    private String paymentMethod;

    /** 销售组织 */
    @Excel(name = "销售组织")
    private String salesOrganization;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String billStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setForeignTradeCode(String foreignTradeCode) 
    {
        this.foreignTradeCode = foreignTradeCode;
    }

    public String getForeignTradeCode() 
    {
        return foreignTradeCode;
    }
    public void setOldCode(String oldCode) 
    {
        this.oldCode = oldCode;
    }

    public String getOldCode() 
    {
        return oldCode;
    }
    public void setEnglishName(String englishName) 
    {
        this.englishName = englishName;
    }

    public String getEnglishName() 
    {
        return englishName;
    }
    public void setChineseName(String chineseName) 
    {
        this.chineseName = chineseName;
    }

    public String getChineseName() 
    {
        return chineseName;
    }
    public void setAbbreviation(String abbreviation) 
    {
        this.abbreviation = abbreviation;
    }

    public String getAbbreviation() 
    {
        return abbreviation;
    }
    public void setAddress1(String address1) 
    {
        this.address1 = address1;
    }

    public String getAddress1() 
    {
        return address1;
    }
    public void setAddress2(String address2) 
    {
        this.address2 = address2;
    }

    public String getAddress2() 
    {
        return address2;
    }
    public void setAddress3(String address3) 
    {
        this.address3 = address3;
    }

    public String getAddress3() 
    {
        return address3;
    }
    public void setCountryId(Long countryId) 
    {
        this.countryId = countryId;
    }

    public Long getCountryId() 
    {
        return countryId;
    }
    public void setCountryChineseName(String countryChineseName) 
    {
        this.countryChineseName = countryChineseName;
    }

    public String getCountryChineseName() 
    {
        return countryChineseName;
    }
    public void setCountryEnglishName(String countryEnglishName) 
    {
        this.countryEnglishName = countryEnglishName;
    }

    public String getCountryEnglishName() 
    {
        return countryEnglishName;
    }
    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }
    public void setFax(String fax) 
    {
        this.fax = fax;
    }

    public String getFax() 
    {
        return fax;
    }
    public void setEmail(String email) 
    {
        this.email = email;
    }

    public String getEmail() 
    {
        return email;
    }
    public void setContactPerson(String contactPerson) 
    {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson() 
    {
        return contactPerson;
    }
    public void setPaymentMethod(String paymentMethod) 
    {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() 
    {
        return paymentMethod;
    }
    public void setSalesOrganization(String salesOrganization) 
    {
        this.salesOrganization = salesOrganization;
    }

    public String getSalesOrganization() 
    {
        return salesOrganization;
    }
    public void setBillStatus(String billStatus) 
    {
        this.billStatus = billStatus;
    }

    public String getBillStatus() 
    {
        return billStatus;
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
            .append("foreignTradeCode", getForeignTradeCode())
            .append("oldCode", getOldCode())
            .append("englishName", getEnglishName())
            .append("chineseName", getChineseName())
            .append("abbreviation", getAbbreviation())
            .append("address1", getAddress1())
            .append("address2", getAddress2())
            .append("address3", getAddress3())
            .append("countryId", getCountryId())
            .append("countryChineseName", getCountryChineseName())
            .append("countryEnglishName", getCountryEnglishName())
            .append("phone", getPhone())
            .append("fax", getFax())
            .append("email", getEmail())
            .append("contactPerson", getContactPerson())
            .append("paymentMethod", getPaymentMethod())
            .append("salesOrganization", getSalesOrganization())
            .append("remark", getRemark())
            .append("billStatus", getBillStatus())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

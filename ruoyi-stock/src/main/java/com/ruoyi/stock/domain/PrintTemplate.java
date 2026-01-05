package com.ruoyi.stock.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 打印模板对象 print_template
 *
 * @author ruoyi
 * @date 2024-09-22
 */
public class PrintTemplate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 模板名称 */
    @Excel(name = "模板名称")
    private String templateName;

    /** 模板类型 */
    @Excel(name = "模板类型")
    private String templateType;

    /** 模板宽度 */
    @Excel(name = "模板宽度")
    private String templateWidth;

    /** 模板高度 */
    @Excel(name = "模板高度")
    private String templateHeight;

    /** 模板纸张宽度 */
    @Excel(name = "模板纸张宽度")
    private String templatePaperWidth;

    /** 组件内容 */
    @Excel(name = "组件内容")
    private String templateContent;

    /** 模板纸张高度 */
    @Excel(name = "模板纸张高度")
    private String templatePaperHeight;

    /** 业务编码 */
    @Excel(name = "业务编码")
    private String bizCode;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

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
    public void setTemplateName(String templateName)
    {
        this.templateName = templateName;
    }

    public String getTemplateName()
    {
        return templateName;
    }
    public void setTemplateType(String templateType)
    {
        this.templateType = templateType;
    }

    public String getTemplateType()
    {
        return templateType;
    }
    public void setTemplateWidth(String templateWidth)
    {
        this.templateWidth = templateWidth;
    }

    public String getTemplateWidth()
    {
        return templateWidth;
    }
    public void setTemplateHeight(String templateHeight)
    {
        this.templateHeight = templateHeight;
    }

    public String getTemplateHeight()
    {
        return templateHeight;
    }
    public void setTemplatePaperWidth(String templatePaperWidth)
    {
        this.templatePaperWidth = templatePaperWidth;
    }

    public String getTemplatePaperWidth()
    {
        return templatePaperWidth;
    }
    public void setTemplateContent(String templateContent)
    {
        this.templateContent = templateContent;
    }

    public String getTemplateContent()
    {
        return templateContent;
    }
    public void setTemplatePaperHeight(String templatePaperHeight)
    {
        this.templatePaperHeight = templatePaperHeight;
    }

    public String getTemplatePaperHeight()
    {
        return templatePaperHeight;
    }
    public void setBizCode(String bizCode)
    {
        this.bizCode = bizCode;
    }

    public String getBizCode()
    {
        return bizCode;
    }
    public void setRemarks(String remarks)
    {
        this.remarks = remarks;
    }

    public String getRemarks()
    {
        return remarks;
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
                .append("templateName", getTemplateName())
                .append("templateType", getTemplateType())
                .append("templateWidth", getTemplateWidth())
                .append("templateHeight", getTemplateHeight())
                .append("templatePaperWidth", getTemplatePaperWidth())
                .append("templateContent", getTemplateContent())
                .append("templatePaperHeight", getTemplatePaperHeight())
                .append("bizCode", getBizCode())
                .append("remarks", getRemarks())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

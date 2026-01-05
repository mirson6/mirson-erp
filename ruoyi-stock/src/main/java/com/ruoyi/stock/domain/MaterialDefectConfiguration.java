package com.ruoyi.stock.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 物料类别不良配置对象 material_defect_configuration
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
public class MaterialDefectConfiguration extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;

    /** 物料类别 */
    @Excel(name = "物料类别")
    private String materialCategory;

    /** 不良描述1 */
    @Excel(name = "不良描述1")
    private String defectDescription1;

    /** 不良描述2 */
    @Excel(name = "不良描述2")
    private String defectDescription2;

    /** 不良描述3 */
    @Excel(name = "不良描述3")
    private String defectDescription3;

    /** 不良描述4 */
    @Excel(name = "不良描述4")
    private String defectDescription4;

    /** 不良描述5 */
    @Excel(name = "不良描述5")
    private String defectDescription5;

    /** 不良描述6 */
    @Excel(name = "不良描述6")
    private String defectDescription6;

    /** 不良描述7 */
    @Excel(name = "不良描述7")
    private String defectDescription7;

    /** 不良描述8 */
    @Excel(name = "不良描述8")
    private String defectDescription8;

    /** 不良描述9 */
    @Excel(name = "不良描述9")
    private String defectDescription9;

    /** 不良描述10 */
    @Excel(name = "不良描述10")
    private String defectDescription10;

    /** 表单状态 */
    private String formStatus;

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
    public void setDefectDescription1(String defectDescription1) 
    {
        this.defectDescription1 = defectDescription1;
    }

    public String getDefectDescription1() 
    {
        return defectDescription1;
    }
    public void setDefectDescription2(String defectDescription2) 
    {
        this.defectDescription2 = defectDescription2;
    }

    public String getDefectDescription2() 
    {
        return defectDescription2;
    }
    public void setDefectDescription3(String defectDescription3) 
    {
        this.defectDescription3 = defectDescription3;
    }

    public String getDefectDescription3() 
    {
        return defectDescription3;
    }
    public void setDefectDescription4(String defectDescription4) 
    {
        this.defectDescription4 = defectDescription4;
    }

    public String getDefectDescription4() 
    {
        return defectDescription4;
    }
    public void setDefectDescription5(String defectDescription5) 
    {
        this.defectDescription5 = defectDescription5;
    }

    public String getDefectDescription5() 
    {
        return defectDescription5;
    }
    public void setDefectDescription6(String defectDescription6) 
    {
        this.defectDescription6 = defectDescription6;
    }

    public String getDefectDescription6() 
    {
        return defectDescription6;
    }
    public void setDefectDescription7(String defectDescription7) 
    {
        this.defectDescription7 = defectDescription7;
    }

    public String getDefectDescription7() 
    {
        return defectDescription7;
    }
    public void setDefectDescription8(String defectDescription8) 
    {
        this.defectDescription8 = defectDescription8;
    }

    public String getDefectDescription8() 
    {
        return defectDescription8;
    }
    public void setDefectDescription9(String defectDescription9) 
    {
        this.defectDescription9 = defectDescription9;
    }

    public String getDefectDescription9() 
    {
        return defectDescription9;
    }
    public void setDefectDescription10(String defectDescription10) 
    {
        this.defectDescription10 = defectDescription10;
    }

    public String getDefectDescription10() 
    {
        return defectDescription10;
    }
    public void setFormStatus(String formStatus) 
    {
        this.formStatus = formStatus;
    }

    public String getFormStatus() 
    {
        return formStatus;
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
            .append("materialType", getMaterialType())
            .append("materialCategory", getMaterialCategory())
            .append("defectDescription1", getDefectDescription1())
            .append("defectDescription2", getDefectDescription2())
            .append("defectDescription3", getDefectDescription3())
            .append("defectDescription4", getDefectDescription4())
            .append("defectDescription5", getDefectDescription5())
            .append("defectDescription6", getDefectDescription6())
            .append("defectDescription7", getDefectDescription7())
            .append("defectDescription8", getDefectDescription8())
            .append("defectDescription9", getDefectDescription9())
            .append("defectDescription10", getDefectDescription10())
            .append("formStatus", getFormStatus())
            .append("remarks", getRemarks())
            .append("creator", getCreator())
            .append("creationTime", getCreationTime())
            .append("modifier", getModifier())
            .append("modificationTime", getModificationTime())
            .toString();
    }
}

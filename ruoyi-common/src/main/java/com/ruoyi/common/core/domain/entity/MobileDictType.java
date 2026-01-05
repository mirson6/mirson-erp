package com.ruoyi.common.core.domain.entity;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.io.Serializable;

/**
 * 字典类型表 mobile_dict_type
 * 
 * @author ruoyi
 */
@Data
public class MobileDictType implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 字典类型 */
    private String dictType;

    /** 字典的值 */
    private String value;

    /** 字典名称 */
    private String label;

    /** 字典名称(英文) */
    private String labelEn;

    /** 颜色类型 */
    private String colorType;

    /** CSS样式 */
    private String cssClass;

}

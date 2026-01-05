package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售货号包装物料对象 sales_packaging_material
 *
 * @author ruoyi
 * @date 2024-01-22
 */
public class SalesPackagingMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售货号及包装表ID */
    @Excel(name = "销售货号及包装表ID")
    private Long salesPackagingId;

    /** 包装材料ID */
    @Excel(name = "包装材料ID")
    private Long packagingMaterialId;

    /** 包装编码 */
    @Excel(name = "包装编码")
    private String packagingCode;

    /** 旧货号 */
    @Excel(name = "旧货号")
    private String oldProductNo;

    /** 箱盒编码 */
    @Excel(name = "箱盒编码")
    private String boxCode;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 尺码簿ID */
    @Excel(name = "尺码簿主键")
    private Long sizeBookId;


    /** 基础数量 */
    @Excel(name = "基础数量")
    private BigDecimal basicQuantity;

    /** 高 */
    @Excel(name = "高")
    private BigDecimal height;

    /** 宽 */
    @Excel(name = "宽")
    private BigDecimal width;

    /** 长 */
    @Excel(name = "长")
    private BigDecimal length;

    /** 净重(P) */
    @Excel(name = "净重(P)")
    private BigDecimal netWeightP;

    /** 毛重(P) */
    @Excel(name = "毛重(P)")
    private BigDecimal grossWeightP;

    /**
     * 长度单位
     */
    @Excel(name = "长度单位")
    private String lengthUnit;

    /** 名称 */
    @Excel(name = "组件名称")
    private String name;

    /** 名称代码 */
    @Excel(name = "名称代码")
    private String nameCode;

    /** 箱盒颜色 */
    @Excel(name = "箱盒颜色")
    private String boxColor;

    /** 规格 */
    @Excel(name = "规格")
    private String specification;

    /** 配件数量 */
    @Excel(name = "基础用量")
    private Long accessoryQuantity;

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


    public Long getSizeBookId() {
        return sizeBookId;
    }

    public void setSizeBookId(Long sizeBookId) {
        this.sizeBookId = sizeBookId;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public BigDecimal getNetWeightP() {
        return netWeightP;
    }

    public void setNetWeightP(BigDecimal netWeightP) {
        this.netWeightP = netWeightP;
    }

    public BigDecimal getGrossWeightP() {
        return grossWeightP;
    }

    public void setGrossWeightP(BigDecimal grossWeightP) {
        this.grossWeightP = grossWeightP;
    }

    public void setSalesPackagingId(Long salesPackagingId)
    {
        this.salesPackagingId = salesPackagingId;
    }

    public String getLengthUnit() {
        return lengthUnit;
    }

    public void setLengthUnit(String lengthUnit) {
        this.lengthUnit = lengthUnit;
    }

    public Long getSalesPackagingId()
    {
        return salesPackagingId;
    }
    public void setPackagingMaterialId(Long packagingMaterialId)
    {
        this.packagingMaterialId = packagingMaterialId;
    }

    public Long getPackagingMaterialId()
    {
        return packagingMaterialId;
    }
    public void setPackagingCode(String packagingCode)
    {
        this.packagingCode = packagingCode;
    }

    public String getPackagingCode()
    {
        return packagingCode;
    }
    public void setBoxCode(String boxCode)
    {
        this.boxCode = boxCode;
    }

    public String getBoxCode()
    {
        return boxCode;
    }
    public BigDecimal getBasicQuantity() {
        return basicQuantity;
    }

    public void setBasicQuantity(BigDecimal basicQuantity) {
        this.basicQuantity = basicQuantity;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setNameCode(String nameCode)
    {
        this.nameCode = nameCode;
    }

    public String getNameCode()
    {
        return nameCode;
    }
    public void setBoxColor(String boxColor)
    {
        this.boxColor = boxColor;
    }

    public String getBoxColor()
    {
        return boxColor;
    }
    public void setSpecification(String specification)
    {
        this.specification = specification;
    }

    public String getSpecification()
    {
        return specification;
    }
    public void setAccessoryQuantity(Long accessoryQuantity)
    {
        this.accessoryQuantity = accessoryQuantity;
    }

    public Long getAccessoryQuantity()
    {
        return accessoryQuantity;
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

    public BigDecimal getHeight() {
        return height;
    }

    public void setHeight(BigDecimal height) {
        this.height = height;
    }

    public BigDecimal getWidth() {
        return width;
    }

    public void setWidth(BigDecimal width) {
        this.width = width;
    }

    public BigDecimal getLength() {
        return length;
    }

    public void setLength(BigDecimal length) {
        this.length = length;
    }

    public String getOldProductNo() {
        return oldProductNo;
    }

    public void setOldProductNo(String oldProductNo) {
        this.oldProductNo = oldProductNo;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("salesPackagingId", getSalesPackagingId())
                .append("packagingMaterialId", getPackagingMaterialId())
                .append("packagingCode", getPackagingCode())
                .append("boxCode", getBoxCode())
                .append("basicQuantity", getBasicQuantity())
                .append("name", getName())
                .append("nameCode", getNameCode())
                .append("boxColor", getBoxColor())
                .append("specification", getSpecification())
                .append("accessoryQuantity", getAccessoryQuantity())
                .append("remark", getRemark())
                .append("creator", getCreator())
                .append("creationDate", getCreationDate())
                .append("modifier", getModifier())
                .append("modificationDate", getModificationDate())
                .toString();
    }
}

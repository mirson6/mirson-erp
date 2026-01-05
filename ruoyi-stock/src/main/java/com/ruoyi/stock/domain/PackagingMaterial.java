package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 包装材料对象 packaging_material
 * 
 * @author ruoyi
 * @date 2023-12-26
 */
public class PackagingMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 尺码簿ID */
    @Excel(name = "尺码簿主键")
    private Long sizeBookId;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNo;

    /** 尺码簿序号 */
    @Excel(name = "顺序号")
    private String sizeSequenceNumber;

    /** 包装编码 */
    @Excel(name = "包装编码")
    private String packagingCode;

    /** 包材类别 */
    @Excel(name = "物料类别")
    private String packagingCategory;

    /** 包材子类别 */
    @Excel(name = "物料子类别")
    private String packagingSubcategory;

    /** 材质 */
    @Excel(name = "材质")
    private String material;

    /** 规格 */
    @Excel(name = "规格")
    private String specification;

    /** 每内盒数量 */
    @Excel(name = "每盒内盒数量")
    private Long quantityPerInnerBox;

    /** 数量单位 */
    @Excel(name = "数量单位")
    private String quantityUnit;

    /** 长 */
    @Excel(name = "长")
    private BigDecimal length;

    /** 宽 */
    @Excel(name = "宽")
    private BigDecimal width;

    /** 高 */
    @Excel(name = "高")
    private BigDecimal height;

    /** 尺码单位 */
    @Excel(name = "尺码单位")
    private String sizeUnit;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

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
    public void setSizeBookId(Long sizeBookId) 
    {
        this.sizeBookId = sizeBookId;
    }

    public Long getSizeBookId() 
    {
        return sizeBookId;
    }

    public String getSizeSequenceNumber() {
        return sizeSequenceNumber;
    }

    public String getProductNo() {
        return productNo;
    }

    public void setProductNo(String productNo) {
        this.productNo = productNo;
    }

    public void setSizeSequenceNumber(String sizeSequenceNumber) {
        this.sizeSequenceNumber = sizeSequenceNumber;
    }

    public void setPackagingCode(String packagingCode)
    {
        this.packagingCode = packagingCode;
    }

    public String getPackagingCode() 
    {
        return packagingCode;
    }
    public void setPackagingCategory(String packagingCategory) 
    {
        this.packagingCategory = packagingCategory;
    }

    public String getPackagingCategory() 
    {
        return packagingCategory;
    }
    public void setPackagingSubcategory(String packagingSubcategory) 
    {
        this.packagingSubcategory = packagingSubcategory;
    }

    public String getPackagingSubcategory() 
    {
        return packagingSubcategory;
    }
    public void setMaterial(String material) 
    {
        this.material = material;
    }

    public String getMaterial() 
    {
        return material;
    }
    public void setSpecification(String specification) 
    {
        this.specification = specification;
    }

    public String getSpecification() 
    {
        return specification;
    }
    public void setQuantityPerInnerBox(Long quantityPerInnerBox) 
    {
        this.quantityPerInnerBox = quantityPerInnerBox;
    }

    public Long getQuantityPerInnerBox() 
    {
        return quantityPerInnerBox;
    }
    public void setQuantityUnit(String quantityUnit) 
    {
        this.quantityUnit = quantityUnit;
    }

    public String getQuantityUnit() 
    {
        return quantityUnit;
    }
    public void setLength(BigDecimal length) 
    {
        this.length = length;
    }

    public BigDecimal getLength() 
    {
        return length;
    }
    public void setWidth(BigDecimal width) 
    {
        this.width = width;
    }

    public BigDecimal getWidth() 
    {
        return width;
    }
    public void setHeight(BigDecimal height) 
    {
        this.height = height;
    }

    public BigDecimal getHeight() 
    {
        return height;
    }
    public void setSizeUnit(String sizeUnit) 
    {
        this.sizeUnit = sizeUnit;
    }

    public String getSizeUnit() 
    {
        return sizeUnit;
    }
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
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

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("sizeBookId", getSizeBookId())
            .append("sizeSequenceNumber", getSizeSequenceNumber())
            .append("packagingCode", getPackagingCode())
            .append("packagingCategory", getPackagingCategory())
            .append("packagingSubcategory", getPackagingSubcategory())
            .append("material", getMaterial())
            .append("specification", getSpecification())
            .append("quantityPerInnerBox", getQuantityPerInnerBox())
            .append("quantityUnit", getQuantityUnit())
            .append("length", getLength())
            .append("width", getWidth())
            .append("height", getHeight())
            .append("sizeUnit", getSizeUnit())
            .append("materialCode", getMaterialCode())
            .append("remark", getRemark())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

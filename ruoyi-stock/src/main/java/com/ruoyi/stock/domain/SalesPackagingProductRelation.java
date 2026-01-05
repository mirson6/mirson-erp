package com.ruoyi.stock.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售货号关联产品对象 sales_packaging_product_relation
 * 
 * @author ruoyi
 * @date 2024-01-25
 */
public class SalesPackagingProductRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 销售货号及包装ID */
    @Excel(name = "销售货号及包装ID")
    private Long salesPackagingId;

    /** 物料主表ID */
    @Excel(name = "物料主表ID")
    private Long materialMainId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 产品色号 */
    @Excel(name = "产品色号")
    private String productColorNumber;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 颜色 */
    @Excel(name = "颜色")
    private String salesColor;

    /** 旧货号 */
    @Excel(name = "旧货号")
    private String oldProductNo;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 数量 */
    @Excel(name = "数量")
    private Long quantity;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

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
    public void setSalesPackagingId(Long salesPackagingId) 
    {
        this.salesPackagingId = salesPackagingId;
    }

    public Long getSalesPackagingId() 
    {
        return salesPackagingId;
    }
    public void setMaterialMainId(Long materialMainId) 
    {
        this.materialMainId = materialMainId;
    }

    public Long getMaterialMainId() 
    {
        return materialMainId;
    }
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }
    public void setMaterialName(String materialName) 
    {
        this.materialName = materialName;
    }

    public String getMaterialName() 
    {
        return materialName;
    }
    public void setProductColorNumber(String productColorNumber) 
    {
        this.productColorNumber = productColorNumber;
    }

    public String getProductColorNumber() 
    {
        return productColorNumber;
    }
    public void setMaterialImagePath(String materialImagePath) 
    {
        this.materialImagePath = materialImagePath;
    }

    public String getMaterialImagePath() 
    {
        return materialImagePath;
    }
    public void setBasicUnit(String basicUnit) 
    {
        this.basicUnit = basicUnit;
    }

    public String getBasicUnit() 
    {
        return basicUnit;
    }
    public void setProductionUnit(String productionUnit) 
    {
        this.productionUnit = productionUnit;
    }

    public String getProductionUnit() 
    {
        return productionUnit;
    }
    public void setSalesColor(String salesColor) 
    {
        this.salesColor = salesColor;
    }

    public String getSalesColor() 
    {
        return salesColor;
    }
    public void setProductNumber(String productNumber) 
    {
        this.productNumber = productNumber;
    }

    public String getProductNumber() 
    {
        return productNumber;
    }
    public void setSalesNumber(String salesNumber) 
    {
        this.salesNumber = salesNumber;
    }

    public String getSalesNumber() 
    {
        return salesNumber;
    }
    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }
    public void setBranchFactory(String branchFactory) 
    {
        this.branchFactory = branchFactory;
    }

    public String getBranchFactory() 
    {
        return branchFactory;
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


    public String getOldProductNo() {
        return oldProductNo;
    }

    public void setOldProductNo(String oldProductNo) {
        this.oldProductNo = oldProductNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesPackagingId", getSalesPackagingId())
            .append("materialMainId", getMaterialMainId())
            .append("materialCode", getMaterialCode())
            .append("materialName", getMaterialName())
            .append("productColorNumber", getProductColorNumber())
            .append("materialImagePath", getMaterialImagePath())
            .append("basicUnit", getBasicUnit())
            .append("productionUnit", getProductionUnit())
            .append("salesColor", getSalesColor())
            .append("productNumber", getProductNumber())
            .append("salesNumber", getSalesNumber())
            .append("quantity", getQuantity())
            .append("branchFactory", getBranchFactory())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

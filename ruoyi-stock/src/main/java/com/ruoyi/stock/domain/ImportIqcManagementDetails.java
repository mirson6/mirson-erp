package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * IQC管理明细对象 iqc_management_details
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
@Data
public class ImportIqcManagementDetails extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 物料ID */
    private Long materialId;

    /** 物料类型 */
    private String materialType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 采购数量 */
    @Excel(name = "采购数量")
    private BigDecimal purchaseQuantity;

    /** 送检数 */
    @Excel(name = "送检数")
    private BigDecimal inspectionQuantity;

    /** 良品数 */
    @Excel(name = "良品数")
    private BigDecimal goodQuantity;

    /** 次品数 */
    @Excel(name = "次品数")
    private BigDecimal defectiveQuantity;

    /** 次品原因 */
    private String defectReason;

    /** 良品率 */
    @Excel(name = "良品率")
    private BigDecimal yieldRate;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 采购备注 */
    private String purchaseRemarks;

}

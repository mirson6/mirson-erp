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
 * 采购单价维护对象 purchase_price_maintenance
 * 
 * @author ruoyi
 * @date 2024-04-22
 */
@Data
public class ImportPurchasePriceMaintenance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 供应商物料编码 */
    @Excel(name = "供应商物料编码")
    private String supplierMaterialCode;

    /** 供应商编号 */
    @Excel(name = "供应商编号")
    private String supplierCode;

    /** 供应商名称 */
    @Excel(name = "供应商名称")
    private String supplierName;

    /** 最近采购单价 */
    @Excel(name = "最近采购单价")
    private BigDecimal latestPurchasePrice;

    /** 币种 */
    @Excel(name = "币种")
    private String currency;

    /** 采购单位 */
    @Excel(name = "采购单位")
    private String purchaseUnit;

    /** 目标采购单价 */
    @Excel(name = "目标采购单价")
    private BigDecimal targetPurchasePrice;

    /** 物料最低采购价 */
    @Excel(name = "物料最低采购价")
    private BigDecimal minimumPurchasePrice;

}

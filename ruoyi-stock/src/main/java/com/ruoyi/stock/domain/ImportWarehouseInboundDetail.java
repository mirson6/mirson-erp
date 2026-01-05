package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.util.Date;

/**
 * <p>Description: </p>
 * @date 2024/4/19
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class ImportWarehouseInboundDetail extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 采购数量 */
    @Excel(name = "采购数量")
    private Long purchaseQuantity;

    /** 本次入库数量 */
    @Excel(name = "本次入库数量")
    private Long currentInboundQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 转换数量 */
    @Excel(name = "转换数量")
    private Long conversionQuantity;

    /** 转换单位 */
    @Excel(name = "转换单位")
    private String conversionUnit;

    /** 交货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "交货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryDate;

    /** 采购备注 */
    @Excel(name = "采购备注")
    private String purchaseRemarks;

    /** 录入人 */
    @Excel(name = "录入人")
    private String entryPerson;

    /** 录入日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "录入日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date entryDate;

    /** 转换描述 */
    @Excel(name = "转换描述")
    private String conversionDescription;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;


}

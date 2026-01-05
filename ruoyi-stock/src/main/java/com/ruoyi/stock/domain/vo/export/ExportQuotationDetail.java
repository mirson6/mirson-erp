package com.ruoyi.stock.domain.vo.export;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.stock.domain.QuotationDetails;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>Description: </p>
 * @date 2023/12/22
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class ExportQuotationDetail {
    /** 报价单号 */
    @Excel(name = "报价单号")
    private String quotationNumber;
    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;
    /** 去货国家 */
    @Excel(name = "去货国家")
    private String destinationCountry;
    /** 贸易条款 */
    @Excel(name = "贸易条款")
    private String tradeTerms;
    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;
    /** 物料描述 */
    @Excel(name = "物料描述")
    private String materialDescription;

    /** 产品色号 */
    @Excel(name = "产品色号")
    private String productColorNumber;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 销售价 */
    @Excel(name = "销售价")
    private BigDecimal unitPrice;

    /** 折扣 */
    @Excel(name = "折扣")
    private BigDecimal discount;

    /** 下单销售价 */
    @Excel(name = "下单销售价")
    private BigDecimal orderUnitPrice;

    /** 下单数量 */
    @Excel(name = "下单数量")
    private Long orderQuantity;

    /** 下单金额 */
    @Excel(name = "下单金额")
    private BigDecimal orderAmount;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String formStatus;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;
}

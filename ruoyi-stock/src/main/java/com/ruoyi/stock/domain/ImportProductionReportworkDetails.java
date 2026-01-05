package com.ruoyi.stock.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>Description: </p>
 * @date 2024/4/13
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class ImportProductionReportworkDetails extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 生产定单 */
    @Excel(name = "生产定单")
    private String productionOrder;

    /** 标准定单 */
    @Excel(name = "标准定单")
    private String standardOrder;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String toolingCode;

    /** 工序名称 */
    @Excel(name = "工序名称")
    private String processName;

    /** 工号 */
    @Excel(name = "工号")
    private String employeeNo;

    /** 姓名 */
    @Excel(name = "姓名")
    private String employeeName;

    /** 工人生产数 */
    @Excel(name = "工人生产数")
    private BigDecimal producedQuantityPerWorker;

    /** 未生产数 */
    @Excel(name = "未生产数")
    private BigDecimal unproducedQuantity;

    /** 已生产数 */
    @Excel(name = "已生产数")
    private BigDecimal producedQuantity;

    /** 生产数量 */
    @Excel(name = "生产数量")
    private BigDecimal productionQuantity;

    /** 单位 */
    @Excel(name = "单位")
    private String unit;

    /** 可超数量 */
    @Excel(name = "可超数量")
    private BigDecimal overrunQuantity;

    /** 单价 */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 印网次数 */
    @Excel(name = "印网次数")
    private Long printingScreenCount;

    /** 色号 */
    @Excel(name = "色号")
    private String colorNumber;

    /** 生产日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "生产日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date productionDate;

    /** 报工时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报工时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportingTime;

    /** 报工人 */
    @Excel(name = "报工人")
    private String reportingPerson;

}

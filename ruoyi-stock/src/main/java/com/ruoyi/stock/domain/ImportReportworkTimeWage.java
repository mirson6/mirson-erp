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
 * 计时报工对象 reportwork_time_wage
 * 
 * @author ruoyi
 * @date 2024-04-30
 */
@Data
public class ImportReportworkTimeWage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;


    /** 生产任务明细ID */
    private Long productionTaskDetailId;

    /** 物料ID */
    private Long materialId;

    /** 物料类型 */
    private String materialType;

    /** 物料编码 */
    private String materialCode;

    /** 物料描述 */
    private String materialDescription;

    /** 分厂 */
    @Excel(name = "工厂", sort = 1)
    private String factory;

    /** 工作中心 */
//    @Excel(name = "工作中心")
    private String workCenter;

    /** 生产工号 */
    @Excel(name = "工号", sort = 3)
    private String productionEmployeeNo;

    /** 生产人员 */
    @Excel(name = "姓名", sort = 4)
    private String productionEmployeeName;

    /** 报工日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "日期", width = 30, dateFormat = "yyyy-MM-dd", sort = 2)
    private Date reportingDate;

    /** 部门 */
    @Excel(name = "部门", sort = 5)
    private String department;

    /** 工作小时 */
    @Excel(name = "工作小时", sort = 6)
    private BigDecimal workingHours;

    /** 每小时单价 */
    @Excel(name = "每小时单价" , sort = 7)
    private BigDecimal hourlyRate;

    /** 换模次数 */
    @Excel(name = "换模次数", sort = 8)
    private BigDecimal moldChangeTimes;

    /** 换模单价 */
    @Excel(name = "换模单价", sort = 9)
    private BigDecimal moldChangePrice;

    /** 金额合计 */
    @Excel(name = "金额合计", sort = 10)
    private BigDecimal totalAmount;

    /** 标准订单 */
    @Excel(name = "标准订单", sort = 11)
    private String standardOrder;

    /** 生产订单 */
    @Excel(name = "生产订单", sort = 12)
    private String productionOrder;

    /** 工序编号 */
    @Excel(name = "工序编号", sort = 13)
    private String processCode;

    /** 工序名称 */
    @Excel(name = "工序名称", sort = 14)
    private String processName;

    /** 原因 */
    @Excel(name = "原因", sort = 15)
    private String reason;

    /** 工模编码 */
    @Excel(name = "工模编码", sort = 16)
    private String moldCode;

    /** 备注 */
    @Excel(name = "备注", sort = 17)
    private String remarks;


}

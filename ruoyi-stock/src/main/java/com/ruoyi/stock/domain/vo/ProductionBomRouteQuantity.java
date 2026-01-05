package com.ruoyi.stock.domain.vo;

import com.ruoyi.stock.domain.ProductionTaskDetail;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>Description: </p>
 * @date 2024/3/24
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class ProductionBomRouteQuantity {

    /**
     * BOM编码
     */
    private String bomCode;

    /**
     * 订单需求数量
     */
    private BigDecimal orderQuantity;

    /**
     * 溯源需求
     */
    private String parentMaterialCode;
    /**

     * 层级
     */
    private Integer level;

    /**
     * 生产订单号
     */
    private Long productOrder;

    /**
     * 新增生产任务的处理标识
     */
    private Boolean taskAdded = false;


    private ProductionTaskDetail productionTaskDetail;

}

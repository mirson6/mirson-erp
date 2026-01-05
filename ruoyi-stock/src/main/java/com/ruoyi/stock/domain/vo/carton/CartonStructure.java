package com.ruoyi.stock.domain.vo.carton;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>Description: </p>
 * @date 2024/2/26
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class CartonStructure implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 结构
     */
    private String cartonType;

    /**
     * 纸质
     */
    private String cartonPaper;

    /**
     * 长
     */
    private String length;

    /**
     * 宽
     */
    private String width;
    /**
     * 高
     */
    private String height;

    /**
     * 数量
     */
    private String quantity;

    /**
     * 单位
     */
    private String unit;

    /**
     * 长度单位
     */
    private String lengthUnit;


}

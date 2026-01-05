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
public class CartonData implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 常规版唛头
     */
    private NormalCartonDetail normalCartonDetail;

    /**
     * 超小箱唛头
     */
    private SmallCartonDetail smallCartonDetail;

    /**
     * 美国箱唛头
     */
    private AmericaCartonDetail americaCartonDetail;

    /**
     * 墨西哥箱唛头
     */
    private MexicoCartonDetail mexicoCartonDetail;

    /**
     * 意大利箱唛头
     */
    private ItalyCartonDetail italyCartonDetail;

}

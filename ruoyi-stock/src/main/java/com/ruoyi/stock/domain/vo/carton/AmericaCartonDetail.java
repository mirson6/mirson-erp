package com.ruoyi.stock.domain.vo.carton;

import lombok.Data;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2024/2/26
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class AmericaCartonDetail extends CartonDetail{

    /**
     * 结构信息
     */
    private List<CartonStructure> cartonStructures;


}

package com.ruoyi.stock.domain.vo.carton;

import lombok.Data;

/**
 * <p>Description: </p>
 * @date 2024/2/26
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class CartonDetail {

    /** 天盒短侧面 **/
    // 类型（手动选择）
    private String topDept;
    // 客户订单号
    private String topPo;
    // 客户货号
    private String topSku;
    // 客户产品名称
    private String topDesc;
    // 客户产品颜色
    private String topColor;
    // 内盒枝数
    private String topQty;

    /** 外箱正唛（双面） **/
    private String outType;
    // 客户订单号
    private String outPo;
    // 客户货号
    private String outSku;
    // 总箱数
    private String outCtn;
    // 类型（手动选择）
    private String outDept;
    // 客户产品名称
    private String outDesc;
    // 客户产品颜色
    private String outColor;
    // 内盒枝数/箱枝数
    private String outQty;
    // 净重
    private String outNw;
    // 毛重
    private String outGw;
    // 外箱尺寸(长*宽*高)
    private String outMeas;

    /** 外箱侧唛 (双面）**/
    private String sideDept;
    // 客户订单号
    private String sidePo;
    // 客户货号
    private String sideSku;
    // 客户产品名称
    private String sideDesc;
    // 客户产品颜色
    private String sideColor;
    // 箱枝数
    private String sideQty;
    // 净重
    private String sideNw;
    // 毛重
    private String sideGw;
    // 外箱尺寸(长*宽*高)
    private String sideMeas;
    // 总箱数
    private String sideCtn;

    /** 内盒侧唛(双面) **/
    private String innerDept;
    // 客户订单号
    private String innerPo;
    // 客户货号
    private String innerSku;
    // 客户产品名称
    private String innerDesc;
    // 客户产品颜色
    private String innerColor;
    // 内盒枝数
    private String innerQty;



}

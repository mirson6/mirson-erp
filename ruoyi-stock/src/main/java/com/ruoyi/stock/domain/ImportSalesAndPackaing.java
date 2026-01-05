package com.ruoyi.stock.domain;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * <p>Description: </p>
 * @date 2024/7/24
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class ImportSalesAndPackaing extends SalesAndPackaging{

    /** 物料主表ID */
    @Excel(name = "物料主表ID")
    private Long materialMainId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料名称 */
    @Excel(name = "物料名称")
    private String materialName;

    /** 产品色号 */
    @Excel(name = "产品色号")
    private String productColorNumber;

    /** 物料图片路径 */
    @Excel(name = "物料图片路径")
    private String materialImagePath;

    /** 基本单位 */
    @Excel(name = "基本单位")
    private String basicUnit;

    /** 生产单位 */
    @Excel(name = "生产单位")
    private String productionUnit;

    /** 颜色 */
    @Excel(name = "颜色")
    private String salesColor;

    /** 产品货号 */
    @Excel(name = "产品货号")
    private String productNumber;

    /** 销售货号 */
    @Excel(name = "销售货号")
    private String salesNumber;

    /** 数量 */
    @Excel(name = "数量")
    private Long quantity;

    /** 分厂 */
    @Excel(name = "分厂")
    private String branchFactory;

}

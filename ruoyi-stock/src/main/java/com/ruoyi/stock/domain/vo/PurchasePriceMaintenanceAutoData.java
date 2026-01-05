package com.ruoyi.stock.domain.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * <p>Description: </p>
 * @date 2024/4/23
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class PurchasePriceMaintenanceAutoData {

    /**
     * 物料描述信息
     */
    private List<Map<String, String>> materialDescriptionData = new ArrayList<>();

    /**
     * 供应商信息
     */
    private List<Map<String, String>> supplierData = new ArrayList<>();
}

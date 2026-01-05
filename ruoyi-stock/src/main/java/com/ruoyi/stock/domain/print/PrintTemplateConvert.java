package com.ruoyi.stock.domain.print;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lombok.Data;

/**
 * <p>Description: </p>
 * @date 2024-10-21
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class PrintTemplateConvert {

    private String title;

    private String type;

    private String width;

    private String height;

    private String pageWidth;

    private String pageHeight;

    private JSONArray tempItems;

}

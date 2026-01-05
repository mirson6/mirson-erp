package com.ruoyi.common.bean;

import com.ruoyi.common.utils.poi.DynamicSource;

import java.util.List;
import java.util.Map;

/**
 * <p>Description: </p>
 * @date 2024/8/28
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class WorksheetParams {

    private Map<String, String> staticSource;

    private List<DynamicSource> dynamicSourceList;

    private String layoutStyle;

    private String newSheetName;

    private String sheetName;

    public Map<String, String> getStaticSource() {
        return staticSource;
    }

    public void setStaticSource(Map<String, String> staticSource) {
        this.staticSource = staticSource;
    }

    public List<DynamicSource> getDynamicSourceList() {
        return dynamicSourceList;
    }

    public void setDynamicSourceList(List<DynamicSource> dynamicSourceList) {
        this.dynamicSourceList = dynamicSourceList;
    }

    public String getLayoutStyle() {
        return layoutStyle;
    }

    public void setLayoutStyle(String layoutStyle) {
        this.layoutStyle = layoutStyle;
    }

    public String getNewSheetName() {
        return newSheetName;
    }

    public void setNewSheetName(String newSheetName) {
        this.newSheetName = newSheetName;
    }

    public String getSheetName() {
        return sheetName;
    }

    public void setSheetName(String sheetName) {
        this.sheetName = sheetName;
    }
}

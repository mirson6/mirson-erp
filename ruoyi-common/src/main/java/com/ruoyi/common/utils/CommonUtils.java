package com.ruoyi.common.utils;

import com.ruoyi.common.constant.Constants;

/**
 * <p>Description: </p>
 * @date 2024/3/2
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class CommonUtils {

    public static String convertStatus(String status){
        if(Constants.BILL_STATUS_INIT.equals(status)) {
            return "未提交";
        }else if (Constants.BILL_STATUS_SUBMIT.equals(status)) {
            return "已提交";
        }else if (Constants.BILL_STATUS_APPROVED.equals(status)) {
            return "审批通过";
        }else if (Constants.BILL_STATUS_REJECTED.equals(status)) {
            return "反审";
        }
        return "未提交";
    }

    /**
     * 转换工厂名称
     * @param factory
     * @return
     */
    public static String convertFactory(String factory) {
        if(null != factory){
            if(factory.indexOf("厂") == -1) {
                factory = factory + "厂";
            }else if(factory.indexOf("总厂") != -1) {
                factory = factory.replace("总", "");
            }
        }
        return factory;
    }
}

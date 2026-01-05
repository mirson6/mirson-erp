package com.ruoyi.common.utils;


import com.ruoyi.common.constant.Constants;

/**
 * <p>Description: </p>
 * @date 2025/4/30
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class ConstantsUtil {

    /**
     * 转换审批状态
     * @param status
     * @return
     */
    public static String cvt2Status(String status) {
        if(Constants.BILL_STATUS_INIT.equals(status)) {
            return "未提交";
        }else if(Constants.BILL_STATUS_SUBMIT.equals(status)) {
            return "已提交";
        }else if(Constants.BILL_STATUS_APPROVED.equals(status)){
            return "已审批";
        }else if(Constants.BILL_STATUS_REJECTED.equals(status)){
            return "反审";
        }
        return "";
    }


}

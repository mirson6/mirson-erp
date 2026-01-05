package com.ruoyi.common.utils;

import java.math.BigDecimal;

/**
 * <p>Description: </p>
 * @date 2024/5/30
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class DecimalUtil {

    /**
     * 判断是否为null或者0
     * @param decimal
     * @return
     */
    public static boolean isNullOrZero(BigDecimal decimal) {
        if(null == decimal || decimal.compareTo(BigDecimal.ZERO) == 0) {
            return true;
        }
        return false;
    }

    public static boolean isNullOrZero(Long decimal) {
        if(null == decimal || decimal == 0L) {
            return true;
        }
        return false;
    }

    public static boolean isZero(BigDecimal decimal) {
        if(null != decimal && decimal.compareTo(BigDecimal.ZERO) == 0) {
            return true;
        }
        return false;
    }

    public static boolean isZero(Long decimal) {
        if(null != decimal && decimal == 0) {
            return true;
        }
        return false;
    }


    /**
     * 将null转换为0
     * @param decimal
     * @return
     */
    public static BigDecimal null2Zero(BigDecimal decimal) {
        if(null == decimal) {
            return BigDecimal.ZERO;
        }
        return decimal;
    }

    /**
     * 将null转换为1
     * @param decimal
     * @return
     */
    public static BigDecimal null2One(BigDecimal decimal) {
        if(null == decimal) {
            return BigDecimal.ONE;
        }
        return decimal;
    }

    /**
     * 将Long转换为BigDecimal
     * @param value
     * @return
     */
    public static BigDecimal long2Decimal(Long value) {
        if(null == value) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(value);
    }


    /**
     * 将BigDecimal转换为Long
     * @param value
     * @return
     */
    public static Long decimal2Long(BigDecimal value) {
        if(null == value) {
            return 0L;
        }
        return value.longValue();
    }


    /**
     * 将Long转换为0
     * @param value
     * @return
     */
    public static BigDecimal null2Zero(Long value) {
        if(null == value) {
            return BigDecimal.ZERO;
        }
        return new BigDecimal(value);
    }


    public static BigDecimal null2One(Long decimal) {
        if(null == decimal) {
            return BigDecimal.ONE;
        }
        return new BigDecimal(decimal);
    }

    /**
     * 将负数转换为0
     * @param decimal
     * @return
     */
    public static BigDecimal minus2Zero(BigDecimal decimal) {
        if(null == decimal) {
            return BigDecimal.ZERO;
        }
        if(decimal.compareTo(BigDecimal.ZERO) < 0) {
            return BigDecimal.ZERO;
        }
        return decimal;
    }

    public static boolean isEmpty(BigDecimal decimal) {
        if(null == decimal) {
            return true;
        }
        if(decimal.compareTo(BigDecimal.ZERO) == 0) {
            return true;
        }
        return false;
    }
}

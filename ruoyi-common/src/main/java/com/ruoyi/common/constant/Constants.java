package com.ruoyi.common.constant;

import io.jsonwebtoken.Claims;

/**
 * 通用常量信息
 * 
 * @author ruoyi
 */
public class Constants
{
    /**
     * UTF-8 字符集
     */
    public static final String UTF8 = "UTF-8";

    /**
     * GBK 字符集
     */
    public static final String GBK = "GBK";

    /**
     * http请求
     */
    public static final String HTTP = "http://";

    /**
     * https请求
     */
    public static final String HTTPS = "https://";

    /**
     * 通用成功标识
     */
    public static final String SUCCESS = "0";

    /**
     * 通用失败标识
     */
    public static final String FAIL = "1";

    /**
     * 登录成功
     */
    public static final String LOGIN_SUCCESS = "Success";

    /**
     * 注销
     */
    public static final String LOGOUT = "Logout";

    /**
     * 注册
     */
    public static final String REGISTER = "Register";

    /**
     * 登录失败
     */
    public static final String LOGIN_FAIL = "Error";
 
    /**
     * 验证码有效期（分钟）
     */
    public static final Integer CAPTCHA_EXPIRATION = 2;

    /**
     * 令牌
     */
    public static final String TOKEN = "token";

    public static final String USER_NO = "userno";
    public static final String USER_ID = "userid";
    public static final String USER_DEPT = "userdept";
    public static final String NICK_NAME = "nickname";

    /**
     * 令牌前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";

    /**
     * 令牌前缀
     */
    public static final String LOGIN_USER_KEY = "login_user_key";

    /**
     * 用户ID
     */
    public static final String JWT_USERID = "userid";

    /**
     * 用户名称
     */
    public static final String JWT_USERNAME = Claims.SUBJECT;

    /**
     * 用户头像
     */
    public static final String JWT_AVATAR = "avatar";

    /**
     * 创建时间
     */
    public static final String JWT_CREATED = "created";

    /**
     * 用户权限
     */
    public static final String JWT_AUTHORITIES = "authorities";

    /**
     * 资源映射路径 前缀
     */
    public static final String RESOURCE_PREFIX = "/profile";

    /**
     * RMI 远程方法调用
     */
    public static final String LOOKUP_RMI = "rmi:";

    /**
     * LDAP 远程方法调用
     */
    public static final String LOOKUP_LDAP = "ldap:";

    /**
     * LDAPS 远程方法调用
     */
    public static final String LOOKUP_LDAPS = "ldaps:";

    /**
     * 定时任务白名单配置（仅允许访问的包名，如其他需要可以自行添加）
     */
    public static final String[] JOB_WHITELIST_STR = { "com.ruoyi" };

    /**
     * 定时任务违规的字符
     */
    public static final String[] JOB_ERROR_STR = { "java.net.URL", "javax.naming.InitialContext", "org.yaml.snakeyaml",
            "org.springframework", "org.apache", "com.ruoyi.common.utils.file" };


    // 0：未提交，1：已提交， 2：审批通过，3：反审
    public static final String BILL_STATUS_INIT = "0";
    public static final String BILL_STATUS_SUBMIT = "1";
    public static final String BILL_STATUS_APPROVED = "2";
    public static final String BILL_STATUS_REJECTED = "3";


    // 业务编码
    public static final String BIZ_CODE_SIZE_BOOK = "size_book";
    public static final String BIZ_CODE_SIZE_BOOK_MATERIAL = "size_book_material";
    public static final String BIZ_CODE_SIZE_BOOK_PACKAGING = "sales_packaging";
    public static final String BIZ_CODE_SMAPLE_INFO = "sample_info";
    public static final String BIZ_OUTSOURCING_PROCESSING = "outsourcing_processing";
    public static final String BIZ_WAREHOUSE_INBOUND = "warehouse_inbound";
    public static final String BIZ_ASSET_WAREHOUSE_INBOUND = "asset_warehouse_inbound";
    public static final String BIZ_WAREHOUSE_OUTBOUND = "warehouse_outbound";
    public static final String BIZ_ASSET_WAREHOUSE_OUTBOUND = "asset_warehouse_outbound";
    public static final String BIZ_PRODUCT_ORDER = "product_order";
    public static final String BIZ_OUTSOURCING_PROCESSING_ORDERS = "outsourcing_orders";
    public static final String BIZ_IQC_MANAGEMENT = "iqc_management";
    public static final String BIZ_PURCHASE_ORDER = "purchase_order";
    public static final String BIZ_PAYMENT_BILL = "payment_bill";
    public static final String BIZ_ASSET_PAYMENT_BILL = "asset_payment_bill";
    public static final String BIZ_PURCHASE_TASK_BILL = "purchase_task_bill";
    public static final String BIZ_PURCHASE_BILL = "purchase_bill";
    public static final String BIZ_MODIFY_PURCHASE_BILL = "modify_purchase_bill";
    public static final String BIZ_WAREHOUSE_TRANSFER_BILL = "warehouse_transfer_bill";
    public static final String BIZ_ASSET_PURCHASE_BILL = "asset_purchase_bill";
    public static final String BIZ_RECEIPT_MAIN_BILL = "receipt_main_bill";
    public static final String BIZ_SAMPLE_BILL = "sample_info";
    public static final String BIZ_PRODUCTION_TASK_TRANSFER_BILL = "production_task_transfer_bill";

    public static final String APPROVE_PROCESS_STATUS_APPROVING = "审批中";
    public static final String APPROVE_PROCESS_STATUS_APPROVED = "审批同意";
    public static final String APPROVE_PROCESS_STATUS_REJECTED = "审批拒绝";
    public static final String APPROVE_PROCESS_STATUS_FINISHED = "审批完成";

    public static final String APPROVE_PROCESS_LEVEL_FIRST_ENG = "first";
    public static final String APPROVE_PROCESS_LEVEL_SECOND_ENG = "second";
    public static final String APPROVE_PROCESS_LEVEL_THIRD_ENG = "third";

    public static final String APPROVE_PROCESS_LEVEL_FIRST = "第一级";
    public static final String APPROVE_PROCESS_LEVEL_SECOND = "第二级";
    public static final String APPROVE_PROCESS_LEVEL_THIRD = "第三级";
    public static final String APPROVE_PROCESS_LEVEL_END = "结束";


    // 采购任务状态
    // 未开始
    public static final String PURCHASE_TASK_INIT = "未开始";
    // 已生成
    public static final String PURCHASE_TASK_GENERATE = "已生成";
    // 部分完成
    public static final String PURCHASE_TASK_PART = "部分完成";
    // 全部完成
    public static final String PURCHASE_TASK_FINISH = "全部完成";
    // 部分已出库
    public static final String PURCHASE_TASK_PART_OUT = "部分已出库";
    // 全部已出库
    public static final String PURCHASE_TASK_ALL_OUT = "全部已出库";



    // 生产计划状态
    public static final String PLAN_INIT = "INIT";
    public static final String PLAN_COMPLETE = "COMPLETE";

    // 任务状态( 任务完成、已发单)
    public static final String TASK_STATUS_INIT = "新单";
    public static final String TASK_STATUS_RECEIPT = "发单";
    public static final String TASK_STATUS_COMPLETE = "完成";
    public static final String TASK_STATUS_CLOSED= "关闭";

    // 工序类型(生产、包装)
    public static final String ROUTE_TYPE_PRO = "生产";
    public static final String ROUTE_TYPE_PACKAGE = "包装";

    // 生产状态
    public static final String PRODCUTION_STATUS_ISSUE = "已发料";
    public static final String PRODCUTION_STATUS_NON_ISSUE = "未发料";

    // 报工类型
    public static final String REPORTWORK_PRODUCTION = "生产";
    public static final String REPORTWORK_TIME = "计时";

    // 付款完成
    public static final String PAYMENT_INIT = "待付款";
    public static final String PAYMENT_COMPLETE = "付款完成";

    // 状态
    public static final String STATUS_YES = "1";
    public static final String STATUS_NO = "0";

    // 状态(英文)
    public static final String STATUS_ENG_YES = "Y";
    public static final String STATUS_ENG_NO = "N";


    // 状态(中文)
    public static final String STATUS_CN_YES = "是";
    public static final String STATUS_CN_NO = "否";

    // 分布式锁信息
    public static final String LOCK_OUTSOURCING_STATEMENT = "LOCK:OUTSOURCING_MONTH_STATEMENT";
    public static final String LOCK_PURCHASE_STATEMENT = "LOCK:PURCHASE_MONTH_STATEMENT";
    public static final String LOCK_INIT_PRODUCTION_PLAN = "LOCK:INIT_PRODUCTION_PLAN:";
    public static final String LOCK_COMPLETE_PRODUCTION_PLAN = "LOCK:COMPLETE_PRODUCTION_PLAN:";


    // 审批主题
    public static final String APPROVE_SUBJECT_SAMPLE = "样品管理";
    public static final String APPROVE_SUBJECT_PURCHASE = "采购管理";
    public static final String APPROVE_SUBJECT_SALE_CONTRACT = "销售合同";
    public static final String APPROVE_SUBJECT_SALE_CONTRACT_VARIATION = "销售合同修改";
    public static final String APPROVE_SUBJECT_INBOUND_MATERIAL = "原材料入库";
    public static final String APPROVE_SUBJECT_INBOUND_SEMI = "半成品入库";
    public static final String APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT = "生产任务管理";
    public static final String APPROVE_SUBJECT_OUTBOUND_GET_MATERIAL = "生产领料";
    public static final String APPROVE_SUBJECT_WAREHOUSE_TRANSFER_ORDER1 = "生产物料调拨1";
    public static final String APPROVE_SUBJECT_WAREHOUSE_TRANSFER_ORDER2 = "生产物料调拨2";
    public static final String APPROVE_SUBJECT_PRODUCTION_TASK_TRANSFER1 = "生产任务转单1";
    public static final String APPROVE_SUBJECT_PRODUCTION_TASK_TRANSFER2 = "生产任务转单2";
    public static final String APPROVE_SUBJECT_OUTSOURCING_PROCESSING_ORDERS = "委外加工单";
    public static final String APPROVE_SUBJECT_OTHERFEE_PAYMENT_BILL = "其他费用付款单";
    public static final String APPROVE_SUBJECT_OUTSOURCING_PAYMENT_BILL = "委外付款单";
    public static final String APPROVE_SUBJECT_PURCHASE_PAYMENT_BILL = "采购付款单";

    public static final String INBOUND_PART = "部分入库";
    public static final String INBOUND_ALL = "全部入库";

    // 单据类型 - 审批
    public static final String BILL_FORM_APPROVE = "approve";

    // 出借状态
    public static final String BORROW_STATUS_RECV = "出借接收";
    public static final String BORROW_STATUS_RETURN = "出借归还";
    public static final String BORROW_STATUS_CONFIRM = "所属厂确认归还";
}

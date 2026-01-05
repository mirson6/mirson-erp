package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.SizeBook;
import com.ruoyi.stock.mapper.BomMainMapper;
import com.ruoyi.stock.mapper.SalesAndPackagingMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>Description: </p>
 * @date 2024/4/28
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Service
public class AssistServiceImpl implements IAssistService {

    private static final Logger log = LoggerFactory.getLogger(AssistServiceImpl.class);

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private SalesAndPackagingMapper salesAndPackagingMapper;

    /**
     * 获取销售货号规则：SK004C0005-0000-1
     * 客户编码+洋行编码+流水号+颜色号(客户编码+洋行编码+产品号, 来递增流水号; 颜色则只根据产品号递增)
     * @return
     */
    @Override
    @Transactional
    public String getAndUpdateSalesAndPackageNo(SalesAndPackaging salesAndPackaging) {
        // 销售货号
        SalesAndPackaging salesAndPackagingParams = new SalesAndPackaging();
        salesAndPackagingParams.setForeignTradeNumber(salesAndPackaging.getForeignTradeNumber());
        salesAndPackagingParams.setCustomerNumber(salesAndPackaging.getCustomerNumber());
        salesAndPackagingParams.setProductNumber(salesAndPackaging.getProductNumber());
        List<SalesAndPackaging> salesAndPackagingList = salesAndPackagingMapper.selectSalesAndPackagingList(salesAndPackagingParams);
        String customerInfo = salesAndPackaging.getForeignTradeNumber() + salesAndPackaging.getCustomerNumber();
        long seq = 0;
        int salesNums = 0;
        String salesNumber = "";
        if(null != salesAndPackagingList && salesAndPackagingList.size() > 0) {
            for (SalesAndPackaging packaging : salesAndPackagingList) {
                if(!StringUtils.isEmpty(packaging.getSalesNumber())) {
                    if(packaging.getSalesNumber().compareTo(salesNumber) > 0) {
                        salesNumber = packaging.getSalesNumber();
                    }
                    salesNums ++;
                }
            }
        }
        String[] arrs = salesNumber.split("\\-");
        if(null != arrs && arrs.length > 1) {
            if(null != arrs[2]) {
                String letter = cvtLetterStr(arrs[2]);
                String salesNumberStr = (salesNums + 1) + "";
                if(letter.compareTo(salesNumberStr) > 0) {
                    salesNums = Integer.valueOf(letter);
                }else if(letter.compareTo(salesNumberStr) == 0) {
                    salesNums ++;
                }
            }
        }

        String colorSeq = getSalesNumberByProductNumber(salesNums);
        if(StringUtils.isEmpty(salesNumber)) {
            // 不存在,
            seq = bomMainService.getSequenceByBizCode(customerInfo);
            seq ++ ;
            // 如果seq没有四位， 则补0
            String seqStr = String.format("%04d", seq);
            salesNumber = customerInfo + "-" + seqStr + "-" + colorSeq;
            salesAndPackaging.setSalesNumber(salesNumber);
            // 更新序号
            bomMainMapper.updateSequenceByBizCode(customerInfo, Integer.valueOf(seqStr));
        }else {
            // 存在相同货号, 递增色号
            salesNumber = customerInfo + "-" + arrs[1] + "-" + colorSeq;
            salesAndPackaging.setSalesNumber(salesNumber);
        }


        return salesNumber;
    }

    /**
     * 根据产品编号获取销售货号
//     * @param productNumber
     * @return
     */
    private String getSalesNumberByProductNumber(int count){
//        int count = salesAndPackagingMapper.getSalesNumberByProductNumber(productNumber);
        if(count == 0) {
            // 从1开始
            return "1";
        }
        ++ count;
        // 根据count的值， 转换成1-Z的值
        return convert(count);
    }

    private String cvtLetterStr(String input) {
        for (char ch : input.toCharArray()) {
            int number=0;
            if (ch >= '0' && ch <= '9') {
                number = ch - '0'; // 0-9 转换为数字
            } else if (ch >= 'A' && ch <= 'Z') {
                number = ch - 'A' + 10; // A-Z 转换为数字，从 10 开始
            }
            return number + "";
        }
        return input;
    }


    // 根据count的值， 做转换， 如果小于10不做转换， 如果超过10， 转换成A-Z的值， 比如10转换成A, 36转换成Z
    private static String convert(int count){
        if(count < 10){
            return String.valueOf(count);
        }else if(count<36){
            return String.valueOf((char)(count + 55));
        }else {
            log.warn("count超过范围， 无法转换成A-Z的值, count: "+ count) ;
            return String.valueOf(count);
        }
    }

    /**
     * 获取入库订单号规则：RK+年(2位)+月+5位流水号
     * @return
     */
    @Override
    public String getAndUpdateWarehouseInBoundOrderNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_WAREHOUSE_INBOUND);
        seq++;
        String seqStr = String.format("%05d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_WAREHOUSE_INBOUND, seq);
        return "RK" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取资产入库订单号规则：RK+年(2位)+月+5位流水号
     * @return
     */
    @Override
    public String getAndUpdateAssetWarehouseInBoundOrderNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_ASSET_WAREHOUSE_INBOUND);
        seq++;
        String seqStr = String.format("%05d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_ASSET_WAREHOUSE_INBOUND, seq);
        return "RK" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取样品单号： YP+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateSampleNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_SAMPLE_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_SAMPLE_BILL, seq);
        return "YP" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取委外订单号规则： 年份+月份+三位数流水码+分厂代码（例如：2406112E ）
     * @return
     */
    @Override
    public String getAndUpdateOutsourcingOrderNo(String factory) {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear();
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_OUTSOURCING_PROCESSING);
        seq++;
        String seqStr = String.format("%03d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%04d%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_OUTSOURCING_PROCESSING, seq);
        return yearMonthString + seqStr + factory.replaceAll("厂", "");
    }

    /**
     * 获取生产任务转单单号： ZD+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateProductionTaskTransferNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_PRODUCTION_TASK_TRANSFER_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_PRODUCTION_TASK_TRANSFER_BILL, seq);
        return "ZD" + yearMonthString + "-" + seqStr;
    }


    /**
     * 获取出库单号： CK+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateWarehouseOutBoundOrderNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_WAREHOUSE_OUTBOUND);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_WAREHOUSE_OUTBOUND, seq);
        return "CK" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取资产出库单号： CK+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateAssetWarehouseOutBoundOrderNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_ASSET_WAREHOUSE_OUTBOUND);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_ASSET_WAREHOUSE_OUTBOUND, seq);
        return "CK" + yearMonthString + "-" + seqStr;
    }



    /**
     * 获取IQC库单号： IQC+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateIqcNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_IQC_MANAGEMENT);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_IQC_MANAGEMENT, seq);
        return "IQC" + yearMonthString + "-" + seqStr;
    }


    /**
     * 获取付款单号： PAY+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdatePaymentNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_PAYMENT_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_PAYMENT_BILL, seq);
        return "PAY" + yearMonthString + "-" + seqStr;
    }


    /**
     * 获取资产付款单号： PAY+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateAssetPaymentNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_ASSET_PAYMENT_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_ASSET_PAYMENT_BILL, seq);
        return "PAY" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取采购任务单号： PR+年+六位流水号
     * @return
     */
    @Override
    public String getAndUpdatePurchaseTaskNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份
        int currentYear = currentDate.getYear() % 100;
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_PURCHASE_TASK_BILL);
        seq++;
        String seqStr = String.format("%06d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearString = String.format("%02d", currentYear);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_PURCHASE_TASK_BILL, seq);
        return "PR" + yearString + "-" + seqStr;
    }

    /**
     * 获取采购单号： PO+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdatePurchaseNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_PURCHASE_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_PURCHASE_BILL, seq);
        return "PO" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取资产采购单号： PO+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateAssetPurchaseNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_ASSET_PURCHASE_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_ASSET_PURCHASE_BILL, seq);
        return "ZC" + yearMonthString + "-" + seqStr;
    }


    /**
     * 获取调拨单号： DB+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateWarehouseTransferNo() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_WAREHOUSE_TRANSFER_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_WAREHOUSE_TRANSFER_BILL, seq);
        return "DB" + yearMonthString + "-" + seqStr;
    }

    /**
     * 获取收款单号： SK+年+月+四位流水号
     * @return
     */
    @Override
    public String getAndUpdateReceiptNumber() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();
        // 获取当前年份和月份
        int currentYear = currentDate.getYear() % 100;
        int currentMonth = currentDate.getMonthValue();
        long seq = bomMainService.getSequenceByBizCode(Constants.BIZ_RECEIPT_MAIN_BILL);
        seq++;
        String seqStr = String.format("%04d", seq);
        // 将年份和月份拼接成字符串，共6位长度，不足6位的在前面补0
        String yearMonthString = String.format("%02d-%02d", currentYear, currentMonth);
        bomMainService.updateSequenceByBizCode(Constants.BIZ_RECEIPT_MAIN_BILL, seq);
        return "SK" + yearMonthString + "-" + seqStr;
    }


    /**
     * 获取尺码序号： 四位流水号
     * @return
     */
    @Override
    public String getAndUpdateSizeBookSeq(SizeBook sizeBook) {

        String bizCode = Constants.BIZ_CODE_SIZE_BOOK + sizeBook.getCustomerCode()+"_" + sizeBook.getProductNo();
        long seq = bomMainService.getSequenceByBizCode(bizCode);
        if(seq == 0) {
            ++seq;
        }
        bomMainService.updateSequenceByBizCode(bizCode, seq +1 );
        return String.format("%03d0", seq);
    }

}

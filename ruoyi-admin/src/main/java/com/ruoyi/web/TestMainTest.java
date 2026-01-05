package com.ruoyi.web;

import com.itextpdf.io.IOException;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.MoneyUtil;
import com.ruoyi.common.utils.StringUtils;
import org.apache.http.client.fluent.Request;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * <p>Description: </p>
 * @date 2023/12/5
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class TestMainTest {

    public static void main(String[] args) {
//        String[] lastMonthDates = getLastMonthStartAndEndDates();
//        System.out.println("Start Date: " + lastMonthDates[0]);
//        System.out.println("End Date: " + lastMonthDates[1]);
//        List<String> processNameList = Arrays.asList("串布", "剪布", "印网", "打印");
//        System.out.println(processNameList.indexOf("剪布"));
//        String str = "FSLM0219WR-A1AY031";
//        System.out.println(str.substring(0, 14));

//        String salesNumber = "SK001C0001-0002-1";
//        String[] arrs = salesNumber.split("\\-");
//        System.out.println(arrs[2]);
//
//        System.out.println((char) (1 + 64) );
//        System.out.println((char) (2 + 64) );
//
//        System.out.println(cvtStr("Z"));

//        BigDecimal tapeQuantity =  new BigDecimal(12).divide(new BigDecimal(7), 4, RoundingMode.HALF_UP).setScale(0, RoundingMode.UP);
//        System.out.println(StringUtils.cvtStr(tapeQuantity));
//        System.out.println(MoneyUtil.transferMoneyToWord("21.21"));
//
//        System.out.println("123".indexOf("a"));
//
//        String a = "SK001C0001-0220-2";
//        System.out.println(a.substring(a.length() -4));

        concurrentTest();

//        BigDecimal bigQuantity = new BigDecimal(12);
//        BigDecimal innerBoxBranchs = new BigDecimal(2);
//        BigDecimal result = bigQuantity.divide(
//                innerBoxBranchs.multiply(DecimalUtil.null2One(new BigDecimal(3.182356))).setScale(4, RoundingMode.HALF_UP),
//        2, RoundingMode.HALF_UP);
//        System.out.println(result);


    }

    private static String cvtStr(String input) {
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

    public static String[] getLastMonthStartAndEndDates() {
        // 获取当前日期
        LocalDate today = LocalDate.now();

        // 获取上个月的今天
        LocalDate sameDayLastMonth = today.minusMonths(1);

        // 获取上个月的第一天
        LocalDate firstDayOfLastMonth = sameDayLastMonth.withDayOfMonth(1);

        // 获取上个月的最后一天
        LocalDate lastDayOfLastMonth = sameDayLastMonth.withDayOfMonth(sameDayLastMonth.lengthOfMonth());

        // 将LocalDate转换为LocalDateTime，并设置时分秒
        LocalDateTime startDateTime = firstDayOfLastMonth.atStartOfDay(); // 00:00:00
        LocalDateTime endDateTime = lastDayOfLastMonth.atTime(23, 59, 59); // 23:59:59

        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 格式化日期
        String startDate = startDateTime.format(formatter);
        String endDate = endDateTime.format(formatter);

        return new String[]{startDate, endDate};
    }

    public static void concurrentTest() {
        ExecutorService executor = Executors.newFixedThreadPool(20);
        String url = "http://localhost:8082/wms-api/stock/productionPlanManagement/resetall/1572";
//        String url = "http://124.71.60.52:8082/wms-api/stock/productionPlanManagement/resetall/229";
        String token = "Bearer eyJhbGciOiJIUzUxMiJ9.eyJsb2dpbl91c2VyX2tleSI6IjI1ZjE4Yzk0LTA2ZjItNDkxZS1hMDhkLTdjMzdhZTEzNzVjNyJ9.6C9p-Xfg2KICIiqn36rpsGeY5ce0fJT-p5L3d-dg1J-KrYR_0HVLERR7Klcy3ddZU2CkX7Z43RIuDa0cseUtCw";

        for (int i = 0; i < 1; i++) {
            executor.execute(() -> {
                try {
                    byte[] result = Request.Get(url)
                            .addHeader("Authorization", token) // 添加认证头
                            .execute()
                            .returnContent()
                            .asBytes();
                    System.out.println(Thread.currentThread().getName() + " : " + new String(result, StandardCharsets.UTF_8));
                } catch (java.io.IOException e) { // 明确指定包名
                    e.printStackTrace();
                }
            });
        }
        executor.shutdown();
    }



}

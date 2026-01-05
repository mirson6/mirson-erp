package com.ruoyi.stock.domain.print;

import com.ruoyi.stock.domain.MoldBorrowingRecords;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>Description: </p>
 * @date 2024-11-14
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class PrintMoldBorrowingRecords {


    /** 打印日期 */
    private String printDate;

    /** 打印时间 */
    private String printTime;

    /** 操作用户 */
    private String currentUser;

    /** 合计数量 */
    private BigDecimal totalQuantity;

    /** 资产所属分厂 */
    private String assetFactory;

    /** 出借目的地 */
    private String borrowingDestination;


    private List<MoldBorrowingRecords> moldBorrowingRecordsList;

    public String getAssetFactory() {
        return assetFactory;
    }

    public void setAssetFactory(String assetFactory) {
        this.assetFactory = assetFactory;
    }

    public String getBorrowingDestination() {
        return borrowingDestination;
    }

    public void setBorrowingDestination(String borrowingDestination) {
        this.borrowingDestination = borrowingDestination;
    }

    public String getPrintDate() {
        return printDate;
    }

    public void setPrintDate(String printDate) {
        this.printDate = printDate;
    }

    public String getPrintTime() {
        return printTime;
    }

    public void setPrintTime(String printTime) {
        this.printTime = printTime;
    }

    public String getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(String currentUser) {
        this.currentUser = currentUser;
    }

    public BigDecimal getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(BigDecimal totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public List<MoldBorrowingRecords> getMoldBorrowingRecordsList() {
        return moldBorrowingRecordsList;
    }

    public void setMoldBorrowingRecordsList(List<MoldBorrowingRecords> moldBorrowingRecordsList) {
        this.moldBorrowingRecordsList = moldBorrowingRecordsList;
    }
}

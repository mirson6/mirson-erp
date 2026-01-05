package com.ruoyi.stock.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.stock.domain.SalesDetail;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2023/12/23
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class SalesDetailVO extends SalesDetail {

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 洋行编号 */
    @Excel(name = "洋行编号")
    private String foreignFirmNumber;

    /** 洋行名称 */
    @Excel(name = "洋行名称")
    private String foreignFirmName;

    /** 客户编号 */
    @Excel(name = "客户编号")
    private String customerNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 去货国家 */
    @Excel(name = "去货国家")
    private String destinationCountry;

    /** 客户订单号 */
    @Excel(name = "客户订单号")
    private String customerOrderNumber;

    /** 标准定单(用于多订单查询) */
    private List multiStandardOrder;

    /** 唛名 */
    @Excel(name = "唛名")
    private String markName;


    public List getMultiStandardOrder() {
        return multiStandardOrder;
    }

    public void setMultiStandardOrder(List multiStandardOrder) {
        this.multiStandardOrder = multiStandardOrder;
    }

    public String getMarkName() {
        return markName;
    }

    public void setMarkName(String markName) {
        this.markName = markName;
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public String getForeignFirmNumber() {
        return foreignFirmNumber;
    }

    public void setForeignFirmNumber(String foreignFirmNumber) {
        this.foreignFirmNumber = foreignFirmNumber;
    }

    public String getForeignFirmName() {
        return foreignFirmName;
    }

    public void setForeignFirmName(String foreignFirmName) {
        this.foreignFirmName = foreignFirmName;
    }

    @Override
    public String getCustomerNumber() {
        return customerNumber;
    }

    @Override
    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    @Override
    public String getCustomerName() {
        return customerName;
    }

    @Override
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }

    public String getCustomerOrderNumber() {
        return customerOrderNumber;
    }

    public void setCustomerOrderNumber(String customerOrderNumber) {
        this.customerOrderNumber = customerOrderNumber;
    }
}

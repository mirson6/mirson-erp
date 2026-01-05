package com.ruoyi.stock.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.stock.domain.QuotationDetails;

/**
 * <p>Description: </p>
 * @date 2023/12/22
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public class QuotationDetailVO extends QuotationDetails {

    /** 报价单号 */
    @Excel(name = "报价单号")
    private String quotationNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 去货国家 */
    @Excel(name = "去货国家")
    private String destinationCountry;

    /** 贸易条款 */
    @Excel(name = "贸易条款")
    private String tradeTerms;

    /** 主表单状态 */
    @Excel(name = "主表单状态")
    private String mainFormStatus;

    public String getMainFormStatus() {
        return mainFormStatus;
    }

    public void setMainFormStatus(String mainFormStatus) {
        this.mainFormStatus = mainFormStatus;
    }

    public String getQuotationNumber() {
        return quotationNumber;
    }

    public void setQuotationNumber(String quotationNumber) {
        this.quotationNumber = quotationNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }

    public String getTradeTerms() {
        return tradeTerms;
    }

    public void setTradeTerms(String tradeTerms) {
        this.tradeTerms = tradeTerms;
    }
}

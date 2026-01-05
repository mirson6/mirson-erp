package com.ruoyi.stock.domain;
/**
 * <p>Description: </p>
 * @name  Mirson
 */
public class BizSequence {

    /**
     * 业务序号
     */
    private int seqNum;

    /**
     * 业务编码
     */
    private String bizCode;

    public String getBizCode() {
        return bizCode;
    }

    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    public int getSeqNum() {
        return seqNum;
    }

    public void setSeqNum(int seqNum) {
        this.seqNum = seqNum;
    }
}

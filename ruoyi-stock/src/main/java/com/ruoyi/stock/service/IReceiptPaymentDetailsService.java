package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ReceiptPaymentDetails;

/**
 * 收款单收款明细Service接口
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
public interface IReceiptPaymentDetailsService 
{
    /**
     * 查询收款单收款明细
     * 
     * @param id 收款单收款明细主键
     * @return 收款单收款明细
     */
    public ReceiptPaymentDetails selectReceiptPaymentDetailsById(Long id);

    /**
     * 查询收款单收款明细列表
     * 
     * @param receiptPaymentDetails 收款单收款明细
     * @return 收款单收款明细集合
     */
    public List<ReceiptPaymentDetails> selectReceiptPaymentDetailsList(ReceiptPaymentDetails receiptPaymentDetails);

    /**
     * 新增收款单收款明细
     * 
     * @param receiptPaymentDetails 收款单收款明细
     * @return 结果
     */
    public int insertReceiptPaymentDetails(ReceiptPaymentDetails receiptPaymentDetails);

    /**
     * 修改收款单收款明细
     * 
     * @param receiptPaymentDetails 收款单收款明细
     * @return 结果
     */
    public int updateReceiptPaymentDetails(ReceiptPaymentDetails receiptPaymentDetails);


    /**
     * 修改收款单收款明细
     *
     * @param receiptPaymentDetails 收款单收款明细
     * @return 结果
     */
    public int updateReceiptPaymentDetailsWithoutNullCheck(ReceiptPaymentDetails receiptPaymentDetails);

    /**
     * 批量删除收款单收款明细
     * 
     * @param ids 需要删除的收款单收款明细主键集合
     * @return 结果
     */
    public int deleteReceiptPaymentDetailsByIds(Long[] ids);

    /**
     * 删除收款单收款明细信息
     * 
     * @param id 收款单收款明细主键
     * @return 结果
     */
    public int deleteReceiptPaymentDetailsById(Long id);
}

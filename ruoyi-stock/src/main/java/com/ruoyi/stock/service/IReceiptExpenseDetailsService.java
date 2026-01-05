package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ReceiptExpenseDetails;

/**
 * 收款费用明细Service接口
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
public interface IReceiptExpenseDetailsService 
{
    /**
     * 查询收款费用明细
     * 
     * @param id 收款费用明细主键
     * @return 收款费用明细
     */
    public ReceiptExpenseDetails selectReceiptExpenseDetailsById(Long id);

    /**
     * 查询收款费用明细列表
     * 
     * @param receiptExpenseDetails 收款费用明细
     * @return 收款费用明细集合
     */
    public List<ReceiptExpenseDetails> selectReceiptExpenseDetailsList(ReceiptExpenseDetails receiptExpenseDetails);

    /**
     * 新增收款费用明细
     * 
     * @param receiptExpenseDetails 收款费用明细
     * @return 结果
     */
    public int insertReceiptExpenseDetails(ReceiptExpenseDetails receiptExpenseDetails);

    /**
     * 修改收款费用明细
     * 
     * @param receiptExpenseDetails 收款费用明细
     * @return 结果
     */
    public int updateReceiptExpenseDetails(ReceiptExpenseDetails receiptExpenseDetails);


    /**
     * 修改收款费用明细
     *
     * @param receiptExpenseDetails 收款费用明细
     * @return 结果
     */
    public int updateReceiptExpenseDetailsWithoutNullCheck(ReceiptExpenseDetails receiptExpenseDetails);

    /**
     * 批量删除收款费用明细
     * 
     * @param ids 需要删除的收款费用明细主键集合
     * @return 结果
     */
    public int deleteReceiptExpenseDetailsByIds(Long[] ids);

    /**
     * 删除收款费用明细信息
     * 
     * @param id 收款费用明细主键
     * @return 结果
     */
    public int deleteReceiptExpenseDetailsById(Long id);
}

package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ReceiptExpenseDetailsMapper;
import com.ruoyi.stock.domain.ReceiptExpenseDetails;
import com.ruoyi.stock.service.IReceiptExpenseDetailsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 收款费用明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
@Service
public class ReceiptExpenseDetailsServiceImpl implements IReceiptExpenseDetailsService 
{
    private static final Logger log = LoggerFactory.getLogger(ReceiptExpenseDetailsServiceImpl.class);

    @Autowired
    private ReceiptExpenseDetailsMapper receiptExpenseDetailsMapper;

    /**
     * 查询收款费用明细
     * 
     * @param id 收款费用明细主键
     * @return 收款费用明细
     */
    @Override
    public ReceiptExpenseDetails selectReceiptExpenseDetailsById(Long id)
    {
        return receiptExpenseDetailsMapper.selectReceiptExpenseDetailsById(id);
    }

    /**
     * 查询收款费用明细列表
     * 
     * @param receiptExpenseDetails 收款费用明细
     * @return 收款费用明细
     */
    @Override
    public List<ReceiptExpenseDetails> selectReceiptExpenseDetailsList(ReceiptExpenseDetails receiptExpenseDetails)
    {
        return receiptExpenseDetailsMapper.selectReceiptExpenseDetailsList(receiptExpenseDetails);
    }

    /**
     * 新增收款费用明细
     * 
     * @param receiptExpenseDetails 收款费用明细
     * @return 结果
     */
    @Override
    public int insertReceiptExpenseDetails(ReceiptExpenseDetails receiptExpenseDetails)
    {
        return receiptExpenseDetailsMapper.insertReceiptExpenseDetails(receiptExpenseDetails);
    }

    /**
     * 修改收款费用明细
     * 
     * @param receiptExpenseDetails 收款费用明细
     * @return 结果
     */
    @Override
    public int updateReceiptExpenseDetails(ReceiptExpenseDetails receiptExpenseDetails)
    {
        return receiptExpenseDetailsMapper.updateReceiptExpenseDetails(receiptExpenseDetails);
    }


    /**
     * 修改收款费用明细
     *
     * @param receiptExpenseDetails 收款费用明细
     * @return 结果
     */
    @Override
    public int updateReceiptExpenseDetailsWithoutNullCheck(ReceiptExpenseDetails receiptExpenseDetails)
    {
        return receiptExpenseDetailsMapper.updateReceiptExpenseDetailsWithoutNullCheck(receiptExpenseDetails);
    }


    /**
     * 批量删除收款费用明细
     * 
     * @param ids 需要删除的收款费用明细主键
     * @return 结果
     */
    @Override
    public int deleteReceiptExpenseDetailsByIds(Long[] ids)
    {
        return receiptExpenseDetailsMapper.deleteReceiptExpenseDetailsByIds(ids);
    }

    /**
     * 删除收款费用明细信息
     * 
     * @param id 收款费用明细主键
     * @return 结果
     */
    @Override
    public int deleteReceiptExpenseDetailsById(Long id)
    {
        return receiptExpenseDetailsMapper.deleteReceiptExpenseDetailsById(id);
    }
}

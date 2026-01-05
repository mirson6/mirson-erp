package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ReceiptPaymentDetailsMapper;
import com.ruoyi.stock.domain.ReceiptPaymentDetails;
import com.ruoyi.stock.service.IReceiptPaymentDetailsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 收款单收款明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
@Service
public class ReceiptPaymentDetailsServiceImpl implements IReceiptPaymentDetailsService 
{
    private static final Logger log = LoggerFactory.getLogger(ReceiptPaymentDetailsServiceImpl.class);

    @Autowired
    private ReceiptPaymentDetailsMapper receiptPaymentDetailsMapper;

    /**
     * 查询收款单收款明细
     * 
     * @param id 收款单收款明细主键
     * @return 收款单收款明细
     */
    @Override
    public ReceiptPaymentDetails selectReceiptPaymentDetailsById(Long id)
    {
        return receiptPaymentDetailsMapper.selectReceiptPaymentDetailsById(id);
    }

    /**
     * 查询收款单收款明细列表
     * 
     * @param receiptPaymentDetails 收款单收款明细
     * @return 收款单收款明细
     */
    @Override
    public List<ReceiptPaymentDetails> selectReceiptPaymentDetailsList(ReceiptPaymentDetails receiptPaymentDetails)
    {
        return receiptPaymentDetailsMapper.selectReceiptPaymentDetailsList(receiptPaymentDetails);
    }

    /**
     * 新增收款单收款明细
     * 
     * @param receiptPaymentDetails 收款单收款明细
     * @return 结果
     */
    @Override
    public int insertReceiptPaymentDetails(ReceiptPaymentDetails receiptPaymentDetails)
    {
        return receiptPaymentDetailsMapper.insertReceiptPaymentDetails(receiptPaymentDetails);
    }

    /**
     * 修改收款单收款明细
     * 
     * @param receiptPaymentDetails 收款单收款明细
     * @return 结果
     */
    @Override
    public int updateReceiptPaymentDetails(ReceiptPaymentDetails receiptPaymentDetails)
    {
        return receiptPaymentDetailsMapper.updateReceiptPaymentDetails(receiptPaymentDetails);
    }


    /**
     * 修改收款单收款明细
     *
     * @param receiptPaymentDetails 收款单收款明细
     * @return 结果
     */
    @Override
    public int updateReceiptPaymentDetailsWithoutNullCheck(ReceiptPaymentDetails receiptPaymentDetails)
    {
        return receiptPaymentDetailsMapper.updateReceiptPaymentDetailsWithoutNullCheck(receiptPaymentDetails);
    }


    /**
     * 批量删除收款单收款明细
     * 
     * @param ids 需要删除的收款单收款明细主键
     * @return 结果
     */
    @Override
    public int deleteReceiptPaymentDetailsByIds(Long[] ids)
    {
        return receiptPaymentDetailsMapper.deleteReceiptPaymentDetailsByIds(ids);
    }

    /**
     * 删除收款单收款明细信息
     * 
     * @param id 收款单收款明细主键
     * @return 结果
     */
    @Override
    public int deleteReceiptPaymentDetailsById(Long id)
    {
        return receiptPaymentDetailsMapper.deleteReceiptPaymentDetailsById(id);
    }
}

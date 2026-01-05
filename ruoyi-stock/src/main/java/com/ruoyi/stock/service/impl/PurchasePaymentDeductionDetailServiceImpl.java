package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.PurchasePaymentDeductionDetailMapper;
import com.ruoyi.stock.domain.PurchasePaymentDeductionDetail;
import com.ruoyi.stock.service.IPurchasePaymentDeductionDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 采购付款单扣款明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-22
 */
@Service
public class PurchasePaymentDeductionDetailServiceImpl implements IPurchasePaymentDeductionDetailService 
{
    private static final Logger log = LoggerFactory.getLogger(PurchasePaymentDeductionDetailServiceImpl.class);

    @Autowired
    private PurchasePaymentDeductionDetailMapper purchasePaymentDeductionDetailMapper;

    /**
     * 查询采购付款单扣款明细
     * 
     * @param id 采购付款单扣款明细主键
     * @return 采购付款单扣款明细
     */
    @Override
    public PurchasePaymentDeductionDetail selectPurchasePaymentDeductionDetailById(Long id)
    {
        return purchasePaymentDeductionDetailMapper.selectPurchasePaymentDeductionDetailById(id);
    }

    /**
     * 查询采购付款单扣款明细列表
     * 
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 采购付款单扣款明细
     */
    @Override
    public List<PurchasePaymentDeductionDetail> selectPurchasePaymentDeductionDetailList(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail)
    {
        return purchasePaymentDeductionDetailMapper.selectPurchasePaymentDeductionDetailList(purchasePaymentDeductionDetail);
    }

    /**
     * 新增采购付款单扣款明细
     * 
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 结果
     */
    @Override
    public int insertPurchasePaymentDeductionDetail(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail)
    {
        return purchasePaymentDeductionDetailMapper.insertPurchasePaymentDeductionDetail(purchasePaymentDeductionDetail);
    }

    /**
     * 修改采购付款单扣款明细
     * 
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 结果
     */
    @Override
    public int updatePurchasePaymentDeductionDetail(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail)
    {
        return purchasePaymentDeductionDetailMapper.updatePurchasePaymentDeductionDetail(purchasePaymentDeductionDetail);
    }


    /**
     * 修改采购付款单扣款明细
     *
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 结果
     */
    @Override
    public int updatePurchasePaymentDeductionDetailWithoutNullCheck(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail)
    {
        return purchasePaymentDeductionDetailMapper.updatePurchasePaymentDeductionDetailWithoutNullCheck(purchasePaymentDeductionDetail);
    }


    /**
     * 批量删除采购付款单扣款明细
     * 
     * @param ids 需要删除的采购付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deletePurchasePaymentDeductionDetailByIds(Long[] ids)
    {
        return purchasePaymentDeductionDetailMapper.deletePurchasePaymentDeductionDetailByIds(ids);
    }

    /**
     * 删除采购付款单扣款明细信息
     * 
     * @param id 采购付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deletePurchasePaymentDeductionDetailById(Long id)
    {
        return purchasePaymentDeductionDetailMapper.deletePurchasePaymentDeductionDetailById(id);
    }
}

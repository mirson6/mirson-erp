package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PurchasePaymentDeductionDetail;

/**
 * 采购付款单扣款明细Service接口
 * 
 * @author ruoyi
 * @date 2024-06-22
 */
public interface IPurchasePaymentDeductionDetailService 
{
    /**
     * 查询采购付款单扣款明细
     * 
     * @param id 采购付款单扣款明细主键
     * @return 采购付款单扣款明细
     */
    public PurchasePaymentDeductionDetail selectPurchasePaymentDeductionDetailById(Long id);

    /**
     * 查询采购付款单扣款明细列表
     * 
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 采购付款单扣款明细集合
     */
    public List<PurchasePaymentDeductionDetail> selectPurchasePaymentDeductionDetailList(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail);

    /**
     * 新增采购付款单扣款明细
     * 
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 结果
     */
    public int insertPurchasePaymentDeductionDetail(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail);

    /**
     * 修改采购付款单扣款明细
     * 
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 结果
     */
    public int updatePurchasePaymentDeductionDetail(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail);

    /**
     * 修改采购付款单扣款明细
     *
     * @param purchasePaymentDeductionDetail 采购付款单扣款明细
     * @return 结果
     */
    public int updatePurchasePaymentDeductionDetailWithoutNullCheck(PurchasePaymentDeductionDetail purchasePaymentDeductionDetail);

    /**
     * 批量删除采购付款单扣款明细
     * 
     * @param ids 需要删除的采购付款单扣款明细主键集合
     * @return 结果
     */
    public int deletePurchasePaymentDeductionDetailByIds(Long[] ids);

    /**
     * 删除采购付款单扣款明细信息
     * 
     * @param id 采购付款单扣款明细主键
     * @return 结果
     */
    public int deletePurchasePaymentDeductionDetailById(Long id);
}

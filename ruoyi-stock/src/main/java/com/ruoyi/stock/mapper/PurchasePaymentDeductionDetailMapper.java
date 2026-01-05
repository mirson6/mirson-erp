package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PurchasePaymentDeductionDetail;

/**
 * 采购付款单扣款明细Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-22
 */
public interface PurchasePaymentDeductionDetailMapper 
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
     * 删除采购付款单扣款明细
     * 
     * @param id 采购付款单扣款明细主键
     * @return 结果
     */
    public int deletePurchasePaymentDeductionDetailById(Long id);

    /**
     * 批量删除采购付款单扣款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchasePaymentDeductionDetailByIds(Long[] ids);
}

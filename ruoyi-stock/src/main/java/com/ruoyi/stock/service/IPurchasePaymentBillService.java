package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PurchasePaymentBill;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购付款单Service接口
 * 
 * @author ruoyi
 * @date 2024-06-21
 */
public interface IPurchasePaymentBillService 
{
    /**
     * 查询采购付款单
     * 
     * @param id 采购付款单主键
     * @return 采购付款单
     */
    public PurchasePaymentBill selectPurchasePaymentBillById(String source, Long id);

    /**
     * 查询采购付款单列表
     * 
     * @param purchasePaymentBill 采购付款单
     * @return 采购付款单集合
     */
    public List<PurchasePaymentBill> selectPurchasePaymentBillList(PurchasePaymentBill purchasePaymentBill);

    @Transactional
    int generateMonthStatement(Long id, String username);

    /**
     * 新增采购付款单
     * 
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    public int insertPurchasePaymentBill(PurchasePaymentBill purchasePaymentBill);

    /**
     * 修改采购付款单
     * 
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    public int updatePurchasePaymentBill(PurchasePaymentBill purchasePaymentBill);

    int approve(PurchasePaymentBill purchasePaymentBill, String opt);

    /**
     * 更新表单状态
     * @param  purchasePaymentBill 采购付款单
     * @param opt
     * @return
     */
    public int updateFormStatus(PurchasePaymentBill purchasePaymentBill, String opt);

    int updatePaymentStatus(PurchasePaymentBill purchasePaymentBill);

    /**
     * 修改采购付款单
     *
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    public int updatePurchasePaymentBillWithoutNullCheck(PurchasePaymentBill purchasePaymentBill);

    /**
     * 批量删除采购付款单
     * 
     * @param ids 需要删除的采购付款单主键集合
     * @return 结果
     */
    public int deletePurchasePaymentBillByIds(Long[] ids);

    /**
     * 删除采购付款单信息
     * 
     * @param id 采购付款单主键
     * @return 结果
     */
    public int deletePurchasePaymentBillById(Long id);
}

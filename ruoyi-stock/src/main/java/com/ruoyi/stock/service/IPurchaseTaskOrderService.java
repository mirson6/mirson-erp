package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseTaskOrder;

/**
 * 采购任务下单Service接口
 * 
 * @author ruoyi
 * @date 2024-05-27
 */
public interface IPurchaseTaskOrderService 
{
    /**
     * 查询采购任务下单
     * 
     * @param id 采购任务下单主键
     * @return 采购任务下单
     */
    public PurchaseTaskOrder selectPurchaseTaskOrderById(Long id);

    /**
     * 查询采购任务下单列表
     * 
     * @param purchaseTaskOrder 采购任务下单
     * @return 采购任务下单集合
     */
    public List<PurchaseTaskOrder> selectPurchaseTaskOrderList(PurchaseTaskOrder purchaseTaskOrder);

    /**
     * 新增采购任务下单
     * 
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    public int insertPurchaseTaskOrder(PurchaseTaskOrder purchaseTaskOrder);

    /**
     * 修改采购任务下单
     * 
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    public int updatePurchaseTaskOrder(PurchaseTaskOrder purchaseTaskOrder);

    /**
     * 更新表单状态
     * @param  purchaseTaskOrder 采购任务下单
     * @param opt
     * @return
     */
    public int updateFormStatus(PurchaseTaskOrder purchaseTaskOrder, String opt);

    /**
     * 修改采购任务下单
     *
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    public int updatePurchaseTaskOrderWithoutNullCheck(PurchaseTaskOrder purchaseTaskOrder);

    /**
     * 批量删除采购任务下单
     * 
     * @param ids 需要删除的采购任务下单主键集合
     * @return 结果
     */
    public int deletePurchaseTaskOrderByIds(Long[] ids);

    int mergePurchaseTaskOrder(Long[] purchaseTaskIds, Long[] purchaseTaskOrderIds, String username);

    /**
     * 删除采购任务下单信息
     * 
     * @param id 采购任务下单主键
     * @return 结果
     */
    public int deletePurchaseTaskOrderById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;

import com.ruoyi.stock.domain.PurchaseTask;
import com.ruoyi.stock.domain.PurchaseTaskOrder;

/**
 * 采购任务下单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-27
 */
public interface PurchaseTaskOrderMapper 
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
     * 根据ID获取采购任务下单
     * @param ids
     * @return
     */
    public List<PurchaseTaskOrder> selectPurchaseTaskOrderListByIds(Long[] ids);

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
     * 修改采购任务下单
     *
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    public int updatePurchaseTaskOrderWithoutNullCheck(PurchaseTaskOrder purchaseTaskOrder);


    /**
     * 删除采购任务下单
     * 
     * @param id 采购任务下单主键
     * @return 结果
     */
    public int deletePurchaseTaskOrderById(Long id);


    /**
     * 根据生产任务删除采购任务下单
     * @param productionPlanId
     * @return
     */
    public int deletePurchaseTaskOrderByProductionPlanId(Long productionPlanId);

    /**
     * 批量删除采购任务下单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchaseTaskOrderByIds(Long[] ids);

    /**
     * 根据采购任务ID查询是否存在采购任务下单记录
     * @param purchaseTaskId 采购任务ID
     * @return 存在返回1，不存在返回0
     */
    public int existsByPurchaseTaskId(Long purchaseTaskId);

}

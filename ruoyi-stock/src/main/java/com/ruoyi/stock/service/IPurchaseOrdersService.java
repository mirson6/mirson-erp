package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseOrders;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购订单Service接口
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
public interface IPurchaseOrdersService 
{
    /**
     * 查询采购订单
     * 
     * @param id 采购订单主键
     * @return 采购订单
     */
    public PurchaseOrders selectPurchaseOrdersById(Long id);

    PurchaseOrders selectPurchaseOrdersByIdPrint(Long id, String source);

    PurchaseOrders convertPurchaseOrders(Long[] ids, String username);

    /**
     * 查询采购订单列表
     * 
     * @param purchaseOrders 采购订单
     * @return 采购订单集合
     */
    public List<PurchaseOrders> selectPurchaseOrdersList(PurchaseOrders purchaseOrders);

    /**
     * 新增采购订单
     * 
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    public int insertPurchaseOrders(PurchaseOrders purchaseOrders);

    /**
     * 修改采购订单
     * 
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    public int updatePurchaseOrders(PurchaseOrders purchaseOrders);

    /**
     * 更新表单状态
     * @param  purchaseOrders 采购订单
     * @param opt
     * @return
     */
    public int updateFormStatus(PurchaseOrders purchaseOrders, String opt);

    @Transactional
    int approve(PurchaseOrders purchaseOrders, String opt);

    /**
     * 修改采购订单
     *
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    public int updatePurchaseOrdersWithoutNullCheck(PurchaseOrders purchaseOrders);

    /**
     * 批量删除采购订单
     * 
     * @param ids 需要删除的采购订单主键集合
     * @return 结果
     */
    public int deletePurchaseOrdersByIds(Long[] ids);

    /**
     * 删除采购订单信息
     * 
     * @param id 采购订单主键
     * @return 结果
     */
    public int deletePurchaseOrdersById(Long id);
}

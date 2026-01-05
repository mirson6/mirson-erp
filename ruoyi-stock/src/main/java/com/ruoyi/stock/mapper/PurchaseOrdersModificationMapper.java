package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseOrdersModification;
import com.ruoyi.stock.domain.PurchaseOrdersModificationDetails;

/**
 * 采购订单变更Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
public interface PurchaseOrdersModificationMapper 
{
    /**
     * 查询采购订单变更
     * 
     * @param id 采购订单变更主键
     * @return 采购订单变更
     */
    public PurchaseOrdersModification selectPurchaseOrdersModificationById(Long id);

    /**
     * 查询采购订单变更列表
     * 
     * @param purchaseOrdersModification 采购订单变更
     * @return 采购订单变更集合
     */
    public List<PurchaseOrdersModification> selectPurchaseOrdersModificationList(PurchaseOrdersModification purchaseOrdersModification);

    /**
     * 新增采购订单变更
     * 
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    public int insertPurchaseOrdersModification(PurchaseOrdersModification purchaseOrdersModification);

    /**
     * 修改采购订单变更
     * 
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    public int updatePurchaseOrdersModification(PurchaseOrdersModification purchaseOrdersModification);


    /**
     * 修改采购订单变更
     *
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    public int updatePurchaseOrdersModificationWithoutNullCheck(PurchaseOrdersModification purchaseOrdersModification);


    /**
     * 删除采购订单变更
     * 
     * @param id 采购订单变更主键
     * @return 结果
     */
    public int deletePurchaseOrdersModificationById(Long id);

    /**
     * 批量删除采购订单变更
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchaseOrdersModificationByIds(Long[] ids);

    /**
     * 批量删除采购订单明细变更
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchaseOrdersModificationDetailsByPurchaseOrdersModificationIds(Long[] ids);
    
    /**
     * 批量新增采购订单明细变更
     * 
     * @param purchaseOrdersModificationDetailsList 采购订单明细变更列表
     * @return 结果
     */
    public int batchPurchaseOrdersModificationDetails(List<PurchaseOrdersModificationDetails> purchaseOrdersModificationDetailsList);
    

    /**
     * 通过采购订单变更主键删除采购订单明细变更信息
     * 
     * @param id 采购订单变更ID
     * @return 结果
     */
    public int deletePurchaseOrdersModificationDetailsByPurchaseOrdersModificationId(Long id);
}

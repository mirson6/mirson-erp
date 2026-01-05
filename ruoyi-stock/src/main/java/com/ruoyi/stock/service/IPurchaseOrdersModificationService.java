package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseOrdersModification;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购订单变更Service接口
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
public interface IPurchaseOrdersModificationService 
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
     * 更新表单状态
     * @param  purchaseOrdersModification 采购订单变更
     * @param opt
     * @return
     */
    public int updateFormStatus(PurchaseOrdersModification purchaseOrdersModification, String opt);

    @Transactional
    int approve(PurchaseOrdersModification purchaseOrdersModification, String opt);

    /**
     * 修改采购订单变更
     *
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    public int updatePurchaseOrdersModificationWithoutNullCheck(PurchaseOrdersModification purchaseOrdersModification);

    /**
     * 批量删除采购订单变更
     * 
     * @param ids 需要删除的采购订单变更主键集合
     * @return 结果
     */
    public int deletePurchaseOrdersModificationByIds(Long[] ids);

    /**
     * 删除采购订单变更信息
     * 
     * @param id 采购订单变更主键
     * @return 结果
     */
    public int deletePurchaseOrdersModificationById(Long id);
}

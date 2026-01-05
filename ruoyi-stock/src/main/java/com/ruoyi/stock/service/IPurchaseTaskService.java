package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseTask;
import com.ruoyi.stock.domain.WarehouseOutbound;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购任务Service接口
 * 
 * @author ruoyi
 * @date 2024-05-25
 */
public interface IPurchaseTaskService 
{
    /**
     * 查询采购任务
     * 
     * @param id 采购任务主键
     * @return 采购任务
     */
    public PurchaseTask selectPurchaseTaskById(Long id);

    /**
     * 查询采购任务列表
     * 
     * @param purchaseTask 采购任务
     * @return 采购任务集合
     */
    public List<PurchaseTask> selectPurchaseTaskList(PurchaseTask purchaseTask);

    WarehouseOutbound convertWarehouseOutbound(Long[] ids, String username);

    @Transactional
    int completePurchaseTaskOrder(Long[] ids, String username);

    @Transactional
    int generatePurchaseTaskOrder(Long[] ids, String username);

    /**
     * 新增采购任务
     * 
     * @param purchaseTask 采购任务
     * @return 结果
     */
    public int insertPurchaseTask(PurchaseTask purchaseTask);

    /**
     * 修改采购任务
     * 
     * @param purchaseTask 采购任务
     * @return 结果
     */
    public int updatePurchaseTask(PurchaseTask purchaseTask);

    /**
     * 更新表单状态
     * @param  purchaseTask 采购任务
     * @param opt
     * @return
     */
    public int updateFormStatus(PurchaseTask purchaseTask, String opt);

    /**
     * 修改采购任务
     *
     * @param purchaseTask 采购任务
     * @return 结果
     */
    public int updatePurchaseTaskWithoutNullCheck(PurchaseTask purchaseTask);

    /**
     * 批量删除采购任务
     * 
     * @param ids 需要删除的采购任务主键集合
     * @return 结果
     */
    public int deletePurchaseTaskByIds(Long[] ids);

    /**
     * 删除采购任务信息
     * 
     * @param id 采购任务主键
     * @return 结果
     */
    public int deletePurchaseTaskById(Long id);
}

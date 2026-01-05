package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseTask;

/**
 * 采购任务Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-25
 */
public interface PurchaseTaskMapper 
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

    /**
     * 根据ID获取采购任务单
     * @param ids
     * @return
     */
    public List<PurchaseTask> selectPurchaseTaskListByIds(Long[] ids);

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
     * 修改采购任务
     *
     * @param purchaseTask 采购任务
     * @return 结果
     */
    public int updatePurchaseTaskWithoutNullCheck(PurchaseTask purchaseTask);


    /**
     * 删除采购任务
     * 
     * @param id 采购任务主键
     * @return 结果
     */
    public int deletePurchaseTaskById(Long id);

    /**
     * 批量删除采购任务
     * @param id
     * @return
     */
    public int deletePurchaseTaskByProductionPlanId(Long id);

    /**
     * 批量删除采购任务
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchaseTaskByIds(Long[] ids);
}

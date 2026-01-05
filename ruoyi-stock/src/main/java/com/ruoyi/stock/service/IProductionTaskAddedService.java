package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskAdded;

/**
 * 生产任务新增记录Service接口
 * 
 * @author ruoyi
 * @date 2024-03-31
 */
public interface IProductionTaskAddedService 
{
    /**
     * 查询生产任务新增记录
     * 
     * @param id 生产任务新增记录主键
     * @return 生产任务新增记录
     */
    public ProductionTaskAdded selectProductionTaskAddedById(Long id);

    /**
     * 查询生产任务新增记录列表
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 生产任务新增记录集合
     */
    public List<ProductionTaskAdded> selectProductionTaskAddedList(ProductionTaskAdded productionTaskAdded);

    /**
     * 新增生产任务新增记录
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    public int insertProductionTaskAdded(ProductionTaskAdded productionTaskAdded);

    /**
     * 修改生产任务新增记录
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    public int updateProductionTaskAdded(ProductionTaskAdded productionTaskAdded);

    /**
     * 更新表单状态
     * @param  productionTaskAdded 生产任务新增记录
     * @param opt
     * @return
     */
    public int updateFormStatus(ProductionTaskAdded productionTaskAdded, String opt);

    /**
     * 修改生产任务新增记录
     *
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    public int updateProductionTaskAddedWithoutNullCheck(ProductionTaskAdded productionTaskAdded);

    /**
     * 批量删除生产任务新增记录
     * 
     * @param ids 需要删除的生产任务新增记录主键集合
     * @return 结果
     */
    public int deleteProductionTaskAddedByIds(Long[] ids);

    /**
     * 删除生产任务新增记录信息
     * 
     * @param id 生产任务新增记录主键
     * @return 结果
     */
    public int deleteProductionTaskAddedById(Long id);
}

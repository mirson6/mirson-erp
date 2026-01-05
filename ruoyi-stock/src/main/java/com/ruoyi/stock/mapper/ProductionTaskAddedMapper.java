package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskAdded;

/**
 * 生产任务新增记录Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-31
 */
public interface ProductionTaskAddedMapper 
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
     * 根据生产任务新增记录ID删除生产任务物料记录
     */
    public int deleteProductionTaskMaterialByProductionTaskAddedId(Long productionTaskAddedId);

    /**
     * 根据生产任务新增记录ID删除生产任务工序记录
     *
     */
    public int deleteProductionTaskRouteByProductionTaskAddedId(Long productionTaskAddedId);

    /**
     * 修改生产任务新增记录
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    public int updateProductionTaskAdded(ProductionTaskAdded productionTaskAdded);


    /**
     * 修改生产任务新增记录
     *
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    public int updateProductionTaskAddedWithoutNullCheck(ProductionTaskAdded productionTaskAdded);


    /**
     * 删除生产任务新增记录
     * 
     * @param id 生产任务新增记录主键
     * @return 结果
     */
    public int deleteProductionTaskAddedById(Long id);

    /**
     * 批量删除生产任务新增记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskAddedByIds(Long[] ids);
}

package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionPlanPackagingRoute;

/**
 * 生产计划包装工序Service接口
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
public interface IProductionPlanPackagingRouteService 
{
    /**
     * 查询生产计划包装工序
     * 
     * @param id 生产计划包装工序主键
     * @return 生产计划包装工序
     */
    public ProductionPlanPackagingRoute selectProductionPlanPackagingRouteById(Long id);

    /**
     * 查询生产计划包装工序列表
     * 
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 生产计划包装工序集合
     */
    public List<ProductionPlanPackagingRoute> selectProductionPlanPackagingRouteList(ProductionPlanPackagingRoute productionPlanPackagingRoute);

    /**
     * 新增生产计划包装工序
     * 
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 结果
     */
    public int insertProductionPlanPackagingRoute(ProductionPlanPackagingRoute productionPlanPackagingRoute);

    /**
     * 修改生产计划包装工序
     * 
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 结果
     */
    public int updateProductionPlanPackagingRoute(ProductionPlanPackagingRoute productionPlanPackagingRoute);


    /**
     * 修改生产计划包装工序
     *
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 结果
     */
    public int updateProductionPlanPackagingRouteWithoutNullCheck(ProductionPlanPackagingRoute productionPlanPackagingRoute);

    /**
     * 批量删除生产计划包装工序
     * 
     * @param ids 需要删除的生产计划包装工序主键集合
     * @return 结果
     */
    public int deleteProductionPlanPackagingRouteByIds(Long[] ids);

    /**
     * 删除生产计划包装工序信息
     * 
     * @param id 生产计划包装工序主键
     * @return 结果
     */
    public int deleteProductionPlanPackagingRouteById(Long id);
}

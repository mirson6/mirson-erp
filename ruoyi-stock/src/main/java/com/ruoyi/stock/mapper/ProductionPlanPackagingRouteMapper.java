package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionPlanPackagingRoute;

/**
 * 生产计划包装工序Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
public interface ProductionPlanPackagingRouteMapper 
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
     * 删除生产计划包装工序
     * 
     * @param id 生产计划包装工序主键
     * @return 结果
     */
    public int deleteProductionPlanPackagingRouteById(Long id);

    /**
     * 批量删除生产计划包装工序
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionPlanPackagingRouteByIds(Long[] ids);

    /**
     * 通过生产计划ID删除生产计划包装工序
     * @param productionPlanId
     * @return
     */
    public int deleteProductionPlanPackagingRouteByProductionPlanId(Long productionPlanId);
}

package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskRoute;

/**
 * 生产任务工序明细Service接口
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public interface IProductionTaskRouteService 
{
    /**
     * 查询生产任务工序明细
     * 
     * @param id 生产任务工序明细主键
     * @return 生产任务工序明细
     */
    public ProductionTaskRoute selectProductionTaskRouteById(Long id);

    /**
     * 查询生产任务工序明细列表
     * 
     * @param productionTaskRoute 生产任务工序明细
     * @return 生产任务工序明细集合
     */
    public List<ProductionTaskRoute> selectProductionTaskRouteList(ProductionTaskRoute productionTaskRoute);

    /**
     * 新增生产任务工序明细
     * 
     * @param productionTaskRoute 生产任务工序明细
     * @return 结果
     */
    public int insertProductionTaskRoute(ProductionTaskRoute productionTaskRoute);

    /**
     * 修改生产任务工序明细
     * 
     * @param productionTaskRoute 生产任务工序明细
     * @return 结果
     */
    public int updateProductionTaskRoute(ProductionTaskRoute productionTaskRoute);


    /**
     * 修改生产任务工序明细
     *
     * @param productionTaskRoute 生产任务工序明细
     * @return 结果
     */
    public int updateProductionTaskRouteWithoutNullCheck(ProductionTaskRoute productionTaskRoute);

    /**
     * 批量删除生产任务工序明细
     * 
     * @param ids 需要删除的生产任务工序明细主键集合
     * @return 结果
     */
    public int deleteProductionTaskRouteByIds(Long[] ids);

    /**
     * 删除生产任务工序明细信息
     * 
     * @param id 生产任务工序明细主键
     * @return 结果
     */
    public int deleteProductionTaskRouteById(Long id);
}

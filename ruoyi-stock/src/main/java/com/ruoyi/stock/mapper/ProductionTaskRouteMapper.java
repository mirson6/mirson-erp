package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskRoute;

/**
 * 生产任务工序明细Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public interface ProductionTaskRouteMapper 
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
     * 删除生产任务工序明细
     * 
     * @param id 生产任务工序明细主键
     * @return 结果
     */
    public int deleteProductionTaskRouteById(Long id);

    /**
     * 批量删除生产任务工序明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskRouteByIds(Long[] ids);
}

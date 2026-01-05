package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionPlanPackagingRouteMapper;
import com.ruoyi.stock.domain.ProductionPlanPackagingRoute;
import com.ruoyi.stock.service.IProductionPlanPackagingRouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产计划包装工序Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
@Service
public class ProductionPlanPackagingRouteServiceImpl implements IProductionPlanPackagingRouteService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionPlanPackagingRouteServiceImpl.class);

    @Autowired
    private ProductionPlanPackagingRouteMapper productionPlanPackagingRouteMapper;

    /**
     * 查询生产计划包装工序
     * 
     * @param id 生产计划包装工序主键
     * @return 生产计划包装工序
     */
    @Override
    public ProductionPlanPackagingRoute selectProductionPlanPackagingRouteById(Long id)
    {
        return productionPlanPackagingRouteMapper.selectProductionPlanPackagingRouteById(id);
    }

    /**
     * 查询生产计划包装工序列表
     * 
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 生产计划包装工序
     */
    @Override
    public List<ProductionPlanPackagingRoute> selectProductionPlanPackagingRouteList(ProductionPlanPackagingRoute productionPlanPackagingRoute)
    {
        return productionPlanPackagingRouteMapper.selectProductionPlanPackagingRouteList(productionPlanPackagingRoute);
    }

    /**
     * 新增生产计划包装工序
     * 
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 结果
     */
    @Override
    public int insertProductionPlanPackagingRoute(ProductionPlanPackagingRoute productionPlanPackagingRoute)
    {
        return productionPlanPackagingRouteMapper.insertProductionPlanPackagingRoute(productionPlanPackagingRoute);
    }

    /**
     * 修改生产计划包装工序
     * 
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 结果
     */
    @Override
    public int updateProductionPlanPackagingRoute(ProductionPlanPackagingRoute productionPlanPackagingRoute)
    {
        return productionPlanPackagingRouteMapper.updateProductionPlanPackagingRoute(productionPlanPackagingRoute);
    }



    /**
     * 修改生产计划包装工序
     *
     * @param productionPlanPackagingRoute 生产计划包装工序
     * @return 结果
     */
    @Override
    public int updateProductionPlanPackagingRouteWithoutNullCheck(ProductionPlanPackagingRoute productionPlanPackagingRoute)
    {
        return productionPlanPackagingRouteMapper.updateProductionPlanPackagingRouteWithoutNullCheck(productionPlanPackagingRoute);
    }


    /**
     * 批量删除生产计划包装工序
     * 
     * @param ids 需要删除的生产计划包装工序主键
     * @return 结果
     */
    @Override
    public int deleteProductionPlanPackagingRouteByIds(Long[] ids)
    {
        return productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByIds(ids);
    }

    /**
     * 删除生产计划包装工序信息
     * 
     * @param id 生产计划包装工序主键
     * @return 结果
     */
    @Override
    public int deleteProductionPlanPackagingRouteById(Long id)
    {
        return productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteById(id);
    }
}

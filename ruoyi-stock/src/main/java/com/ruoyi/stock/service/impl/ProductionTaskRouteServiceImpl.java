package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionTaskRouteMapper;
import com.ruoyi.stock.domain.ProductionTaskRoute;
import com.ruoyi.stock.service.IProductionTaskRouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产任务工序明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
@Service
public class ProductionTaskRouteServiceImpl implements IProductionTaskRouteService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskRouteServiceImpl.class);

    @Autowired
    private ProductionTaskRouteMapper productionTaskRouteMapper;

    /**
     * 查询生产任务工序明细
     * 
     * @param id 生产任务工序明细主键
     * @return 生产任务工序明细
     */
    @Override
    public ProductionTaskRoute selectProductionTaskRouteById(Long id)
    {
        return productionTaskRouteMapper.selectProductionTaskRouteById(id);
    }

    /**
     * 查询生产任务工序明细列表
     * 
     * @param productionTaskRoute 生产任务工序明细
     * @return 生产任务工序明细
     */
    @Override
    public List<ProductionTaskRoute> selectProductionTaskRouteList(ProductionTaskRoute productionTaskRoute)
    {
        return productionTaskRouteMapper.selectProductionTaskRouteList(productionTaskRoute);
    }

    /**
     * 新增生产任务工序明细
     * 
     * @param productionTaskRoute 生产任务工序明细
     * @return 结果
     */
    @Override
    public int insertProductionTaskRoute(ProductionTaskRoute productionTaskRoute)
    {
        return productionTaskRouteMapper.insertProductionTaskRoute(productionTaskRoute);
    }

    /**
     * 修改生产任务工序明细
     * 
     * @param productionTaskRoute 生产任务工序明细
     * @return 结果
     */
    @Override
    public int updateProductionTaskRoute(ProductionTaskRoute productionTaskRoute)
    {
        return productionTaskRouteMapper.updateProductionTaskRoute(productionTaskRoute);
    }


    /**
     * 修改生产任务工序明细
     *
     * @param productionTaskRoute 生产任务工序明细
     * @return 结果
     */
    @Override
    public int updateProductionTaskRouteWithoutNullCheck(ProductionTaskRoute productionTaskRoute)
    {
        return productionTaskRouteMapper.updateProductionTaskRouteWithoutNullCheck(productionTaskRoute);
    }


    /**
     * 批量删除生产任务工序明细
     * 
     * @param ids 需要删除的生产任务工序明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskRouteByIds(Long[] ids)
    {
        return productionTaskRouteMapper.deleteProductionTaskRouteByIds(ids);
    }

    /**
     * 删除生产任务工序明细信息
     * 
     * @param id 生产任务工序明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskRouteById(Long id)
    {
        return productionTaskRouteMapper.deleteProductionTaskRouteById(id);
    }
}

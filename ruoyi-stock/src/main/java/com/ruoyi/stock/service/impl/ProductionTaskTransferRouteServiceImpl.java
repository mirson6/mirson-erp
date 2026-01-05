package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionTaskTransferRouteMapper;
import com.ruoyi.stock.domain.ProductionTaskTransferRoute;
import com.ruoyi.stock.service.IProductionTaskTransferRouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 转单工序明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
@Service
public class ProductionTaskTransferRouteServiceImpl implements IProductionTaskTransferRouteService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskTransferRouteServiceImpl.class);

    @Autowired
    private ProductionTaskTransferRouteMapper productionTaskTransferRouteMapper;

    /**
     * 查询转单工序明细
     * 
     * @param id 转单工序明细主键
     * @return 转单工序明细
     */
    @Override
    public ProductionTaskTransferRoute selectProductionTaskTransferRouteById(Long id)
    {
        return productionTaskTransferRouteMapper.selectProductionTaskTransferRouteById(id);
    }

    /**
     * 查询转单工序明细列表
     * 
     * @param productionTaskTransferRoute 转单工序明细
     * @return 转单工序明细
     */
    @Override
    public List<ProductionTaskTransferRoute> selectProductionTaskTransferRouteList(ProductionTaskTransferRoute productionTaskTransferRoute)
    {
        return productionTaskTransferRouteMapper.selectProductionTaskTransferRouteList(productionTaskTransferRoute);
    }

    /**
     * 新增转单工序明细
     * 
     * @param productionTaskTransferRoute 转单工序明细
     * @return 结果
     */
    @Override
    public int insertProductionTaskTransferRoute(ProductionTaskTransferRoute productionTaskTransferRoute)
    {
        return productionTaskTransferRouteMapper.insertProductionTaskTransferRoute(productionTaskTransferRoute);
    }

    /**
     * 修改转单工序明细
     * 
     * @param productionTaskTransferRoute 转单工序明细
     * @return 结果
     */
    @Override
    public int updateProductionTaskTransferRoute(ProductionTaskTransferRoute productionTaskTransferRoute)
    {
        return productionTaskTransferRouteMapper.updateProductionTaskTransferRoute(productionTaskTransferRoute);
    }


    /**
     * 修改转单工序明细
     *
     * @param productionTaskTransferRoute 转单工序明细
     * @return 结果
     */
    @Override
    public int updateProductionTaskTransferRouteWithoutNullCheck(ProductionTaskTransferRoute productionTaskTransferRoute)
    {
        return productionTaskTransferRouteMapper.updateProductionTaskTransferRouteWithoutNullCheck(productionTaskTransferRoute);
    }


    /**
     * 批量删除转单工序明细
     * 
     * @param ids 需要删除的转单工序明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskTransferRouteByIds(Long[] ids)
    {
        return productionTaskTransferRouteMapper.deleteProductionTaskTransferRouteByIds(ids);
    }

    /**
     * 删除转单工序明细信息
     * 
     * @param id 转单工序明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskTransferRouteById(Long id)
    {
        return productionTaskTransferRouteMapper.deleteProductionTaskTransferRouteById(id);
    }
}

package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskTransferRoute;

/**
 * 转单工序明细Service接口
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
public interface IProductionTaskTransferRouteService 
{
    /**
     * 查询转单工序明细
     * 
     * @param id 转单工序明细主键
     * @return 转单工序明细
     */
    public ProductionTaskTransferRoute selectProductionTaskTransferRouteById(Long id);

    /**
     * 查询转单工序明细列表
     * 
     * @param productionTaskTransferRoute 转单工序明细
     * @return 转单工序明细集合
     */
    public List<ProductionTaskTransferRoute> selectProductionTaskTransferRouteList(ProductionTaskTransferRoute productionTaskTransferRoute);

    /**
     * 新增转单工序明细
     * 
     * @param productionTaskTransferRoute 转单工序明细
     * @return 结果
     */
    public int insertProductionTaskTransferRoute(ProductionTaskTransferRoute productionTaskTransferRoute);

    /**
     * 修改转单工序明细
     * 
     * @param productionTaskTransferRoute 转单工序明细
     * @return 结果
     */
    public int updateProductionTaskTransferRoute(ProductionTaskTransferRoute productionTaskTransferRoute);

    /**
     * 修改转单工序明细
     *
     * @param productionTaskTransferRoute 转单工序明细
     * @return 结果
     */
    public int updateProductionTaskTransferRouteWithoutNullCheck(ProductionTaskTransferRoute productionTaskTransferRoute);

    /**
     * 批量删除转单工序明细
     * 
     * @param ids 需要删除的转单工序明细主键集合
     * @return 结果
     */
    public int deleteProductionTaskTransferRouteByIds(Long[] ids);

    /**
     * 删除转单工序明细信息
     * 
     * @param id 转单工序明细主键
     * @return 结果
     */
    public int deleteProductionTaskTransferRouteById(Long id);
}

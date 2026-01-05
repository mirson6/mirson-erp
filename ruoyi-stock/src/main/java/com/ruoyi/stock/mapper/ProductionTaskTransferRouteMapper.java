package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskTransferRoute;

/**
 * 转单工序明细Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
public interface ProductionTaskTransferRouteMapper 
{
    /**
     * 查询转单工序明细
     * 
     * @param id 转单工序明细主键
     * @return 转单工序明细
     */
    public ProductionTaskTransferRoute selectProductionTaskTransferRouteById(Long id);

    /**
     * 根据生产任务明细查询转单工序明细
     * @param productionTaskTransferId
     * @return
     */
    public List<ProductionTaskTransferRoute> selectProductionTaskTransferRouteByProductionTaskTransferId(Long productionTaskTransferId);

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
     * 删除转单工序明细
     * 
     * @param id 转单工序明细主键
     * @return 结果
     */
    public int deleteProductionTaskTransferRouteById(Long id);

    /**
     * 批量删除转单工序明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskTransferRouteByIds(Long[] ids);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskTransfer;
import com.ruoyi.stock.domain.ProductionTaskTransferMaterial;

/**
 * 生产任务转单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-07
 */
public interface ProductionTaskTransferMapper 
{
    /**
     * 查询生产任务转单
     * 
     * @param id 生产任务转单主键
     * @return 生产任务转单
     */
    public ProductionTaskTransfer selectProductionTaskTransferById(Long id);


    /**
     * 根据生产任务明细查询转单
     * @param productionTaskDetailId
     * @return
     */
    public ProductionTaskTransfer selectProductionTaskTransferByProductionTaskDetailId(Long productionTaskDetailId);

    /**
     * 查询生产任务转单列表
     * 
     * @param productionTaskTransfer 生产任务转单
     * @return 生产任务转单集合
     */
    public List<ProductionTaskTransfer> selectProductionTaskTransferList(ProductionTaskTransfer productionTaskTransfer);

    /**
     * 新增生产任务转单
     * 
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    public int insertProductionTaskTransfer(ProductionTaskTransfer productionTaskTransfer);

    /**
     * 修改生产任务转单
     * 
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    public int updateProductionTaskTransfer(ProductionTaskTransfer productionTaskTransfer);


    /**
     * 修改生产任务转单
     *
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    public int updateProductionTaskTransferWithoutNullCheck(ProductionTaskTransfer productionTaskTransfer);


    /**
     * 删除生产任务转单
     * 
     * @param id 生产任务转单主键
     * @return 结果
     */
    public int deleteProductionTaskTransferById(Long id);

    /**
     * 批量删除生产任务转单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskTransferByIds(Long[] ids);

    /**
     * 批量删除转单物料明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskTransferMaterialByProductionTaskTransferIds(Long[] ids);
    
    /**
     * 批量新增转单物料明细
     * 
     * @param productionTaskTransferMaterialList 转单物料明细列表
     * @return 结果
     */
    public int batchProductionTaskTransferMaterial(List<ProductionTaskTransferMaterial> productionTaskTransferMaterialList);
    

    /**
     * 通过生产任务转单主键删除转单物料明细信息
     * 
     * @param id 生产任务转单ID
     * @return 结果
     */
    public int deleteProductionTaskTransferMaterialByProductionTaskTransferId(Long id);

    /**
     * 通过生产转单主键删除转单物料工序信息
     * @param id
     * @return
     */
    public int deleteProductionTaskTransferRouteByProductionTaskTransferId(Long id);
}

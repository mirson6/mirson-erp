package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskMaterial;

/**
 * 生产任务物料明细Service接口
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public interface IProductionTaskMaterialService 
{
    /**
     * 查询生产任务物料明细
     * 
     * @param id 生产任务物料明细主键
     * @return 生产任务物料明细
     */
    public ProductionTaskMaterial selectProductionTaskMaterialById(Long id);

    /**
     * 查询生产任务物料明细列表
     * 
     * @param productionTaskMaterial 生产任务物料明细
     * @return 生产任务物料明细集合
     */
    public List<ProductionTaskMaterial> selectProductionTaskMaterialList(ProductionTaskMaterial productionTaskMaterial);

    /**
     * 新增生产任务物料明细
     * 
     * @param productionTaskMaterial 生产任务物料明细
     * @return 结果
     */
    public int insertProductionTaskMaterial(ProductionTaskMaterial productionTaskMaterial);

    /**
     * 修改生产任务物料明细
     * 
     * @param productionTaskMaterial 生产任务物料明细
     * @return 结果
     */
    public int updateProductionTaskMaterial(ProductionTaskMaterial productionTaskMaterial);


    /**
     * 修改生产任务物料明细
     *
     * @param productionTaskMaterial 生产任务物料明细
     * @return 结果
     */
    public int updateProductionTaskMaterialWithoutNullCheck(ProductionTaskMaterial productionTaskMaterial);

    /**
     * 批量删除生产任务物料明细
     * 
     * @param ids 需要删除的生产任务物料明细主键集合
     * @return 结果
     */
    public int deleteProductionTaskMaterialByIds(Long[] ids);

    /**
     * 删除生产任务物料明细信息
     * 
     * @param id 生产任务物料明细主键
     * @return 结果
     */
    public int deleteProductionTaskMaterialById(Long id);
}

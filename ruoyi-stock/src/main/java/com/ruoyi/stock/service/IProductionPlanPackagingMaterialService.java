package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionPlanPackagingMaterial;

/**
 * 生产计划包装物料清单Service接口
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
public interface IProductionPlanPackagingMaterialService 
{
    /**
     * 查询生产计划包装物料清单
     * 
     * @param id 生产计划包装物料清单主键
     * @return 生产计划包装物料清单
     */
    public ProductionPlanPackagingMaterial selectProductionPlanPackagingMaterialById(Long id);

    /**
     * 查询生产计划包装物料清单列表
     * 
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 生产计划包装物料清单集合
     */
    public List<ProductionPlanPackagingMaterial> selectProductionPlanPackagingMaterialList(ProductionPlanPackagingMaterial productionPlanPackagingMaterial);

    /**
     * 新增生产计划包装物料清单
     * 
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 结果
     */
    public int insertProductionPlanPackagingMaterial(ProductionPlanPackagingMaterial productionPlanPackagingMaterial);

    /**
     * 修改生产计划包装物料清单
     * 
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 结果
     */
    public int updateProductionPlanPackagingMaterial(ProductionPlanPackagingMaterial productionPlanPackagingMaterial);

    /**
     * 修改生产计划包装物料清单
     *
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 结果
     */
    public int updateProductionPlanPackagingMaterialWithoutNullCheck(ProductionPlanPackagingMaterial productionPlanPackagingMaterial);

    /**
     * 批量删除生产计划包装物料清单
     * 
     * @param ids 需要删除的生产计划包装物料清单主键集合
     * @return 结果
     */
    public int deleteProductionPlanPackagingMaterialByIds(Long[] ids);

    /**
     * 删除生产计划包装物料清单信息
     * 
     * @param id 生产计划包装物料清单主键
     * @return 结果
     */
    public int deleteProductionPlanPackagingMaterialById(Long id);
}

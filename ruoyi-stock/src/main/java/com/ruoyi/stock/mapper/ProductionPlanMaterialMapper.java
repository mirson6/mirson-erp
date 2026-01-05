package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionPlanMaterial;

/**
 * 生产计划物料清单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-12
 */
public interface ProductionPlanMaterialMapper 
{
    /**
     * 查询生产计划物料清单
     * 
     * @param id 生产计划物料清单主键
     * @return 生产计划物料清单
     */
    public ProductionPlanMaterial selectProductionPlanMaterialById(Long id);

    /**
     * 查询生产计划物料清单列表
     * 
     * @param productionPlanMaterial 生产计划物料清单
     * @return 生产计划物料清单集合
     */
    public List<ProductionPlanMaterial> selectProductionPlanMaterialList(ProductionPlanMaterial productionPlanMaterial);

    /**
     * 新增生产计划物料清单
     * 
     * @param productionPlanMaterial 生产计划物料清单
     * @return 结果
     */
    public int insertProductionPlanMaterial(ProductionPlanMaterial productionPlanMaterial);

    /**
     * 修改生产计划物料清单
     * 
     * @param productionPlanMaterial 生产计划物料清单
     * @return 结果
     */
    public int updateProductionPlanMaterial(ProductionPlanMaterial productionPlanMaterial);


    /**
     * 修改生产计划物料清单
     *
     * @param productionPlanMaterial 生产计划物料清单
     * @return 结果
     */
    public int updateProductionPlanMaterialWithoutNullCheck(ProductionPlanMaterial productionPlanMaterial);


    /**
     * 删除生产计划物料清单
     * 
     * @param id 生产计划物料清单主键
     * @return 结果
     */
    public int deleteProductionPlanMaterialById(Long id);

    /**
     * 批量删除生产计划物料清单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionPlanMaterialByIds(Long[] ids);

    /**
     * 通过生产计划ID删除生产计划物料清单
     * @param productionPlanId
     * @return
     */
    public int deleteProductionPlanMaterialByProductionPlanId(Long productionPlanId);
}

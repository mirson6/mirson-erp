package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionPlanPackagingMaterialMapper;
import com.ruoyi.stock.domain.ProductionPlanPackagingMaterial;
import com.ruoyi.stock.service.IProductionPlanPackagingMaterialService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产计划包装物料清单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-11
 */
@Service
public class ProductionPlanPackagingMaterialServiceImpl implements IProductionPlanPackagingMaterialService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionPlanPackagingMaterialServiceImpl.class);

    @Autowired
    private ProductionPlanPackagingMaterialMapper productionPlanPackagingMaterialMapper;

    /**
     * 查询生产计划包装物料清单
     * 
     * @param id 生产计划包装物料清单主键
     * @return 生产计划包装物料清单
     */
    @Override
    public ProductionPlanPackagingMaterial selectProductionPlanPackagingMaterialById(Long id)
    {
        return productionPlanPackagingMaterialMapper.selectProductionPlanPackagingMaterialById(id);
    }

    /**
     * 查询生产计划包装物料清单列表
     * 
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 生产计划包装物料清单
     */
    @Override
    public List<ProductionPlanPackagingMaterial> selectProductionPlanPackagingMaterialList(ProductionPlanPackagingMaterial productionPlanPackagingMaterial)
    {
        return productionPlanPackagingMaterialMapper.selectProductionPlanPackagingMaterialList(productionPlanPackagingMaterial);
    }

    /**
     * 新增生产计划包装物料清单
     * 
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 结果
     */
    @Override
    public int insertProductionPlanPackagingMaterial(ProductionPlanPackagingMaterial productionPlanPackagingMaterial)
    {
        return productionPlanPackagingMaterialMapper.insertProductionPlanPackagingMaterial(productionPlanPackagingMaterial);
    }

    /**
     * 修改生产计划包装物料清单
     * 
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 结果
     */
    @Override
    public int updateProductionPlanPackagingMaterial(ProductionPlanPackagingMaterial productionPlanPackagingMaterial)
    {
        return productionPlanPackagingMaterialMapper.updateProductionPlanPackagingMaterial(productionPlanPackagingMaterial);
    }


    /**
     * 修改生产计划包装物料清单
     *
     * @param productionPlanPackagingMaterial 生产计划包装物料清单
     * @return 结果
     */
    @Override
    public int updateProductionPlanPackagingMaterialWithoutNullCheck(ProductionPlanPackagingMaterial productionPlanPackagingMaterial)
    {
        return productionPlanPackagingMaterialMapper.updateProductionPlanPackagingMaterialWithoutNullCheck(productionPlanPackagingMaterial);
    }


    /**
     * 批量删除生产计划包装物料清单
     * 
     * @param ids 需要删除的生产计划包装物料清单主键
     * @return 结果
     */
    @Override
    public int deleteProductionPlanPackagingMaterialByIds(Long[] ids)
    {
        return productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByIds(ids);
    }

    /**
     * 删除生产计划包装物料清单信息
     * 
     * @param id 生产计划包装物料清单主键
     * @return 结果
     */
    @Override
    public int deleteProductionPlanPackagingMaterialById(Long id)
    {
        return productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialById(id);
    }
}

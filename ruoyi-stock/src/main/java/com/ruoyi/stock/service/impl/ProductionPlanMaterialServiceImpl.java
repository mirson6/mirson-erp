package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionPlanMaterialMapper;
import com.ruoyi.stock.domain.ProductionPlanMaterial;
import com.ruoyi.stock.service.IProductionPlanMaterialService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产计划物料清单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-12
 */
@Service
public class ProductionPlanMaterialServiceImpl implements IProductionPlanMaterialService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionPlanMaterialServiceImpl.class);

    @Autowired
    private ProductionPlanMaterialMapper productionPlanMaterialMapper;

    /**
     * 查询生产计划物料清单
     * 
     * @param id 生产计划物料清单主键
     * @return 生产计划物料清单
     */
    @Override
    public ProductionPlanMaterial selectProductionPlanMaterialById(Long id)
    {
        return productionPlanMaterialMapper.selectProductionPlanMaterialById(id);
    }

    /**
     * 查询生产计划物料清单列表
     * 
     * @param productionPlanMaterial 生产计划物料清单
     * @return 生产计划物料清单
     */
    @Override
    public List<ProductionPlanMaterial> selectProductionPlanMaterialList(ProductionPlanMaterial productionPlanMaterial)
    {
        return productionPlanMaterialMapper.selectProductionPlanMaterialList(productionPlanMaterial);
    }

    /**
     * 新增生产计划物料清单
     * 
     * @param productionPlanMaterial 生产计划物料清单
     * @return 结果
     */
    @Override
    public int insertProductionPlanMaterial(ProductionPlanMaterial productionPlanMaterial)
    {
        return productionPlanMaterialMapper.insertProductionPlanMaterial(productionPlanMaterial);
    }

    /**
     * 修改生产计划物料清单
     * 
     * @param productionPlanMaterial 生产计划物料清单
     * @return 结果
     */
    @Override
    public int updateProductionPlanMaterial(ProductionPlanMaterial productionPlanMaterial)
    {
        return productionPlanMaterialMapper.updateProductionPlanMaterial(productionPlanMaterial);
    }


    /**
     * 修改生产计划物料清单
     *
     * @param productionPlanMaterial 生产计划物料清单
     * @return 结果
     */
    @Override
    public int updateProductionPlanMaterialWithoutNullCheck(ProductionPlanMaterial productionPlanMaterial)
    {
        return productionPlanMaterialMapper.updateProductionPlanMaterialWithoutNullCheck(productionPlanMaterial);
    }


    /**
     * 批量删除生产计划物料清单
     * 
     * @param ids 需要删除的生产计划物料清单主键
     * @return 结果
     */
    @Override
    public int deleteProductionPlanMaterialByIds(Long[] ids)
    {
        return productionPlanMaterialMapper.deleteProductionPlanMaterialByIds(ids);
    }

    /**
     * 删除生产计划物料清单信息
     * 
     * @param id 生产计划物料清单主键
     * @return 结果
     */
    @Override
    public int deleteProductionPlanMaterialById(Long id)
    {
        return productionPlanMaterialMapper.deleteProductionPlanMaterialById(id);
    }
}

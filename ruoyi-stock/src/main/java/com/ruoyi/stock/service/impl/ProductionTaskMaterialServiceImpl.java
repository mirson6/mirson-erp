package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionTaskMaterialMapper;
import com.ruoyi.stock.domain.ProductionTaskMaterial;
import com.ruoyi.stock.service.IProductionTaskMaterialService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产任务物料明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
@Service
public class ProductionTaskMaterialServiceImpl implements IProductionTaskMaterialService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskMaterialServiceImpl.class);

    @Autowired
    private ProductionTaskMaterialMapper productionTaskMaterialMapper;

    /**
     * 查询生产任务物料明细
     * 
     * @param id 生产任务物料明细主键
     * @return 生产任务物料明细
     */
    @Override
    public ProductionTaskMaterial selectProductionTaskMaterialById(Long id)
    {
        return productionTaskMaterialMapper.selectProductionTaskMaterialById(id);
    }

    /**
     * 查询生产任务物料明细列表
     * 
     * @param productionTaskMaterial 生产任务物料明细
     * @return 生产任务物料明细
     */
    @Override
    public List<ProductionTaskMaterial> selectProductionTaskMaterialList(ProductionTaskMaterial productionTaskMaterial)
    {
        return productionTaskMaterialMapper.selectProductionTaskMaterialList(productionTaskMaterial);
    }

    /**
     * 新增生产任务物料明细
     * 
     * @param productionTaskMaterial 生产任务物料明细
     * @return 结果
     */
    @Override
    public int insertProductionTaskMaterial(ProductionTaskMaterial productionTaskMaterial)
    {
        return productionTaskMaterialMapper.insertProductionTaskMaterial(productionTaskMaterial);
    }

    /**
     * 修改生产任务物料明细
     * 
     * @param productionTaskMaterial 生产任务物料明细
     * @return 结果
     */
    @Override
    public int updateProductionTaskMaterial(ProductionTaskMaterial productionTaskMaterial)
    {
        return productionTaskMaterialMapper.updateProductionTaskMaterial(productionTaskMaterial);
    }


    /**
     * 修改生产任务物料明细
     *
     * @param productionTaskMaterial 生产任务物料明细
     * @return 结果
     */
    @Override
    public int updateProductionTaskMaterialWithoutNullCheck(ProductionTaskMaterial productionTaskMaterial)
    {
        return productionTaskMaterialMapper.updateProductionTaskMaterialWithoutNullCheck(productionTaskMaterial);
    }


    /**
     * 批量删除生产任务物料明细
     * 
     * @param ids 需要删除的生产任务物料明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskMaterialByIds(Long[] ids)
    {
        return productionTaskMaterialMapper.deleteProductionTaskMaterialByIds(ids);
    }

    /**
     * 删除生产任务物料明细信息
     * 
     * @param id 生产任务物料明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskMaterialById(Long id)
    {
        return productionTaskMaterialMapper.deleteProductionTaskMaterialById(id);
    }
}

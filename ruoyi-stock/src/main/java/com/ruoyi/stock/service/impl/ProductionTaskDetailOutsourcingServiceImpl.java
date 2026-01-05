package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ProductionTaskDetailOutsourcingMapper;
import com.ruoyi.stock.domain.ProductionTaskDetailOutsourcing;
import com.ruoyi.stock.service.IProductionTaskDetailOutsourcingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产任务明细委外记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
@Service
public class ProductionTaskDetailOutsourcingServiceImpl implements IProductionTaskDetailOutsourcingService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskDetailOutsourcingServiceImpl.class);

    @Autowired
    private ProductionTaskDetailOutsourcingMapper productionTaskDetailOutsourcingMapper;

    /**
     * 查询生产任务明细委外记录
     * 
     * @param id 生产任务明细委外记录主键
     * @return 生产任务明细委外记录
     */
    @Override
    public ProductionTaskDetailOutsourcing selectProductionTaskDetailOutsourcingById(Long id)
    {
        return productionTaskDetailOutsourcingMapper.selectProductionTaskDetailOutsourcingById(id);
    }

    /**
     * 查询生产任务明细委外记录列表
     * 
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 生产任务明细委外记录
     */
    @Override
    public List<ProductionTaskDetailOutsourcing> selectProductionTaskDetailOutsourcingList(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing)
    {
        return productionTaskDetailOutsourcingMapper.selectProductionTaskDetailOutsourcingList(productionTaskDetailOutsourcing);
    }

    /**
     * 新增生产任务明细委外记录
     * 
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 结果
     */
    @Override
    public int insertProductionTaskDetailOutsourcing(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing)
    {
        return productionTaskDetailOutsourcingMapper.insertProductionTaskDetailOutsourcing(productionTaskDetailOutsourcing);
    }

    /**
     * 修改生产任务明细委外记录
     * 
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 结果
     */
    @Override
    public int updateProductionTaskDetailOutsourcing(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing)
    {
        return productionTaskDetailOutsourcingMapper.updateProductionTaskDetailOutsourcing(productionTaskDetailOutsourcing);
    }


    /**
     * 修改生产任务明细委外记录
     *
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 结果
     */
    @Override
    public int updateProductionTaskDetailOutsourcingWithoutNullCheck(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing)
    {
        return productionTaskDetailOutsourcingMapper.updateProductionTaskDetailOutsourcingWithoutNullCheck(productionTaskDetailOutsourcing);
    }


    /**
     * 批量删除生产任务明细委外记录
     * 
     * @param ids 需要删除的生产任务明细委外记录主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskDetailOutsourcingByIds(Long[] ids)
    {
        return productionTaskDetailOutsourcingMapper.deleteProductionTaskDetailOutsourcingByIds(ids);
    }

    /**
     * 删除生产任务明细委外记录信息
     * 
     * @param id 生产任务明细委外记录主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskDetailOutsourcingById(Long id)
    {
        return productionTaskDetailOutsourcingMapper.deleteProductionTaskDetailOutsourcingById(id);
    }
}

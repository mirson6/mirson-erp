package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskDetailOutsourcing;

/**
 * 生产任务明细委外记录Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
public interface ProductionTaskDetailOutsourcingMapper 
{
    /**
     * 查询生产任务明细委外记录
     * 
     * @param id 生产任务明细委外记录主键
     * @return 生产任务明细委外记录
     */
    public ProductionTaskDetailOutsourcing selectProductionTaskDetailOutsourcingById(Long id);

    /**
     * 查询生产任务明细委外记录列表
     * 
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 生产任务明细委外记录集合
     */
    public List<ProductionTaskDetailOutsourcing> selectProductionTaskDetailOutsourcingList(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing);

    /**
     * 根据生产任务明细ID查询生产任务明细委外记录列表
     */
    public List<ProductionTaskDetailOutsourcing> selectProductionTaskDetailOutsourcingListByProductionTaskDetailId(Long productionTaskDetailId);

    /**
     * 新增生产任务明细委外记录
     * 
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 结果
     */
    public int insertProductionTaskDetailOutsourcing(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing);

    /**
     * 修改生产任务明细委外记录
     * 
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 结果
     */
    public int updateProductionTaskDetailOutsourcing(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing);


    /**
     * 修改生产任务明细委外记录
     *
     * @param productionTaskDetailOutsourcing 生产任务明细委外记录
     * @return 结果
     */
    public int updateProductionTaskDetailOutsourcingWithoutNullCheck(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing);


    /**
     * 删除生产任务明细委外记录
     * 
     * @param id 生产任务明细委外记录主键
     * @return 结果
     */
    public int deleteProductionTaskDetailOutsourcingById(Long id);

    /**
     * 批量删除生产任务明细委外记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskDetailOutsourcingByIds(Long[] ids);
}

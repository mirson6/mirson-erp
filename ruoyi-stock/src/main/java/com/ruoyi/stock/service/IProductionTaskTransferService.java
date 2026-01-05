package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskTransfer;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产任务转单Service接口
 * 
 * @author ruoyi
 * @date 2024-04-07
 */
public interface IProductionTaskTransferService 
{
    /**
     * 查询生产任务转单
     * 
     * @param id 生产任务转单主键
     * @return 生产任务转单
     */
    public ProductionTaskTransfer selectProductionTaskTransferById(Long id);

    ProductionTaskTransfer selectProductionTaskTransferByProductionTaskDetailId(Long productionTaskDetailId);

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
     * 更新表单状态
     * @param  productionTaskTransfer 生产任务转单
     * @param opt
     * @return
     */
    public int updateFormStatus(ProductionTaskTransfer productionTaskTransfer, String opt);

    @Transactional
    int approveProductionTaskTransfer(ProductionTaskTransfer productionTaskTransfer, String opt);

    /**
     * 修改生产任务转单
     *
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    public int updateProductionTaskTransferWithoutNullCheck(ProductionTaskTransfer productionTaskTransfer);

    /**
     * 批量删除生产任务转单
     * 
     * @param ids 需要删除的生产任务转单主键集合
     * @return 结果
     */
    public int deleteProductionTaskTransferByIds(Long[] ids);

    /**
     * 删除生产任务转单信息
     * 
     * @param id 生产任务转单主键
     * @return 结果
     */
    public int deleteProductionTaskTransferById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionReportwork;
import com.ruoyi.stock.domain.ProductionReportworkDetails;
import org.apache.ibatis.annotations.Param;

/**
 * 生产报工Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
public interface ProductionReportworkMapper 
{
    /**
     * 查询生产报工
     * 
     * @param id 生产报工主键
     * @return 生产报工
     */
    public ProductionReportwork selectProductionReportworkById(Long id);

    /**
     * 根据生产任务明细获取报工数据
     * @param productionTaskDetailId
     * @return
     */
    public ProductionReportwork selectProductionReportworkByProductionTaskDetailId(@Param("productionTaskDetailId") Long productionTaskDetailId, @Param("reportworkType")String reportworkType);


    /**
     * 查询生产报工列表
     * 
     * @param productionReportwork 生产报工
     * @return 生产报工集合
     */
    public List<ProductionReportwork> selectProductionReportworkList(ProductionReportwork productionReportwork);

    /**
     * 新增生产报工
     * 
     * @param productionReportwork 生产报工
     * @return 结果
     */
    public int insertProductionReportwork(ProductionReportwork productionReportwork);

    /**
     * 修改生产报工
     * 
     * @param productionReportwork 生产报工
     * @return 结果
     */
    public int updateProductionReportwork(ProductionReportwork productionReportwork);


    /**
     * 修改生产报工
     *
     * @param productionReportwork 生产报工
     * @return 结果
     */
    public int updateProductionReportworkWithoutNullCheck(ProductionReportwork productionReportwork);


    /**
     * 删除生产报工
     * 
     * @param id 生产报工主键
     * @return 结果
     */
    public int deleteProductionReportworkById(Long id);

    /**
     * 完成生产报工
     * @param productionTaskDetailId
     * @return
     */
    public int completeProductionReportwork(Long productionTaskDetailId);

    /**
     * 批量删除生产报工
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionReportworkByIds(Long[] ids);

    /**
     * 批量删除生产报工明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionReportworkDetailsByProductionReportworkIds(Long[] ids);

    /**
     * 根据生产任务明细ID批量删除明细
     * @param ids
     * @return
     */
    public int deleteProductionReportworkDetailsByProductionTaskDetailIds(Long[] ids);


    /**
     * 根据生产任务明细ID批量删除生产报工
     * @param ids
     * @return
     */
    public int deleteProductionReportworkByProductionTaskDetailIds(Long[] ids);


    /**
     * 批量新增生产报工明细
     * 
     * @param productionReportworkDetailsList 生产报工明细列表
     * @return 结果
     */
    public int batchProductionReportworkDetails(List<ProductionReportworkDetails> productionReportworkDetailsList);
    

    /**
     * 通过生产报工主键删除生产报工明细信息
     * 
     * @param id 生产报工ID
     * @return 结果
     */
    public int deleteProductionReportworkDetailsByProductionReportworkId(Long id);
}

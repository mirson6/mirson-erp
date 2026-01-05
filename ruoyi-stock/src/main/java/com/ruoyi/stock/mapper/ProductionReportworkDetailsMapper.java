package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionReportworkDetails;

/**
 * 生产报工明细Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-12
 */
public interface ProductionReportworkDetailsMapper 
{
    /**
     * 查询生产报工明细
     * 
     * @param id 生产报工明细主键
     * @return 生产报工明细
     */
    public ProductionReportworkDetails selectProductionReportworkDetailsById(Long id);

    /**
     * 查询生产报工明细列表
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 生产报工明细集合
     */
    public List<ProductionReportworkDetails> selectProductionReportworkDetailsList(ProductionReportworkDetails productionReportworkDetails);

    /**
     * 新增生产报工明细
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    public int insertProductionReportworkDetails(ProductionReportworkDetails productionReportworkDetails);

    /**
     * 修改生产报工明细
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    public int updateProductionReportworkDetails(ProductionReportworkDetails productionReportworkDetails);


    /**
     * 修改生产报工明细
     *
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    public int updateProductionReportworkDetailsWithoutNullCheck(ProductionReportworkDetails productionReportworkDetails);


    /**
     * 删除生产报工明细
     * 
     * @param id 生产报工明细主键
     * @return 结果
     */
    public int deleteProductionReportworkDetailsById(Long id);

    /**
     * 批量删除生产报工明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionReportworkDetailsByIds(Long[] ids);
}

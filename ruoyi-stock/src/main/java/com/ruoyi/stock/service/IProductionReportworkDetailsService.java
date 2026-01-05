package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.stock.domain.ImportProductionReportworkDetails;
import com.ruoyi.stock.domain.ProductionReportworkDetails;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产报工明细Service接口
 * 
 * @author ruoyi
 * @date 2024-04-12
 */
public interface IProductionReportworkDetailsService 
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

    int importProductionReportworkDetails(List<ImportProductionReportworkDetails> importProductionReportworkDetailsList, String user);

    /**
     * 修改生产报工明细
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    public int updateProductionReportworkDetails(ProductionReportworkDetails productionReportworkDetails);

    /**
     * 更新表单状态
     * @param  productionReportworkDetails 生产报工明细
     * @param opt
     * @return
     */
    public int updateFormStatus(ProductionReportworkDetails productionReportworkDetails, String opt);

    @Transactional
    int approve(Long[] reportWorkDetailsIds, String opt, String user);

    /**
     * 修改生产报工明细
     *
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    public int updateProductionReportworkDetailsWithoutNullCheck(ProductionReportworkDetails productionReportworkDetails);

    /**
     * 批量删除生产报工明细
     * 
     * @param ids 需要删除的生产报工明细主键集合
     * @return 结果
     */
    public int deleteProductionReportworkDetailsByIds(Long[] ids);

    /**
     * 删除生产报工明细信息
     * 
     * @param id 生产报工明细主键
     * @return 结果
     */
    public int deleteProductionReportworkDetailsById(Long id);
}

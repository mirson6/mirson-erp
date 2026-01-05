package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionReportwork;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产报工Service接口
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
public interface IProductionReportworkService 
{
    /**
     * 查询生产报工
     * 
     * @param id 生产报工主键
     * @return 生产报工
     */
    public ProductionReportwork selectProductionReportworkById(Long id);

    ProductionReportwork getAddProductionReportwork(Long productionTaskDetailId, String reportworkType);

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
     * 更新表单状态
     * @param  productionReportwork 生产报工
     * @param opt
     * @return
     */
    public int updateFormStatus(ProductionReportwork productionReportwork, String opt);

    int approve(ProductionReportwork productionReportwork, String opt);

    Double getBomProcessPrice(ProductionTaskDetail productionTaskDetail);

    int updateProductionReportworkQuantity(ProductionReportwork productionReportwork, String opt);

    /**
     * 修改生产报工
     *
     * @param productionReportwork 生产报工
     * @return 结果
     */
    public int updateProductionReportworkWithoutNullCheck(ProductionReportwork productionReportwork);

    @Transactional
    int updateProductionReportworkByMobile(ProductionReportwork productionReportwork);

    /**
     * 批量删除生产报工
     * 
     * @param ids 需要删除的生产报工主键集合
     * @return 结果
     */
    public int deleteProductionReportworkByIds(Long[] ids);

    /**
     * 删除生产报工信息
     * 
     * @param id 生产报工主键
     * @return 结果
     */
    public int deleteProductionReportworkById(Long id);
}

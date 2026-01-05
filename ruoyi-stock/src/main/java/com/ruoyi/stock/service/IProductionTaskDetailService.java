package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import com.ruoyi.stock.domain.ProductionTaskTransfer;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * 生产任务明细Service接口
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public interface IProductionTaskDetailService 
{
    /**
     * 查询生产任务明细
     * 
     * @param id 生产任务明细主键
     * @return 生产任务明细
     */
    public ProductionTaskDetail selectProductionTaskDetailById(Long id);

    ProductionTaskTransfer getProductionTaskTransferByTaskDetail(Long taskDetailId);

    int saveAttachmentPath(Long id, String attachmentPath);

    int completeProductionTaskDetail(Long[] ids);

    /**
     * 查询生产任务明细列表
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 生产任务明细集合
     */
    public List<ProductionTaskDetail> selectProductionTaskDetailList(ProductionTaskDetail productionTaskDetail);

    Workbook generateExportWorkbook(Long[] ids, String layoutStyle, ProductionTaskDetail productionTaskDetail);

    /**
     * 新增生产任务明细
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    public int insertProductionTaskDetail(ProductionTaskDetail productionTaskDetail);

    /**
     * 修改生产任务明细
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    public int updateProductionTaskDetail(ProductionTaskDetail productionTaskDetail);


    /**
     * 修改生产任务明细
     *
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    public int updateProductionTaskDetailWithoutNullCheck(ProductionTaskDetail productionTaskDetail);

    /**
     * 批量删除生产任务明细
     * 
     * @param ids 需要删除的生产任务明细主键集合
     * @return 结果
     */
    public int deleteProductionTaskDetailByIds(Long[] ids);

    /**
     * 删除生产任务明细信息
     * 
     * @param id 生产任务明细主键
     * @return 结果
     */
    public int deleteProductionTaskDetailById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import org.apache.ibatis.annotations.Param;

/**
 * 生产任务明细Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
public interface ProductionTaskDetailMapper 
{
    /**
     * 查询生产任务明细
     * 
     * @param id 生产任务明细主键
     * @return 生产任务明细
     */
    public ProductionTaskDetail selectProductionTaskDetailById(Long id);

    /**
     * 根据生产报工查找生产任务明细
     */
    public ProductionTaskDetail selectProductionTaskDetailByReportwork(@Param("productionOrder") String productionOrder,
                                                                       @Param("materialCode")String materialCode, @Param("bomRouteName")String bomRouteName);


    /**
     * 根据转单ID获取生产任务明细
     * @param id
     * @return
     */
    public ProductionTaskDetail selectProductionTaskDetailByProductionTaskTransferId(Long id);

    /**
     * 查询生产任务明细列表
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 生产任务明细集合
     */
    public List<ProductionTaskDetail> selectProductionTaskDetailList(ProductionTaskDetail productionTaskDetail);

    /**
     * 新增生产任务明细
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    public int insertProductionTaskDetail(ProductionTaskDetail productionTaskDetail);

    /**
     * 删除生产任务明细
     * @param productionPlanId
     * @return
     */
    public int deleteProductionTaskDetailByProductionPlanId(Long productionPlanId);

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
     * 删除生产任务明细
     * 
     * @param id 生产任务明细主键
     * @return 结果
     */
    public int deleteProductionTaskDetailById(Long id);

    /**
     * 批量删除生产任务明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionTaskDetailByIds(Long[] ids);

    /**
     * 批量删除生产工序明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionProcessDetailByProductionTaskDetailIds(Long[] ids);
    

    /**
     * 通过生产任务明细主键删除生产工序明细信息
     * 
     * @param id 生产任务明细ID
     * @return 结果
     */
    public int deleteProductionProcessDetailByProductionTaskDetailId(Long id);

    /**
     * 更新生成任务明细的附件信息
     */
    public int updateProductionTaskDetailAttachment(@Param("id") Long id, @Param("attachmentPath") String attachmentPath);


    /**
     * 完成生成任务
     * @param id
     * @param taskStatus
     * @return
     */
    public int completeProductionTaskDetail(@Param("id") Long id, @Param("taskStatus") String taskStatus);

    /**
     * 检查是否存在关联的生产报工记录
     * @param id 生产任务明细ID
     * @return 存在返回true，不存在返回false
     */
    public int existsReportByTaskDetailId(Long id);

}

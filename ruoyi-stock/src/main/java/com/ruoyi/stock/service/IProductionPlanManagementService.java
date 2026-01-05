package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.domain.vo.ProductionBomRouteQuantity;
import com.ruoyi.stock.service.impl.ProductionPlanManagementServiceImpl;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.transaction.annotation.Transactional;

/**
 * 生产任务管理Service接口
 * 
 * @author ruoyi
 * @date 2024-03-09
 */
public interface IProductionPlanManagementService 
{
    /**
     * 查询生产任务管理
     * 
     * @param id 生产任务管理主键
     * @return 生产任务管理
     */
    public ProductionPlanManagement selectProductionPlanManagementById(Long id);

    ProductionPlanManagement initProductionPlanManagementById(Long productionPlanId, Long salesDetailId, String opt);

    ProductionPlanManagementServiceImpl.Result getTaskAddedComputeResult(SalesDetail salesDetail, ProductionTaskRoute route, ProductionTaskDetail productionTaskDetail,
                                                                         ProductionPlanProcessDetail planProcessDetail);

    /**
     * 查询生产任务管理列表
     * 
     * @param productionPlanManagement 生产任务管理
     * @return 生产任务管理集合
     */
    public List<ProductionPlanManagement> selectProductionPlanManagementList(ProductionPlanManagement productionPlanManagement);

    /**
     * 新增生产任务管理
     * 
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    public int insertProductionPlanManagement(ProductionPlanManagement productionPlanManagement);

    Workbook generateExportWorkbook(Long[] ids, String layoutStyle);

    /**
     * 修改生产任务管理
     * 
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    public int completeProductionPlanManagement(ProductionPlanManagement productionPlanManagement);

    void generateProductionTaskDetailByProcessRoute(ProductionPlanManagement productionPlanManagement, ProductionPlanProcessDetail planDetail, SalesDetail salesDetail);

    void getBomProcessPrice(ProductionTaskDetail productionTaskDetail);

    /**
     * 更新表单状态
     * @param  productionPlanManagement 生产任务管理
     * @param opt
     * @return
     */
    public int updateFormStatus(ProductionPlanManagement productionPlanManagement, String opt);

    int approve(ProductionPlanManagement productionPlanManagement, String opt);

    /**
     * 修改生产任务管理
     *
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    public int updateProductionPlanManagement(ProductionPlanManagement productionPlanManagement);

    /**
     * 批量删除生产任务管理
     * 
     * @param ids 需要删除的生产任务管理主键集合
     * @return 结果
     */
    public int deleteProductionPlanManagementByIds(Long[] ids);

    @Transactional
    int resetAllProductionPlanManagementByIds(Long[] ids, String username);

    @Transactional
    int resetProductionPlanManagementByIds(Long[] ids, String username);

    /**
     * 删除生产任务管理信息
     * 
     * @param id 生产任务管理主键
     * @return 结果
     */
    public int deleteProductionPlanManagementById(Long id);
}

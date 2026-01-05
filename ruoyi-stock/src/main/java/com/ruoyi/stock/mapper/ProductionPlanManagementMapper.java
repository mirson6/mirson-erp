package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ProductionPlanManagement;
import com.ruoyi.stock.domain.ProductionPlanProcessDetail;

/**
 * 生产任务管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-09
 */
public interface ProductionPlanManagementMapper 
{
    /**
     * 查询生产任务管理
     * 
     * @param id 生产任务管理主键
     * @return 生产任务管理
     */
    public ProductionPlanManagement selectProductionPlanManagementById(Long id);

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

    /**
     * 修改生产任务管理
     * 
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    public int updateProductionPlanManagement(ProductionPlanManagement productionPlanManagement);

    /**
     * 查询生产任务管理
     *
     * @param salesContractId 销售合同ID
     * @return 结果
     */
    public List<ProductionPlanManagement> selectProductionPlanManagementBySalesContractId(Long salesContractId);


    /**
     * 通过销售合同ID删除生产任务管理
     * @param salesContractId
     * @return
     */
    public int deleteProductionPlanManagementBySalesContractId(Long salesContractId);

    /**
     * 修改生产任务管理
     *
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    public int updateProductionPlanManagementWithoutNullCheck(ProductionPlanManagement productionPlanManagement);


    /**
     * 删除生产任务管理
     * 
     * @param id 生产任务管理主键
     * @return 结果
     */
    public int deleteProductionPlanManagementById(Long id);

    /**
     * 通过销售明细ID删除生产任务管理
     * @param id
     * @return
     */
    public int deleteProductionPlanManagementBySalesDetailId(Long id);

    /**
     * 批量删除生产任务管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionPlanManagementByIds(Long[] ids);

    /**
     * 批量删除生产计划工序明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProductionPlanProcessDetailByProductionPlanIds(Long[] ids);
    
    /**
     * 批量新增生产计划工序明细
     * 
     * @param productionPlanProcessDetailList 生产计划工序明细列表
     * @return 结果
     */
    public int batchProductionPlanProcessDetail(List<ProductionPlanProcessDetail> productionPlanProcessDetailList);

    /**
     * 新增生产计划工序明细
     * @param productionPlanProcessDetail
     * @return
     */
    public int insertProductionPlanProcessDetail(ProductionPlanProcessDetail productionPlanProcessDetail);

    /**
     * 通过生产任务管理主键删除生产计划工序明细信息
     * 
     * @param id 生产任务管理ID
     * @return 结果
     */
    public int deleteProductionPlanProcessDetailByProductionPlanId(Long id);
}

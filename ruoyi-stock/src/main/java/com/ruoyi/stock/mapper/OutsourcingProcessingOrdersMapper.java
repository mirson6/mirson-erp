package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.OutsourcingProcessingOrders;
import com.ruoyi.stock.domain.OutsourcingProcessingOrdersDetails;
import org.apache.ibatis.annotations.Param;

/**
 * 委外加工单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
public interface OutsourcingProcessingOrdersMapper 
{
    /**
     * 查询委外加工单
     * 
     * @param id 委外加工单主键
     * @return 委外加工单
     */
    public OutsourcingProcessingOrders selectOutsourcingProcessingOrdersById(Long id);

    /**
     * 查询委外加工单列表
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 委外加工单集合
     */
    public List<OutsourcingProcessingOrders> selectOutsourcingProcessingOrdersList(OutsourcingProcessingOrders outsourcingProcessingOrders);

    /**
     * 根据月份范围查询委外加工单列表
     * @param startMonthDate
     * @param endMonthDate
     * @return
     */
    public List<OutsourcingProcessingOrders> selectOutsourcingProcessingOrdersListByMonth(@Param("startMonthDate") String startMonthDate,
                                                                                          @Param("endMonthDate")String endMonthDate);

    /**
     * 根据生产任务明细获取委外加工信息
     * @param productionTaskDetailId
     * @return
     */
    public List<OutsourcingProcessingOrdersDetails> selectOutsourcingProcessingOrdersDetailsByProductionTaskDetailId(Long productionTaskDetailId);


    /**
     * 根据生产任务明细更新委外加工单明细的数量
     * @return
     */
    public int batchUpdateOutsourcingProcessingOrdersDetailsQuantity(Long productionTaskDetailId);

    /**
     * 新增委外加工单
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    public int insertOutsourcingProcessingOrders(OutsourcingProcessingOrders outsourcingProcessingOrders);


    /**
     * 更新委外加工明细数据
     * @param outsourcingProcessingOrdersDetails
     * @return
     */
    public int updateOutsourcingProcessingOrdersDetailsQuantity(OutsourcingProcessingOrdersDetails outsourcingProcessingOrdersDetails);

    /**
     * 修改委外加工单
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    public int updateOutsourcingProcessingOrders(OutsourcingProcessingOrders outsourcingProcessingOrders);


    /**
     * 修改委外加工单
     *
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    public int updateOutsourcingProcessingOrdersWithoutNullCheck(OutsourcingProcessingOrders outsourcingProcessingOrders);


    /**
     * 删除委外加工单
     * 
     * @param id 委外加工单主键
     * @return 结果
     */
    public int deleteOutsourcingProcessingOrdersById(Long id);

    /**
     * 批量删除委外加工单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOutsourcingProcessingOrdersByIds(Long[] ids);

    /**
     * 批量删除委外加工明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOutsourcingProcessingOrdersDetailsByOutsourcingProcessingOrdersIds(Long[] ids);
    
    /**
     * 批量新增委外加工明细
     * 
     * @param outsourcingProcessingOrdersDetailsList 委外加工明细列表
     * @return 结果
     */
    public int batchOutsourcingProcessingOrdersDetails(List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList);
    

    /**
     * 通过委外加工单主键删除委外加工明细信息
     * 
     * @param id 委外加工单ID
     * @return 结果
     */
    public int deleteOutsourcingProcessingOrdersDetailsByOutsourcingProcessingOrdersId(Long id);
}

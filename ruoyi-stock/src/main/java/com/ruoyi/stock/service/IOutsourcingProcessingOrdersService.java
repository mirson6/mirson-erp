package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.OutsourcingProcessingOrders;
import com.ruoyi.stock.domain.OutsourcingProcessingOrdersDetails;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.transaction.annotation.Transactional;

/**
 * 委外加工单Service接口
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
public interface IOutsourcingProcessingOrdersService 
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

    Workbook generateExportWorkbook(Long[] ids, String layoutStyle, OutsourcingProcessingOrders params);

    /**
     * 新增委外加工单
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    public int insertOutsourcingProcessingOrders(OutsourcingProcessingOrders outsourcingProcessingOrders);

    /**
     * 修改委外加工单
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    public int updateOutsourcingProcessingOrders(OutsourcingProcessingOrders outsourcingProcessingOrders);

    /**
     * 更新表单状态
     * @param  outsourcingProcessingOrders 委外加工单
     * @param opt
     * @return
     */
    public int updateFormStatus(OutsourcingProcessingOrders outsourcingProcessingOrders, String opt);

    @Transactional
    int approve(OutsourcingProcessingOrders outsourcingProcessingOrders, String opt);

    @Transactional
    int productionIssue(OutsourcingProcessingOrders outsourcingProcessingOrders, String userName);

    List<OutsourcingProcessingOrdersDetails> generateOutsourcingOrdersDetails(Long productionTaskDetailId);

    /**
     * 修改委外加工单
     *
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    public int updateOutsourcingProcessingOrdersWithoutNullCheck(OutsourcingProcessingOrders outsourcingProcessingOrders);

    @Transactional
    int submit(OutsourcingProcessingOrders outsourcingProcessingOrders, String opt, String username);

    /**
     * 批量删除委外加工单
     * 
     * @param ids 需要删除的委外加工单主键集合
     * @return 结果
     */
    public int deleteOutsourcingProcessingOrdersByIds(Long[] ids);

    /**
     * 删除委外加工单信息
     * 
     * @param id 委外加工单主键
     * @return 结果
     */
    public int deleteOutsourcingProcessingOrdersById(Long id);
}

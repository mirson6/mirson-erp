package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.PurchaseTaskMapper;
import com.ruoyi.stock.mapper.PurchaseTaskOrderMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IPurchaseTaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 采购任务Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-25
 */
@Service
public class PurchaseTaskServiceImpl implements IPurchaseTaskService 
{
    private static final Logger log = LoggerFactory.getLogger(PurchaseTaskServiceImpl.class);

    @Autowired
    private PurchaseTaskMapper purchaseTaskMapper;

    @Autowired
    private PurchaseTaskOrderMapper purchaseTaskOrderMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IBomMainService bomMainService;

    /**
     * 查询采购任务
     * 
     * @param id 采购任务主键
     * @return 采购任务
     */
    @Override
    public PurchaseTask selectPurchaseTaskById(Long id)
    {
        return purchaseTaskMapper.selectPurchaseTaskById(id);
    }

    /**
     * 查询采购任务列表
     * 
     * @param purchaseTask 采购任务
     * @return 采购任务
     */
    @Override
    public List<PurchaseTask> selectPurchaseTaskList(PurchaseTask purchaseTask)
    {
        if(null != purchaseTask.getStandardOrder() && purchaseTask.getStandardOrder().indexOf(",")!= -1 ) {
            String[] standardOrderArr = purchaseTask.getStandardOrder().split(",");
            List list = new ArrayList();
            for(String standardOrder : standardOrderArr) {
                if(!StringUtils.isEmpty(standardOrder)) {
                    list.add(standardOrder.trim());
                }
            }
            purchaseTask.setMultiStandardOrder(list);
        }
        return purchaseTaskMapper.selectPurchaseTaskList(purchaseTask);
    }

    /**
     * 转换为出库单数据
     * @param ids
     * @return
     */
    @Override
    public WarehouseOutbound convertWarehouseOutbound(Long[] ids, String username) {
        WarehouseOutbound warehouseOutbound = new WarehouseOutbound();
        if(null != ids) {
            List<WarehouseOutboundDetail> warehouseOutboundDetailList = new ArrayList<>();
            warehouseOutbound.setWarehouseOutboundDetailList(warehouseOutboundDetailList);
            PurchaseTask purchaseTask = null;
            Date curDate = new Date();
            for(Long id : ids) {
                purchaseTask = purchaseTaskMapper.selectPurchaseTaskById(id);
                WarehouseOutboundDetail detail = new WarehouseOutboundDetail();
                BeanUtils.copyProperties(purchaseTask, detail, "id", "formStatus");
                BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(purchaseTask.getMaterialId());
                if(null != bomMain) {
                    detail.setInventoryQuantity(bomMain.getInventoryQuantity());
                    detail.setUnit(bomMain.getPurchaseUnit());
                    detail.setOutboundPerson(username);
                    detail.setOutboundDate(curDate);
                }
                detail.setPurchaseTaskId(id);
                warehouseOutboundDetailList.add(detail);
            }
            BeanUtils.copyProperties(purchaseTask, warehouseOutbound, "id", "formStatus");
            warehouseOutbound.setOutboundType("生产领料");
            warehouseOutbound.setWorkCenter(purchaseTask.getWorkCenter());
            warehouseOutbound.setFactory(purchaseTask.getBranchFactory());
            warehouseOutbound.setStandardOrderNumber(purchaseTask.getStandardOrder());
            warehouseOutbound.setWarehouseName("原料1仓");
        }
        return warehouseOutbound;
    }


    /**
     * 完成采购任务下单
     * @param ids
     * @param username
     * @return
     */
    @Transactional
    @Override
    public int completePurchaseTaskOrder(Long[] ids, String username) {
        int rows = 0;
        for(Long id : ids) {
            PurchaseTask purchaseTask = purchaseTaskMapper.selectPurchaseTaskById(id);
            if (null == purchaseTask) {
                throw new ServiceException("未找到采购任务下单, ID:" + id);
            }
            purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_FINISH);
            purchaseTask.setUpdateBy(username);
            purchaseTask.setUpdateTime(new Date());
            rows = purchaseTaskMapper.updatePurchaseTask(purchaseTask);
        }
        return rows;
    }

    /**
     * 根据采购任务单生成采购任务下单
     * @param ids
     * @param username
     * @return
     */
    @Transactional
    @Override
    public int generatePurchaseTaskOrder(Long[] ids, String username) {
        int rows = 0;
        String purchaseTaskNo = assistService.getAndUpdatePurchaseTaskNo();
        Date curDate = new Date();
        for(Long id : ids) {
            PurchaseTask purchaseTask = purchaseTaskMapper.selectPurchaseTaskById(id);
            if(null == purchaseTask) {
                throw new ServiceException("未找到采购任务下单, ID:" + id);
            }
            if(!StringUtils.isEmpty(purchaseTask.getPurchaseTaskNumber())) {
                throw new ServiceException("采购任务单号已存在:" + purchaseTask.getPurchaseTaskNumber());
            }
            if(Constants.PURCHASE_TASK_ALL_OUT.equals(purchaseTask.getTaskStatus()) ){
                throw new ServiceException("不能下发! 标准定单: " + purchaseTask.getStandardOrder() + ",  物料编码: " + purchaseTask.getMaterialCode() + ", 状态为: " + purchaseTask.getTaskStatus()) ;
            }

            PurchaseTaskOrder taskOrder = new PurchaseTaskOrder();
            BeanUtils.copyProperties(purchaseTask, taskOrder, "id", "formStatus");
            BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(purchaseTask.getMaterialId());
            if(null != bomMain) {
                taskOrder.setMaterialType(bomMain.getMaterialType());
            }
            taskOrder.setProductionUnit(bomMain.getProductionUnit());
            taskOrder.setPurchaseTaskId(id);
            taskOrder.setPurchaseTaskNumber(purchaseTaskNo);
            taskOrder.setPurchaseDemand(purchaseTask.getProductionDemandQuantity());
            taskOrder.setCreator(username);
            taskOrder.setCreationTime(curDate);
            taskOrder.setModifier(username);
            taskOrder.setModificationTime(curDate);
            purchaseTaskOrderMapper.insertPurchaseTaskOrder(taskOrder);
            purchaseTask.setPurchaseTaskNumber(purchaseTaskNo);
            purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_GENERATE);
            rows = purchaseTaskMapper.updatePurchaseTask(purchaseTask);
        }
        return rows;
    }

    /**
     * 新增采购任务
     * 
     * @param purchaseTask 采购任务
     * @return 结果
     */
    @Override
    public int insertPurchaseTask(PurchaseTask purchaseTask)
    {

        return purchaseTaskMapper.insertPurchaseTask(purchaseTask);
    }

    /**
     * 修改采购任务
     * 
     * @param purchaseTask 采购任务
     * @return 结果
     */
    @Override
    public int updatePurchaseTask(PurchaseTask purchaseTask)
    {
        return purchaseTaskMapper.updatePurchaseTask(purchaseTask);
    }

    /**
     * 更新表单状态
     * @param  purchaseTask 采购任务
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PurchaseTask purchaseTask, String opt){
        PurchaseTask updatePurchaseTask = new PurchaseTask();
        updatePurchaseTask.setId(purchaseTask.getId());
        updatePurchaseTask.setFormStatus(purchaseTask.getFormStatus());
        updatePurchaseTask.setUpdateBy(purchaseTask.getUpdateBy());
        updatePurchaseTask.setUpdateTime(purchaseTask.getUpdateTime());
        updatePurchaseTask.setApprover(purchaseTask.getApprover());
        updatePurchaseTask.setApprovalDate(purchaseTask.getApprovalDate());
        return purchaseTaskMapper.updatePurchaseTask(updatePurchaseTask);
    }

    /**
     * 修改采购任务
     *
     * @param purchaseTask 采购任务
     * @return 结果
     */
    @Override
    public int updatePurchaseTaskWithoutNullCheck(PurchaseTask purchaseTask)
    {
        return purchaseTaskMapper.updatePurchaseTaskWithoutNullCheck(purchaseTask);
    }


    /**
     * 批量删除采购任务
     * 
     * @param ids 需要删除的采购任务主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deletePurchaseTaskByIds(Long[] ids)
    {
        for (Long id : ids) {
            checkTaskCanBeDeleted(id);
        }
        log.warn("批量删除采购任务, ids: " + Arrays.asList(ids));
        return purchaseTaskMapper.deletePurchaseTaskByIds(ids);
    }

    /**
     * 检查任务是否允许删除
     */
    private void checkTaskCanBeDeleted(Long taskId) {
        int result = purchaseTaskOrderMapper.existsByPurchaseTaskId(taskId);
        if (result > 0) {
            throw new ServiceException("采购任务ID：" + taskId + "已生成下单，无法删除");
        }
    }
    /**
     * 删除采购任务信息
     * 
     * @param id 采购任务主键
     * @return 结果
     */
    @Override
    public int deletePurchaseTaskById(Long id)
    {
        return purchaseTaskMapper.deletePurchaseTaskById(id);
    }
}

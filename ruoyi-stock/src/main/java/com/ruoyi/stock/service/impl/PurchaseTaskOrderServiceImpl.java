package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.PurchaseTask;
import com.ruoyi.stock.mapper.PurchaseTaskMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.PurchaseTaskOrderMapper;
import com.ruoyi.stock.domain.PurchaseTaskOrder;
import com.ruoyi.stock.service.IPurchaseTaskOrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

/**
 * 采购任务下单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-27
 */
@Service
public class PurchaseTaskOrderServiceImpl implements IPurchaseTaskOrderService 
{
    private static final Logger log = LoggerFactory.getLogger(PurchaseTaskOrderServiceImpl.class);

    @Autowired
    private PurchaseTaskOrderMapper purchaseTaskOrderMapper;

    @Autowired
    private PurchaseTaskMapper purchaseTaskMapper;

    /**
     * 查询采购任务下单
     * 
     * @param id 采购任务下单主键
     * @return 采购任务下单
     */
    @Override
    public PurchaseTaskOrder selectPurchaseTaskOrderById(Long id)
    {
        return purchaseTaskOrderMapper.selectPurchaseTaskOrderById(id);
    }

    /**
     * 查询采购任务下单列表
     * 
     * @param purchaseTaskOrder 采购任务下单
     * @return 采购任务下单
     */
    @Override
    public List<PurchaseTaskOrder> selectPurchaseTaskOrderList(PurchaseTaskOrder purchaseTaskOrder)
    {
        if(null != purchaseTaskOrder.getStandardOrder() && purchaseTaskOrder.getStandardOrder().indexOf(",")!= -1 ) {
            String[] standardOrderArr = purchaseTaskOrder.getStandardOrder().split(",");
            List list = new ArrayList();
            for(String standardOrder : standardOrderArr) {
                if(!StringUtils.isEmpty(standardOrder)) {
                    list.add(standardOrder.trim());
                }
            }
            purchaseTaskOrder.setMultiStandardOrder(list);
        }

        return purchaseTaskOrderMapper.selectPurchaseTaskOrderList(purchaseTaskOrder);
    }

    /**
     * 新增采购任务下单
     * 
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    @Override
    public int insertPurchaseTaskOrder(PurchaseTaskOrder purchaseTaskOrder)
    {
        return purchaseTaskOrderMapper.insertPurchaseTaskOrder(purchaseTaskOrder);
    }

    /**
     * 修改采购任务下单
     * 
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    @Override
    public int updatePurchaseTaskOrder(PurchaseTaskOrder purchaseTaskOrder)
    {
        return purchaseTaskOrderMapper.updatePurchaseTaskOrder(purchaseTaskOrder);
    }

    /**
     * 更新表单状态
     * @param  purchaseTaskOrder 采购任务下单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PurchaseTaskOrder purchaseTaskOrder, String opt){
        PurchaseTaskOrder updatePurchaseTaskOrder = new PurchaseTaskOrder();
        updatePurchaseTaskOrder.setId(purchaseTaskOrder.getId());
        updatePurchaseTaskOrder.setFormStatus(purchaseTaskOrder.getFormStatus());
        updatePurchaseTaskOrder.setUpdateBy(purchaseTaskOrder.getUpdateBy());
        updatePurchaseTaskOrder.setUpdateTime(purchaseTaskOrder.getUpdateTime());
        updatePurchaseTaskOrder.setApprover(purchaseTaskOrder.getApprover());
        updatePurchaseTaskOrder.setApprovalDate(purchaseTaskOrder.getApprovalDate());
        return purchaseTaskOrderMapper.updatePurchaseTaskOrder(updatePurchaseTaskOrder);
    }

    /**
     * 修改采购任务下单
     *
     * @param purchaseTaskOrder 采购任务下单
     * @return 结果
     */
    @Override
    public int updatePurchaseTaskOrderWithoutNullCheck(PurchaseTaskOrder purchaseTaskOrder)
    {
        return purchaseTaskOrderMapper.updatePurchaseTaskOrderWithoutNullCheck(purchaseTaskOrder);
    }


    /**
     * 批量删除采购任务下单
     * 
     * @param ids 需要删除的采购任务下单主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deletePurchaseTaskOrderByIds(Long[] ids)
    {
        for (Long id : ids) {
            PurchaseTaskOrder purchaseTaskOrder = purchaseTaskOrderMapper.selectPurchaseTaskOrderById(id);
            if (purchaseTaskOrder != null) {
                PurchaseTask queryPurchaseTask = new PurchaseTask();
                queryPurchaseTask.setPurchaseTaskNumber(purchaseTaskOrder.getPurchaseTaskNumber());
                List<PurchaseTask> purchaseTaskList = purchaseTaskMapper.selectPurchaseTaskList(queryPurchaseTask);
                if(null != purchaseTaskList && purchaseTaskList.size() > 0) {
                    for(PurchaseTask purchaseTask : purchaseTaskList) {
                        if (purchaseTask != null) {
                            if(purchaseTask.getTaskStatus().equals(Constants.PURCHASE_TASK_INIT) ||purchaseTask.getTaskStatus().equals(Constants.PURCHASE_TASK_GENERATE)) {
                                purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_INIT);
                                purchaseTask.setPurchaseTaskNumber(null);
                                purchaseTask.setModificationTime(new Date());
                                purchaseTaskMapper.updatePurchaseTaskWithoutNullCheck(purchaseTask);
                            }else {
                                throw new ServiceException("采购任务单号:" + purchaseTask.getPurchaseTaskNumber() + ",  状态为: " + purchaseTask.getTaskStatus() + ", 不允许删除");
                            }
                        }
                    }
                }
            }
        }
        int rows = purchaseTaskOrderMapper.deletePurchaseTaskOrderByIds(ids);
        return rows;
    }


    @Transactional
    @Override
    public int mergePurchaseTaskOrder(Long[] purchaseTaskIds, Long[] purchaseTaskOrderIds, String username) {
        int result = 0;
        List<PurchaseTask> purchaseTaskList = purchaseTaskMapper.selectPurchaseTaskListByIds(purchaseTaskIds);
        List<PurchaseTaskOrder> purchaseTaskOrderList = purchaseTaskOrderMapper.selectPurchaseTaskOrderListByIds(purchaseTaskOrderIds);
        Date curDate = new Date();
        for(PurchaseTaskOrder purchaseTaskOrder : purchaseTaskOrderList) {
            List<PurchaseTask> mergePurchaseTaskList = getPurchaseTaskByMaterialCode(purchaseTaskOrder.getMaterialCode(), purchaseTaskList);
            if(null != mergePurchaseTaskList && mergePurchaseTaskList.size() > 0) {
                for(PurchaseTask purchaseTask : mergePurchaseTaskList) {
                    if(!StringUtils.isEmpty(purchaseTask.getPurchaseTaskNumber())) {
                        throw new ServiceException("采购任务已经生成采购任务单号:" + purchaseTask.getPurchaseTaskNumber());
                    }
                    if(null != purchaseTask) {
                        purchaseTaskOrder.setProductionDemandQuantity(null2Zero(purchaseTaskOrder.getProductionDemandQuantity()).add(null2Zero(purchaseTask.getProductionDemandQuantity())));
                        purchaseTaskOrder.setPurchaseDemand(null2Zero(purchaseTaskOrder.getPurchaseDemand()).add(null2Zero(purchaseTask.getProductionDemandQuantity())));
                        purchaseTaskOrder.setOriginalDemandQuantity(null2Zero(purchaseTaskOrder.getOriginalDemandQuantity()).add(null2Zero(purchaseTask.getOriginalDemandQuantity())));
                        purchaseTaskOrder.setModifier(username);
                        purchaseTaskOrder.setModificationTime(new Date());
                        // 更新采购下单任务
                        result = purchaseTaskOrderMapper.updatePurchaseTaskOrder(purchaseTaskOrder);
                    }
                    // 返写采购任务单号
                    purchaseTask.setPurchaseTaskNumber(purchaseTaskOrder.getPurchaseTaskNumber());
                    purchaseTask.setIsCombined("Y");
                    purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_GENERATE);
                    purchaseTask.setModifier(username);
                    purchaseTask.setModificationTime(curDate);
                    purchaseTaskMapper.updatePurchaseTask(purchaseTask);
                }
            }else {
               throw new ServiceException("未找到匹配的采购任务, 物料编号: " + purchaseTaskOrder.getMaterialCode());
            }

        }

        return result;
    }


    private BigDecimal null2Zero(BigDecimal value) {
        if(null == value) {
            return BigDecimal.ZERO;
        }
        return value;
    }

    public List<PurchaseTask> getPurchaseTaskByMaterialCode(String materialCode, List<PurchaseTask> purchaseTaskList) {
        List<PurchaseTask> results = new ArrayList<>();
        for (PurchaseTask purchaseTask : purchaseTaskList) {
            if(purchaseTask.getMaterialCode().equals(materialCode)) {
                results.add(purchaseTask);
            }
        }
        return results;
    }

    /**
     * 删除采购任务下单信息
     * 
     * @param id 采购任务下单主键
     * @return 结果
     */
    @Override
    public int deletePurchaseTaskOrderById(Long id)
    {
        return purchaseTaskOrderMapper.deletePurchaseTaskOrderById(id);
    }
}

package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 采购订单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
@Service
public class PurchaseOrdersServiceImpl implements IPurchaseOrdersService 
{
    private static final Logger log = LoggerFactory.getLogger(PurchaseOrdersServiceImpl.class);

    @Autowired
    private PurchaseOrdersMapper purchaseOrdersMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private PurchaseTaskOrderMapper purchaseTaskOrderMapper;

    @Autowired
    private IPurchaseTaskService purchaseTaskService;

    @Autowired
    private IPurchaseTaskOrderService purchaseTaskOrderService;

    @Autowired
    private IPurchasePriceMaintenanceService purchasePriceMaintenanceService;

    @Autowired
    private PurchasePriceMaintenanceMapper purchasePriceMaintenanceMapper;

    @Autowired
    private ProductionPlanManagementMapper productionPlanManagementMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private ISalesMainService salesMainService;

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    @Autowired
    private CommonUnitConversionMapper commonUnitConversionMapper;

    private List<CommonUnitConversion> commonUnitConversions;


    /**
     * 查询采购订单
     * 
     * @param id 采购订单主键
     * @return 采购订单
     */
    @Override
    public PurchaseOrders selectPurchaseOrdersById(Long id)
    {
        PurchaseOrders purchaseOrders =  purchaseOrdersMapper.selectPurchaseOrdersById(id);
        if(null != purchaseOrders && null != purchaseOrders.getSalesMainId()) {
            SalesMain salesMain = salesMainService.selectSalesMainById(purchaseOrders.getSalesMainId());
            if(null != salesMain) {
                purchaseOrders.setCurrency(salesMain.getCurrency());
            }
        }
        return purchaseOrders;
    }

    /**
     * 查询采购订单 (用于打印)
     *
     * @param id 采购订单主键
     * @return 采购订单
     */
    @Override
    public PurchaseOrders selectPurchaseOrdersByIdPrint(Long id, String source)
    {
        PurchaseOrders purchaseOrders =  purchaseOrdersMapper.selectPurchaseOrdersById(id);
        if(null != purchaseOrders && null != purchaseOrders.getSalesMainId()) {
            SalesMain salesMain = salesMainService.selectSalesMainById(purchaseOrders.getSalesMainId());
            if(null != salesMain) {
                purchaseOrders.setCurrency(salesMain.getCurrency());
            }
            List<PurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrders.getPurchaseOrderDetailsList();
            if(null != purchaseOrderDetailsList && purchaseOrderDetailsList.size() > 0) {
                Long sequence = 1l;
                commonUnitConversions = commonUnitConversionMapper.selectCommonUnitConversionList(new CommonUnitConversion());
                for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                    orderDetails.setSequence(sequence++);
                    if("purchaseIronPrint".equals(source)) {
                        UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialId(orderDetails.getMaterialId());
                        if(null != unitConversion) {
                            orderDetails.setWeightUnitQuantity(orderDetails.getPurchaseQuantity().divide(unitConversion.getBaseQuantity(), 2, RoundingMode.HALF_UP));
                        }else {
                            BigDecimal commonUnit = getConvertUnit("PC", orderDetails.getUnit());
                            if(null != commonUnit) {
                                orderDetails.setWeightUnitQuantity(orderDetails.getPurchaseQuantity().multiply(commonUnit).setScale(2, RoundingMode.HALF_UP));
                            }
                        }
                    }
                }

            }

        }
        return purchaseOrders;
    }

    /**
     * 获取普通单位转换率
     * @param unit
     * @return
     */
    public BigDecimal getConvertUnit(String unit, String dest) {
        if(null == unit || dest == null || unit.equals(dest)) {
            return new BigDecimal(1);
        }
        for(CommonUnitConversion unitConversion: commonUnitConversions) {
            if(unit.equals(unitConversion.getMainUnitDescription()) && dest.equals(unitConversion.getConversionUnitDescription())) {
                return unitConversion.getConversionRate();
            }
        }
        return new BigDecimal(1);
    }


    /**
     * 采购任务下单生成采购订单
     * @param ids
     * @param username
     * @return
     */
    @Override
    public PurchaseOrders convertPurchaseOrders(Long[] ids, String username)
    {
        PurchaseOrders purchaseOrders = new PurchaseOrders();
        if(null != ids) {
            List<PurchaseOrderDetails> purchaseOrderDetailsList  = new ArrayList<>();
            Date curDate = new Date();
            PurchaseTaskOrder purchaseTaskOrder = null;
            // 总的已采购需求数
            BigDecimal totalDemandQuantity = BigDecimal.ZERO;
            // 总的已入库数量
            BigDecimal totalReceivedQuantity = BigDecimal.ZERO;
            String standardOrder = "";
            BigDecimal remainingToReceiveQuantity = BigDecimal.ZERO;
            for(Long id : ids) {
                purchaseTaskOrder = purchaseTaskOrderMapper.selectPurchaseTaskOrderById(id);
                PurchaseOrderDetails existDetail = null;
                for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                    if(purchaseTaskOrder.getMaterialCode().equals(orderDetails.getMaterialCode())) {
                        existDetail = orderDetails;
                        break;
                    }
                }
                if(!standardOrder.contains(purchaseTaskOrder.getStandardOrder())) {
                    standardOrder += purchaseTaskOrder.getStandardOrder() + ",";
                }
                PurchaseOrderDetails detail = new PurchaseOrderDetails();
                BeanUtils.copyProperties(purchaseTaskOrder, detail, "id", "formStatus");
                detail.setPurchaseTaskId(purchaseTaskOrder.getPurchaseTaskId());
                detail.setPurchaseTaskNumber(purchaseTaskOrder.getPurchaseTaskNumber());
                detail.setStandardOrderNumber(purchaseTaskOrder.getStandardOrder());
                detail.setPurchaseTaskOerderId(id);
                BomMain bomMain = bomMainService.selectBomMainByCodeNoDetails(detail.getMaterialCode());
                if(null != bomMain) {
                    detail.setUnit(bomMain.getPurchaseUnit());
                }
                // 采购需求数
                detail.setPurchaseDemand(DecimalUtil.null2Zero(purchaseTaskOrder.getPurchaseDemand()));
                // 采购数量
                detail.setPurchaseQuantity(detail.getPurchaseDemand());
                if(null == purchaseTaskOrder.getPurchaseDemand()) {
                    detail.setPurchaseDemand(DecimalUtil.null2Zero(purchaseTaskOrder.getProductionDemandQuantity()));
                }
                // 已采购需求数
                detail.setTotalPurchasedDemand(DecimalUtil.null2Zero(purchaseTaskOrder.getPurchasedDemand()));
                totalDemandQuantity = totalDemandQuantity.add(DecimalUtil.null2Zero(purchaseTaskOrder.getPurchasedDemand()));
                // 已入库数
                detail.setTotalReceivedQuantity(DecimalUtil.null2Zero(purchaseTaskOrder.getReceivedQuantity()));
                // 未入库数 = 采购需求数 - 已入库数
                detail.setRemainingToReceiveQuantity(DecimalUtil.null2Zero(detail.getPurchaseDemand()).subtract(DecimalUtil.null2Zero(detail.getTotalReceivedQuantity())));
                remainingToReceiveQuantity = remainingToReceiveQuantity.add(detail.getRemainingToReceiveQuantity());
//                totalReceivedQuantity = totalReceivedQuantity.add(DecimalUtil.null2Zero(purchaseTaskOrder.getReceivedQuantity()));
                totalReceivedQuantity = totalReceivedQuantity.add(DecimalUtil.null2Zero(detail.getTotalReceivedQuantity()));
                if(null != existDetail) {
                    existDetail.setPurchaseQuantity(existDetail.getPurchaseQuantity().add(detail.getPurchaseQuantity()));
                    // 合并已采购需求数
                    existDetail.setPurchaseDemand(existDetail.getPurchaseDemand().add(detail.getPurchaseDemand()));
                    // 合并已采购需求数
                    existDetail.setTotalPurchasedDemand(existDetail.getTotalPurchasedDemand().add(detail.getTotalPurchasedDemand()));
                    // 合并已入库数
                    existDetail.setTotalReceivedQuantity(existDetail.getTotalReceivedQuantity().add(detail.getTotalReceivedQuantity()));
                    // 合并未入库数
                    existDetail.setRemainingToReceiveQuantity(existDetail.getRemainingToReceiveQuantity().add(detail.getRemainingToReceiveQuantity()));
                }else {
                    purchaseOrderDetailsList.add(detail);
                }

            }

            // 合并订单明细(相同的物料编码做合并), 不做合并, 采购任务可以手工合并
//            purchaseOrders.setPurchaseOrderDetailsList(mergePurchaseOrderDetailsList(purchaseOrderDetailsList));
            purchaseOrders.setPurchaseOrderDetailsList(purchaseOrderDetailsList);

            BeanUtils.copyProperties(purchaseTaskOrder, purchaseOrders, "id", "formStatus");
            purchaseOrders.setPurchaseType("材料采购");
//            purchaseOrders.setTotalPurchaseAmount();
            purchaseOrders.setStandardOrderNumber(standardOrder.replaceAll(",$", ""));
            purchaseOrders.setPurchaseTaskId(purchaseTaskOrder.getPurchaseTaskId());
            purchaseOrders.setPurchaseTaskOerderId(purchaseTaskOrder.getId());
            purchaseOrders.setOrderDate(curDate);
            ProductionPlanManagement planManagement = productionPlanManagementMapper.selectProductionPlanManagementById(purchaseTaskOrder.getProductionPlanId());
            if(null != planManagement) {
                purchaseOrders.setContractNumber(planManagement.getContractNumber());
                purchaseOrders.setSalesDetailId(planManagement.getSalesDetailId());
                purchaseOrders.setSalesMainId(planManagement.getSalesContractId());
            }

            // 计算总的已采购数
            purchaseOrders.setTotalPurchasedQuantity(totalDemandQuantity);
            // 总的未采购数 = 总的采购需求数 - 总的已采购数
            purchaseOrders.setRemainingToPurchaseQuantity(DecimalUtil.null2Zero(purchaseOrders.getTotalPurchaseDemand()).subtract(totalDemandQuantity));
            // 计算总的已入库数
            purchaseOrders.setTotalReceivedQuantity(totalReceivedQuantity);
            // 计算总的未入库数 =  总的采购需求数 - 总的已入库数
            purchaseOrders.setRemainingToReceiveQuantity(remainingToReceiveQuantity);

        }
        return purchaseOrders;
    }

    /**
     *  合并采购明细数据
     * @param purchaseOrderDetailsList
     * @return
     */
    private List<PurchaseOrderDetails> mergePurchaseOrderDetailsList(List<PurchaseOrderDetails> purchaseOrderDetailsList) {
        List<PurchaseOrderDetails> mergeList = new ArrayList<>();
        for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
            boolean isExist = false;
            for(PurchaseOrderDetails mergeOrderDetails : mergeList) {
                if(mergeOrderDetails.getMaterialCode().equals(orderDetails.getMaterialCode())) {
                    isExist = true;
                    // 合并已采购需求数
                    mergeOrderDetails.setTotalPurchasedDemand(DecimalUtil.null2Zero(mergeOrderDetails.getTotalPurchasedDemand()).add(DecimalUtil.null2Zero(orderDetails.getTotalPurchasedDemand())));
                    // 合并已入库数
                    mergeOrderDetails.setTotalReceivedQuantity(DecimalUtil.null2Zero(mergeOrderDetails.getTotalReceivedQuantity()).add(DecimalUtil.null2Zero(orderDetails.getTotalReceivedQuantity())));
                    // 合并未入库数
                    mergeOrderDetails.setRemainingToReceiveQuantity(DecimalUtil.null2Zero(mergeOrderDetails.getRemainingToReceiveQuantity()).add(DecimalUtil.null2Zero(orderDetails.getRemainingToReceiveQuantity())));

                }
            }
            // 不存在重复的, 新增
            if(!isExist) {
                mergeList.add(orderDetails);
            }
        }

        return mergeList;
    }

    /**
     * 计算已采购数
     * @param purchaseTaskOrder
     * @param purchaseOrders
     */
    private void computeTotalPurchasedQuantity(PurchaseTaskOrder purchaseTaskOrder, PurchaseOrders purchaseOrders) {
        PurchaseOrders queryPurchaseOrders = new PurchaseOrders();
        queryPurchaseOrders.setPurchaseTaskOerderId(purchaseTaskOrder.getId());
        List<PurchaseOrders> matchPurchaseOrders = purchaseOrdersMapper.selectPurchaseOrdersList(queryPurchaseOrders);
        BigDecimal totalPurchasedQuantity = BigDecimal.ZERO;
        if(null != matchPurchaseOrders && matchPurchaseOrders.size() > 0) {
            for(PurchaseOrders purchaseOrder : matchPurchaseOrders) {
                totalPurchasedQuantity.add(purchaseOrder.getTotalPurchasedQuantity());
            }
        }
        purchaseOrders.setTotalPurchasedQuantity(totalPurchasedQuantity);
        purchaseOrders.setRemainingToPurchaseQuantity(DecimalUtil.null2Zero(purchaseOrders.getTotalPurchaseDemand()).subtract(totalPurchasedQuantity));
    }


    /**
     * 查询采购订单列表
     * 
     * @param purchaseOrders 采购订单
     * @return 采购订单
     */
    @Override
    public List<PurchaseOrders> selectPurchaseOrdersList(PurchaseOrders purchaseOrders)
    {
        return purchaseOrdersMapper.selectPurchaseOrdersList(purchaseOrders);
    }

    /**
     * 新增采购订单
     * 
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPurchaseOrders(PurchaseOrders purchaseOrders)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(purchaseOrders.getFormStatus()) && StringUtils.isEmpty(purchaseOrders.getPurchaseOrderNumber())) {
            purchaseOrders.setPurchaseOrderNumber(assistService.getAndUpdatePurchaseNo());
            // 返写采购订单号
            if(null != purchaseOrders.getPurchaseTaskOerderId()) {
                PurchaseTaskOrder purchaseTaskOrder = purchaseTaskOrderService.selectPurchaseTaskOrderById(purchaseOrders.getPurchaseTaskOerderId());
                purchaseTaskOrder.setPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
                purchaseTaskOrderService.updatePurchaseTaskOrder(purchaseTaskOrder);
            }
        }
        int rows = purchaseOrdersMapper.insertPurchaseOrders(purchaseOrders);
        insertPurchaseOrderDetails(purchaseOrders);
        return rows;
    }

    /**
     * 修改采购订单
     * 
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchaseOrders(PurchaseOrders purchaseOrders)
    {
        purchaseOrdersMapper.deletePurchaseOrderDetailsByPurchaseOrdersId(purchaseOrders.getId());
        insertPurchaseOrderDetails(purchaseOrders);
        return purchaseOrdersMapper.updatePurchaseOrders(purchaseOrders);
    }

    /**
     * 更新表单状态
     * @param  purchaseOrders 采购订单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PurchaseOrders purchaseOrders, String opt){
        PurchaseOrders updatePurchaseOrders = new PurchaseOrders();
        updatePurchaseOrders.setId(purchaseOrders.getId());
        updatePurchaseOrders.setFormStatus(purchaseOrders.getFormStatus());
        updatePurchaseOrders.setUpdateBy(purchaseOrders.getUpdateBy());
        updatePurchaseOrders.setUpdateTime(purchaseOrders.getUpdateTime());
        updatePurchaseOrders.setApprover(purchaseOrders.getApprover());
        updatePurchaseOrders.setApprovalDate(purchaseOrders.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(purchaseOrders.getFormStatus()) && StringUtils.isEmpty(purchaseOrders.getPurchaseOrderNumber())) {
            purchaseOrders.setPurchaseOrderNumber(assistService.getAndUpdatePurchaseNo());
        }
        return purchaseOrdersMapper.updatePurchaseOrders(updatePurchaseOrders);
    }

    @Override
    @Transactional
    public int approve(PurchaseOrders purchaseOrders, String opt) {

        // 更新表单状态
        int result = 0;
        if("Y".equalsIgnoreCase(opt)) {
            purchaseOrders.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            purchaseOrders.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        result = updateFormStatus(purchaseOrders, opt);

        // 采购总数量 + 已采购数 不能大于 采购总需求数
        if(purchaseOrders.getTotalPurchaseQuantity().add(DecimalUtil.null2Zero(purchaseOrders.getTotalPurchasedQuantity())).compareTo(purchaseOrders.getTotalPurchaseDemand()) > 0) {
            throw new ServiceException("采购订单总采购数量不能大于总采购需求数量!");
        }

        // 返写采购生产任务的采购订单号和已采购数量
        List<PurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrders.getPurchaseOrderDetailsList();
        if(null != purchaseOrderDetailsList && purchaseOrderDetailsList.size() > 0) {
            for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                PurchaseTaskOrder purchaseTaskOrder = purchaseTaskOrderMapper.selectPurchaseTaskOrderById(orderDetails.getPurchaseTaskOerderId());
                if(null != purchaseTaskOrder) {
                    PurchaseTask purchaseTask = purchaseTaskService.selectPurchaseTaskById(orderDetails.getPurchaseTaskId());
                    if(null == purchaseTask) {
                        throw new ServiceException("采购任务不存在, 采购任务ID:" + orderDetails.getPurchaseTaskId());
                    }
                    purchaseTaskOrder.setPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
                    if("Y".equalsIgnoreCase(opt)) {
                        purchaseTaskOrder.setPurchasedDemand(DecimalUtil.null2Zero(purchaseTaskOrder.getPurchasedDemand()).add(DecimalUtil.null2Zero(orderDetails.getPurchaseQuantity())));
                        purchaseTask.setPurchasedDemand(DecimalUtil.null2Zero(purchaseTask.getPurchasedDemand()).add(DecimalUtil.null2Zero(orderDetails.getPurchaseQuantity())));
                    }else {
                        purchaseTaskOrder.setPurchasedDemand(DecimalUtil.null2Zero(purchaseTaskOrder.getPurchasedDemand()).subtract(DecimalUtil.null2Zero(orderDetails.getPurchaseQuantity())));
                        purchaseTaskOrder.setPurchasedDemand(DecimalUtil.minus2Zero(purchaseTaskOrder.getPurchasedDemand()));

                        purchaseTask.setPurchasedDemand(DecimalUtil.null2Zero(purchaseTask.getPurchasedDemand()).subtract(DecimalUtil.null2Zero(orderDetails.getPurchaseQuantity())));
                        purchaseTask.setPurchasedDemand(DecimalUtil.minus2Zero(purchaseTask.getPurchasedDemand()));
                    }
                    purchaseTaskOrder.setNonPurchasedDemand(DecimalUtil.null2Zero(purchaseTaskOrder.getPurchaseDemand()).subtract(purchaseTaskOrder.getPurchasedDemand()));
                    purchaseTaskOrderMapper.updatePurchaseTaskOrder(purchaseTaskOrder);

                    // 采购任务的状态
                    purchaseTask.setPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
                    if(DecimalUtil.null2Zero(purchaseTask.getPurchasedDemand()).equals(DecimalUtil.null2Zero(purchaseTask.getProductionDemandQuantity()))){
                        purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_FINISH);
                    }else {
                        purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_PART);
                    }
                    purchaseTaskService.updatePurchaseTask(purchaseTask);
                }
            }
        }

        return result;
    }

    /**
     * 修改采购订单
     *
     * @param purchaseOrders 采购订单
     * @return 结果
     */
        @Transactional
    @Override
    public int updatePurchaseOrdersWithoutNullCheck(PurchaseOrders purchaseOrders)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(purchaseOrders.getFormStatus()) && StringUtils.isEmpty(purchaseOrders.getPurchaseOrderNumber())) {
            purchaseOrders.setPurchaseOrderNumber(assistService.getAndUpdatePurchaseNo());
        }
        purchaseOrdersMapper.deletePurchaseOrderDetailsByPurchaseOrdersId(purchaseOrders.getId());
        insertPurchaseOrderDetails(purchaseOrders);
        return purchaseOrdersMapper.updatePurchaseOrdersWithoutNullCheck(purchaseOrders);
    }


    /**
     * 批量删除采购订单
     * 
     * @param ids 需要删除的采购订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseOrdersByIds(Long[] ids)
    {
        purchaseOrdersMapper.deletePurchaseOrderDetailsByPurchaseOrdersIds(ids);
        return purchaseOrdersMapper.deletePurchaseOrdersByIds(ids);
    }

    /**
     * 删除采购订单信息
     * 
     * @param id 采购订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseOrdersById(Long id)
    {
        purchaseOrdersMapper.deletePurchaseOrderDetailsByPurchaseOrdersId(id);
        return purchaseOrdersMapper.deletePurchaseOrdersById(id);
    }

    /**
     * 新增采购订单明细信息
     * 
     * @param purchaseOrders 采购订单对象
     */
    public void insertPurchaseOrderDetails(PurchaseOrders purchaseOrders)
    {
        List<PurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrders.getPurchaseOrderDetailsList();
        Long id = purchaseOrders.getId();
        if (StringUtils.isNotNull(purchaseOrderDetailsList))
        {
            List<PurchaseOrderDetails> list = new ArrayList<PurchaseOrderDetails>();
            for (PurchaseOrderDetails purchaseOrderDetails : purchaseOrderDetailsList)
            {
                purchaseOrderDetails.setPurchaseOrdersId(id);
                purchaseOrderDetails.setSupplierCode(purchaseOrders.getSupplierCode());
                purchaseOrderDetails.setSupplierName(purchaseOrders.getSupplierName());
                purchaseOrderDetails.setFormStatus(purchaseOrders.getFormStatus());
                purchaseOrderDetails.setModifier(purchaseOrders.getModifier());
                purchaseOrderDetails.setModificationTime(purchaseOrders.getModificationTime());
                purchaseOrderDetails.setCreator(purchaseOrders.getCreator());
                purchaseOrderDetails.setCreationTime(purchaseOrders.getCreationTime());
                list.add(purchaseOrderDetails);
            }
            if (list.size() > 0)
            {
                purchaseOrdersMapper.batchPurchaseOrderDetails(list);
            }
        }
    }
}

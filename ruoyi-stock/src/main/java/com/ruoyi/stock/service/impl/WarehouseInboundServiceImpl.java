package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 入库Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-18
 */
@Service
public class WarehouseInboundServiceImpl implements IWarehouseInboundService 
{
    private static final Logger log = LoggerFactory.getLogger(WarehouseInboundServiceImpl.class);

    @Autowired
    private WarehouseInboundMapper warehouseInboundMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IOutsourcingProcessingOrdersService outsourcingProcessingOrdersService;

    @Autowired
    private WarehouseConfigurationMapper warehouseConfigurationMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private InventoryManagementMapper inventoryManagementMapper;

    @Autowired
    private PurchaseOrdersMapper purchaseOrdersMapper;

    @Autowired
    private PurchaseTaskOrderMapper purchaseTaskOrderMapper;

    @Autowired
    private PurchaseTaskMapper purchaseTaskMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private IPurchaseOrdersService purchaseOrdersService;

    @Autowired
    private ISalesDetailService salesDetailService;

    @Autowired
    private IUnitConversionService unitConversionService;

    @Autowired
    private SupplierInfoMapper supplierInfoMapper;

    /**
     * 计算采购数量总和
     * @param warehouseInbound 入库单
     */
    private void calculateTotalPurchaseQuantity(WarehouseInbound warehouseInbound) {
        if (warehouseInbound != null && warehouseInbound.getWarehouseInboundDetailList() != null) {
            BigDecimal totalPurchaseQuantity = BigDecimal.ZERO;

            for (WarehouseInboundDetail detail : warehouseInbound.getWarehouseInboundDetailList()) {
                totalPurchaseQuantity = totalPurchaseQuantity.add(DecimalUtil.null2Zero(detail.getPurchaseQuantity()));
            }

            warehouseInbound.setPurchaseQuantity(DecimalUtil.decimal2Long(totalPurchaseQuantity));
        }
    }


    /**
     * 查询入库
     *
     * @param id     入库主键
     * @param source
     * @return 入库
     */
    @Override
    public WarehouseInbound selectWarehouseInboundById(Long id, String source)
    {
        if("form".equalsIgnoreCase(source) || "approve".equalsIgnoreCase(source)) {
            WarehouseInbound warehouseInbound = warehouseInboundMapper.selectWarehouseInboundById(id);
            if(null == warehouseInbound) {
                throw new ServiceException("入库单不存在");
            }
            return warehouseInbound;
        }else if("inbound".equals(source)) {
            WarehouseInbound warehouseInbound = warehouseInboundMapper.selectWarehouseInboundById(id);
            if(null == warehouseInbound) {
                throw new ServiceException("入库单不存在");
            }
            if(null != warehouseInbound.getWarehouseInboundDetailList() && warehouseInbound.getWarehouseInboundDetailList().size() > 0) {
                long sequence = 1L;
                for(WarehouseInboundDetail detail: warehouseInbound.getWarehouseInboundDetailList()) {
                    detail.setSequence(sequence++);
                }
             }
            SupplierInfo supplierInfo = supplierInfoMapper.selectSupplierInfoByCode(warehouseInbound.getSupplierCode());
            if(null != supplierInfo) {
                warehouseInbound.setSupplierTelephone(supplierInfo.getContactPhone());
            }

            // 设置单价与金额
            PurchaseOrders purchaseOrders = purchaseOrdersMapper.selectPurchaseOrdersById(warehouseInbound.getPurchaseOrderId());
            if(null != purchaseOrders) {
                BigDecimal totalAmount = BigDecimal.ZERO;
                if(null != purchaseOrders.getPurchaseOrderDetailsList() && purchaseOrders.getPurchaseOrderDetailsList().size() > 0) {
                    for(PurchaseOrderDetails purchaseOrderDetail: purchaseOrders.getPurchaseOrderDetailsList()) {
                        for(WarehouseInboundDetail detail: warehouseInbound.getWarehouseInboundDetailList()) {
                            if(purchaseOrderDetail.getMaterialId().equals(detail.getMaterialId())) {
                                detail.setUnitPrice(purchaseOrderDetail.getPurchaseUnitPrice());
                                detail.setAmount(DecimalUtil.null2Zero(purchaseOrderDetail.getPurchaseUnitPrice()).multiply(
                                        DecimalUtil.null2Zero(detail.getCurrentInboundQuantity())));
                                totalAmount = totalAmount.add(detail.getAmount());
                                break;
                            }
                        }
                    }
                }
                warehouseInbound.setTotalAmount(totalAmount);
            }

            return warehouseInbound;
        } else if("purchase".equalsIgnoreCase(source)) {
            // 采购订单生成的入库管理单
            PurchaseOrders purchaseOrders = purchaseOrdersService.selectPurchaseOrdersById(id);
            if(null == purchaseOrders) {
                throw new ServiceException("未找到采购订单数据.");
            }
            Date curDate = new Date();
            WarehouseInbound warehouseInbound = new WarehouseInbound();
            BeanUtils.copyProperties(purchaseOrders, warehouseInbound, "id");
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_INIT);
            warehouseInbound.setInboundType("采购入库");
            warehouseInbound.setPurchaseOrderId(purchaseOrders.getId());
            warehouseInbound.setPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
            warehouseInbound.setSupplierCode(purchaseOrders.getSupplierCode());
            warehouseInbound.setSupplierName(purchaseOrders.getSupplierName());
            warehouseInbound.setTotalQuantity(DecimalUtil.null2Zero(purchaseOrders.getTotalPurchaseQuantity()));
            SalesDetail salesDetail = salesDetailService.selectSalesDetailById(purchaseOrders.getSalesDetailId());
            if(null != salesDetail) {
                warehouseInbound.setFactory(salesDetail.getFactory());
            }
            warehouseInbound.setDocumentDate(curDate);
            warehouseInbound.setUseProductionUnitForInbound("否");
            warehouseInbound.setCreator(purchaseOrders.getModifier());
            warehouseInbound.setCreationTime(curDate);
            warehouseInbound.setModifier(purchaseOrders.getModifier());
            warehouseInbound.setModificationTime(curDate);
            warehouseInbound.setInboundDate(curDate);
            warehouseInbound.setInboundPerson(purchaseOrders.getModifier());

            List<PurchaseOrderDetails>  ordersDetailsList = purchaseOrders.getPurchaseOrderDetailsList();
            if(null != ordersDetailsList && ordersDetailsList.size() > 0) {
                List<WarehouseInboundDetail> warehouseInboundDetailList = new ArrayList<>();
                warehouseInbound.setWarehouseInboundDetailList(warehouseInboundDetailList);
                for(PurchaseOrderDetails ordersDetails : ordersDetailsList) {
                    WarehouseInboundDetail inboundDetail = new WarehouseInboundDetail();
                    BeanUtils.copyProperties(ordersDetails, inboundDetail, "id");
                    inboundDetail.setPurchaseQuantity(DecimalUtil.null2Zero(ordersDetails.getPurchaseQuantity()));
                    inboundDetail.setDeliveryDate(ordersDetails.getDeliveryDate());
                    inboundDetail.setEntryDate(curDate);
                    inboundDetail.setEntryPerson(purchaseOrders.getModifier());
                    inboundDetail.setRemarks(ordersDetails.getRemarks());
                    UnitConversion unitConversion = unitConversionService.selectUnitConversionByMaterialId(ordersDetails.getMaterialId());
                    if(null != unitConversion) {
                        inboundDetail.setConversionQuantity(DecimalUtil.null2Zero(unitConversion.getBaseQuantity()));
                        inboundDetail.setConversionUnit(unitConversion.getBasicUnit());
                        inboundDetail.setConversionDescription(unitConversion.getRemark());
                    }
                    warehouseInboundDetailList.add(inboundDetail);
                }
            }
            return warehouseInbound;

        }else {
            // 委外单生成的入库单
            OutsourcingProcessingOrders outsourcingProcessingOrders = outsourcingProcessingOrdersService.selectOutsourcingProcessingOrdersById(id);
            if(null == outsourcingProcessingOrders) {
                throw new ServiceException("未找到委外单.");
            }
            Date curDate = new Date();
            WarehouseInbound warehouseInbound = new WarehouseInbound();
            BeanUtils.copyProperties(outsourcingProcessingOrders, warehouseInbound, "id");
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_INIT);
            warehouseInbound.setInboundType("生产入库");
            warehouseInbound.setPurchaseOrderId(outsourcingProcessingOrders.getId());
            warehouseInbound.setPurchaseOrderNumber(outsourcingProcessingOrders.getOutsourcingOrderNumber());
            warehouseInbound.setSupplierCode(outsourcingProcessingOrders.getSupplierCode());
            warehouseInbound.setSupplierName(outsourcingProcessingOrders.getSupplierName());
            warehouseInbound.setTotalQuantity(outsourcingProcessingOrders.getProcessingQuantity() == null ? BigDecimal.ZERO: outsourcingProcessingOrders.getProcessingQuantity());
            warehouseInbound.setFactory(outsourcingProcessingOrders.getFactory());
            warehouseInbound.setWorkCenter(outsourcingProcessingOrders.getWorkCenter());
            warehouseInbound.setDocumentDate(curDate);
            warehouseInbound.setUseProductionUnitForInbound("否");
            warehouseInbound.setWarehouse("原料1仓");
            warehouseInbound.setCreator(outsourcingProcessingOrders.getModifier());
            warehouseInbound.setCreationTime(curDate);
            warehouseInbound.setModifier(outsourcingProcessingOrders.getModifier());
            warehouseInbound.setModificationTime(curDate);
            warehouseInbound.setInboundDate(curDate);
            warehouseInbound.setInboundPerson(outsourcingProcessingOrders.getModifier());


            WarehouseInboundDetail inboundDetail = new WarehouseInboundDetail();
            BeanUtils.copyProperties(outsourcingProcessingOrders, inboundDetail, "id");
            inboundDetail.setPurchaseQuantity(DecimalUtil.null2Zero(outsourcingProcessingOrders.getProcessingQuantity()));
            inboundDetail.setDeliveryDate(outsourcingProcessingOrders.getDeliveryDate());
            inboundDetail.setEntryDate(curDate);
            inboundDetail.setEntryPerson(outsourcingProcessingOrders.getModifier());
            inboundDetail.setPurchaseRemarks(outsourcingProcessingOrders.getRemarks());
            UnitConversion unitConversion = unitConversionService.selectUnitConversionByMaterialId(outsourcingProcessingOrders.getMaterialId());
            if(null != unitConversion) {
                inboundDetail.setConversionQuantity(DecimalUtil.null2Zero(unitConversion.getBaseQuantity()));
                inboundDetail.setConversionUnit(unitConversion.getConversionUnit());
                inboundDetail.setConversionDescription(unitConversion.getRemark());
            }
            List<WarehouseInboundDetail> warehouseInboundDetailList = new ArrayList<>();
            warehouseInboundDetailList.add(inboundDetail);
            warehouseInbound.setWarehouseInboundDetailList(warehouseInboundDetailList);

            /* 暂注释, 委外生产主表记录生成一条记录即可
            List<OutsourcingProcessingOrdersDetails>  ordersDetailsList = outsourcingProcessingOrders.getOutsourcingProcessingOrdersDetailsList();
            if(null != ordersDetailsList && ordersDetailsList.size() > 0) {
                List<WarehouseInboundDetail> warehouseInboundDetailList = new ArrayList<>();
                warehouseInbound.setWarehouseInboundDetailList(warehouseInboundDetailList);
                for(OutsourcingProcessingOrdersDetails ordersDetails : ordersDetailsList) {
                    WarehouseInboundDetail inboundDetail = new WarehouseInboundDetail();
                    BeanUtils.copyProperties(ordersDetails, inboundDetail, "id");
                    inboundDetail.setPurchaseQuantity(ordersDetails.getRequiredQuantity() == null ? 0L: ordersDetails.getRequiredQuantity().longValue());
                    inboundDetail.setDeliveryDate(outsourcingProcessingOrders.getDeliveryDate());
                    inboundDetail.setEntryDate(curDate);
                    inboundDetail.setEntryPerson(outsourcingProcessingOrders.getModifier());
                    inboundDetail.setPurchaseRemarks(ordersDetails.getRemarks());
                    UnitConversion unitConversion = unitConversionService.selectUnitConversionByMaterialId(ordersDetails.getMaterialId());
                    if(null != unitConversion) {
                        inboundDetail.setConversionQuantity(DecimalUtil.null2Zero(unitConversion.getBaseQuantity()).longValue());
                        inboundDetail.setConversionUnit(unitConversion.getConversionUnit());
                        inboundDetail.setConversionDescription(unitConversion.getRemark());
                    }
                    warehouseInboundDetailList.add(inboundDetail);
                }
            }*/
            return warehouseInbound;
        }

    }

    /**
     * 查询入库列表
     * 
     * @param warehouseInbound 入库
     * @return 入库
     */
    @Override
    public List<WarehouseInbound> selectWarehouseInboundList(WarehouseInbound warehouseInbound)
    {
        return warehouseInboundMapper.selectWarehouseInboundList(warehouseInbound);
    }

    /**
     * 新增入库
     * 
     * @param warehouseInbound 入库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertWarehouseInbound(WarehouseInbound warehouseInbound)
    {
        if(Constants.BILL_STATUS_SUBMIT.equals(warehouseInbound.getFormStatus()) && StringUtils.isEmpty(warehouseInbound.getInboundNumber())) {
            warehouseInbound.setInboundNumber(assistService.getAndUpdateWarehouseInBoundOrderNo());
        }
        if(null != warehouseInbound.getWarehouseInboundDetailList() && warehouseInbound.getWarehouseInboundDetailList().size() > 0) {
            warehouseInbound.setFactory(warehouseInbound.getWarehouseInboundDetailList().get(0).getFactory());
        }
        // 计算采购数量总和
        calculateTotalPurchaseQuantity(warehouseInbound);

        int rows = warehouseInboundMapper.insertWarehouseInbound(warehouseInbound);
        insertWarehouseInboundDetail(warehouseInbound);
        return rows;

    }


    /**
     * 修改入库
     * 
     * @param warehouseInbound 入库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWarehouseInbound(WarehouseInbound warehouseInbound)
    {
        warehouseInboundMapper.deleteWarehouseInboundDetailByWarehouseInboundId(warehouseInbound.getId());
        insertWarehouseInboundDetail(warehouseInbound);
        if(null != warehouseInbound.getWarehouseInboundDetailList() && warehouseInbound.getWarehouseInboundDetailList().size() > 0) {
            warehouseInbound.setFactory(warehouseInbound.getWarehouseInboundDetailList().get(0).getFactory());
        }
        // 计算采购数量总和
        calculateTotalPurchaseQuantity(warehouseInbound);

        return warehouseInboundMapper.updateWarehouseInbound(warehouseInbound);
    }

    /**
     * 更新表单状态
     * @param  warehouseInbound 入库
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(WarehouseInbound warehouseInbound, String opt){
        WarehouseInbound updateWarehouseInbound = new WarehouseInbound();
        updateWarehouseInbound.setId(warehouseInbound.getId());
        updateWarehouseInbound.setFormStatus(warehouseInbound.getFormStatus());
        updateWarehouseInbound.setUpdateBy(warehouseInbound.getUpdateBy());
        updateWarehouseInbound.setUpdateTime(warehouseInbound.getUpdateTime());
        updateWarehouseInbound.setApprover(warehouseInbound.getApprover());
        updateWarehouseInbound.setApprovalDate(warehouseInbound.getApprovalDate());
        if(Constants.BILL_STATUS_SUBMIT.equals(warehouseInbound.getFormStatus()) && StringUtils.isEmpty(warehouseInbound.getInboundNumber())) {
            warehouseInbound.setInboundNumber(assistService.getAndUpdateWarehouseInBoundOrderNo());
        }
        return warehouseInboundMapper.updateWarehouseInbound(updateWarehouseInbound);
    }


    /**
     * 初始化入库信息
     * @param warehouseInbound
     * @param warehouseInboundDetail
     * @return
     */
    private InventoryManagement initInInventoryManagement(WarehouseInbound warehouseInbound, WarehouseInboundDetail warehouseInboundDetail) {
        InventoryManagement inInventoryManagement = new InventoryManagement();
        inInventoryManagement.setBranchFactory(warehouseInbound.getFactory());
        WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByNameAndFactory(warehouseInboundDetail.getWarehouse(), warehouseInboundDetail.getFactory());
        if(null == warehouseConfiguration) {
            throw new ServiceException("仓库配置不存在, 仓库代码: " + warehouseInbound.getWarehouse());
        }

        inInventoryManagement.setWarehouseCode(warehouseConfiguration.getWarehouseCode());
        inInventoryManagement.setWarehouseName(warehouseConfiguration.getWarehouseName());
        inInventoryManagement.setWarehouseType(warehouseConfiguration.getWarehouseType());
        BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(warehouseInboundDetail.getMaterialId());
        if(null == bomMain) {
            throw new ServiceException("物料不存在, 物料代码: " + warehouseInboundDetail.getMaterialCode());
        }
        inInventoryManagement.setMaterialId(bomMain.getId());
        inInventoryManagement.setMaterialCategory(bomMain.getMaterialCategory());
        inInventoryManagement.setMaterialCode(bomMain.getMaterialCode());
        inInventoryManagement.setMaterialDescription(bomMain.getMaterialDescription());
        inInventoryManagement.setMaterialImagePath(bomMain.getMaterialImagePath());
        inInventoryManagement.setMaterialType(bomMain.getMaterialType());
        inInventoryManagement.setUnit(bomMain.getBasicUnit());
        inInventoryManagement.setInventoryQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTotalInboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTotalOutboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTransferOutboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTransferInboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setCreator(warehouseInbound.getCreator());
        inInventoryManagement.setCreationTime(warehouseInbound.getCreationTime());
        inInventoryManagement.setModifier(warehouseInbound.getModifier());
        inInventoryManagement.setModificationTime(warehouseInbound.getModificationTime());
        return inInventoryManagement;
    }

    /**
     * 审批单据
     * @param warehouseInbound
     * @param opt
     * @return
     */
    @Override
    @Transactional
    public int approve(WarehouseInbound warehouseInbound, String opt) {
        int result = 0;
        List<WarehouseInboundDetail> warehouseInboundDetailList = warehouseInbound.getWarehouseInboundDetailList();
        PurchaseOrders purchaseOrders = purchaseOrdersMapper.selectPurchaseOrdersById(warehouseInbound.getPurchaseOrderId());
        if(null == purchaseOrders) {
            throw new ServiceException("未找到采购订单! " + warehouseInbound.getPurchaseOrderId());
        }
        PurchaseTaskOrder purchaseTaskOrder = null;
        List<PurchaseTask> purchaseTaskList = new ArrayList<>();
        if(!StringUtils.isEmpty(purchaseOrders.getPurchaseTaskNumber())) {
            purchaseTaskOrder = purchaseTaskOrderMapper.selectPurchaseTaskOrderById(purchaseOrders.getPurchaseTaskOerderId());
            if(null == purchaseTaskOrder) {
                throw new ServiceException("未找到采购任务下单! " + purchaseOrders.getPurchaseTaskOerderId());
            }

            PurchaseTask query = new PurchaseTask();
            query.setPurchaseTaskNumber(purchaseTaskOrder.getPurchaseTaskNumber());
            purchaseTaskList = purchaseTaskMapper.selectPurchaseTaskList(query);
            if(null == purchaseTaskList || purchaseTaskList.size() < 1) {
                throw new ServiceException("未找到采购任务单! " + purchaseTaskOrder.getPurchaseTaskNumber());
            }
        }


        List<PurchaseOrderDetails> orderDetails = purchaseOrders.getPurchaseOrderDetailsList();

        if("Y".equalsIgnoreCase(opt)) {
            // 审批通过
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_APPROVED);
            for(WarehouseInboundDetail warehouseInboundDetail : warehouseInboundDetailList)  {
                WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByNameAndFactory(warehouseInboundDetail.getWarehouse(), warehouseInboundDetail.getFactory());
                if(null == warehouseConfiguration) {
                    throw new ServiceException("仓库配置不存在, 仓库名称: " + warehouseInbound.getWarehouse());
                }
                InventoryManagement inInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(warehouseInboundDetail.getMaterialId(), warehouseConfiguration.getWarehouseCode());
                if(null == inInventoryManagement) {
                    inInventoryManagement = initInInventoryManagement(warehouseInbound, warehouseInboundDetail);
                }


                BigDecimal currentInQuantity = DecimalUtil.null2Zero(warehouseInboundDetail.getCurrentInboundQuantity());
                inInventoryManagement.setInventoryQuantity(DecimalUtil.null2Zero(inInventoryManagement.getInventoryQuantity()).add(currentInQuantity));
                inInventoryManagement.setTotalInboundQuantity(DecimalUtil.null2Zero(inInventoryManagement.getTotalInboundQuantity()).add(currentInQuantity));
                inInventoryManagement.setModifier(warehouseInbound.getModifier());
                inInventoryManagement.setModificationTime(warehouseInbound.getModificationTime());
                if(null == inInventoryManagement.getId()) {
                    inventoryManagementMapper.insertInventoryManagement(inInventoryManagement);
                }else {
                    inventoryManagementMapper.updateInventoryManagement(inInventoryManagement);
                }
                // 更新库存, 入库, 委外加工单涉及库存
                bomMainMapper.updateBomMainInventoryQuantity(warehouseInboundDetail.getMaterialId(),currentInQuantity, "add");

                if(null != orderDetails && orderDetails.size() > 0) {
                    for(PurchaseOrderDetails purchaseOrderDetails : orderDetails) {
                        if(purchaseOrderDetails.getMaterialId().equals(warehouseInboundDetail.getMaterialId())) {
                            purchaseOrderDetails.setTotalReceivedQuantity(DecimalUtil.null2Zero(purchaseOrderDetails.getTotalReceivedQuantity()).add(currentInQuantity));
                            purchaseOrderDetails.setRemainingToReceiveQuantity(purchaseOrderDetails.getPurchaseDemand().subtract(purchaseOrderDetails.getTotalReceivedQuantity()));
                            purchaseOrderDetails.setRemainingToReceiveQuantity(DecimalUtil.minus2Zero(purchaseOrderDetails.getRemainingToReceiveQuantity()));
                            purchaseOrderDetails.setTotalPurchasedDemand(purchaseOrderDetails.getTotalReceivedQuantity());
                            purchaseOrdersMapper.updatePurchaseOrderDetails(purchaseOrderDetails);
                        }
                    }
                }
            }


        }else {
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_REJECTED);
            // 反审
            for(WarehouseInboundDetail warehouseInboundDetail : warehouseInboundDetailList)  {
                WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByNameAndFactory(warehouseInboundDetail.getWarehouse(), warehouseInboundDetail.getFactory());
                if(null == warehouseConfiguration) {
                    throw new ServiceException("仓库配置不存在, 仓库名称: " + warehouseInbound.getWarehouse());
                }
                InventoryManagement inInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(warehouseInboundDetail.getMaterialId(), warehouseConfiguration.getWarehouseCode());
                if(null == inInventoryManagement) {
                    throw new ServiceException("库存信息不存在, 物料编码:" + warehouseInboundDetail.getMaterialCode());
                }
                BigDecimal currentInQuantity = DecimalUtil.null2Zero(warehouseInboundDetail.getCurrentInboundQuantity());
                inInventoryManagement.setInventoryQuantity(inInventoryManagement.getInventoryQuantity().subtract(currentInQuantity));
                inInventoryManagement.setInventoryQuantity(DecimalUtil.minus2Zero(inInventoryManagement.getInventoryQuantity()));
                inInventoryManagement.setTotalInboundQuantity(inInventoryManagement.getTotalInboundQuantity().subtract(currentInQuantity));
                inInventoryManagement.setTotalInboundQuantity(DecimalUtil.minus2Zero(inInventoryManagement.getTotalInboundQuantity()));
                inInventoryManagement.setModifier(warehouseInbound.getModifier());
                inInventoryManagement.setModificationTime(warehouseInbound.getModificationTime());
                inventoryManagementMapper.updateInventoryManagement(inInventoryManagement);
                bomMainMapper.updateBomMainInventoryQuantity(warehouseInboundDetail.getMaterialId(),currentInQuantity, "sub");

                if(null != orderDetails && orderDetails.size() > 0) {
                    for(PurchaseOrderDetails purchaseOrderDetails : orderDetails) {
                        if(purchaseOrderDetails.getMaterialId().equals(warehouseInboundDetail.getMaterialId())) {
                            purchaseOrderDetails.setTotalReceivedQuantity(DecimalUtil.null2Zero(purchaseOrderDetails.getTotalReceivedQuantity()).subtract(currentInQuantity));
                            purchaseOrderDetails.setTotalReceivedQuantity(DecimalUtil.minus2Zero(purchaseOrderDetails.getTotalReceivedQuantity()));
                            purchaseOrderDetails.setRemainingToReceiveQuantity(purchaseOrderDetails.getPurchaseDemand().subtract(purchaseOrderDetails.getTotalReceivedQuantity()));
                            purchaseOrderDetails.setRemainingToReceiveQuantity(DecimalUtil.minus2Zero(purchaseOrderDetails.getRemainingToReceiveQuantity()));
                            purchaseOrderDetails.setTotalPurchasedDemand(purchaseOrderDetails.getTotalReceivedQuantity());
                            purchaseOrdersMapper.updatePurchaseOrderDetails(purchaseOrderDetails);
                        }
                    }
                }

            }
        }


        BigDecimal totalReceivedQuantity = BigDecimal.ZERO;
        BigDecimal totalPurchaseQuantity = BigDecimal.ZERO;
        BigDecimal totalPurchasedQuantity = BigDecimal.ZERO;
        BigDecimal unReceivedQuantity = BigDecimal.ZERO;
        for(PurchaseOrderDetails purchaseOrderDetails : orderDetails) {
            totalPurchaseQuantity = totalPurchaseQuantity.add(purchaseOrderDetails.getPurchaseQuantity());
            totalPurchasedQuantity = totalPurchasedQuantity.add(purchaseOrderDetails.getTotalPurchasedDemand());
            totalReceivedQuantity = totalReceivedQuantity.add(purchaseOrderDetails.getTotalReceivedQuantity());
            unReceivedQuantity = unReceivedQuantity.add(purchaseOrderDetails.getRemainingToReceiveQuantity());
        };
        purchaseOrders.setTotalPurchaseQuantity(totalPurchaseQuantity);
        purchaseOrders.setTotalPurchasedQuantity(totalPurchasedQuantity);
        purchaseOrders.setTotalReceivedQuantity(totalReceivedQuantity);
        purchaseOrders.setRemainingToReceiveQuantity(unReceivedQuantity);
        if(totalPurchaseQuantity.equals(totalReceivedQuantity)) {
            purchaseOrders.setWarehouseStatus(Constants.INBOUND_ALL);
        }else {
            purchaseOrders.setWarehouseStatus(Constants.INBOUND_PART);
        }
        // 更新采购订单的入库状态
        purchaseOrdersMapper.updatePurchaseOrders(purchaseOrders);

        // 更新采购任务单的入库数量
        if(null != purchaseTaskOrder) {
            purchaseTaskOrder.setReceivedQuantity(totalReceivedQuantity);
            purchaseTaskOrderMapper.updatePurchaseTaskOrder(purchaseTaskOrder);
            // 更新采购任务的状态
            for (PurchaseTask purchaseTask : purchaseTaskList) {
                if (totalPurchaseQuantity.equals(totalReceivedQuantity)) {
                    purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_FINISH);
                    purchaseTaskMapper.updatePurchaseTask(purchaseTask);
                }
            }
        }

        result = updateFormStatus(warehouseInbound, opt);
        return result;
    }

    /**
     * 修改入库
     *
     * @param warehouseInbound 入库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWarehouseInboundWithoutNullCheck(WarehouseInbound warehouseInbound)
    {
        if(Constants.BILL_STATUS_SUBMIT.equals(warehouseInbound.getFormStatus()) && StringUtils.isEmpty(warehouseInbound.getInboundNumber())) {
            warehouseInbound.setInboundNumber(assistService.getAndUpdateWarehouseInBoundOrderNo());
        }
        warehouseInboundMapper.deleteWarehouseInboundDetailByWarehouseInboundId(warehouseInbound.getId());
        insertWarehouseInboundDetail(warehouseInbound);

        // 计算采购数量总和
        calculateTotalPurchaseQuantity(warehouseInbound);
        return warehouseInboundMapper.updateWarehouseInboundWithoutNullCheck(warehouseInbound);
    }

    /**
     * 移动端更新
     * @param warehouseInbound
     * @return
     */
    @Override
    @Transactional
    public int updateByMobile(WarehouseInbound warehouseInbound) {

        if(Constants.BILL_STATUS_SUBMIT.equals(warehouseInbound.getFormStatus()) && StringUtils.isEmpty(warehouseInbound.getInboundNumber())) {
            warehouseInbound.setInboundNumber(assistService.getAndUpdateWarehouseInBoundOrderNo());
        }
        // 处理主表
        int rows = 0;
        if(null != warehouseInbound.getId()) {
            // 更新
            rows = warehouseInboundMapper.updateWarehouseInbound(warehouseInbound);
        }else {
            // 新增
            rows = warehouseInboundMapper.insertWarehouseInbound(warehouseInbound);
        }

        // 处理明细
        if(null != warehouseInbound.getWarehouseInboundDetailList() && warehouseInbound.getWarehouseInboundDetailList().size() > 0) {
            for(WarehouseInboundDetail warehouseInboundDetail : warehouseInbound.getWarehouseInboundDetailList()) {
                if(null == warehouseInboundDetail.getId()) {
                    // 新增
                    warehouseInboundMapper.insertWarehouseInboundDetail(warehouseInboundDetail);
                }else {
                    // 更新
//                    warehouseInboundDetail.setFactory(warehouseInbound.getFactory());
                    warehouseInboundDetail.setWorkCenter(warehouseInbound.getWorkCenter());
                    warehouseInboundDetail.setInboundNumber(warehouseInbound.getInboundNumber());
                    warehouseInboundDetail.setInboundType(warehouseInbound.getInboundType());
//                    warehouseInboundDetail.setWarehouse(warehouseInbound.getWarehouse());
                    warehouseInboundDetail.setStandardOrderNumber(warehouseInbound.getStandardOrder());
                    warehouseInboundDetail.setSalesItemNumber(warehouseInbound.getSalesItemNumber());
                    warehouseInboundDetail.setProductNumber(warehouseInbound.getProductNumber());
                    warehouseInboundDetail.setPurchaseOrderNumber(warehouseInbound.getPurchaseOrderNumber());
                    warehouseInboundDetail.setWarehouseInboundId(warehouseInbound.getId());
                    warehouseInboundDetail.setModifier(warehouseInbound.getModifier());
                    warehouseInboundDetail.setModificationTime(warehouseInbound.getModificationTime());
                    warehouseInboundDetail.setFormStatus(warehouseInbound.getFormStatus());
                    warehouseInboundDetail.setInboundPerson(warehouseInbound.getInboundPerson());
                    warehouseInboundDetail.setInboundTime(warehouseInbound.getInboundTime());
                    warehouseInboundMapper.updateWarehouseInboundDetail(warehouseInboundDetail);
                }
            }
        }
        return rows;
    }

    /**
     * 提交入库单，生成入库单号
     * @param warehouseInbound
     * @param opt
     * @param username
     * @return
     */
    @Transactional
    @Override
    public Long submit(WarehouseInbound warehouseInbound, String opt, String username) {
        warehouseInbound.setModifier(username);
        warehouseInbound.setModificationTime(DateUtils.getNowDate());
        if(warehouseInbound.getId() == null) {
            warehouseInbound.setCreator(username);
            warehouseInbound.setCreationTime(DateUtils.getNowDate());
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            insertWarehouseInbound(warehouseInbound);
            return warehouseInbound.getId();
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                warehouseInbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                warehouseInbound.setFormStatus(Constants.BILL_STATUS_INIT);
            }

            return Long.valueOf(updateWarehouseInboundWithoutNullCheck(warehouseInbound));
        }
    }

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的入库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWarehouseInboundByIds(Long[] ids)
    {
        warehouseInboundMapper.deleteWarehouseInboundDetailByWarehouseInboundIds(ids);
        return warehouseInboundMapper.deleteWarehouseInboundByIds(ids);
    }

    /**
     * 删除入库信息
     * 
     * @param id 入库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWarehouseInboundById(Long id)
    {
        warehouseInboundMapper.deleteWarehouseInboundDetailByWarehouseInboundId(id);
        return warehouseInboundMapper.deleteWarehouseInboundById(id);
    }

    /**
     * 新增入库明细信息
     * 
     * @param warehouseInbound 入库对象
     */
    public void insertWarehouseInboundDetail(WarehouseInbound warehouseInbound)
    {
        List<WarehouseInboundDetail> warehouseInboundDetailList = warehouseInbound.getWarehouseInboundDetailList();
        Long id = warehouseInbound.getId();
        if (StringUtils.isNotNull(warehouseInboundDetailList))
        {
            List<WarehouseInboundDetail> list = new ArrayList<WarehouseInboundDetail>();
            for (WarehouseInboundDetail warehouseInboundDetail : warehouseInboundDetailList)
            {

//                warehouseInboundDetail.setFactory(warehouseInbound.getFactory());
                warehouseInboundDetail.setWorkCenter(warehouseInbound.getWorkCenter());
                warehouseInboundDetail.setInboundNumber(warehouseInbound.getInboundNumber());
                warehouseInboundDetail.setInboundType(warehouseInbound.getInboundType());
//                warehouseInboundDetail.setWarehouse(warehouseInbound.getWarehouse());
                warehouseInboundDetail.setStandardOrderNumber(warehouseInbound.getStandardOrder());
                warehouseInboundDetail.setSalesItemNumber(warehouseInbound.getSalesItemNumber());
                warehouseInboundDetail.setProductNumber(warehouseInbound.getProductNumber());
                warehouseInboundDetail.setPurchaseOrderNumber(warehouseInbound.getPurchaseOrderNumber());
                warehouseInboundDetail.setWarehouseInboundId(id);
                warehouseInboundDetail.setModifier(warehouseInbound.getModifier());
                warehouseInboundDetail.setModificationTime(warehouseInbound.getModificationTime());
                warehouseInboundDetail.setFormStatus(warehouseInbound.getFormStatus());
                warehouseInboundDetail.setInboundPerson(warehouseInbound.getInboundPerson());
                warehouseInboundDetail.setInboundTime(warehouseInbound.getInboundTime());
                list.add(warehouseInboundDetail);
            }
            if (list.size() > 0)
            {
                warehouseInboundMapper.batchWarehouseInboundDetail(list);
            }
        }
    }
}

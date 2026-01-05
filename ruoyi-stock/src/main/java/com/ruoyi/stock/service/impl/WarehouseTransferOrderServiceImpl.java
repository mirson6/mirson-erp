package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.BomMainMapper;
import com.ruoyi.stock.mapper.InventoryManagementMapper;
import com.ruoyi.stock.mapper.WarehouseConfigurationMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IInventoryManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.WarehouseTransferOrderMapper;
import com.ruoyi.stock.service.IWarehouseTransferOrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 调拨单Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-09
 */
@Service
public class WarehouseTransferOrderServiceImpl implements IWarehouseTransferOrderService {
    private static final Logger log = LoggerFactory.getLogger(WarehouseTransferOrderServiceImpl.class);

    @Autowired
    private WarehouseTransferOrderMapper warehouseTransferOrderMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IInventoryManagementService inventoryManagementService;

    @Autowired
    private InventoryManagementMapper inventoryManagementMapper;

    @Autowired
    private WarehouseConfigurationMapper warehouseConfigurationMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private BomMainMapper bomMainMapper;

    /**
     * 查询调拨单
     *
     * @param id 调拨单主键
     * @return 调拨单
     */
    @Override
    public WarehouseTransferOrder selectWarehouseTransferOrderById(Long id) {
        return warehouseTransferOrderMapper.selectWarehouseTransferOrderById(id);
    }

    /**
     * 查询调拨单列表
     *
     * @param warehouseTransferOrder 调拨单
     * @return 调拨单
     */
    @Override
    public List<WarehouseTransferOrder> selectWarehouseTransferOrderList(WarehouseTransferOrder warehouseTransferOrder) {
        return warehouseTransferOrderMapper.selectWarehouseTransferOrderList(warehouseTransferOrder);
    }

    /**
     * 新增调拨单
     *
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertWarehouseTransferOrder(WarehouseTransferOrder warehouseTransferOrder) {
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseTransferOrder.getFormStatus()) && StringUtils.isEmpty(warehouseTransferOrder.getWarehouseTransferOrderNumber())) {
            warehouseTransferOrder.setWarehouseTransferOrderNumber(assistService.getAndUpdateWarehouseTransferNo());
        }

        int rows = warehouseTransferOrderMapper.insertWarehouseTransferOrder(warehouseTransferOrder);
        insertWarehouseTransferOrderDetails(warehouseTransferOrder);
        return rows;
    }

    /**
     * 修改调拨单
     *
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWarehouseTransferOrder(WarehouseTransferOrder warehouseTransferOrder) {
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseTransferOrder.getFormStatus()) && StringUtils.isEmpty(warehouseTransferOrder.getWarehouseTransferOrderNumber())) {
            warehouseTransferOrder.setWarehouseTransferOrderNumber(assistService.getAndUpdateWarehouseTransferNo());
        }
        warehouseTransferOrderMapper.deleteWarehouseTransferOrderDetailsByWarehouseTransferOrderId(warehouseTransferOrder.getId());
        insertWarehouseTransferOrderDetails(warehouseTransferOrder);
        return warehouseTransferOrderMapper.updateWarehouseTransferOrder(warehouseTransferOrder);
    }

    /**
     * 更新表单状态
     *
     * @param warehouseTransferOrder 调拨单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(WarehouseTransferOrder warehouseTransferOrder, String opt) {
        WarehouseTransferOrder updateWarehouseTransferOrder = new WarehouseTransferOrder();
        updateWarehouseTransferOrder.setId(warehouseTransferOrder.getId());
        updateWarehouseTransferOrder.setFormStatus(warehouseTransferOrder.getFormStatus());
        updateWarehouseTransferOrder.setUpdateBy(warehouseTransferOrder.getUpdateBy());
        updateWarehouseTransferOrder.setUpdateTime(warehouseTransferOrder.getUpdateTime());
        updateWarehouseTransferOrder.setApprover(warehouseTransferOrder.getApprover());
        updateWarehouseTransferOrder.setApprovalDate(warehouseTransferOrder.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseTransferOrder.getFormStatus()) && StringUtils.isEmpty(warehouseTransferOrder.getWarehouseTransferOrderNumber())) {
            warehouseTransferOrder.setWarehouseTransferOrderNumber(assistService.getAndUpdateWarehouseTransferNo());
        }
        return warehouseTransferOrderMapper.updateWarehouseTransferOrder(updateWarehouseTransferOrder);
    }


    /**
     * 初始化入库信息
     * @param warehouseTransferOrder
     * @param warehouseTransferOrderDetails
     * @return
     */
    private InventoryManagement initInInventoryManagement(WarehouseTransferOrder warehouseTransferOrder, WarehouseTransferOrderDetails warehouseTransferOrderDetails) {
        InventoryManagement inInventoryManagement = new InventoryManagement();
        inInventoryManagement.setBranchFactory(warehouseTransferOrder.getInFactory());
        WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByCode(warehouseTransferOrder.getInWarehouseCode());
        if(null == warehouseConfiguration) {
            throw new ServiceException("仓库配置不存在, 仓库代码: " + warehouseTransferOrder.getInWarehouseCode());
        }

        inInventoryManagement.setWarehouseCode(warehouseConfiguration.getWarehouseCode());
        inInventoryManagement.setWarehouseName(warehouseConfiguration.getWarehouseName());
        inInventoryManagement.setWarehouseType(warehouseConfiguration.getWarehouseType());
        BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(warehouseTransferOrderDetails.getMaterialId());
        if(null == bomMain) {
            throw new ServiceException("物料不存在, 物料代码: " + warehouseTransferOrderDetails.getMaterialCode());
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
        inInventoryManagement.setCreator(warehouseTransferOrder.getCreator());
        inInventoryManagement.setCreationTime(warehouseTransferOrder.getCreationTime());
        inInventoryManagement.setModifier(warehouseTransferOrder.getModifier());
        inInventoryManagement.setModificationTime(warehouseTransferOrder.getModificationTime());
        return inInventoryManagement;
    }

    /**
     * 审批单据
     * @param warehouseTransferOrder
     * @param opt
     * @return
     */
    @Override
    @Transactional
    public int approve(WarehouseTransferOrder warehouseTransferOrder, String opt) {
        int result = 0;
        List<WarehouseTransferOrderDetails> warehouseTransferOrderDetailsList = warehouseTransferOrder.getWarehouseTransferOrderDetailsList();
        if("Y".equalsIgnoreCase(opt)) {
            // 审批通过
            warehouseTransferOrder.setFormStatus(Constants.BILL_STATUS_APPROVED);
            for(WarehouseTransferOrderDetails warehouseTransferOrderDetails : warehouseTransferOrderDetailsList) {
                // 返写数量
                InventoryManagement inInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(warehouseTransferOrderDetails.getMaterialId(), warehouseTransferOrder.getInWarehouseCode());
                InventoryManagement outInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(warehouseTransferOrderDetails.getMaterialId(), warehouseTransferOrder.getOutWarehouseCode());
                if(null == outInventoryManagement) {
                    throw new ServiceException("物料:" + warehouseTransferOrderDetails.getMaterialCode() + ", 调出仓库:" + warehouseTransferOrder.getOutWarehouseName() + " 不存在!");
                }
                if(null == inInventoryManagement) {
                    inInventoryManagement = initInInventoryManagement(warehouseTransferOrder, warehouseTransferOrderDetails);
                }

                inInventoryManagement.setInventoryQuantity(DecimalUtil.null2Zero(inInventoryManagement.getInventoryQuantity()).add(warehouseTransferOrderDetails.getOutQuantity()));
                inInventoryManagement.setTransferInboundQuantity(DecimalUtil.null2Zero(inInventoryManagement.getTransferInboundQuantity()).add(warehouseTransferOrderDetails.getOutQuantity()));
                inInventoryManagement.setModificationTime(new Date());
                inInventoryManagement.setModifier(warehouseTransferOrder.getModifier());
                if(null == inInventoryManagement.getId()) {
                    // 新增
                    inventoryManagementMapper.insertInventoryManagement(inInventoryManagement);
                }else {
                    // 更新
                    inventoryManagementMapper.updateInventoryManagement(inInventoryManagement);
                }
                outInventoryManagement.setInventoryQuantity(DecimalUtil.null2Zero(outInventoryManagement.getInventoryQuantity()).subtract(warehouseTransferOrderDetails.getOutQuantity()));
                outInventoryManagement.setInventoryQuantity(DecimalUtil.minus2Zero(outInventoryManagement.getInventoryQuantity()));
                outInventoryManagement.setTransferOutboundQuantity(DecimalUtil.null2Zero(outInventoryManagement.getTransferOutboundQuantity()).add(warehouseTransferOrderDetails.getOutQuantity()));
                outInventoryManagement.setModificationTime(new Date());
                outInventoryManagement.setModifier(warehouseTransferOrder.getModifier());
                inventoryManagementMapper.updateInventoryManagement(outInventoryManagement);

                warehouseTransferOrderDetails.setInQuantity(inInventoryManagement.getTransferInboundQuantity());
                warehouseTransferOrderMapper.updateWarehouseTransferOrderDetails(warehouseTransferOrderDetails);

            }

        }else {
            warehouseTransferOrder.setFormStatus(Constants.BILL_STATUS_REJECTED);
            for(WarehouseTransferOrderDetails warehouseTransferOrderDetails : warehouseTransferOrderDetailsList) {
                // 返写数量
                InventoryManagement inInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(warehouseTransferOrderDetails.getMaterialId(), warehouseTransferOrder.getInWarehouseCode());
                if(null == inInventoryManagement) {
                    throw new ServiceException("物料:" + warehouseTransferOrderDetails.getMaterialCode() + ", 调入仓库:" + warehouseTransferOrder.getInWarehouseName() + " 不存在!");
                }
                InventoryManagement outInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(warehouseTransferOrderDetails.getMaterialId(), warehouseTransferOrder.getOutWarehouseCode());
                if(null == outInventoryManagement) {
                    throw new ServiceException("物料:" + warehouseTransferOrderDetails.getMaterialCode() + ", 调出仓库:" + warehouseTransferOrder.getOutWarehouseCode() + " 不存在!");
                }
                inInventoryManagement.setInventoryQuantity(DecimalUtil.null2Zero(inInventoryManagement.getInventoryQuantity()).subtract(warehouseTransferOrderDetails.getOutQuantity()));
                inInventoryManagement.setInventoryQuantity(DecimalUtil.minus2Zero(inInventoryManagement.getInventoryQuantity()));
                inInventoryManagement.setTransferInboundQuantity(DecimalUtil.null2Zero(inInventoryManagement.getTransferInboundQuantity()).subtract(warehouseTransferOrderDetails.getOutQuantity()));
                inInventoryManagement.setTransferInboundQuantity(DecimalUtil.minus2Zero(inInventoryManagement.getTransferInboundQuantity()));
                inInventoryManagement.setModificationTime(new Date());
                inInventoryManagement.setModifier(warehouseTransferOrder.getModifier());
                inventoryManagementMapper.updateInventoryManagement(inInventoryManagement);

                outInventoryManagement.setInventoryQuantity(DecimalUtil.null2Zero(outInventoryManagement.getInventoryQuantity()).add(warehouseTransferOrderDetails.getOutQuantity()));
                outInventoryManagement.setTransferOutboundQuantity(DecimalUtil.null2Zero(outInventoryManagement.getTransferOutboundQuantity()).subtract(warehouseTransferOrderDetails.getOutQuantity()));
                outInventoryManagement.setTransferOutboundQuantity(DecimalUtil.minus2Zero(outInventoryManagement.getTransferOutboundQuantity()));
                outInventoryManagement.setModificationTime(new Date());
                outInventoryManagement.setModifier(warehouseTransferOrder.getModifier());
                inventoryManagementMapper.updateInventoryManagement(outInventoryManagement);

                warehouseTransferOrderDetails.setInQuantity(inInventoryManagement.getTransferInboundQuantity());

                warehouseTransferOrderMapper.updateWarehouseTransferOrderDetails(warehouseTransferOrderDetails);

            }
        }
        result = updateFormStatus(warehouseTransferOrder, opt);
        return result;
    }


    /**
     * 修改调拨单
     *
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWarehouseTransferOrderWithoutNullCheck(WarehouseTransferOrder warehouseTransferOrder) {
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseTransferOrder.getFormStatus()) && StringUtils.isEmpty(warehouseTransferOrder.getWarehouseTransferOrderNumber())) {
            warehouseTransferOrder.setWarehouseTransferOrderNumber(assistService.getAndUpdateWarehouseTransferNo());
        }
        warehouseTransferOrderMapper.deleteWarehouseTransferOrderDetailsByWarehouseTransferOrderId(warehouseTransferOrder.getId());
        insertWarehouseTransferOrderDetails(warehouseTransferOrder);
        return warehouseTransferOrderMapper.updateWarehouseTransferOrderWithoutNullCheck(warehouseTransferOrder);
    }


    /**
     * 批量删除调拨单
     *
     * @param ids 需要删除的调拨单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWarehouseTransferOrderByIds(Long[] ids) {
        warehouseTransferOrderMapper.deleteWarehouseTransferOrderDetailsByWarehouseTransferOrderIds(ids);
        return warehouseTransferOrderMapper.deleteWarehouseTransferOrderByIds(ids);
    }

    /**
     * 删除调拨单信息
     *
     * @param id 调拨单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWarehouseTransferOrderById(Long id) {
        warehouseTransferOrderMapper.deleteWarehouseTransferOrderDetailsByWarehouseTransferOrderId(id);
        return warehouseTransferOrderMapper.deleteWarehouseTransferOrderById(id);
    }

    /**
     * 新增调拨单明细信息
     *
     * @param warehouseTransferOrder 调拨单对象
     */
    public void insertWarehouseTransferOrderDetails(WarehouseTransferOrder warehouseTransferOrder) {
        List<WarehouseTransferOrderDetails> warehouseTransferOrderDetailsList = warehouseTransferOrder.getWarehouseTransferOrderDetailsList();
        Long id = warehouseTransferOrder.getId();
        Date curDate = new Date();
        if (StringUtils.isNotNull(warehouseTransferOrderDetailsList)) {
            List<WarehouseTransferOrderDetails> list = new ArrayList<WarehouseTransferOrderDetails>();
            for (WarehouseTransferOrderDetails warehouseTransferOrderDetails : warehouseTransferOrderDetailsList) {
                warehouseTransferOrderDetails.setWarehouseTransferOrderId(id);
                warehouseTransferOrderDetails.setWarehouseTransferOrderNumber(warehouseTransferOrder.getWarehouseTransferOrderNumber());
                warehouseTransferOrderDetails.setCreator(warehouseTransferOrder.getModifier());
                warehouseTransferOrderDetails.setCreationTime(curDate);
                warehouseTransferOrderDetails.setModifier(warehouseTransferOrder.getModifier());
                warehouseTransferOrderDetails.setModificationTime(curDate);
                warehouseTransferOrderDetails.setFormStatus(warehouseTransferOrder.getFormStatus());
                if(StringUtils.isEmpty(warehouseTransferOrderDetails.getOutboundPerson())) {
                    // 出库人
                    warehouseTransferOrderDetails.setOutboundPerson(warehouseTransferOrder.getModifier());
                }
                list.add(warehouseTransferOrderDetails);
            }
            if (list.size() > 0) {
                warehouseTransferOrderMapper.batchWarehouseTransferOrderDetails(list);
            }
        }
    }
}

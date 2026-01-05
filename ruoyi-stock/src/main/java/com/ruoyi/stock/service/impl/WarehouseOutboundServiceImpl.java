package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IPurchaseTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.service.IWarehouseOutboundService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 出库Service业务层处理
 *
 * @author ruoyi
 * @date 2024-04-25
 */
@Service
public class WarehouseOutboundServiceImpl implements IWarehouseOutboundService {
    private static final Logger log = LoggerFactory.getLogger(WarehouseOutboundServiceImpl.class);

    @Autowired
    private WarehouseOutboundMapper warehouseOutboundMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IPurchaseTaskService purchaseTaskService;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private InventoryManagementMapper inventoryManagementMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private SalesDetailMapper salesDetailMapper;

    @Autowired
    private SalesMainMapper salesMainMapper;

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    /**
     * 查询出库
     *
     * @param id 出库主键
     * @return 出库
     */
    @Override
    public WarehouseOutbound selectWarehouseOutboundById(Long id) {
        return warehouseOutboundMapper.selectWarehouseOutboundById(id);
    }


    @Override
    public WarehouseOutbound selectWarehouseOutboundById(Long id, String source) {
        WarehouseOutbound warehouseOutbound = warehouseOutboundMapper.selectWarehouseOutboundById(id);
        if(null != warehouseOutbound && null != warehouseOutbound.getWarehouseOutboundDetailList() && warehouseOutbound.getWarehouseOutboundDetailList().size() > 0) {
            Long sequence = 1L;
            BigDecimal totalQuantity = BigDecimal.ZERO;
            for(WarehouseOutboundDetail detail : warehouseOutbound.getWarehouseOutboundDetailList()) {
                detail.setSequence(sequence ++ );
                UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialId(detail.getMaterialId());
                if(null != unitConversion) {
                    detail.setBasicQuantity(unitConversion.getBaseQuantity());
                }
                detail.setProductNumber("");
                totalQuantity = totalQuantity.add(DecimalUtil.null2Zero(detail.getOutboundQuantity()));
            }
            warehouseOutbound.setTotalQuantity(totalQuantity);
        }
        return warehouseOutbound;
    }


    /**
     * 填补仓库信息
     *
     * @param warehouseOutbound
     * @return
     */
    @Override
    public WarehouseOutbound fillWarehouseInfos(WarehouseOutbound warehouseOutbound) {
        List<WarehouseOutboundDetail> outboundDetailList = warehouseOutbound.getWarehouseOutboundDetailList();
        if (null != outboundDetailList && outboundDetailList.size() > 0) {
            for (WarehouseOutboundDetail outboundDetail : outboundDetailList) {
                List<InventoryManagement> inventoryManagementList = inventoryManagementMapper.selectInventoryManagementWarehouseInfo(outboundDetail.getMaterialId());
                outboundDetail.setInventoryManagementList(inventoryManagementList);
            }
        }
        return warehouseOutbound;
    }

    /**
     * 查询出库列表
     *
     * @param warehouseOutbound 出库
     * @return 出库
     */
    @Override
    public List<WarehouseOutbound> selectWarehouseOutboundList(WarehouseOutbound warehouseOutbound) {
        return warehouseOutboundMapper.selectWarehouseOutboundList(warehouseOutbound);
    }

    /**
     * 新增出库
     *
     * @param warehouseOutbound 出库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertWarehouseOutbound(WarehouseOutbound warehouseOutbound) {
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseOutbound.getFormStatus()) && StringUtils.isEmpty(warehouseOutbound.getOutboundNumber())) {
            warehouseOutbound.setOutboundNumber(assistService.getAndUpdateWarehouseOutBoundOrderNo());
        }
        int rows = warehouseOutboundMapper.insertWarehouseOutbound(warehouseOutbound);
        insertWarehouseOutboundDetail(warehouseOutbound);
        return rows;
    }

    /**
     * 修改出库
     *
     * @param warehouseOutbound 出库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWarehouseOutbound(WarehouseOutbound warehouseOutbound) {
        warehouseOutboundMapper.deleteWarehouseOutboundDetailByWarehouseOutboundId(warehouseOutbound.getId());
        insertWarehouseOutboundDetail(warehouseOutbound);
        return warehouseOutboundMapper.updateWarehouseOutbound(warehouseOutbound);
    }

    /**
     * 更新表单状态
     *
     * @param warehouseOutbound 出库
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(WarehouseOutbound warehouseOutbound, String opt) {
        WarehouseOutbound updateWarehouseOutbound = new WarehouseOutbound();
        updateWarehouseOutbound.setId(warehouseOutbound.getId());
        updateWarehouseOutbound.setFormStatus(warehouseOutbound.getFormStatus());
        updateWarehouseOutbound.setUpdateBy(warehouseOutbound.getUpdateBy());
        updateWarehouseOutbound.setUpdateTime(warehouseOutbound.getUpdateTime());
        updateWarehouseOutbound.setApprover(warehouseOutbound.getApprover());
        updateWarehouseOutbound.setApprovalDate(warehouseOutbound.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseOutbound.getFormStatus()) && StringUtils.isEmpty(warehouseOutbound.getOutboundNumber())) {
            warehouseOutbound.setOutboundNumber(assistService.getAndUpdateWarehouseOutBoundOrderNo());
        }
        return warehouseOutboundMapper.updateWarehouseOutbound(updateWarehouseOutbound);
    }

    /**
     * 审批单据
     *
     * @param warehouseOutbound
     * @param opt
     * @return
     */
    @Override
    @Transactional
    public int approve(WarehouseOutbound warehouseOutbound, String opt) {
        int result = 0;
        List<WarehouseOutboundDetail> outboundDetailList = warehouseOutbound.getWarehouseOutboundDetailList();
        if ("Y".equalsIgnoreCase(opt)) {
            warehouseOutbound.setFormStatus(Constants.BILL_STATUS_APPROVED);
        } else {
            warehouseOutbound.setFormStatus((Constants.BILL_STATUS_REJECTED));
        }
        result = updateFormStatus(warehouseOutbound, opt);


        //返写发货数
        Set<Long> salesContractIds = new HashSet<>();
        for (WarehouseOutboundDetail outboundDetail : outboundDetailList) {
            if(outboundDetail.getOutboundQuantity().compareTo(outboundDetail.getInventoryQuantity()) > 0) {
                throw new ServiceException("本次出库数不能大于库存数, 物料编码: " + outboundDetail.getMaterialCode());
            }
            if (null != outboundDetail.getPurchaseTaskId()) {
                PurchaseTask purchaseTask = purchaseTaskService.selectPurchaseTaskById(outboundDetail.getPurchaseTaskId());
                if (null == purchaseTask) {
                    throw new ServiceException("未能匹配到关联的采购任务单, id: " + outboundDetail.getPurchaseTaskId());
                }

                BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(purchaseTask.getMaterialId());
                if ("Y".equalsIgnoreCase(opt)) {
                    // 审批通过
                    purchaseTask.setShippedQuantity(DecimalUtil.null2Zero(purchaseTask.getShippedQuantity()).add(outboundDetail.getOutboundQuantity()));
                    if (outboundDetail.getOutboundQuantity().compareTo(DecimalUtil.null2Zero(bomMain.getInventoryQuantity())) > 0) {
                        throw new ServiceException("物料编码:" + outboundDetail.getMaterialCode() + ", 本次发货数量:" + outboundDetail.getOutboundQuantity() + "超出库存数: " + bomMain.getInventoryQuantity() + ", 处理失败!");
                    }

                } else {
                    // 审批不通过
                    purchaseTask.setShippedQuantity(DecimalUtil.null2Zero(purchaseTask.getShippedQuantity()).subtract(outboundDetail.getOutboundQuantity()));
                    if (purchaseTask.getShippedQuantity().compareTo(BigDecimal.ZERO) < 0) {
                        purchaseTask.setShippedQuantity(BigDecimal.ZERO);
                    }
                }

                if(purchaseTask.getShippedQuantity().compareTo(purchaseTask.getProductionDemandQuantity()) < 0) {
                    purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_PART_OUT);
                }else {
                    purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_ALL_OUT);
                }

                purchaseTaskService.updatePurchaseTask(purchaseTask);

            }
        }

        // 返写库存数
        writeInventoryManagement(warehouseOutbound, outboundDetailList, opt);

        // 返写销售合同金额
        writeSalesDetailsAmount(warehouseOutbound, opt);

        return result;
    }

    /**
     * 返写销售明细金额
     * @param warehouseOutbound
     */
    private Set<Long> writeSalesDetailsAmount(WarehouseOutbound warehouseOutbound, String opt ) {
        Set<Long> salesContractIds = new HashSet<>();
        if("销售出库".equalsIgnoreCase(warehouseOutbound.getOutboundType())) {
            SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(warehouseOutbound.getSalesDetailId());
            if(null != salesDetail) {
                WarehouseOutboundDetail outboundDetail = null;
                for( WarehouseOutboundDetail warehouseOutboundDetail : warehouseOutbound.getWarehouseOutboundDetailList()) {
                    if(null != warehouseOutbound.getProductNumber() && warehouseOutbound.getProductNumber().equalsIgnoreCase(warehouseOutboundDetail.getMaterialCode())) {
                        outboundDetail = warehouseOutboundDetail;
                    }
                }
                if(null == outboundDetail) {
                    throw new ServiceException("出库明细物料编码与出库单的产品货号不一致, 出库单号: " + warehouseOutbound.getOutboundNumber() + ", 产品货号:" + warehouseOutbound.getProductNumber() + ", 物料编码: " + warehouseOutbound.getMaterialCode());
                }
                if ("Y".equalsIgnoreCase(opt)) {
                    // 审批通过
                    // 已发货数量
                    salesDetail.setShippedQuantity(DecimalUtil.null2Zero(salesDetail.getShippedQuantity()).add(outboundDetail.getOutboundQuantity()));
                    // 已发货金额
                    salesDetail.setShippedAmount(salesDetail.getShippedQuantity().multiply(salesDetail.getUnitPrice()).setScale(2, RoundingMode.UP));
                    // 未发货数量
                    salesDetail.setUnshippedQuantity(DecimalUtil.long2Decimal(salesDetail.getQuantity()).subtract(salesDetail.getShippedQuantity()));

                }else {
                    // 未审批
                    // 已发货数量
                    salesDetail.setShippedQuantity(DecimalUtil.null2Zero(salesDetail.getShippedQuantity()).subtract(outboundDetail.getOutboundQuantity()));
                    // 已发货金额
                    salesDetail.setShippedAmount(salesDetail.getShippedQuantity().multiply(salesDetail.getUnitPrice()).setScale(2, RoundingMode.UP));
                    // 未发货数量
                    salesDetail.setUnshippedQuantity(DecimalUtil.long2Decimal(salesDetail.getQuantity()).subtract(salesDetail.getShippedQuantity()));
                }

                // 更新销售明细
                salesDetailMapper.updateSalesDetail(salesDetail);
                // 更新销售合同的金额
                SalesMain salesMain = salesMainMapper.selectSalesMainById(salesDetail.getSalesMainId());
                if(null != salesMain) {
                    BigDecimal totalAmount = DecimalUtil.null2Zero(salesMain.getTotalAmount());
                    BigDecimal shippedAmount = BigDecimal.ZERO;
                    for(SalesDetail latestSalesDetail : salesMain.getSalesDetailList()) {
                        shippedAmount = shippedAmount.add(DecimalUtil.null2Zero(latestSalesDetail.getShippedAmount()));
                    }
                    salesMain.setShippedAmount(shippedAmount);
                    salesMain.setUnshippedAmount(totalAmount.subtract(shippedAmount));
                    salesMainMapper.updateSalesMain(salesMain);
                }

            }else {
                log.warn("出库返写销售合同金额错误, 未能找到销售明细对象. 出库单主表的销售明细ID: " + warehouseOutbound.getSalesDetailId());
            }


        }
        return salesContractIds;
    }


    /**
     * 返写库存信息
     * @param outboundDetailList
     * @param opt
     */
    public void writeInventoryManagement(WarehouseOutbound warehouseOutbound, List<WarehouseOutboundDetail> outboundDetailList, String opt) {
        for (WarehouseOutboundDetail outboundDetail : outboundDetailList) {
            InventoryManagement outInventoryManagement = null;
            if ("Y".equalsIgnoreCase(opt)) {
                // 审批通过
                outInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(outboundDetail.getMaterialId(), outboundDetail.getWarehouseCode());
                if (null == outInventoryManagement) {
                    throw new ServiceException("库存信息不存在, 物料编码:" + outboundDetail.getMaterialCode() + ", 仓库: " + outboundDetail.getWarehouseName());
                }
                outInventoryManagement.setInventoryQuantity(outInventoryManagement.getInventoryQuantity().subtract(outboundDetail.getOutboundQuantity()));
                outInventoryManagement.setInventoryQuantity(DecimalUtil.minus2Zero(outInventoryManagement.getInventoryQuantity()));
                outInventoryManagement.setTotalOutboundQuantity(DecimalUtil.null2Zero(outInventoryManagement.getTotalOutboundQuantity()).add(outboundDetail.getOutboundQuantity()));
                bomMainMapper.updateBomMainInventoryQuantity(outboundDetail.getMaterialId(),outboundDetail.getOutboundQuantity(), "sub");
            } else {
                // 审批不通过
                outInventoryManagement = inventoryManagementMapper.selectInventoryManagementByMaterial(outboundDetail.getMaterialId(), outboundDetail.getWarehouseCode());
                if (null == outInventoryManagement) {
                    throw new ServiceException("库存信息不存在, 物料编码:" + outboundDetail.getMaterialCode() + ", 仓库: " + outboundDetail.getWarehouseName());
                }
                outInventoryManagement.setInventoryQuantity(outInventoryManagement.getInventoryQuantity().add(outboundDetail.getOutboundQuantity()));
                outInventoryManagement.setTotalOutboundQuantity(DecimalUtil.null2Zero(outInventoryManagement.getTotalOutboundQuantity()).subtract(outboundDetail.getOutboundQuantity()));
                outInventoryManagement.setTotalOutboundQuantity(DecimalUtil.minus2Zero(outInventoryManagement.getTotalOutboundQuantity()));
                bomMainMapper.updateBomMainInventoryQuantity(outboundDetail.getMaterialId(),outboundDetail.getOutboundQuantity(), "add");
            }
            outInventoryManagement.setModifier(warehouseOutbound.getModifier());
            outInventoryManagement.setModificationTime(warehouseOutbound.getModificationTime());
            inventoryManagementMapper.updateInventoryManagement(outInventoryManagement);
        }

    }

    /**
     * 修改出库
     *
     * @param warehouseOutbound 出库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWarehouseOutboundWithoutNullCheck(WarehouseOutbound warehouseOutbound) {
        warehouseOutboundMapper.deleteWarehouseOutboundDetailByWarehouseOutboundId(warehouseOutbound.getId());
        insertWarehouseOutboundDetail(warehouseOutbound);
        if (Constants.BILL_STATUS_SUBMIT.equals(warehouseOutbound.getFormStatus()) && StringUtils.isEmpty(warehouseOutbound.getOutboundNumber())) {
            warehouseOutbound.setOutboundNumber(assistService.getAndUpdateWarehouseOutBoundOrderNo());
        }
        return warehouseOutboundMapper.updateWarehouseOutboundWithoutNullCheck(warehouseOutbound);
    }


    /**
     * 批量删除出库
     *
     * @param ids 需要删除的出库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWarehouseOutboundByIds(Long[] ids) {
        warehouseOutboundMapper.deleteWarehouseOutboundDetailByWarehouseOutboundIds(ids);
        return warehouseOutboundMapper.deleteWarehouseOutboundByIds(ids);
    }

    /**
     * 删除出库信息
     *
     * @param id 出库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWarehouseOutboundById(Long id) {
        warehouseOutboundMapper.deleteWarehouseOutboundDetailByWarehouseOutboundId(id);
        return warehouseOutboundMapper.deleteWarehouseOutboundById(id);
    }

    /**
     * 新增出库明细信息
     *
     * @param warehouseOutbound 出库对象
     */
    public void insertWarehouseOutboundDetail(WarehouseOutbound warehouseOutbound) {
        List<WarehouseOutboundDetail> warehouseOutboundDetailList = warehouseOutbound.getWarehouseOutboundDetailList();
        Long id = warehouseOutbound.getId();
        if (StringUtils.isNotNull(warehouseOutboundDetailList)) {
            List<WarehouseOutboundDetail> list = new ArrayList<WarehouseOutboundDetail>();
            for (WarehouseOutboundDetail warehouseOutboundDetail : warehouseOutboundDetailList) {
                warehouseOutboundDetail.setWarehouseOutboundId(id);

                warehouseOutboundDetail.setSalesDetailId(warehouseOutbound.getSalesDetailId());
                warehouseOutboundDetail.setStandardOrderNumber(warehouseOutbound.getStandardOrderNumber());
                warehouseOutboundDetail.setSalesItemNumber(warehouseOutbound.getSalesItemNumber());
                warehouseOutboundDetail.setProductNumber(warehouseOutbound.getProductNumber());

                warehouseOutboundDetail.setCreator(warehouseOutbound.getCreator());
                warehouseOutboundDetail.setCreationTime(warehouseOutbound.getCreationTime());
                warehouseOutboundDetail.setModifier(warehouseOutbound.getModifier());
                warehouseOutboundDetail.setModificationTime(warehouseOutbound.getModificationTime());
                warehouseOutboundDetail.setFormStatus(warehouseOutbound.getFormStatus());
                if(StringUtils.isEmpty(warehouseOutboundDetail.getOutboundPerson())) {
                    warehouseOutboundDetail.setOutboundPerson(warehouseOutbound.getModifier());
                }
                list.add(warehouseOutboundDetail);
            }
            if (list.size() > 0) {
                warehouseOutboundMapper.batchWarehouseOutboundDetail(list);
            }
        }
    }
}

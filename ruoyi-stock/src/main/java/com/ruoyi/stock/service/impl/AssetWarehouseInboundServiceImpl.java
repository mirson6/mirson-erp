package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.AssetManagementInventoryMapper;
import com.ruoyi.stock.mapper.AssetManagementMapper;
import com.ruoyi.stock.mapper.WarehouseConfigurationMapper;
import com.ruoyi.stock.service.IAssistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.AssetWarehouseInboundMapper;
import com.ruoyi.stock.service.IAssetWarehouseInboundService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 资产入库Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-12
 */
@Service
public class AssetWarehouseInboundServiceImpl implements IAssetWarehouseInboundService {
    private static final Logger log = LoggerFactory.getLogger(AssetWarehouseInboundServiceImpl.class);

    @Autowired
    private AssetWarehouseInboundMapper assetWarehouseInboundMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private AssetManagementInventoryMapper assetManagementInventoryMapper;

    @Autowired
    private WarehouseConfigurationMapper warehouseConfigurationMapper;

    @Autowired
    private AssetManagementMapper assetManagementMapper;

    /**
     * 查询资产入库
     *
     * @param id 资产入库主键
     * @return 资产入库
     */
    @Override
    public AssetWarehouseInbound selectAssetWarehouseInboundById(Long id) {
        return assetWarehouseInboundMapper.selectAssetWarehouseInboundById(id);
    }

    /**
     * 查询资产入库列表
     *
     * @param assetWarehouseInbound 资产入库
     * @return 资产入库
     */
    @Override
    public List<AssetWarehouseInbound> selectAssetWarehouseInboundList(AssetWarehouseInbound assetWarehouseInbound) {
        return assetWarehouseInboundMapper.selectAssetWarehouseInboundList(assetWarehouseInbound);
    }

    /**
     * 新增资产入库
     *
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertAssetWarehouseInbound(AssetWarehouseInbound assetWarehouseInbound) {
        if (Constants.BILL_STATUS_SUBMIT.equals(assetWarehouseInbound.getFormStatus()) && StringUtils.isEmpty(assetWarehouseInbound.getInboundNumber())) {
            assetWarehouseInbound.setInboundNumber(assistService.getAndUpdateAssetWarehouseInBoundOrderNo());
        }
        int rows = assetWarehouseInboundMapper.insertAssetWarehouseInbound(assetWarehouseInbound);
        insertAssetWarehouseInboundDetail(assetWarehouseInbound);
        return rows;
    }

    /**
     * 修改资产入库
     *
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetWarehouseInbound(AssetWarehouseInbound assetWarehouseInbound) {
        assetWarehouseInboundMapper.deleteAssetWarehouseInboundDetailByAssetWarehouseInboundId(assetWarehouseInbound.getId());
        insertAssetWarehouseInboundDetail(assetWarehouseInbound);
        return assetWarehouseInboundMapper.updateAssetWarehouseInbound(assetWarehouseInbound);
    }

    /**
     * 更新表单状态
     *
     * @param assetWarehouseInbound 资产入库
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetWarehouseInbound assetWarehouseInbound, String opt) {
        AssetWarehouseInbound updateAssetWarehouseInbound = new AssetWarehouseInbound();
        updateAssetWarehouseInbound.setId(assetWarehouseInbound.getId());
        updateAssetWarehouseInbound.setFormStatus(assetWarehouseInbound.getFormStatus());
        updateAssetWarehouseInbound.setUpdateBy(assetWarehouseInbound.getUpdateBy());
        updateAssetWarehouseInbound.setUpdateTime(assetWarehouseInbound.getUpdateTime());
        updateAssetWarehouseInbound.setApprover(assetWarehouseInbound.getApprover());
        updateAssetWarehouseInbound.setApprovalDate(assetWarehouseInbound.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(assetWarehouseInbound.getFormStatus()) && StringUtils.isEmpty(assetWarehouseInbound.getInboundNumber())) {
            assetWarehouseInbound.setInboundNumber(assistService.getAndUpdateAssetWarehouseInBoundOrderNo());
        }
        return assetWarehouseInboundMapper.updateAssetWarehouseInbound(updateAssetWarehouseInbound);
    }

    /**
     * 修改资产入库
     *
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetWarehouseInboundWithoutNullCheck(AssetWarehouseInbound assetWarehouseInbound) {
        if(Constants.BILL_STATUS_SUBMIT.equals(assetWarehouseInbound.getFormStatus()) && StringUtils.isEmpty(assetWarehouseInbound.getInboundNumber())) {
            assetWarehouseInbound.setInboundNumber(assistService.getAndUpdateAssetWarehouseInBoundOrderNo());
        }
        assetWarehouseInboundMapper.deleteAssetWarehouseInboundDetailByAssetWarehouseInboundId(assetWarehouseInbound.getId());
        insertAssetWarehouseInboundDetail(assetWarehouseInbound);
        return assetWarehouseInboundMapper.updateAssetWarehouseInboundWithoutNullCheck(assetWarehouseInbound);
    }


    /**
     * 初始化入库信息
     * @return
     */
    private AssetManagementInventory initInInventoryManagement(AssetWarehouseInbound warehouseInbound, AssetWarehouseInboundDetail assetWarehouseInboundDetail) {
        AssetManagementInventory inInventoryManagement = new AssetManagementInventory();
        inInventoryManagement.setBranchFactory(warehouseInbound.getFactory());
        WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByCode(warehouseInbound.getWarehouseCode());
        if(null == warehouseConfiguration) {
            throw new ServiceException("仓库配置不存在, 仓库代码: " + warehouseInbound.getWarehouseCode());
        }

        inInventoryManagement.setWarehouseCode(warehouseConfiguration.getWarehouseCode());
        inInventoryManagement.setWarehouseName(warehouseConfiguration.getWarehouseName());
        inInventoryManagement.setWarehouseType(warehouseConfiguration.getWarehouseType());
        inInventoryManagement.setAssetId(assetWarehouseInboundDetail.getAssetId());
        inInventoryManagement.setAssetCode(assetWarehouseInboundDetail.getAssetCode());
        inInventoryManagement.setAssetName(assetWarehouseInboundDetail.getAssetName());
        inInventoryManagement.setAssetImagePath(assetWarehouseInboundDetail.getAssetImagePath());
        inInventoryManagement.setUnit(assetWarehouseInboundDetail.getUnit());
        inInventoryManagement.setInventoryQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTotalInboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTotalOutboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setCreator(warehouseInbound.getCreator());
        inInventoryManagement.setCreationTime(new Date());
        inInventoryManagement.setModifier(warehouseInbound.getModifier());
        inInventoryManagement.setModificationTime(new Date());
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
    public int approve(AssetWarehouseInbound warehouseInbound, String opt) {
        int result = 0;
        List<AssetWarehouseInboundDetail> warehouseInboundDetailList = warehouseInbound.getAssetWarehouseInboundDetailList();
        if("Y".equalsIgnoreCase(opt)) {
            // 审批通过
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_APPROVED);
            for(AssetWarehouseInboundDetail warehouseInboundDetail : warehouseInboundDetailList)  {
                AssetManagementInventory inInventoryManagement = assetManagementInventoryMapper.selectAssetManagementInventoryByAsset(warehouseInboundDetail.getAssetId(), warehouseInbound.getWarehouse());
                if(null == inInventoryManagement) {
                    inInventoryManagement = initInInventoryManagement(warehouseInbound, warehouseInboundDetail);
                }
                BigDecimal currentInQuantity = warehouseInboundDetail.getCurrentInboundQuantity() == null ? BigDecimal.ZERO: warehouseInboundDetail.getCurrentInboundQuantity();
                inInventoryManagement.setInventoryQuantity(DecimalUtil.null2Zero(inInventoryManagement.getInventoryQuantity()).add(currentInQuantity));
                inInventoryManagement.setTotalInboundQuantity(DecimalUtil.null2Zero(inInventoryManagement.getTotalInboundQuantity()).add(currentInQuantity));
                if(null == inInventoryManagement.getId()) {
                    assetManagementInventoryMapper.insertAssetManagementInventory(inInventoryManagement);
                }else {
                    assetManagementInventoryMapper.updateAssetManagementInventory(inInventoryManagement);
                }
                assetManagementMapper.updateAssetManagementQuantity(inInventoryManagement.getAssetId(), currentInQuantity, "add");
            }
        }else {
            warehouseInbound.setFormStatus(Constants.BILL_STATUS_REJECTED);
            // 反审
            for(AssetWarehouseInboundDetail warehouseInboundDetail : warehouseInboundDetailList)  {
                AssetManagementInventory inInventoryManagement = assetManagementInventoryMapper.selectAssetManagementInventoryByAsset(warehouseInboundDetail.getAssetId(), warehouseInbound.getWarehouse());
                if(null == inInventoryManagement) {
                    throw new ServiceException("库存信息不存在, 资产编码:" + warehouseInboundDetail.getAssetCode());
                }
                BigDecimal currentInQuantity = warehouseInboundDetail.getCurrentInboundQuantity() == null ? BigDecimal.ZERO: warehouseInboundDetail.getCurrentInboundQuantity();
                inInventoryManagement.setInventoryQuantity(inInventoryManagement.getInventoryQuantity().subtract(currentInQuantity));
                inInventoryManagement.setInventoryQuantity(DecimalUtil.minus2Zero(inInventoryManagement.getInventoryQuantity()));
                inInventoryManagement.setTotalInboundQuantity(DecimalUtil.null2Zero(inInventoryManagement.getTotalInboundQuantity()).subtract(currentInQuantity));
                inInventoryManagement.setTotalInboundQuantity(DecimalUtil.minus2Zero(inInventoryManagement.getTotalInboundQuantity()));
                assetManagementInventoryMapper.updateAssetManagementInventory(inInventoryManagement);
                assetManagementMapper.updateAssetManagementQuantity(inInventoryManagement.getAssetId(), currentInQuantity, "sub");

            }

        }
        result = updateFormStatus(warehouseInbound, opt);

        return result;
    }

    /**
     * 批量删除资产入库
     *
     * @param ids 需要删除的资产入库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetWarehouseInboundByIds(Long[] ids) {
        assetWarehouseInboundMapper.deleteAssetWarehouseInboundDetailByAssetWarehouseInboundIds(ids);
        return assetWarehouseInboundMapper.deleteAssetWarehouseInboundByIds(ids);
    }

    /**
     * 删除资产入库信息
     *
     * @param id 资产入库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetWarehouseInboundById(Long id) {
        assetWarehouseInboundMapper.deleteAssetWarehouseInboundDetailByAssetWarehouseInboundId(id);
        return assetWarehouseInboundMapper.deleteAssetWarehouseInboundById(id);
    }

    /**
     * 新增资产入库明细信息
     *
     * @param assetWarehouseInbound 资产入库对象
     */
    public void insertAssetWarehouseInboundDetail(AssetWarehouseInbound assetWarehouseInbound) {
        List<AssetWarehouseInboundDetail> assetWarehouseInboundDetailList = assetWarehouseInbound.getAssetWarehouseInboundDetailList();
        Long id = assetWarehouseInbound.getId();
        if (StringUtils.isNotNull(assetWarehouseInboundDetailList)) {
            List<AssetWarehouseInboundDetail> list = new ArrayList<AssetWarehouseInboundDetail>();
            for (AssetWarehouseInboundDetail assetWarehouseInboundDetail : assetWarehouseInboundDetailList) {
                assetWarehouseInboundDetail.setAssetWarehouseInboundId(id);
                assetWarehouseInboundDetail.setFactory(assetWarehouseInbound.getFactory());
                assetWarehouseInboundDetail.setWorkCenter(assetWarehouseInbound.getWorkCenter());
                assetWarehouseInboundDetail.setInboundNumber(assetWarehouseInbound.getInboundNumber());
                assetWarehouseInboundDetail.setInboundType(assetWarehouseInbound.getInboundType());
                assetWarehouseInboundDetail.setWarehouse(assetWarehouseInbound.getWarehouse());
                assetWarehouseInboundDetail.setAssetPurchaseOrderNumber(assetWarehouseInbound.getAssetPurchaseOrderNumber());
                assetWarehouseInboundDetail.setModifier(assetWarehouseInbound.getModifier());
                assetWarehouseInboundDetail.setModificationTime(assetWarehouseInbound.getModificationTime());
                assetWarehouseInboundDetail.setFormStatus(assetWarehouseInbound.getFormStatus());
                assetWarehouseInboundDetail.setInboundPerson(assetWarehouseInbound.getInboundPerson());
                assetWarehouseInboundDetail.setInboundTime(assetWarehouseInbound.getInboundTime());
                list.add(assetWarehouseInboundDetail);
            }
            if (list.size() > 0) {
                assetWarehouseInboundMapper.batchAssetWarehouseInboundDetail(list);
            }
        }
    }
}

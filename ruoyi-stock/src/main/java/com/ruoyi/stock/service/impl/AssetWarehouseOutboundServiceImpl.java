package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.AssetManagementInventoryMapper;
import com.ruoyi.stock.mapper.WarehouseConfigurationMapper;
import com.ruoyi.stock.service.IAssistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.AssetWarehouseOutboundMapper;
import com.ruoyi.stock.service.IAssetWarehouseOutboundService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 资产出库Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-12
 */
@Service
public class AssetWarehouseOutboundServiceImpl implements IAssetWarehouseOutboundService {
    private static final Logger log = LoggerFactory.getLogger(AssetWarehouseOutboundServiceImpl.class);

    @Autowired
    private AssetWarehouseOutboundMapper assetWarehouseOutboundMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private AssetManagementInventoryMapper assetManagementInventoryMapper;

    @Autowired
    private WarehouseConfigurationMapper warehouseConfigurationMapper;

    /**
     * 查询资产出库
     *
     * @param id 资产出库主键
     * @return 资产出库
     */
    @Override
    public AssetWarehouseOutbound selectAssetWarehouseOutboundById(Long id) {
        return assetWarehouseOutboundMapper.selectAssetWarehouseOutboundById(id);
    }

    /**
     * 查询资产出库列表
     *
     * @param assetWarehouseOutbound 资产出库
     * @return 资产出库
     */
    @Override
    public List<AssetWarehouseOutbound> selectAssetWarehouseOutboundList(AssetWarehouseOutbound assetWarehouseOutbound) {
        return assetWarehouseOutboundMapper.selectAssetWarehouseOutboundList(assetWarehouseOutbound);
    }

    /**
     * 新增资产出库
     *
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    @Transactional
    @Override
    public int insertAssetWarehouseOutbound(AssetWarehouseOutbound assetWarehouseOutbound) {
        if (Constants.BILL_STATUS_SUBMIT.equals(assetWarehouseOutbound.getFormStatus()) && StringUtils.isEmpty(assetWarehouseOutbound.getOutboundNumber())) {
            assetWarehouseOutbound.setOutboundNumber(assistService.getAndUpdateAssetWarehouseOutBoundOrderNo());
        }
        int rows = assetWarehouseOutboundMapper.insertAssetWarehouseOutbound(assetWarehouseOutbound);
        insertAssetWarehouseOutboundDetail(assetWarehouseOutbound);
        return rows;
    }

    /**
     * 修改资产出库
     *
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetWarehouseOutbound(AssetWarehouseOutbound assetWarehouseOutbound) {
        assetWarehouseOutboundMapper.deleteAssetWarehouseOutboundDetailByAssetWarehouseOutboundId(assetWarehouseOutbound.getId());
        insertAssetWarehouseOutboundDetail(assetWarehouseOutbound);
        return assetWarehouseOutboundMapper.updateAssetWarehouseOutbound(assetWarehouseOutbound);
    }

    /**
     * 更新表单状态
     *
     * @param assetWarehouseOutbound 资产出库
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetWarehouseOutbound assetWarehouseOutbound, String opt) {
        AssetWarehouseOutbound updateAssetWarehouseOutbound = new AssetWarehouseOutbound();
        updateAssetWarehouseOutbound.setId(assetWarehouseOutbound.getId());
        updateAssetWarehouseOutbound.setFormStatus(assetWarehouseOutbound.getFormStatus());
        updateAssetWarehouseOutbound.setUpdateBy(assetWarehouseOutbound.getUpdateBy());
        updateAssetWarehouseOutbound.setUpdateTime(assetWarehouseOutbound.getUpdateTime());
        updateAssetWarehouseOutbound.setApprover(assetWarehouseOutbound.getApprover());
        updateAssetWarehouseOutbound.setApprovalDate(assetWarehouseOutbound.getApprovalDate());
        updateAssetWarehouseOutbound.setOutboundType(assetWarehouseOutbound.getOutboundType());
        updateAssetWarehouseOutbound.setDocumentDate(assetWarehouseOutbound.getDocumentDate());
        updateAssetWarehouseOutbound.setWarehouseCode(assetWarehouseOutbound.getWarehouseCode());
        updateAssetWarehouseOutbound.setWarehouseName(assetWarehouseOutbound.getWarehouseName());
        updateAssetWarehouseOutbound.setRemarks(assetWarehouseOutbound.getRemarks());
        if (Constants.BILL_STATUS_SUBMIT.equals(assetWarehouseOutbound.getFormStatus()) && StringUtils.isEmpty(assetWarehouseOutbound.getOutboundNumber())) {
            assetWarehouseOutbound.setOutboundNumber(assistService.getAndUpdateAssetWarehouseOutBoundOrderNo());
        }
        return assetWarehouseOutboundMapper.updateAssetWarehouseOutbound(updateAssetWarehouseOutbound);
    }

    /**
     * 初始化出库信息
     * @return
     */
    private AssetManagementInventory initInInventoryManagement(AssetWarehouseOutbound warehouseOutbound, AssetWarehouseOutboundDetail assetWarehouseOutboundDetail) {
        AssetManagementInventory inInventoryManagement = new AssetManagementInventory();
        inInventoryManagement.setBranchFactory(warehouseOutbound.getFactory());
        WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByCode(warehouseOutbound.getWarehouseCode());
        if(null == warehouseConfiguration) {
            throw new ServiceException("仓库配置不存在, 仓库代码: " + warehouseOutbound.getWarehouseCode());
        }

        inInventoryManagement.setWarehouseCode(warehouseConfiguration.getWarehouseCode());
        inInventoryManagement.setWarehouseName(warehouseConfiguration.getWarehouseName());
        inInventoryManagement.setWarehouseType(warehouseConfiguration.getWarehouseType());
        inInventoryManagement.setAssetId(assetWarehouseOutboundDetail.getAssetId());
        inInventoryManagement.setAssetCode(assetWarehouseOutboundDetail.getAssetCode());
        inInventoryManagement.setAssetName(assetWarehouseOutboundDetail.getAssetName());
        inInventoryManagement.setAssetImagePath(assetWarehouseOutboundDetail.getAssetImagePath());
        inInventoryManagement.setUnit(assetWarehouseOutboundDetail.getUnit());
        inInventoryManagement.setInventoryQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTotalInboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setTotalOutboundQuantity(BigDecimal.ZERO);
        inInventoryManagement.setCreator(warehouseOutbound.getCreator());
        inInventoryManagement.setCreationTime(new Date());
        inInventoryManagement.setModifier(warehouseOutbound.getModifier());
        inInventoryManagement.setModificationTime(new Date());
        return inInventoryManagement;
    }


    @Override
    @Transactional
    public int approve(AssetWarehouseOutbound warehouseOutbound, String opt) {
        int result = 0;
        if("Y".equalsIgnoreCase(opt)) {
            warehouseOutbound.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            warehouseOutbound.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        result = updateFormStatus(warehouseOutbound, opt);

        // 返写库存数
        List<AssetWarehouseOutboundDetail> assetWarehouseOutboundDetailList = warehouseOutbound.getAssetWarehouseOutboundDetailList();
        if(null != assetWarehouseOutboundDetailList && assetWarehouseOutboundDetailList.size() > 0) {
            for (AssetWarehouseOutboundDetail outboundDetail : assetWarehouseOutboundDetailList) {
                AssetManagementInventory managementInventory = null;
                if("Y".equalsIgnoreCase(opt)) {
                    managementInventory = assetManagementInventoryMapper.selectAssetManagementInventoryByAsset(outboundDetail.getAssetId(), warehouseOutbound.getWarehouseCode());
                    if(null == managementInventory) {
                        managementInventory = initInInventoryManagement(warehouseOutbound, outboundDetail);
                    }
                    managementInventory.setInventoryQuantity(managementInventory.getInventoryQuantity().subtract(outboundDetail.getOutboundQuantity()));
                    managementInventory.setInventoryQuantity(DecimalUtil.minus2Zero(managementInventory.getInventoryQuantity()));
                    managementInventory.setTotalOutboundQuantity(DecimalUtil.null2Zero(managementInventory.getTotalOutboundQuantity()).add(outboundDetail.getOutboundQuantity()));
                    if(null == managementInventory.getId()) {
                        assetManagementInventoryMapper.insertAssetManagementInventory(managementInventory);
                    }else {
                        assetManagementInventoryMapper.updateAssetManagementInventory(managementInventory);
                    }
                }else {
                    // 审批不通过
                    managementInventory = assetManagementInventoryMapper.selectAssetManagementInventoryByAsset(outboundDetail.getAssetId(), warehouseOutbound.getWarehouseCode());
                    if (null == managementInventory) {
                        throw new ServiceException("库存信息不存在, 资产编码:" + outboundDetail.getAssetCode() + ", 仓库: " + outboundDetail.getWarehouseName());
                    }
                    managementInventory.setInventoryQuantity(managementInventory.getInventoryQuantity().add(outboundDetail.getOutboundQuantity()));
                    managementInventory.setTotalOutboundQuantity(DecimalUtil.null2Zero(managementInventory.getTotalOutboundQuantity()).subtract(outboundDetail.getOutboundQuantity()));
                    managementInventory.setTotalOutboundQuantity(DecimalUtil.minus2Zero(managementInventory.getTotalOutboundQuantity()));
                    assetManagementInventoryMapper.updateAssetManagementInventory(managementInventory);
                }

            }
        }

        return result;
    }


    /**
     * 修改资产出库
     *
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetWarehouseOutboundWithoutNullCheck(AssetWarehouseOutbound assetWarehouseOutbound) {

        if (Constants.BILL_STATUS_SUBMIT.equals(assetWarehouseOutbound.getFormStatus()) && StringUtils.isEmpty(assetWarehouseOutbound.getOutboundNumber())) {
            assetWarehouseOutbound.setOutboundNumber(assistService.getAndUpdateAssetWarehouseOutBoundOrderNo());
        }

        assetWarehouseOutboundMapper.deleteAssetWarehouseOutboundDetailByAssetWarehouseOutboundId(assetWarehouseOutbound.getId());
        insertAssetWarehouseOutboundDetail(assetWarehouseOutbound);
        return assetWarehouseOutboundMapper.updateAssetWarehouseOutboundWithoutNullCheck(assetWarehouseOutbound);
    }


    /**
     * 批量删除资产出库
     *
     * @param ids 需要删除的资产出库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetWarehouseOutboundByIds(Long[] ids) {
        assetWarehouseOutboundMapper.deleteAssetWarehouseOutboundDetailByAssetWarehouseOutboundIds(ids);
        return assetWarehouseOutboundMapper.deleteAssetWarehouseOutboundByIds(ids);
    }

    /**
     * 删除资产出库信息
     *
     * @param id 资产出库主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetWarehouseOutboundById(Long id) {
        assetWarehouseOutboundMapper.deleteAssetWarehouseOutboundDetailByAssetWarehouseOutboundId(id);
        return assetWarehouseOutboundMapper.deleteAssetWarehouseOutboundById(id);
    }

    /**
     * 新增资产出库明细信息
     *
     * @param assetWarehouseOutbound 资产出库对象
     */
    public void insertAssetWarehouseOutboundDetail(AssetWarehouseOutbound assetWarehouseOutbound) {
        List<AssetWarehouseOutboundDetail> assetWarehouseOutboundDetailList = assetWarehouseOutbound.getAssetWarehouseOutboundDetailList();
        Long id = assetWarehouseOutbound.getId();
        if (StringUtils.isNotNull(assetWarehouseOutboundDetailList)) {
            List<AssetWarehouseOutboundDetail> list = new ArrayList<AssetWarehouseOutboundDetail>();
            for (AssetWarehouseOutboundDetail assetWarehouseOutboundDetail : assetWarehouseOutboundDetailList) {
                assetWarehouseOutboundDetail.setAssetWarehouseOutboundId(id);
                assetWarehouseOutboundDetail.setCreator(assetWarehouseOutbound.getCreator());
                assetWarehouseOutboundDetail.setCreationTime(assetWarehouseOutbound.getCreationTime());
                assetWarehouseOutboundDetail.setModifier(assetWarehouseOutbound.getModifier());
                assetWarehouseOutboundDetail.setModificationTime(assetWarehouseOutbound.getModificationTime());
                assetWarehouseOutboundDetail.setFormStatus(assetWarehouseOutbound.getFormStatus());
                if(StringUtils.isEmpty(assetWarehouseOutboundDetail.getOutboundPerson())) {
                    assetWarehouseOutboundDetail.setOutboundPerson(assetWarehouseOutbound.getModifier());
                }
                list.add(assetWarehouseOutboundDetail);
            }
            if (list.size() > 0) {
                assetWarehouseOutboundMapper.batchAssetWarehouseOutboundDetail(list);
            }
        }
    }
}

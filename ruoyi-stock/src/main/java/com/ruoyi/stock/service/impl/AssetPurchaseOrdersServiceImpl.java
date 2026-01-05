package com.ruoyi.stock.service.impl;

import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.service.IAssistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.AssetPurchaseOrdersMapper;
import com.ruoyi.stock.service.IAssetPurchaseOrdersService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 资产采购订单Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-11
 */
@Service
public class AssetPurchaseOrdersServiceImpl implements IAssetPurchaseOrdersService {
    private static final Logger log = LoggerFactory.getLogger(AssetPurchaseOrdersServiceImpl.class);

    @Autowired
    private AssetPurchaseOrdersMapper assetPurchaseOrdersMapper;

    @Autowired
    private IAssistService assistService;

    /**
     * 查询资产采购订单
     *
     * @param id 资产采购订单主键
     * @return 资产采购订单
     */
    @Override
    public AssetPurchaseOrders selectAssetPurchaseOrdersById(Long id) {
        return assetPurchaseOrdersMapper.selectAssetPurchaseOrdersById(id);
    }

    /**
     * 查询资产采购订单列表
     *
     * @param assetPurchaseOrders 资产采购订单
     * @return 资产采购订单
     */
    @Override
    public List<AssetPurchaseOrders> selectAssetPurchaseOrdersList(AssetPurchaseOrders assetPurchaseOrders) {
        return assetPurchaseOrdersMapper.selectAssetPurchaseOrdersList(assetPurchaseOrders);
    }

    /**
     * 新增资产采购订单
     *
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertAssetPurchaseOrders(AssetPurchaseOrders assetPurchaseOrders) {
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchaseOrders.getFormStatus()) && StringUtils.isEmpty(assetPurchaseOrders.getPurchaseOrderNumber())) {
            assetPurchaseOrders.setPurchaseOrderNumber(assistService.getAndUpdateAssetPurchaseNo());
        }
        int rows = assetPurchaseOrdersMapper.insertAssetPurchaseOrders(assetPurchaseOrders);
        insertAssetPurchaseOrderDetails(assetPurchaseOrders);
        return rows;
    }

    /**
     * 修改资产采购订单
     *
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetPurchaseOrders(AssetPurchaseOrders assetPurchaseOrders) {
        assetPurchaseOrdersMapper.deleteAssetPurchaseOrderDetailsByAssetPurchaseOrdersId(assetPurchaseOrders.getId());
        insertAssetPurchaseOrderDetails(assetPurchaseOrders);
        return assetPurchaseOrdersMapper.updateAssetPurchaseOrders(assetPurchaseOrders);
    }

    /**
     * 更新表单状态
     *
     * @param assetPurchaseOrders 资产采购订单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetPurchaseOrders assetPurchaseOrders, String opt) {
        AssetPurchaseOrders updateAssetPurchaseOrders = new AssetPurchaseOrders();
        updateAssetPurchaseOrders.setId(assetPurchaseOrders.getId());
        updateAssetPurchaseOrders.setFormStatus(assetPurchaseOrders.getFormStatus());
        updateAssetPurchaseOrders.setUpdateBy(assetPurchaseOrders.getUpdateBy());
        updateAssetPurchaseOrders.setUpdateTime(assetPurchaseOrders.getUpdateTime());
        updateAssetPurchaseOrders.setApprover(assetPurchaseOrders.getApprover());
        updateAssetPurchaseOrders.setApprovalDate(assetPurchaseOrders.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchaseOrders.getFormStatus()) && StringUtils.isEmpty(assetPurchaseOrders.getPurchaseOrderNumber())) {
            assetPurchaseOrders.setPurchaseOrderNumber(assistService.getAndUpdateAssetPurchaseNo());
        }
        return assetPurchaseOrdersMapper.updateAssetPurchaseOrders(updateAssetPurchaseOrders);
    }

    /**
     * 修改资产采购订单
     *
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateAssetPurchaseOrdersWithoutNullCheck(AssetPurchaseOrders assetPurchaseOrders) {
        if (Constants.BILL_STATUS_SUBMIT.equals(assetPurchaseOrders.getFormStatus()) && StringUtils.isEmpty(assetPurchaseOrders.getPurchaseOrderNumber())) {
            assetPurchaseOrders.setPurchaseOrderNumber(assistService.getAndUpdateAssetPurchaseNo());
        }
        assetPurchaseOrdersMapper.deleteAssetPurchaseOrderDetailsByAssetPurchaseOrdersId(assetPurchaseOrders.getId());
        insertAssetPurchaseOrderDetails(assetPurchaseOrders);
        return assetPurchaseOrdersMapper.updateAssetPurchaseOrdersWithoutNullCheck(assetPurchaseOrders);
    }


    /**
     * 批量删除资产采购订单
     *
     * @param ids 需要删除的资产采购订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetPurchaseOrdersByIds(Long[] ids) {
        assetPurchaseOrdersMapper.deleteAssetPurchaseOrderDetailsByAssetPurchaseOrdersIds(ids);
        return assetPurchaseOrdersMapper.deleteAssetPurchaseOrdersByIds(ids);
    }

    /**
     * 删除资产采购订单信息
     *
     * @param id 资产采购订单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteAssetPurchaseOrdersById(Long id) {
        assetPurchaseOrdersMapper.deleteAssetPurchaseOrderDetailsByAssetPurchaseOrdersId(id);
        return assetPurchaseOrdersMapper.deleteAssetPurchaseOrdersById(id);
    }

    @Override
    @Transactional
    public int approve(AssetPurchaseOrders purchaseOrders, String opt) {
        int result = 0;
        if ("Y".equalsIgnoreCase(opt)) {
            purchaseOrders.setFormStatus(Constants.BILL_STATUS_APPROVED);
        } else {
            purchaseOrders.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        result = updateFormStatus(purchaseOrders, opt);

        return result;
    }

    /**
     * 新增资产采购订单明细信息
     *
     * @param assetPurchaseOrders 资产采购订单对象
     */
    public void insertAssetPurchaseOrderDetails(AssetPurchaseOrders assetPurchaseOrders) {
        List<AssetPurchaseOrderDetails> assetPurchaseOrderDetailsList = assetPurchaseOrders.getAssetPurchaseOrderDetailsList();
        Long id = assetPurchaseOrders.getId();
        if (StringUtils.isNotNull(assetPurchaseOrderDetailsList)) {
            List<AssetPurchaseOrderDetails> list = new ArrayList<AssetPurchaseOrderDetails>();
            for (AssetPurchaseOrderDetails assetPurchaseOrderDetails : assetPurchaseOrderDetailsList) {
                assetPurchaseOrderDetails.setAssetPurchaseOrdersId(id);
                assetPurchaseOrderDetails.setSupplierCode(assetPurchaseOrders.getSupplierCode());
                assetPurchaseOrderDetails.setSupplierName(assetPurchaseOrders.getSupplierName());
                assetPurchaseOrderDetails.setFormStatus(assetPurchaseOrders.getFormStatus());
                assetPurchaseOrderDetails.setModifier(assetPurchaseOrders.getModifier());
                assetPurchaseOrderDetails.setModificationTime(assetPurchaseOrders.getModificationTime());
                assetPurchaseOrderDetails.setCreator(assetPurchaseOrders.getCreator());
                assetPurchaseOrderDetails.setCreationTime(assetPurchaseOrders.getCreationTime());

                list.add(assetPurchaseOrderDetails);
            }
            if (list.size() > 0) {
                assetPurchaseOrdersMapper.batchAssetPurchaseOrderDetails(list);
            }
        }
    }
}

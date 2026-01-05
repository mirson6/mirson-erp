package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.stock.domain.PurchaseOrderDetails;
import com.ruoyi.stock.domain.PurchaseOrders;
import com.ruoyi.stock.mapper.PurchaseOrdersMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IPurchaseOrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.domain.PurchaseOrdersModificationDetails;
import com.ruoyi.stock.mapper.PurchaseOrdersModificationMapper;
import com.ruoyi.stock.domain.PurchaseOrdersModification;
import com.ruoyi.stock.service.IPurchaseOrdersModificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 采购订单变更Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-31
 */
@Service
public class PurchaseOrdersModificationServiceImpl implements IPurchaseOrdersModificationService {
    private static final Logger log = LoggerFactory.getLogger(PurchaseOrdersModificationServiceImpl.class);

    @Autowired
    private PurchaseOrdersModificationMapper purchaseOrdersModificationMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IPurchaseOrdersService purchaseOrdersService;

    @Autowired
    private PurchaseOrdersMapper purchaseOrdersMapper;


    /**
     * 查询采购订单变更
     *
     * @param id 采购订单变更主键
     * @return 采购订单变更
     */
    @Override
    public PurchaseOrdersModification selectPurchaseOrdersModificationById(Long id) {
        return purchaseOrdersModificationMapper.selectPurchaseOrdersModificationById(id);
    }

    /**
     * 查询采购订单变更列表
     *
     * @param purchaseOrdersModification 采购订单变更
     * @return 采购订单变更
     */
    @Override
    public List<PurchaseOrdersModification> selectPurchaseOrdersModificationList(PurchaseOrdersModification purchaseOrdersModification) {
        return purchaseOrdersModificationMapper.selectPurchaseOrdersModificationList(purchaseOrdersModification);
    }

    /**
     * 新增采购订单变更
     *
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPurchaseOrdersModification(PurchaseOrdersModification purchaseOrdersModification) {

        if (Constants.BILL_STATUS_SUBMIT.equals(purchaseOrdersModification.getFormStatus()) && StringUtils.isEmpty(purchaseOrdersModification.getModifyPurchaseOrderNumber())) {
            purchaseOrdersModification.setModifyPurchaseOrderNumber(assistService.getAndUpdatePurchaseNo());
        }
        int rows = purchaseOrdersModificationMapper.insertPurchaseOrdersModification(purchaseOrdersModification);
        insertPurchaseOrdersModificationDetails(purchaseOrdersModification);
        return rows;
    }

    /**
     * 修改采购订单变更
     *
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchaseOrdersModification(PurchaseOrdersModification purchaseOrdersModification) {
        purchaseOrdersModificationMapper.deletePurchaseOrdersModificationDetailsByPurchaseOrdersModificationId(purchaseOrdersModification.getId());
        insertPurchaseOrdersModificationDetails(purchaseOrdersModification);
        return purchaseOrdersModificationMapper.updatePurchaseOrdersModification(purchaseOrdersModification);
    }

    /**
     * 更新表单状态
     *
     * @param purchaseOrdersModification 采购订单变更
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PurchaseOrdersModification purchaseOrdersModification, String opt) {
        PurchaseOrdersModification updatePurchaseOrdersModification = new PurchaseOrdersModification();
        updatePurchaseOrdersModification.setId(purchaseOrdersModification.getId());
        updatePurchaseOrdersModification.setFormStatus(purchaseOrdersModification.getFormStatus());
        updatePurchaseOrdersModification.setUpdateBy(purchaseOrdersModification.getUpdateBy());
        updatePurchaseOrdersModification.setUpdateTime(purchaseOrdersModification.getUpdateTime());
        updatePurchaseOrdersModification.setApprover(purchaseOrdersModification.getApprover());
        updatePurchaseOrdersModification.setApprovalDate(purchaseOrdersModification.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(purchaseOrdersModification.getFormStatus()) && StringUtils.isEmpty(purchaseOrdersModification.getModifyPurchaseOrderNumber())) {
            purchaseOrdersModification.setModifyPurchaseOrderNumber(assistService.getAndUpdatePurchaseNo());
        }
        return purchaseOrdersModificationMapper.updatePurchaseOrdersModification(updatePurchaseOrdersModification);
    }

    /**
     * 审批单据
     * @param purchaseOrdersModification
     * @param opt
     * @return
     */
    @Override
    @Transactional
    public int approve(PurchaseOrdersModification purchaseOrdersModification, String opt) {
        PurchaseOrders purchaseOrders = purchaseOrdersService.selectPurchaseOrdersById(purchaseOrdersModification.getPurchaseOrdersId());
        if(null == purchaseOrders) {
            throw new ServiceException("采购订单不存在, id:" + purchaseOrdersModification.getPurchaseOrdersId());
        }
        if("Y".equalsIgnoreCase(opt)) {
            purchaseOrdersModification.setFormStatus(Constants.BILL_STATUS_APPROVED);
            // 更新变更金额信息
            purchaseOrders.setTotalPurchaseAmount(purchaseOrdersModification.getModifyTotalPurchaseAmount());
            purchaseOrders.setTotalPurchaseQuantity(purchaseOrdersModification.getModifyTotalPurchaseQuantity());
            purchaseOrders.setTotalTaxInclusiveAmount(purchaseOrdersModification.getModifyTotalTaxInclusiveAmount());
            List<PurchaseOrdersModificationDetails> purchaseOrdersModificationDetailsList = purchaseOrdersModification.getPurchaseOrdersModificationDetailsList();
            for(PurchaseOrderDetails purchaseOrderDetails : purchaseOrders.getPurchaseOrderDetailsList()) {
                PurchaseOrdersModificationDetails ordersModificationDetails = getByPurchaseOrdersDetailsId(purchaseOrderDetails.getId(), purchaseOrdersModificationDetailsList);
                purchaseOrderDetails.setPurchaseAmount(ordersModificationDetails.getModifyPurchaseAmount());
                purchaseOrderDetails.setPurchaseQuantity(ordersModificationDetails.getModifyPurchaseQuantity());
                purchaseOrderDetails.setTaxInclusivePurchaseAmount(ordersModificationDetails.getModifyTaxInclusiveAmount());
                purchaseOrdersMapper.updatePurchaseOrderDetails(purchaseOrderDetails);
            }
        }else {
            purchaseOrdersModification.setFormStatus(Constants.BILL_STATUS_REJECTED);
            // 返写之前金额信息
            purchaseOrders.setTotalPurchaseAmount(purchaseOrdersModification.getTotalPurchaseAmount());
            purchaseOrders.setTotalPurchaseQuantity(purchaseOrdersModification.getTotalPurchaseQuantity());
            purchaseOrders.setTotalTaxInclusiveAmount(purchaseOrdersModification.getTotalTaxInclusiveAmount());
            List<PurchaseOrdersModificationDetails> purchaseOrdersModificationDetailsList = purchaseOrdersModification.getPurchaseOrdersModificationDetailsList();
            for(PurchaseOrderDetails purchaseOrderDetails : purchaseOrders.getPurchaseOrderDetailsList()) {
                PurchaseOrdersModificationDetails ordersModificationDetails = getByPurchaseOrdersDetailsId(purchaseOrderDetails.getId(), purchaseOrdersModificationDetailsList);
                purchaseOrderDetails.setPurchaseAmount(ordersModificationDetails.getPurchaseAmount());
                purchaseOrderDetails.setPurchaseQuantity(ordersModificationDetails.getPurchaseQuantity());
                purchaseOrderDetails.setTaxInclusivePurchaseAmount(ordersModificationDetails.getTaxInclusivePurchaseAmount());
                purchaseOrdersMapper.updatePurchaseOrderDetails(purchaseOrderDetails);
            }
        }
        // 更新采购订单信息
        purchaseOrdersMapper.updatePurchaseOrders(purchaseOrders);

        return updateFormStatus(purchaseOrdersModification, opt);
    }

    /**
     * 根据订单明细ID获取变更明细信息
     * @param purchaseOrdersDetailsId
     * @param purchaseOrdersModificationDetailsList
     * @return
     */
    private PurchaseOrdersModificationDetails getByPurchaseOrdersDetailsId(Long purchaseOrdersDetailsId, List<PurchaseOrdersModificationDetails> purchaseOrdersModificationDetailsList) {
        for(PurchaseOrdersModificationDetails purchaseOrdersModificationDetails : purchaseOrdersModificationDetailsList) {
            if(purchaseOrdersModificationDetails.getPurchaseOrdersDetailsId().equals(purchaseOrdersDetailsId)) {
                return purchaseOrdersModificationDetails;
            }
        }
        return null;
    }

    /**
     * 修改采购订单变更
     *
     * @param purchaseOrdersModification 采购订单变更
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePurchaseOrdersModificationWithoutNullCheck(PurchaseOrdersModification purchaseOrdersModification) {

        if(Constants.BILL_STATUS_SUBMIT.equals(purchaseOrdersModification.getFormStatus()) && StringUtils.isEmpty(purchaseOrdersModification.getModifyPurchaseOrderNumber())) {
            purchaseOrdersModification.setModifyPurchaseOrderNumber(assistService.getAndUpdatePurchaseNo());
        }
        purchaseOrdersModificationMapper.deletePurchaseOrdersModificationDetailsByPurchaseOrdersModificationId(purchaseOrdersModification.getId());
        insertPurchaseOrdersModificationDetails(purchaseOrdersModification);
        return purchaseOrdersModificationMapper.updatePurchaseOrdersModificationWithoutNullCheck(purchaseOrdersModification);
    }


    /**
     * 批量删除采购订单变更
     *
     * @param ids 需要删除的采购订单变更主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseOrdersModificationByIds(Long[] ids) {
        purchaseOrdersModificationMapper.deletePurchaseOrdersModificationDetailsByPurchaseOrdersModificationIds(ids);
        return purchaseOrdersModificationMapper.deletePurchaseOrdersModificationByIds(ids);
    }

    /**
     * 删除采购订单变更信息
     *
     * @param id 采购订单变更主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePurchaseOrdersModificationById(Long id) {
        purchaseOrdersModificationMapper.deletePurchaseOrdersModificationDetailsByPurchaseOrdersModificationId(id);
        return purchaseOrdersModificationMapper.deletePurchaseOrdersModificationById(id);
    }

    /**
     * 新增采购订单明细变更信息
     *
     * @param purchaseOrdersModification 采购订单变更对象
     */
    public void insertPurchaseOrdersModificationDetails(PurchaseOrdersModification purchaseOrdersModification) {
        List<PurchaseOrdersModificationDetails> purchaseOrdersModificationDetailsList = purchaseOrdersModification.getPurchaseOrdersModificationDetailsList();
        Long id = purchaseOrdersModification.getId();
        Date curDate = new Date();
        if (StringUtils.isNotNull(purchaseOrdersModificationDetailsList)) {
            List<PurchaseOrdersModificationDetails> list = new ArrayList<PurchaseOrdersModificationDetails>();
            for (PurchaseOrdersModificationDetails purchaseOrdersModificationDetails : purchaseOrdersModificationDetailsList) {
                purchaseOrdersModificationDetails.setPurchaseOrdersModificationId(id);
                purchaseOrdersModificationDetails.setPurchaseOrdersId(purchaseOrdersModification.getPurchaseOrdersId());
                purchaseOrdersModificationDetails.setModifier(purchaseOrdersModification.getModifier());
                purchaseOrdersModificationDetails.setModificationTime(curDate);
                purchaseOrdersModificationDetails.setCreator(purchaseOrdersModification.getCreator());
                purchaseOrdersModificationDetails.setCreationTime(purchaseOrdersModification.getCreationTime());
                list.add(purchaseOrdersModificationDetails);
            }
            if (list.size() > 0) {
                purchaseOrdersModificationMapper.batchPurchaseOrdersModificationDetails(list);
            }
        }
    }
}

package com.ruoyi.stock.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.domain.print.PrintIqcManagement;
import com.ruoyi.stock.mapper.MaterialDefectConfigurationMapper;
import com.ruoyi.stock.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.mapper.IqcManagementMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * IQC管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
@Service
public class IqcManagementServiceImpl implements IIqcManagementService 
{
    private static final Logger log = LoggerFactory.getLogger(IqcManagementServiceImpl.class);

    @Autowired
    private IqcManagementMapper iqcManagementMapper;

    @Autowired
    private MaterialDefectConfigurationMapper materialDefectConfigurationMapper;

    @Autowired
    private IOutsourcingProcessingOrdersService outsourcingProcessingOrdersService;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private IPurchaseOrdersService purchaseOrdersService;

    @Autowired
    private IBomMainService bomMainService;

    /**
     * 查询打印IQC管理
     * @param ids
     * @param type
     * @return
     */
    @Override
    public PrintIqcManagement selectIqcManagementById(Long[] ids, String type) {

        PrintIqcManagement printIqcManagement = new PrintIqcManagement();
        printIqcManagement.setBillDate(DateUtils.getDate());
        List<IqcManagementDetails> iqcManagementDetailsList = new ArrayList<>();
        printIqcManagement.setIqcManagementDetailsList(iqcManagementDetailsList);
        for(Long id : ids) {
            IqcManagement iqcManagement = iqcManagementMapper.selectIqcManagementById(id);
            if(null != iqcManagement && null != iqcManagement.getIqcManagementDetailsList()) {
                for(IqcManagementDetails iqcManagementDetails : iqcManagement.getIqcManagementDetailsList()) {
                    iqcManagementDetails.setIqcNumber(iqcManagement.getIqcNumber());
                    iqcManagementDetailsList.add(iqcManagementDetails);
                }

            }
        }
        return printIqcManagement;
    }


    /**
     * 查询IQC管理
     *
     * @param id   IQC管理主键
     * @param type
     * @return IQC管理
     */
    @Override
    public IqcManagement selectIqcManagementById(Long id, String type)
    {
        if("form".equalsIgnoreCase(type)) {
            IqcManagement iqcManagement = iqcManagementMapper.selectIqcManagementById(id);
            if(null == iqcManagement) {
                throw new ServiceException("IQC管理单据不存在.");
            }
            processIqcManagementDetails(iqcManagement);
            return iqcManagement;
        }else if("purchase".equalsIgnoreCase(type) ) {
            // 采购订单的IQC管理单
            PurchaseOrders purchaseOrders = purchaseOrdersService.selectPurchaseOrdersById(id);
            if(null == purchaseOrders) {
                throw new ServiceException("未找到采购订单数据.");
            }

            Date curDate = new Date();
            // 根据委外加工单生成IQC管理单
            IqcManagement iqcManagement = new IqcManagement();
            BeanUtils.copyProperties(purchaseOrders, iqcManagement, "id");
            iqcManagement.setSourceFrom(Constants.BIZ_PURCHASE_ORDER + "_" + id);
            iqcManagement.setQcType("抽检");
            iqcManagement.setPurchaseOrderNumber(purchaseOrders.getPurchaseOrderNumber());
            iqcManagement.setFormStatus(Constants.BILL_STATUS_INIT);
            iqcManagement.setSupplierCode(purchaseOrders.getSupplierCode());
            iqcManagement.setSupplierName(purchaseOrders.getSupplierName());
            iqcManagement.setTotalPurchaseQuantity(purchaseOrders.getTotalPurchaseQuantity());
            iqcManagement.setCreationTime(curDate);
            iqcManagement.setUpdateTime(curDate);
            iqcManagement.setModificationTime(curDate);

            List<IqcManagementDetails> iqcManagementDetailsList = new ArrayList<>();
            iqcManagement.setIqcManagementDetailsList(iqcManagementDetailsList);
            List<PurchaseOrderDetails> ordersDetailsList = purchaseOrders.getPurchaseOrderDetailsList();
            if(null != ordersDetailsList && ordersDetailsList.size() > 0) {
                for(PurchaseOrderDetails ordersDetails : ordersDetailsList) {
                    IqcManagementDetails iqcManagementDetails = new IqcManagementDetails();
                    BeanUtils.copyProperties(ordersDetails, iqcManagementDetails, "id");
                    iqcManagementDetails.setMaterialCategory(ordersDetails.getMaterialCategory());
                    iqcManagementDetails.setMaterialType(ordersDetails.getMaterialType());
                    iqcManagementDetails.setMaterialCode(ordersDetails.getMaterialCode());
                    iqcManagementDetails.setPurchaseQuantity(ordersDetails.getPurchaseQuantity());
                    iqcManagementDetails.setDeliveryDate(ordersDetails.getDeliveryDate());
                    iqcManagementDetails.setEntryDate(ordersDetails.getModificationTime());
                    iqcManagementDetails.setEntryPerson(purchaseOrders.getModifier());
                    iqcManagementDetails.setCreationTime(curDate);
                    iqcManagementDetails.setCreator(purchaseOrders.getModifier());
                    iqcManagementDetails.setModificationTime(curDate);
                    iqcManagementDetails.setModifier(purchaseOrders.getModifier());
                    iqcManagementDetailsList.add(iqcManagementDetails);
                }
            }
            processIqcManagementDetails(iqcManagement);
            return iqcManagement;
        }else {
            // 委外的IQC管理单
            OutsourcingProcessingOrders outsourcingProcessingOrders = outsourcingProcessingOrdersService.selectOutsourcingProcessingOrdersById(id);
            if(null == outsourcingProcessingOrders) {
                throw new ServiceException("未找到委外加工单的数据.");
            }
            Date curDate = new Date();
            // 根据委外加工单生成IQC管理单
            IqcManagement iqcManagement = new IqcManagement();
            BeanUtils.copyProperties(outsourcingProcessingOrders, iqcManagement, "id");
            iqcManagement.setSourceFrom(Constants.BIZ_OUTSOURCING_PROCESSING_ORDERS + "_" + id);
            iqcManagement.setQcType("抽检");
            iqcManagement.setPurchaseOrderNumber(outsourcingProcessingOrders.getOutsourcingOrderNumber());
            iqcManagement.setFormStatus(Constants.BILL_STATUS_INIT);
            iqcManagement.setSupplierCode(outsourcingProcessingOrders.getSupplierCode());
            iqcManagement.setSupplierName(outsourcingProcessingOrders.getSupplierName());
            iqcManagement.setTotalPurchaseQuantity(outsourcingProcessingOrders.getProcessingQuantity());
            iqcManagement.setCreationTime(curDate);
            iqcManagement.setUpdateTime(curDate);
            iqcManagement.setModificationTime(curDate);

            List<IqcManagementDetails> iqcManagementDetailsList = new ArrayList<>();
            iqcManagement.setIqcManagementDetailsList(iqcManagementDetailsList);

            IqcManagementDetails iqcManagementDetails = new IqcManagementDetails();
            BeanUtils.copyProperties(outsourcingProcessingOrders, iqcManagementDetails, "id");
            BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(outsourcingProcessingOrders.getMaterialId());
            iqcManagementDetails.setMaterialCode(outsourcingProcessingOrders.getMaterialCode());
            if(null != bomMain) {
                iqcManagementDetails.setMaterialCategory(bomMain.getMaterialCategory());
                iqcManagementDetails.setMaterialType(bomMain.getMaterialType());
                iqcManagementDetails.setMaterialDescription(bomMain.getMaterialDescription());
            }
            iqcManagementDetails.setPurchaseQuantity(outsourcingProcessingOrders.getProcessingQuantity());
            iqcManagementDetails.setDeliveryDate(outsourcingProcessingOrders.getDeliveryDate());
            iqcManagementDetails.setEntryDate(outsourcingProcessingOrders.getModificationTime());
            iqcManagementDetails.setEntryPerson(outsourcingProcessingOrders.getModifier());
            iqcManagementDetails.setCreationTime(curDate);
            iqcManagementDetails.setCreator(outsourcingProcessingOrders.getModifier());
            iqcManagementDetails.setModificationTime(curDate);
            iqcManagementDetails.setModifier(outsourcingProcessingOrders.getModifier());
            iqcManagementDetailsList.add(iqcManagementDetails);

            /*  暂注释, 按委外生产主表生成一条即可
            List<OutsourcingProcessingOrdersDetails>  ordersDetailsList = outsourcingProcessingOrders.getOutsourcingProcessingOrdersDetailsList();
            if(null != ordersDetailsList && ordersDetailsList.size() > 0) {
                for(OutsourcingProcessingOrdersDetails ordersDetails : ordersDetailsList) {
                    IqcManagementDetails iqcManagementDetails = new IqcManagementDetails();
                    BeanUtils.copyProperties(ordersDetails, iqcManagementDetails, "id");
                    iqcManagementDetails.setMaterialCategory(ordersDetails.getMaterialCategory());
                    iqcManagementDetails.setMaterialType(ordersDetails.getMaterialType());
                    iqcManagementDetails.setMaterialCode(ordersDetails.getMaterialCode());
                    iqcManagementDetails.setPurchaseQuantity(ordersDetails.getRequiredQuantity());
                    iqcManagementDetails.setDeliveryDate(outsourcingProcessingOrders.getDeliveryDate());
                    iqcManagementDetails.setEntryDate(outsourcingProcessingOrders.getModificationTime());
                    iqcManagementDetails.setEntryPerson(outsourcingProcessingOrders.getModifier());
                    iqcManagementDetails.setCreationTime(curDate);
                    iqcManagementDetails.setCreator(outsourcingProcessingOrders.getModifier());
                    iqcManagementDetails.setModificationTime(curDate);
                    iqcManagementDetails.setModifier(outsourcingProcessingOrders.getModifier());
                    iqcManagementDetailsList.add(iqcManagementDetails);
                }
            }*/
            processIqcManagementDetails(iqcManagement);
            return iqcManagement;
        }



    }

    /**
     * 处理IQC管理明细
     * @param iqcManagement
     */
    private void processIqcManagementDetails(IqcManagement iqcManagement) {
        List<IqcManagementDetails> iqcManagementDetailsList = iqcManagement.getIqcManagementDetailsList();
        Map<String, String> materialDefectConfigurationMap = new HashMap<>();
        for(IqcManagementDetails iqcManagementDetails : iqcManagementDetailsList)
        {
            if(null != iqcManagementDetails.getMaterialCategory() && null != iqcManagementDetails.getMaterialType()) {
                MaterialDefectConfiguration materialDefectConfiguration = new MaterialDefectConfiguration();
                materialDefectConfiguration.setMaterialCategory(iqcManagementDetails.getMaterialCategory());
                materialDefectConfiguration.setMaterialType(iqcManagementDetails.getMaterialType());
                String key = iqcManagementDetails.getMaterialCategory() + "_" + iqcManagementDetails.getMaterialType();
                String defectCofiguration = materialDefectConfigurationMap.get(key);
                if (StringUtils.isEmpty(defectCofiguration)) {
                    List<MaterialDefectConfiguration> materialDefectConfigurationList = materialDefectConfigurationMapper.selectMaterialDefectConfigurationList(materialDefectConfiguration);
                    List<String> defectDescriptionList = new ArrayList<>();
                    if (null != materialDefectConfigurationList && materialDefectConfigurationList.size() > 0) {
                        for (MaterialDefectConfiguration defectConfiguration : materialDefectConfigurationList) {
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription1())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription1());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription2())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription2());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription3())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription3());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription4())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription4());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription5())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription5());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription6())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription6());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription7())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription7());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription8())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription8());
                            }
                            if (!StringUtils.isEmpty(defectConfiguration.getDefectDescription9())) {
                                defectDescriptionList.add(defectConfiguration.getDefectDescription9());
                            }
                        }
                    }
                    // 对defectDescriptionList集合去重
                    List<String> uniqueDefectDescriptionList = defectDescriptionList.stream().distinct().collect(Collectors.toList());
                    defectCofiguration = JSON.toJSONString(uniqueDefectDescriptionList);
                    materialDefectConfigurationMap.put(key, defectCofiguration);
                }
                iqcManagementDetails.setDefectReasonList(defectCofiguration);
            }else {
                iqcManagementDetails.setDefectReasonList("[]");
            }

            if(null == iqcManagementDetails.getDefectReason()) {
                iqcManagementDetails.setDefectReason("[]");
            }

        }
    }

    /**
     * 查询IQC管理列表
     * 
     * @param iqcManagement IQC管理
     * @return IQC管理
     */
    @Override
    public List<IqcManagement> selectIqcManagementList(IqcManagement iqcManagement)
    {
        return iqcManagementMapper.selectIqcManagementList(iqcManagement);
    }

    /**
     * 新增IQC管理
     * 
     * @param iqcManagement IQC管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertIqcManagement(IqcManagement iqcManagement)
    {

        if(Constants.BILL_STATUS_SUBMIT.equals(iqcManagement.getFormStatus()) && StringUtils.isEmpty(iqcManagement.getIqcNumber())) {
            iqcManagement.setIqcNumber(assistService.getAndUpdateIqcNo());
        }
        int rows = iqcManagementMapper.insertIqcManagement(iqcManagement);
        insertIqcManagementDetails(iqcManagement);
        return rows;
    }

    /**
     * 修改IQC管理
     * 
     * @param iqcManagement IQC管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateIqcManagement(IqcManagement iqcManagement)
    {
        iqcManagementMapper.deleteIqcManagementDetailsByIqcManagementId(iqcManagement.getId());
        insertIqcManagementDetails(iqcManagement);
        return iqcManagementMapper.updateIqcManagement(iqcManagement);
    }

    /**
     * 更新表单状态
     * @param  iqcManagement IQC管理
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(IqcManagement iqcManagement, String opt){
        IqcManagement updateIqcManagement = new IqcManagement();
        updateIqcManagement.setId(iqcManagement.getId());
        updateIqcManagement.setFormStatus(iqcManagement.getFormStatus());
        updateIqcManagement.setUpdateBy(iqcManagement.getUpdateBy());
        updateIqcManagement.setUpdateTime(iqcManagement.getUpdateTime());
        updateIqcManagement.setApprover(iqcManagement.getApprover());
        updateIqcManagement.setApprovalDate(iqcManagement.getApprovalDate());
        if(Constants.BILL_STATUS_SUBMIT.equals(iqcManagement.getFormStatus()) && StringUtils.isEmpty(iqcManagement.getIqcNumber())) {
            updateIqcManagement.setIqcNumber(assistService.getAndUpdateIqcNo());
        }
        return iqcManagementMapper.updateIqcManagement(updateIqcManagement);
    }

    /**
     * 修改IQC管理
     *
     * @param iqcManagement IQC管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateIqcManagementWithoutNullCheck(IqcManagement iqcManagement) {
        if(Constants.BILL_STATUS_SUBMIT.equals(iqcManagement.getFormStatus()) && StringUtils.isEmpty(iqcManagement.getIqcNumber())) {
            iqcManagement.setIqcNumber(assistService.getAndUpdateIqcNo());
        }
        iqcManagementMapper.deleteIqcManagementDetailsByIqcManagementId(iqcManagement.getId());
        insertIqcManagementDetails(iqcManagement);
        return iqcManagementMapper.updateIqcManagementWithoutNullCheck(iqcManagement);
    }


    /**
     * 批量删除IQC管理
     * 
     * @param ids 需要删除的IQC管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteIqcManagementByIds(Long[] ids)
    {
        iqcManagementMapper.deleteIqcManagementDetailsByIqcManagementIds(ids);
        return iqcManagementMapper.deleteIqcManagementByIds(ids);
    }

    /**
     * 删除IQC管理信息
     * 
     * @param id IQC管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteIqcManagementById(Long id)
    {
        iqcManagementMapper.deleteIqcManagementDetailsByIqcManagementId(id);
        return iqcManagementMapper.deleteIqcManagementById(id);
    }

    /**
     * 新增IQC管理明细信息
     * 
     * @param iqcManagement IQC管理对象
     */
    public void insertIqcManagementDetails(IqcManagement iqcManagement)
    {
        List<IqcManagementDetails> iqcManagementDetailsList = iqcManagement.getIqcManagementDetailsList();
        Long id = iqcManagement.getId();
        if (StringUtils.isNotNull(iqcManagementDetailsList))
        {
            List<IqcManagementDetails> list = new ArrayList<IqcManagementDetails>();
            for (IqcManagementDetails iqcManagementDetails : iqcManagementDetailsList)
            {
                iqcManagementDetails.setIqcManagementId(id);
                iqcManagementDetails.setIqcNumber(iqcManagement.getIqcNumber());
                iqcManagementDetails.setEntryPerson(iqcManagement.getModifier());
                iqcManagementDetails.setEntryDate(iqcManagement.getModificationTime());
                iqcManagementDetails.setUpdateBy(iqcManagement.getModifier());
                iqcManagementDetails.setUpdateTime(iqcManagement.getModificationTime());
                list.add(iqcManagementDetails);
            }
            if (list.size() > 0)
            {
                iqcManagementMapper.batchIqcManagementDetails(list);
            }
        }
    }
}

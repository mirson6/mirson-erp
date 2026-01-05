package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.domain.vo.PurchasePriceMaintenanceAutoData;
import com.ruoyi.stock.mapper.PurchaseOrdersMapper;
import com.ruoyi.stock.mapper.SupplierInfoMapper;
import com.ruoyi.stock.service.IBomMainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.PurchasePriceMaintenanceMapper;
import com.ruoyi.stock.service.IPurchasePriceMaintenanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 采购单价维护Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-22
 */
@Service
public class PurchasePriceMaintenanceServiceImpl implements IPurchasePriceMaintenanceService 
{
    private static final Logger log = LoggerFactory.getLogger(PurchasePriceMaintenanceServiceImpl.class);

    @Autowired
    private PurchasePriceMaintenanceMapper purchasePriceMaintenanceMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private SupplierInfoMapper supplierInfoMapper;

    @Autowired
    private PurchaseOrdersMapper purchaseOrdersMapper;

    /**
     * 查询采购单价维护
     * 
     * @param id 采购单价维护主键
     * @return 采购单价维护
     */
    @Override
    public PurchasePriceMaintenance selectPurchasePriceMaintenanceById(Long id)
    {
        return purchasePriceMaintenanceMapper.selectPurchasePriceMaintenanceById(id);
    }


    /**
     * 根据物料编码获取采购价信息
     *
     * @param materialCode
     * @param supplierCode
     * @return
     */
    public Map<String, String> getPurchasePriceByMaterialCode(String materialCode, String supplierCode)
    {
        Map<String, String> results = new HashMap<>();
        computedPurchasePriceMaintenance(materialCode, supplierCode, null, results);
        return results;
    }


    /**
     * 根据物料编码获取供应商的采购价信息
     * @param materialCode
     * @return
     */
    @Override
    public PurchasePriceMaintenance getSupplierPurchasePrice(String supplierCode, String materialCode)
    {
        return purchasePriceMaintenanceMapper.selectPurchasePriceMaintenanceByUnique(supplierCode, materialCode);
    }



    /**
     * 查询采购单价维护列表
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 采购单价维护
     */
    @Override
    public List<PurchasePriceMaintenance> selectPurchasePriceMaintenanceList(PurchasePriceMaintenance purchasePriceMaintenance)
    {
        return purchasePriceMaintenanceMapper.selectPurchasePriceMaintenanceList(purchasePriceMaintenance);
    }



    /**
     * 数据导入
     * @param sheetName
     * @param file
     * @return
     */
    @Transactional
    @Override
    public String importData(String sheetName, MultipartFile file) {
        int rows = 0;
        try {
            Date curDate = new Date();
            String userName = "system";
            ExcelUtil<PurchasePriceMaintenance> util = new ExcelUtil<PurchasePriceMaintenance>(PurchasePriceMaintenance.class);
            List<PurchasePriceMaintenance> purchasePriceMaintenanceList = util.importExcel(sheetName, file.getInputStream(), 0);
            Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
            if(null != purchasePriceMaintenanceList && purchasePriceMaintenanceList.size() > 0) {
                for(PurchasePriceMaintenance purchasePriceMaintenance : purchasePriceMaintenanceList) {
                    BomMain bomMain = bomMainMap.get(purchasePriceMaintenance.getMaterialCode());
                    if(null == bomMain) {
                        throw new ServiceException("未找到物料编码: " + purchasePriceMaintenance.getMaterialCode() + ", 物料名称: " + purchasePriceMaintenance.getMaterialName());
                    }
                    purchasePriceMaintenance.setMaterialDescription(bomMain.getMaterialDescription());
                    purchasePriceMaintenance.setCreator(userName);
                    purchasePriceMaintenance.setCreationTime(curDate);
                    purchasePriceMaintenance.setModifier(userName);
                    purchasePriceMaintenance.setModificationTime(curDate);
                    purchasePriceMaintenance.setApprover(userName);
                    purchasePriceMaintenance.setApprovalDate(curDate);
                    purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_APPROVED);
                    purchasePriceMaintenanceMapper.insertPurchasePriceMaintenance(purchasePriceMaintenance);
                    rows++;
                }
            }

        }catch (ServiceException e) {
            throw e;
        }catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("出现异常:" + e.getMessage());
        }
        return "共导入:" + rows + "数据";
    }

    /**
     * 导入采购单价维护数据
     * @param importPurchasePriceMaintenanceList
     * @param username
     * @return
     */
    @Override
    @Transactional
    public  int importPurchasePriceMaintenance(List<ImportPurchasePriceMaintenance> importPurchasePriceMaintenanceList, String username){
        // 保存导入的数据
        int successNum = 0;
        if(null != importPurchasePriceMaintenanceList && importPurchasePriceMaintenanceList.size() > 0) {
            Date curDate = new Date();
            // 遍历保存至数据库中
            for(ImportPurchasePriceMaintenance importPurchasePriceMaintenance: importPurchasePriceMaintenanceList) {
                PurchasePriceMaintenance purchasePriceMaintenance = new PurchasePriceMaintenance();
                BeanUtils.copyProperties(importPurchasePriceMaintenance, purchasePriceMaintenance, "id");
                BomMain bomMain = bomMainService.selectBomMainByCode(importPurchasePriceMaintenance.getMaterialCode());
                if(null == importPurchasePriceMaintenance.getLatestPurchasePrice() || null == importPurchasePriceMaintenance.getMinimumPurchasePrice()) {
                    computedPurchasePriceMaintenance(importPurchasePriceMaintenance.getMaterialCode(), importPurchasePriceMaintenance.getSupplierCode(), purchasePriceMaintenance, null);
                }
                if(null != bomMain) {
                    purchasePriceMaintenance.setMaterialId(bomMain.getId());
                    purchasePriceMaintenance.setMaterialType(bomMain.getMaterialType());
                }
                purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_SUBMIT);
                purchasePriceMaintenance.setCreateBy(username);
                purchasePriceMaintenance.setCreator(username);
                purchasePriceMaintenance.setCreationTime(curDate);
                purchasePriceMaintenance.setUpdateBy(username);
                purchasePriceMaintenance.setUpdateTime(curDate);
                purchasePriceMaintenanceMapper.insertPurchasePriceMaintenance(purchasePriceMaintenance);
                successNum++;
            }
        }

        return successNum;

    }

    /**
     * 计算采购价格
     * @param materialCode
     * @param purchasePriceMaintenance
     * @param results
     */
    private void computedPurchasePriceMaintenance(String materialCode, String supplierCode, PurchasePriceMaintenance purchasePriceMaintenance, Map<String, String> results) {
        List<PurchaseOrderDetails> purchaseOrderDetailsList = purchaseOrdersMapper.selectPurchaseOrderDetailsListByMaterialCode(materialCode);
        // 最近采购价
        BigDecimal latestPurchasePrice = null;
        //物料最低采购价
        BigDecimal minimumPurchasePrice= null;
        // 供应商最低采购价
        BigDecimal supplierMinimumPurchasePrice= null;
        // 最近采购日期
        Date latestDate = null;
        if(null != purchaseOrderDetailsList && purchaseOrderDetailsList.size() > 0) {
            for(PurchaseOrderDetails orderDetails : purchaseOrderDetailsList) {
                // 取最新采购单价
                if(latestDate == null) {
                    latestDate = orderDetails.getModificationTime();
                    latestPurchasePrice = orderDetails.getPurchaseUnitPrice();
                }else{
                    if(latestDate.before(orderDetails.getModificationTime())) {
                        latestPurchasePrice = orderDetails.getPurchaseUnitPrice();
                        latestDate = orderDetails.getModificationTime();
                    }
                }
                // 取物料最低采购单价
                if(null == minimumPurchasePrice) {
                    minimumPurchasePrice = orderDetails.getPurchaseUnitPrice();
                }else{
                    if(minimumPurchasePrice.compareTo(orderDetails.getPurchaseUnitPrice()) > 0) {
                        minimumPurchasePrice = orderDetails.getPurchaseUnitPrice();
                    }
                }
                // 取供应商最低采购价
              if(null != supplierCode && supplierCode.equals(orderDetails.getSupplierCode())) {
                  if (null == supplierMinimumPurchasePrice) {
                      supplierMinimumPurchasePrice = orderDetails.getPurchaseUnitPrice();
                  } else {
                      if (supplierMinimumPurchasePrice.compareTo(orderDetails.getPurchaseUnitPrice()) > 0) {
                          supplierMinimumPurchasePrice = orderDetails.getPurchaseUnitPrice();
                      }
                  }
              }
            }
            if(null != purchasePriceMaintenance) {
                purchasePriceMaintenance.setLatestPurchasePrice(latestPurchasePrice);
                purchasePriceMaintenance.setMinimumPurchasePrice(minimumPurchasePrice);
                purchasePriceMaintenance.setSupplierMinimumPurchasePrice(supplierMinimumPurchasePrice);
                purchasePriceMaintenance.setLatestPurchaseDate(latestDate);
            }
            if(null != results) {
                results.put("latestPurchasePrice", latestPurchasePrice == null ? "0" : latestPurchasePrice.toPlainString());
                results.put("minimumPurchasePrice", minimumPurchasePrice == null ? "0":  minimumPurchasePrice.toPlainString());
                results.put("supplierMinimumPurchasePrice", supplierMinimumPurchasePrice == null ? "0": supplierMinimumPurchasePrice.toPlainString());
                results.put("latestPurchaseDate", DateUtils.parseDateToStr("yyyy-MM-dd", latestDate));
            }
        }
    }

    /**
     * 获取自动带出的导入价格维护数据
     * @param materialCodesList
     * @param supplierCodesList
     * @return
     */
    @Override
    public PurchasePriceMaintenanceAutoData selectImportDataSearch(List<String> materialCodesList, List<String> supplierCodesList)
    {
        PurchasePriceMaintenanceAutoData autoData = new PurchasePriceMaintenanceAutoData();
        // 获取物料信息
        List<BomMain> bomMainList = bomMainService.selectBomInfoByCodes(materialCodesList);
        if(null != bomMainList && bomMainList.size() > 0) {
            for(BomMain bomMain: bomMainList) {
                Map<String, String> materialDescriptionMap = new HashMap<>();
                materialDescriptionMap.put(bomMain.getMaterialCode(), bomMain.getMaterialDescription());
                autoData.getMaterialDescriptionData().add(materialDescriptionMap);
            }
        }

        // 获取供应商信息
        List<SupplierInfo> supplierInfoList = supplierInfoMapper.selectSupplierInfoBySupplierCodes(supplierCodesList);
        if(null != supplierInfoList && supplierInfoList.size() > 0) {
            for(SupplierInfo supplierInfo: supplierInfoList) {
                Map<String, String> supplierNameMap = new HashMap<>();
                supplierNameMap.put(supplierInfo.getSupplierCode(), supplierInfo.getSupplierName());
                autoData.getSupplierData().add(supplierNameMap);
            }
        }

        return autoData;
    }


    /**
     * 新增采购单价维护
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    @Override
    public int insertPurchasePriceMaintenance(PurchasePriceMaintenance purchasePriceMaintenance)
    {
        PurchasePriceMaintenance maintenance = purchasePriceMaintenanceMapper.selectPurchasePriceMaintenanceByUnique(purchasePriceMaintenance.getSupplierCode(), purchasePriceMaintenance.getMaterialCode());

        if(null != maintenance) {
            throw new ServiceException("物料编码与供应商已存在.");
        }

        return purchasePriceMaintenanceMapper.insertPurchasePriceMaintenance(purchasePriceMaintenance);
    }

    /**
     * 修改采购单价维护
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    @Override
    public int updatePurchasePriceMaintenance(PurchasePriceMaintenance purchasePriceMaintenance)
    {
        return purchasePriceMaintenanceMapper.updatePurchasePriceMaintenance(purchasePriceMaintenance);
    }

    /**
     * 更新表单状态
     * @param  purchasePriceMaintenance 采购单价维护
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PurchasePriceMaintenance purchasePriceMaintenance, String opt){
        PurchasePriceMaintenance updatePurchasePriceMaintenance = new PurchasePriceMaintenance();
        updatePurchasePriceMaintenance.setId(purchasePriceMaintenance.getId());
        updatePurchasePriceMaintenance.setFormStatus(purchasePriceMaintenance.getFormStatus());
        updatePurchasePriceMaintenance.setUpdateBy(purchasePriceMaintenance.getUpdateBy());
        updatePurchasePriceMaintenance.setUpdateTime(purchasePriceMaintenance.getUpdateTime());
        updatePurchasePriceMaintenance.setApprover(purchasePriceMaintenance.getApprover());
        updatePurchasePriceMaintenance.setApprovalDate(purchasePriceMaintenance.getApprovalDate());
        return purchasePriceMaintenanceMapper.updatePurchasePriceMaintenance(updatePurchasePriceMaintenance);
    }

    /**
     * 修改采购单价维护
     *
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    @Override
    public int updatePurchasePriceMaintenanceWithoutNullCheck(PurchasePriceMaintenance purchasePriceMaintenance)
    {
        return purchasePriceMaintenanceMapper.updatePurchasePriceMaintenanceWithoutNullCheck(purchasePriceMaintenance);
    }


    /**
     * 批量删除采购单价维护
     * 
     * @param ids 需要删除的采购单价维护主键
     * @return 结果
     */
    @Override
    public int deletePurchasePriceMaintenanceByIds(Long[] ids)
    {
        return purchasePriceMaintenanceMapper.deletePurchasePriceMaintenanceByIds(ids);
    }

    /**
     * 删除采购单价维护信息
     * 
     * @param id 采购单价维护主键
     * @return 结果
     */
    @Override
    public int deletePurchasePriceMaintenanceById(Long id)
    {
        return purchasePriceMaintenanceMapper.deletePurchasePriceMaintenanceById(id);
    }
}

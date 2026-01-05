package com.ruoyi.stock.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.ruoyi.stock.domain.ImportPurchasePriceMaintenance;
import com.ruoyi.stock.domain.PurchasePriceMaintenance;
import com.ruoyi.stock.domain.vo.PurchasePriceMaintenanceAutoData;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 采购单价维护Service接口
 * 
 * @author ruoyi
 * @date 2024-04-22
 */
public interface IPurchasePriceMaintenanceService 
{
    /**
     * 查询采购单价维护
     * 
     * @param id 采购单价维护主键
     * @return 采购单价维护
     */
    public PurchasePriceMaintenance selectPurchasePriceMaintenanceById(Long id);

    Map<String, String> getPurchasePriceByMaterialCode(String materialCode, String supplierCode);

    PurchasePriceMaintenance getSupplierPurchasePrice(String supplierCode, String materialCode);

    /**
     * 查询采购单价维护列表
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 采购单价维护集合
     */
    public List<PurchasePriceMaintenance> selectPurchasePriceMaintenanceList(PurchasePriceMaintenance purchasePriceMaintenance);

    @Transactional
    String importData(String sheetName, MultipartFile file);

    @Transactional
    int importPurchasePriceMaintenance(List<ImportPurchasePriceMaintenance> importPurchasePriceMaintenanceList, String username);

    PurchasePriceMaintenanceAutoData selectImportDataSearch(List<String> materialCodesList, List<String> supplierCodesList);

    /**
     * 新增采购单价维护
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    public int insertPurchasePriceMaintenance(PurchasePriceMaintenance purchasePriceMaintenance);

    /**
     * 修改采购单价维护
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    public int updatePurchasePriceMaintenance(PurchasePriceMaintenance purchasePriceMaintenance);

    /**
     * 更新表单状态
     * @param  purchasePriceMaintenance 采购单价维护
     * @param opt
     * @return
     */
    public int updateFormStatus(PurchasePriceMaintenance purchasePriceMaintenance, String opt);

    /**
     * 修改采购单价维护
     *
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    public int updatePurchasePriceMaintenanceWithoutNullCheck(PurchasePriceMaintenance purchasePriceMaintenance);

    /**
     * 批量删除采购单价维护
     * 
     * @param ids 需要删除的采购单价维护主键集合
     * @return 结果
     */
    public int deletePurchasePriceMaintenanceByIds(Long[] ids);

    /**
     * 删除采购单价维护信息
     * 
     * @param id 采购单价维护主键
     * @return 结果
     */
    public int deletePurchasePriceMaintenanceById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PurchasePriceMaintenance;
import org.apache.ibatis.annotations.Param;

/**
 * 采购单价维护Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-22
 */
public interface PurchasePriceMaintenanceMapper 
{
    /**
     * 查询采购单价维护
     * 
     * @param id 采购单价维护主键
     * @return 采购单价维护
     */
    public PurchasePriceMaintenance selectPurchasePriceMaintenanceById(Long id);


    /**
     * 根据供应商编码和物料编码获取对象
     * @param supplierCode
     * @param materialCode
     * @return
     */
    public PurchasePriceMaintenance selectPurchasePriceMaintenanceByUnique(@Param("supplierCode") String supplierCode, @Param("materialCode") String materialCode);


    /**
     * 查询采购单价维护列表
     * 
     * @param purchasePriceMaintenance 采购单价维护
     * @return 采购单价维护集合
     */
    public List<PurchasePriceMaintenance> selectPurchasePriceMaintenanceList(PurchasePriceMaintenance purchasePriceMaintenance);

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
     * 修改采购单价维护
     *
     * @param purchasePriceMaintenance 采购单价维护
     * @return 结果
     */
    public int updatePurchasePriceMaintenanceWithoutNullCheck(PurchasePriceMaintenance purchasePriceMaintenance);


    /**
     * 删除采购单价维护
     * 
     * @param id 采购单价维护主键
     * @return 结果
     */
    public int deletePurchasePriceMaintenanceById(Long id);

    /**
     * 批量删除采购单价维护
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchasePriceMaintenanceByIds(Long[] ids);
}

package com.ruoyi.stock.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.stock.domain.InventoryManagement;
import com.ruoyi.stock.domain.WarehouseConfiguration;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 库存管理Service接口
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
public interface IInventoryManagementService 
{
    /**
     * 查询库存管理
     * 
     * @param id 库存管理主键
     * @return 库存管理
     */
    public InventoryManagement selectInventoryManagementById(Long id);

    List<InventoryManagement> selectInventoryManagementByMaterialWarehouse(Long materialId, String inWarehouseCode, String outWarehouseCode);

    List<InventoryManagement> selectInventoryManagementByMaterialId(Long materialId);

    /**
     * 查询库存管理列表
     * 
     * @param inventoryManagement 库存管理
     * @return 库存管理集合
     */
    public List<InventoryManagement> selectInventoryManagementList(InventoryManagement inventoryManagement);

    Map<String, WarehouseConfiguration> selectInventoryMap();

    @Transactional
    String importData(String sheetName, MultipartFile file);

    /**
     * 新增库存管理
     * 
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    public int insertInventoryManagement(InventoryManagement inventoryManagement);

    /**
     * 修改库存管理
     * 
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    public int updateInventoryManagement(InventoryManagement inventoryManagement);

    /**
     * 更新表单状态
     * @param  inventoryManagement 库存管理
     * @param opt
     * @return
     */
    public int updateFormStatus(InventoryManagement inventoryManagement, String opt);

    /**
     * 修改库存管理
     *
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    public int updateInventoryManagementWithoutNullCheck(InventoryManagement inventoryManagement);

    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的库存管理主键集合
     * @return 结果
     */
    public int deleteInventoryManagementByIds(Long[] ids);

    /**
     * 删除库存管理信息
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    public int deleteInventoryManagementById(Long id);
}

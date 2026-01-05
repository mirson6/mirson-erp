package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.InventoryManagement;
import org.apache.ibatis.annotations.Param;

/**
 * 库存管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
public interface InventoryManagementMapper 
{
    /**
     * 查询库存管理
     * 
     * @param id 库存管理主键
     * @return 库存管理
     */
    public InventoryManagement selectInventoryManagementById(Long id);

    /**
     * 根据物料ID和仓库名称查询库存
     *
     * @param materialId 库存管理主键
     * @return 库存管理
     */
    public InventoryManagement selectInventoryManagementByMaterial(@Param("materialId") Long materialId, @Param("warehouseCode") String warehouseCode);


    /**
     * 根据物料与仓库获取库存信息
     * @param materialId
     * @param inWarehouseCode
     * @param outWarehouseCode
     * @return
     */
    public List<InventoryManagement>  selectInventoryManagementByMaterialWarehouse(@Param("materialId") Long materialId,
                                                                                   @Param("inWarehouseCode") String inWarehouseCode,
                                                                                   @Param("outWarehouseCode") String outWarehouseCode);

    /**
     * 查询库存管理列表
     * 
     * @param inventoryManagement 库存管理
     * @return 库存管理集合
     */
    public List<InventoryManagement> selectInventoryManagementList(InventoryManagement inventoryManagement);

    /**
     * 根据物料ID获取库存信息
     * @param materialId
     * @return
     */
    public List<InventoryManagement> selectInventoryManagementWarehouseInfo(Long materialId);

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
     * 修改库存管理
     *
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    public int updateInventoryManagementWithoutNullCheck(InventoryManagement inventoryManagement);


    /**
     * 删除库存管理
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    public int deleteInventoryManagementById(Long id);

    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInventoryManagementByIds(Long[] ids);
}

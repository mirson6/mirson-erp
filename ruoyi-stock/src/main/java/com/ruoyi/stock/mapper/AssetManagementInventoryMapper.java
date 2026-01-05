package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.AssetManagementInventory;
import com.ruoyi.stock.domain.InventoryManagement;
import org.apache.ibatis.annotations.Param;

/**
 * 资产库存Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
public interface AssetManagementInventoryMapper 
{
    /**
     * 查询资产库存
     * 
     * @param id 资产库存主键
     * @return 资产库存
     */
    public AssetManagementInventory selectAssetManagementInventoryById(Long id);

    /**
     * 根据资产ID和仓库名称查询库存
     * @param assetId
     * @param warehouseCode
     * @return
     */
    public AssetManagementInventory selectAssetManagementInventoryByAsset(@Param("assetId") Long assetId, @Param("warehouseCode") String warehouseCode);

    /**
     * 查询资产库存列表
     * 
     * @param assetManagementInventory 资产库存
     * @return 资产库存集合
     */
    public List<AssetManagementInventory> selectAssetManagementInventoryList(AssetManagementInventory assetManagementInventory);

    /**
     * 新增资产库存
     * 
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    public int insertAssetManagementInventory(AssetManagementInventory assetManagementInventory);

    /**
     * 修改资产库存
     * 
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    public int updateAssetManagementInventory(AssetManagementInventory assetManagementInventory);


    /**
     * 修改资产库存
     *
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    public int updateAssetManagementInventoryWithoutNullCheck(AssetManagementInventory assetManagementInventory);


    /**
     * 删除资产库存
     * 
     * @param id 资产库存主键
     * @return 结果
     */
    public int deleteAssetManagementInventoryById(Long id);

    /**
     * 批量删除资产库存
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetManagementInventoryByIds(Long[] ids);
}

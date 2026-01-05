package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetManagementInventory;
import org.springframework.web.multipart.MultipartFile;

/**
 * 资产库存Service接口
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
public interface IAssetManagementInventoryService 
{
    /**
     * 查询资产库存
     * 
     * @param id 资产库存主键
     * @return 资产库存
     */
    public AssetManagementInventory selectAssetManagementInventoryById(Long id);

    AssetManagementInventory selectAssetManagementInventoryByAsset(Long assetId, String warehouseCode);


    /**
     * 数据导入
     * @param sheetName 表名
     * @param file 文件
     * @return 结果
     */
    String importData(String sheetName, MultipartFile file);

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
     * 更新表单状态
     * @param  assetManagementInventory 资产库存
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetManagementInventory assetManagementInventory, String opt);

    /**
     * 修改资产库存
     *
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    public int updateAssetManagementInventoryWithoutNullCheck(AssetManagementInventory assetManagementInventory);

    /**
     * 批量删除资产库存
     * 
     * @param ids 需要删除的资产库存主键集合
     * @return 结果
     */
    public int deleteAssetManagementInventoryByIds(Long[] ids);

    /**
     * 删除资产库存信息
     * 
     * @param id 资产库存主键
     * @return 结果
     */
    public int deleteAssetManagementInventoryById(Long id);
}

package com.ruoyi.stock.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.stock.domain.AssetManagement;
import org.apache.ibatis.annotations.Param;

/**
 * 资产管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
public interface AssetManagementMapper 
{
    /**
     * 查询资产管理
     * 
     * @param id 资产管理主键
     * @return 资产管理
     */
    public AssetManagement selectAssetManagementById(Long id);

    /**
     * 查询资产管理列表
     * 
     * @param assetManagement 资产管理
     * @return 资产管理集合
     */
    public List<AssetManagement> selectAssetManagementList(AssetManagement assetManagement);

    /**
     * 新增资产管理
     * 
     * @param assetManagement 资产管理
     * @return 结果
     */
    public int insertAssetManagement(AssetManagement assetManagement);

    /**
     * 修改资产管理
     * 
     * @param assetManagement 资产管理
     * @return 结果
     */
    public int updateAssetManagement(AssetManagement assetManagement);


    /**
     * 修改资产管理
     *
     * @param assetManagement 资产管理
     * @return 结果
     */
    public int updateAssetManagementWithoutNullCheck(AssetManagement assetManagement);


    /**
     * 删除资产管理
     * 
     * @param id 资产管理主键
     * @return 结果
     */
    public int deleteAssetManagementById(Long id);

    /**
     * 批量删除资产管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetManagementByIds(Long[] ids);

    /**
     * 更新资产管理库存数
     * @param id
     * @return
     */
    public int updateAssetManagementQuantity(@Param("id") Long id, @Param("inventoryQuantity") BigDecimal inventoryQuantity, @Param("optType") String optType);

}

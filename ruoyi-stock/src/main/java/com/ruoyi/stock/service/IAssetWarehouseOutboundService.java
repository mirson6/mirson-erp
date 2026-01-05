package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetWarehouseOutbound;
import org.springframework.transaction.annotation.Transactional;

/**
 * 资产出库Service接口
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
public interface IAssetWarehouseOutboundService 
{
    /**
     * 查询资产出库
     * 
     * @param id 资产出库主键
     * @return 资产出库
     */
    public AssetWarehouseOutbound selectAssetWarehouseOutboundById(Long id);

    /**
     * 查询资产出库列表
     * 
     * @param assetWarehouseOutbound 资产出库
     * @return 资产出库集合
     */
    public List<AssetWarehouseOutbound> selectAssetWarehouseOutboundList(AssetWarehouseOutbound assetWarehouseOutbound);

    /**
     * 新增资产出库
     * 
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    public int insertAssetWarehouseOutbound(AssetWarehouseOutbound assetWarehouseOutbound);

    /**
     * 修改资产出库
     * 
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    public int updateAssetWarehouseOutbound(AssetWarehouseOutbound assetWarehouseOutbound);

    /**
     * 更新表单状态
     * @param  assetWarehouseOutbound 资产出库
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetWarehouseOutbound assetWarehouseOutbound, String opt);

    @Transactional
    int approve(AssetWarehouseOutbound warehouseOutbound, String opt);

    /**
     * 修改资产出库
     *
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    public int updateAssetWarehouseOutboundWithoutNullCheck(AssetWarehouseOutbound assetWarehouseOutbound);

    /**
     * 批量删除资产出库
     * 
     * @param ids 需要删除的资产出库主键集合
     * @return 结果
     */
    public int deleteAssetWarehouseOutboundByIds(Long[] ids);

    /**
     * 删除资产出库信息
     * 
     * @param id 资产出库主键
     * @return 结果
     */
    public int deleteAssetWarehouseOutboundById(Long id);
}

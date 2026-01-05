package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetWarehouseInbound;
import org.springframework.transaction.annotation.Transactional;

/**
 * 资产入库Service接口
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
public interface IAssetWarehouseInboundService 
{
    /**
     * 查询资产入库
     * 
     * @param id 资产入库主键
     * @return 资产入库
     */
    public AssetWarehouseInbound selectAssetWarehouseInboundById(Long id);

    /**
     * 查询资产入库列表
     * 
     * @param assetWarehouseInbound 资产入库
     * @return 资产入库集合
     */
    public List<AssetWarehouseInbound> selectAssetWarehouseInboundList(AssetWarehouseInbound assetWarehouseInbound);

    /**
     * 新增资产入库
     * 
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    public int insertAssetWarehouseInbound(AssetWarehouseInbound assetWarehouseInbound);

    /**
     * 修改资产入库
     * 
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    public int updateAssetWarehouseInbound(AssetWarehouseInbound assetWarehouseInbound);

    /**
     * 更新表单状态
     * @param  assetWarehouseInbound 资产入库
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetWarehouseInbound assetWarehouseInbound, String opt);

    /**
     * 修改资产入库
     *
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    public int updateAssetWarehouseInboundWithoutNullCheck(AssetWarehouseInbound assetWarehouseInbound);

    @Transactional
    int approve(AssetWarehouseInbound warehouseInbound, String opt);

    /**
     * 批量删除资产入库
     * 
     * @param ids 需要删除的资产入库主键集合
     * @return 结果
     */
    public int deleteAssetWarehouseInboundByIds(Long[] ids);

    /**
     * 删除资产入库信息
     * 
     * @param id 资产入库主键
     * @return 结果
     */
    public int deleteAssetWarehouseInboundById(Long id);
}

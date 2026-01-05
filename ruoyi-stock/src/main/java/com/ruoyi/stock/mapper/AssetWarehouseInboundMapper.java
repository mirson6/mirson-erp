package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.AssetWarehouseInbound;
import com.ruoyi.stock.domain.AssetWarehouseInboundDetail;

/**
 * 资产入库Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
public interface AssetWarehouseInboundMapper 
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
     * 修改资产入库
     *
     * @param assetWarehouseInbound 资产入库
     * @return 结果
     */
    public int updateAssetWarehouseInboundWithoutNullCheck(AssetWarehouseInbound assetWarehouseInbound);


    /**
     * 删除资产入库
     * 
     * @param id 资产入库主键
     * @return 结果
     */
    public int deleteAssetWarehouseInboundById(Long id);

    /**
     * 批量删除资产入库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetWarehouseInboundByIds(Long[] ids);

    /**
     * 批量删除资产入库明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetWarehouseInboundDetailByAssetWarehouseInboundIds(Long[] ids);
    
    /**
     * 批量新增资产入库明细
     * 
     * @param assetWarehouseInboundDetailList 资产入库明细列表
     * @return 结果
     */
    public int batchAssetWarehouseInboundDetail(List<AssetWarehouseInboundDetail> assetWarehouseInboundDetailList);
    

    /**
     * 通过资产入库主键删除资产入库明细信息
     * 
     * @param id 资产入库ID
     * @return 结果
     */
    public int deleteAssetWarehouseInboundDetailByAssetWarehouseInboundId(Long id);
}

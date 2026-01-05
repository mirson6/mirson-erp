package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.AssetWarehouseOutbound;
import com.ruoyi.stock.domain.AssetWarehouseOutboundDetail;

/**
 * 资产出库Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
public interface AssetWarehouseOutboundMapper 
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
     * 修改资产出库
     *
     * @param assetWarehouseOutbound 资产出库
     * @return 结果
     */
    public int updateAssetWarehouseOutboundWithoutNullCheck(AssetWarehouseOutbound assetWarehouseOutbound);


    /**
     * 删除资产出库
     * 
     * @param id 资产出库主键
     * @return 结果
     */
    public int deleteAssetWarehouseOutboundById(Long id);

    /**
     * 批量删除资产出库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetWarehouseOutboundByIds(Long[] ids);

    /**
     * 批量删除资产出库明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetWarehouseOutboundDetailByAssetWarehouseOutboundIds(Long[] ids);
    
    /**
     * 批量新增资产出库明细
     * 
     * @param assetWarehouseOutboundDetailList 资产出库明细列表
     * @return 结果
     */
    public int batchAssetWarehouseOutboundDetail(List<AssetWarehouseOutboundDetail> assetWarehouseOutboundDetailList);
    

    /**
     * 通过资产出库主键删除资产出库明细信息
     * 
     * @param id 资产出库ID
     * @return 结果
     */
    public int deleteAssetWarehouseOutboundDetailByAssetWarehouseOutboundId(Long id);
}

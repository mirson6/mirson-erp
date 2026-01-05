package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchaseOrders;
import com.ruoyi.stock.domain.AssetPurchaseOrderDetails;
import com.ruoyi.stock.domain.PurchaseOrderDetails;

/**
 * 资产采购订单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
public interface AssetPurchaseOrdersMapper 
{
    /**
     * 查询资产采购订单
     * 
     * @param id 资产采购订单主键
     * @return 资产采购订单
     */
    public AssetPurchaseOrders selectAssetPurchaseOrdersById(Long id);

    /**
     * 查询资产采购订单列表
     * 
     * @param assetPurchaseOrders 资产采购订单
     * @return 资产采购订单集合
     */
    public List<AssetPurchaseOrders> selectAssetPurchaseOrdersList(AssetPurchaseOrders assetPurchaseOrders);

    /**
     * 新增资产采购订单
     * 
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    public int insertAssetPurchaseOrders(AssetPurchaseOrders assetPurchaseOrders);

    /**
     * 修改资产采购订单
     * 
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    public int updateAssetPurchaseOrders(AssetPurchaseOrders assetPurchaseOrders);


    /**
     * 修改资产采购订单
     *
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    public int updateAssetPurchaseOrdersWithoutNullCheck(AssetPurchaseOrders assetPurchaseOrders);


    /**
     * 删除资产采购订单
     * 
     * @param id 资产采购订单主键
     * @return 结果
     */
    public int deleteAssetPurchaseOrdersById(Long id);

    /**
     * 批量删除资产采购订单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetPurchaseOrdersByIds(Long[] ids);

    /**
     * 批量删除资产采购订单明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetPurchaseOrderDetailsByAssetPurchaseOrdersIds(Long[] ids);
    
    /**
     * 批量新增资产采购订单明细
     * 
     * @param assetPurchaseOrderDetailsList 资产采购订单明细列表
     * @return 结果
     */
    public int batchAssetPurchaseOrderDetails(List<AssetPurchaseOrderDetails> assetPurchaseOrderDetailsList);
    

    /**
     * 通过资产采购订单主键删除资产采购订单明细信息
     * 
     * @param id 资产采购订单ID
     * @return 结果
     */
    public int deleteAssetPurchaseOrderDetailsByAssetPurchaseOrdersId(Long id);



    /**
     * 根据ID查找资产采购订单明细
     * @param id
     * @return
     */
    public AssetPurchaseOrderDetails selectAssetPurchaseOrderDetailsById(Long id);


    /**
     * 修改采购订单明细
     *
     * @param assetPurchaseOrderDetails 采购订单明细
     * @return 结果
     */
    public int updateAssetPurchaseOrderDetails(AssetPurchaseOrderDetails assetPurchaseOrderDetails);

}

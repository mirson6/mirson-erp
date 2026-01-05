package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchaseOrders;
import org.springframework.transaction.annotation.Transactional;

/**
 * 资产采购订单Service接口
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
public interface IAssetPurchaseOrdersService 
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
     * 更新表单状态
     * @param  assetPurchaseOrders 资产采购订单
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetPurchaseOrders assetPurchaseOrders, String opt);

    /**
     * 修改资产采购订单
     *
     * @param assetPurchaseOrders 资产采购订单
     * @return 结果
     */
    public int updateAssetPurchaseOrdersWithoutNullCheck(AssetPurchaseOrders assetPurchaseOrders);

    /**
     * 批量删除资产采购订单
     * 
     * @param ids 需要删除的资产采购订单主键集合
     * @return 结果
     */
    public int deleteAssetPurchaseOrdersByIds(Long[] ids);

    /**
     * 删除资产采购订单信息
     * 
     * @param id 资产采购订单主键
     * @return 结果
     */
    public int deleteAssetPurchaseOrdersById(Long id);

    @Transactional
    int approve(AssetPurchaseOrders purchaseOrders, String opt);
}

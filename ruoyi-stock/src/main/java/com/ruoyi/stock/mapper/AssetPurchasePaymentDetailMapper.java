package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchasePaymentDetail;

/**
 * 资产采购付款明细Mapper接口
 * 
 * @author mirson
 * @date 2025-05-12
 */
public interface AssetPurchasePaymentDetailMapper 
{
    /**
     * 查询资产采购付款明细
     * 
     * @param id 资产采购付款明细主键
     * @return 资产采购付款明细
     */
    public AssetPurchasePaymentDetail selectAssetPurchasePaymentDetailById(Long id);

    /**
     * 查询资产采购付款明细列表
     * 
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 资产采购付款明细集合
     */
    public List<AssetPurchasePaymentDetail> selectAssetPurchasePaymentDetailList(AssetPurchasePaymentDetail assetPurchasePaymentDetail);

    /**
     * 新增资产采购付款明细
     * 
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    public int insertAssetPurchasePaymentDetail(AssetPurchasePaymentDetail assetPurchasePaymentDetail);

    /**
     * 修改资产采购付款明细
     * 
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    public int updateAssetPurchasePaymentDetail(AssetPurchasePaymentDetail assetPurchasePaymentDetail);


    /**
     * 修改资产采购付款明细
     *
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    public int updateAssetPurchasePaymentDetailWithoutNullCheck(AssetPurchasePaymentDetail assetPurchasePaymentDetail);


    /**
     * 删除资产采购付款明细
     * 
     * @param id 资产采购付款明细主键
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDetailById(Long id);

    /**
     * 批量删除资产采购付款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDetailByIds(Long[] ids);
}

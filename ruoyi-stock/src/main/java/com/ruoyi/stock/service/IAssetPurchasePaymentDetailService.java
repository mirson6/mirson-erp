package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchasePaymentDetail;

/**
 * 资产采购付款明细Service接口
 * 
 * @author mirson
 * @date 2025-05-12
 */
public interface IAssetPurchasePaymentDetailService 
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
     * 更新表单状态
     * @param  assetPurchasePaymentDetail 资产采购付款明细
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetPurchasePaymentDetail assetPurchasePaymentDetail, String opt);

    /**
     * 修改资产采购付款明细
     *
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    public int updateAssetPurchasePaymentDetailWithoutNullCheck(AssetPurchasePaymentDetail assetPurchasePaymentDetail);

    /**
     * 批量删除资产采购付款明细
     * 
     * @param ids 需要删除的资产采购付款明细主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDetailByIds(Long[] ids);

    /**
     * 删除资产采购付款明细信息
     * 
     * @param id 资产采购付款明细主键
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDetailById(Long id);
}

package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchasePaymentDeductionDetail;

/**
 * 资产采购付款单扣款明细Service接口
 * 
 * @author mirson
 * @date 2025-05-13
 */
public interface IAssetPurchasePaymentDeductionDetailService 
{
    /**
     * 查询资产采购付款单扣款明细
     * 
     * @param id 资产采购付款单扣款明细主键
     * @return 资产采购付款单扣款明细
     */
    public AssetPurchasePaymentDeductionDetail selectAssetPurchasePaymentDeductionDetailById(Long id);

    /**
     * 查询资产采购付款单扣款明细列表
     * 
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 资产采购付款单扣款明细集合
     */
    public List<AssetPurchasePaymentDeductionDetail> selectAssetPurchasePaymentDeductionDetailList(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail);

    /**
     * 新增资产采购付款单扣款明细
     * 
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 结果
     */
    public int insertAssetPurchasePaymentDeductionDetail(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail);

    /**
     * 修改资产采购付款单扣款明细
     * 
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 结果
     */
    public int updateAssetPurchasePaymentDeductionDetail(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail);

    /**
     * 更新表单状态
     * @param  assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail, String opt);

    /**
     * 修改资产采购付款单扣款明细
     *
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 结果
     */
    public int updateAssetPurchasePaymentDeductionDetailWithoutNullCheck(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail);

    /**
     * 批量删除资产采购付款单扣款明细
     * 
     * @param ids 需要删除的资产采购付款单扣款明细主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDeductionDetailByIds(Long[] ids);

    /**
     * 删除资产采购付款单扣款明细信息
     * 
     * @param id 资产采购付款单扣款明细主键
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDeductionDetailById(Long id);
}

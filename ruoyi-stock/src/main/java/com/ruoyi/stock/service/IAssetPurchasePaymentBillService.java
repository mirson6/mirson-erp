package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchasePaymentBill;
import com.ruoyi.stock.domain.PurchasePaymentBill;
import org.springframework.transaction.annotation.Transactional;

/**
 * 资产采购付款单Service接口
 * 
 * @author mirson
 * @date 2025-05-10
 */
public interface IAssetPurchasePaymentBillService 
{
    /**
     * 查询资产采购付款单
     * 
     * @param id 资产采购付款单主键
     * @return 资产采购付款单
     */
    public AssetPurchasePaymentBill selectAssetPurchasePaymentBillById(String source, Long id);

    /**
     * 查询资产采购付款单列表
     * 
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 资产采购付款单集合
     */
    public List<AssetPurchasePaymentBill> selectAssetPurchasePaymentBillList(AssetPurchasePaymentBill assetPurchasePaymentBill);

    /**
     * 新增资产采购付款单
     * 
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    public int insertAssetPurchasePaymentBill(AssetPurchasePaymentBill assetPurchasePaymentBill);

    /**
     * 修改资产采购付款单
     * 
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    public int updateAssetPurchasePaymentBill(AssetPurchasePaymentBill assetPurchasePaymentBill);

    /**
     * 更新表单状态
     * @param  assetPurchasePaymentBill 资产采购付款单
     * @param opt
     * @return
     */
    public int updateFormStatus(AssetPurchasePaymentBill assetPurchasePaymentBill, String opt);

    @Transactional
    int approve(AssetPurchasePaymentBill purchasePaymentBill, String opt);

    int updatePaymentStatus(PurchasePaymentBill purchasePaymentBill);

    /**
     * 修改资产采购付款单
     *
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    public int updateAssetPurchasePaymentBillWithoutNullCheck(AssetPurchasePaymentBill assetPurchasePaymentBill);

    /**
     * 批量删除资产采购付款单
     * 
     * @param ids 需要删除的资产采购付款单主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentBillByIds(Long[] ids);

    /**
     * 删除资产采购付款单信息
     * 
     * @param id 资产采购付款单主键
     * @return 结果
     */
    public int deleteAssetPurchasePaymentBillById(Long id);
}

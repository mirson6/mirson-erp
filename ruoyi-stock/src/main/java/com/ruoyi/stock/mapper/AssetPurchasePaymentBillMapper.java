package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.AssetPurchasePaymentBill;
import com.ruoyi.stock.domain.AssetPurchasePaymentDetail;

/**
 * 资产采购付款单Mapper接口
 * 
 * @author mirson
 * @date 2025-05-10
 */
public interface AssetPurchasePaymentBillMapper 
{
    /**
     * 查询资产采购付款单
     * 
     * @param id 资产采购付款单主键
     * @return 资产采购付款单
     */
    public AssetPurchasePaymentBill selectAssetPurchasePaymentBillById(Long id);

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
     * 修改资产采购付款单
     *
     * @param assetPurchasePaymentBill 资产采购付款单
     * @return 结果
     */
    public int updateAssetPurchasePaymentBillWithoutNullCheck(AssetPurchasePaymentBill assetPurchasePaymentBill);


    /**
     * 删除资产采购付款单
     * 
     * @param id 资产采购付款单主键
     * @return 结果
     */
    public int deleteAssetPurchasePaymentBillById(Long id);

    /**
     * 批量删除资产采购付款单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentBillByIds(Long[] ids);

    /**
     * 批量删除资产采购付款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDetailByAssetPurchasePaymentBillIds(Long[] ids);

    /**
     * 批量删除资产采购付款扣除明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDeductionDetailByAssetPurchasePaymentBillIds(Long[] ids);
    
    /**
     * 批量新增资产采购付款明细
     * 
     * @param assetPurchasePaymentDetailList 资产采购付款明细列表
     * @return 结果
     */
    public int batchAssetPurchasePaymentDetail(List<AssetPurchasePaymentDetail> assetPurchasePaymentDetailList);


    /**
     * 更新资产采购付款明细的付款信息
     * @param assetPurchaseOrderDetailsId
     * @return
     */
    public int updateAssetPurchasePaymentDetailPaymentInfoByOrderDetailId(Long assetPurchaseOrderDetailsId);

    /**
     * 通过资产采购付款单主键删除资产采购付款明细信息
     * 
     * @param id 资产采购付款单ID
     * @return 结果
     */
    public int deleteAssetPurchasePaymentDetailByAssetPurchasePaymentBillId(Long id);

    /**
     * 通过资产采购付款单主键删除资产采购付款扣除明细信息
     * @param id
     * @return
     */
    public int deleteAssetPurchasePaymentDeductionDetailByAssetPurchasePaymentBillId(Long id);
}

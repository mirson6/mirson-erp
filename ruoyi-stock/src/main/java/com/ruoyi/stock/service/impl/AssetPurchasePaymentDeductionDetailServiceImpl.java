package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.AssetPurchasePaymentDeductionDetailMapper;
import com.ruoyi.stock.domain.AssetPurchasePaymentDeductionDetail;
import com.ruoyi.stock.service.IAssetPurchasePaymentDeductionDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 资产采购付款单扣款明细Service业务层处理
 * 
 * @author mirson
 * @date 2025-05-13
 */
@Service
public class AssetPurchasePaymentDeductionDetailServiceImpl implements IAssetPurchasePaymentDeductionDetailService 
{
    private static final Logger log = LoggerFactory.getLogger(AssetPurchasePaymentDeductionDetailServiceImpl.class);

    @Autowired
    private AssetPurchasePaymentDeductionDetailMapper assetPurchasePaymentDeductionDetailMapper;

    /**
     * 查询资产采购付款单扣款明细
     * 
     * @param id 资产采购付款单扣款明细主键
     * @return 资产采购付款单扣款明细
     */
    @Override
    public AssetPurchasePaymentDeductionDetail selectAssetPurchasePaymentDeductionDetailById(Long id)
    {
        return assetPurchasePaymentDeductionDetailMapper.selectAssetPurchasePaymentDeductionDetailById(id);
    }

    /**
     * 查询资产采购付款单扣款明细列表
     * 
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 资产采购付款单扣款明细
     */
    @Override
    public List<AssetPurchasePaymentDeductionDetail> selectAssetPurchasePaymentDeductionDetailList(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail)
    {
        return assetPurchasePaymentDeductionDetailMapper.selectAssetPurchasePaymentDeductionDetailList(assetPurchasePaymentDeductionDetail);
    }

    /**
     * 新增资产采购付款单扣款明细
     * 
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 结果
     */
    @Override
    public int insertAssetPurchasePaymentDeductionDetail(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail)
    {
        return assetPurchasePaymentDeductionDetailMapper.insertAssetPurchasePaymentDeductionDetail(assetPurchasePaymentDeductionDetail);
    }

    /**
     * 修改资产采购付款单扣款明细
     * 
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 结果
     */
    @Override
    public int updateAssetPurchasePaymentDeductionDetail(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail)
    {
        return assetPurchasePaymentDeductionDetailMapper.updateAssetPurchasePaymentDeductionDetail(assetPurchasePaymentDeductionDetail);
    }

    /**
     * 更新表单状态
     * @param  assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail, String opt){
        AssetPurchasePaymentDeductionDetail updateAssetPurchasePaymentDeductionDetail = new AssetPurchasePaymentDeductionDetail();
        updateAssetPurchasePaymentDeductionDetail.setId(assetPurchasePaymentDeductionDetail.getId());
        updateAssetPurchasePaymentDeductionDetail.setFormStatus(assetPurchasePaymentDeductionDetail.getFormStatus());
        updateAssetPurchasePaymentDeductionDetail.setUpdateBy(assetPurchasePaymentDeductionDetail.getUpdateBy());
        updateAssetPurchasePaymentDeductionDetail.setUpdateTime(assetPurchasePaymentDeductionDetail.getUpdateTime());
        return assetPurchasePaymentDeductionDetailMapper.updateAssetPurchasePaymentDeductionDetail(updateAssetPurchasePaymentDeductionDetail);
    }

    /**
     * 修改资产采购付款单扣款明细
     *
     * @param assetPurchasePaymentDeductionDetail 资产采购付款单扣款明细
     * @return 结果
     */
    @Override
    public int updateAssetPurchasePaymentDeductionDetailWithoutNullCheck(AssetPurchasePaymentDeductionDetail assetPurchasePaymentDeductionDetail)
    {
        return assetPurchasePaymentDeductionDetailMapper.updateAssetPurchasePaymentDeductionDetailWithoutNullCheck(assetPurchasePaymentDeductionDetail);
    }


    /**
     * 批量删除资产采购付款单扣款明细
     * 
     * @param ids 需要删除的资产采购付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deleteAssetPurchasePaymentDeductionDetailByIds(Long[] ids)
    {
        return assetPurchasePaymentDeductionDetailMapper.deleteAssetPurchasePaymentDeductionDetailByIds(ids);
    }

    /**
     * 删除资产采购付款单扣款明细信息
     * 
     * @param id 资产采购付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deleteAssetPurchasePaymentDeductionDetailById(Long id)
    {
        return assetPurchasePaymentDeductionDetailMapper.deleteAssetPurchasePaymentDeductionDetailById(id);
    }
}

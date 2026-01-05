package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.AssetPurchasePaymentDetailMapper;
import com.ruoyi.stock.domain.AssetPurchasePaymentDetail;
import com.ruoyi.stock.service.IAssetPurchasePaymentDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 资产采购付款明细Service业务层处理
 * 
 * @author mirson
 * @date 2025-05-12
 */
@Service
public class AssetPurchasePaymentDetailServiceImpl implements IAssetPurchasePaymentDetailService 
{
    private static final Logger log = LoggerFactory.getLogger(AssetPurchasePaymentDetailServiceImpl.class);

    @Autowired
    private AssetPurchasePaymentDetailMapper assetPurchasePaymentDetailMapper;

    /**
     * 查询资产采购付款明细
     * 
     * @param id 资产采购付款明细主键
     * @return 资产采购付款明细
     */
    @Override
    public AssetPurchasePaymentDetail selectAssetPurchasePaymentDetailById(Long id)
    {
        return assetPurchasePaymentDetailMapper.selectAssetPurchasePaymentDetailById(id);
    }

    /**
     * 查询资产采购付款明细列表
     * 
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 资产采购付款明细
     */
    @Override
    public List<AssetPurchasePaymentDetail> selectAssetPurchasePaymentDetailList(AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        return assetPurchasePaymentDetailMapper.selectAssetPurchasePaymentDetailList(assetPurchasePaymentDetail);
    }

    /**
     * 新增资产采购付款明细
     * 
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    @Override
    public int insertAssetPurchasePaymentDetail(AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        return assetPurchasePaymentDetailMapper.insertAssetPurchasePaymentDetail(assetPurchasePaymentDetail);
    }

    /**
     * 修改资产采购付款明细
     * 
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    @Override
    public int updateAssetPurchasePaymentDetail(AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        return assetPurchasePaymentDetailMapper.updateAssetPurchasePaymentDetail(assetPurchasePaymentDetail);
    }

    /**
     * 更新表单状态
     * @param  assetPurchasePaymentDetail 资产采购付款明细
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetPurchasePaymentDetail assetPurchasePaymentDetail, String opt){
        AssetPurchasePaymentDetail updateAssetPurchasePaymentDetail = new AssetPurchasePaymentDetail();
        updateAssetPurchasePaymentDetail.setId(assetPurchasePaymentDetail.getId());
        updateAssetPurchasePaymentDetail.setFormStatus(assetPurchasePaymentDetail.getFormStatus());
        updateAssetPurchasePaymentDetail.setUpdateBy(assetPurchasePaymentDetail.getUpdateBy());
        updateAssetPurchasePaymentDetail.setUpdateTime(assetPurchasePaymentDetail.getUpdateTime());
        return assetPurchasePaymentDetailMapper.updateAssetPurchasePaymentDetail(updateAssetPurchasePaymentDetail);
    }

    /**
     * 修改资产采购付款明细
     *
     * @param assetPurchasePaymentDetail 资产采购付款明细
     * @return 结果
     */
    @Override
    public int updateAssetPurchasePaymentDetailWithoutNullCheck(AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        return assetPurchasePaymentDetailMapper.updateAssetPurchasePaymentDetailWithoutNullCheck(assetPurchasePaymentDetail);
    }


    /**
     * 批量删除资产采购付款明细
     * 
     * @param ids 需要删除的资产采购付款明细主键
     * @return 结果
     */
    @Override
    public int deleteAssetPurchasePaymentDetailByIds(Long[] ids)
    {
        return assetPurchasePaymentDetailMapper.deleteAssetPurchasePaymentDetailByIds(ids);
    }

    /**
     * 删除资产采购付款明细信息
     * 
     * @param id 资产采购付款明细主键
     * @return 结果
     */
    @Override
    public int deleteAssetPurchasePaymentDetailById(Long id)
    {
        return assetPurchasePaymentDetailMapper.deleteAssetPurchasePaymentDetailById(id);
    }
}

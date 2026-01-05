package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.OtherfeePaymentDeductionDetailMapper;
import com.ruoyi.stock.domain.OtherfeePaymentDeductionDetail;
import com.ruoyi.stock.service.IOtherfeePaymentDeductionDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 其他费用付款单扣款明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-23
 */
@Service
public class OtherfeePaymentDeductionDetailServiceImpl implements IOtherfeePaymentDeductionDetailService 
{
    private static final Logger log = LoggerFactory.getLogger(OtherfeePaymentDeductionDetailServiceImpl.class);

    @Autowired
    private OtherfeePaymentDeductionDetailMapper otherfeePaymentDeductionDetailMapper;

    /**
     * 查询其他费用付款单扣款明细
     * 
     * @param id 其他费用付款单扣款明细主键
     * @return 其他费用付款单扣款明细
     */
    @Override
    public OtherfeePaymentDeductionDetail selectOtherfeePaymentDeductionDetailById(Long id)
    {
        return otherfeePaymentDeductionDetailMapper.selectOtherfeePaymentDeductionDetailById(id);
    }

    /**
     * 查询其他费用付款单扣款明细列表
     * 
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 其他费用付款单扣款明细
     */
    @Override
    public List<OtherfeePaymentDeductionDetail> selectOtherfeePaymentDeductionDetailList(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail)
    {
        return otherfeePaymentDeductionDetailMapper.selectOtherfeePaymentDeductionDetailList(otherfeePaymentDeductionDetail);
    }

    /**
     * 新增其他费用付款单扣款明细
     * 
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 结果
     */
    @Override
    public int insertOtherfeePaymentDeductionDetail(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail)
    {
        return otherfeePaymentDeductionDetailMapper.insertOtherfeePaymentDeductionDetail(otherfeePaymentDeductionDetail);
    }

    /**
     * 修改其他费用付款单扣款明细
     * 
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 结果
     */
    @Override
    public int updateOtherfeePaymentDeductionDetail(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail)
    {
        return otherfeePaymentDeductionDetailMapper.updateOtherfeePaymentDeductionDetail(otherfeePaymentDeductionDetail);
    }


    /**
     * 修改其他费用付款单扣款明细
     *
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 结果
     */
    @Override
    public int updateOtherfeePaymentDeductionDetailWithoutNullCheck(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail)
    {
        return otherfeePaymentDeductionDetailMapper.updateOtherfeePaymentDeductionDetailWithoutNullCheck(otherfeePaymentDeductionDetail);
    }


    /**
     * 批量删除其他费用付款单扣款明细
     * 
     * @param ids 需要删除的其他费用付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deleteOtherfeePaymentDeductionDetailByIds(Long[] ids)
    {
        return otherfeePaymentDeductionDetailMapper.deleteOtherfeePaymentDeductionDetailByIds(ids);
    }

    /**
     * 删除其他费用付款单扣款明细信息
     * 
     * @param id 其他费用付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deleteOtherfeePaymentDeductionDetailById(Long id)
    {
        return otherfeePaymentDeductionDetailMapper.deleteOtherfeePaymentDeductionDetailById(id);
    }
}

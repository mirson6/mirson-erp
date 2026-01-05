package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.OtherfeePaymentDeductionDetail;

/**
 * 其他费用付款单扣款明细Service接口
 * 
 * @author ruoyi
 * @date 2024-06-23
 */
public interface IOtherfeePaymentDeductionDetailService 
{
    /**
     * 查询其他费用付款单扣款明细
     * 
     * @param id 其他费用付款单扣款明细主键
     * @return 其他费用付款单扣款明细
     */
    public OtherfeePaymentDeductionDetail selectOtherfeePaymentDeductionDetailById(Long id);

    /**
     * 查询其他费用付款单扣款明细列表
     * 
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 其他费用付款单扣款明细集合
     */
    public List<OtherfeePaymentDeductionDetail> selectOtherfeePaymentDeductionDetailList(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail);

    /**
     * 新增其他费用付款单扣款明细
     * 
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 结果
     */
    public int insertOtherfeePaymentDeductionDetail(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail);

    /**
     * 修改其他费用付款单扣款明细
     * 
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 结果
     */
    public int updateOtherfeePaymentDeductionDetail(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail);

    /**
     * 修改其他费用付款单扣款明细
     *
     * @param otherfeePaymentDeductionDetail 其他费用付款单扣款明细
     * @return 结果
     */
    public int updateOtherfeePaymentDeductionDetailWithoutNullCheck(OtherfeePaymentDeductionDetail otherfeePaymentDeductionDetail);

    /**
     * 批量删除其他费用付款单扣款明细
     * 
     * @param ids 需要删除的其他费用付款单扣款明细主键集合
     * @return 结果
     */
    public int deleteOtherfeePaymentDeductionDetailByIds(Long[] ids);

    /**
     * 删除其他费用付款单扣款明细信息
     * 
     * @param id 其他费用付款单扣款明细主键
     * @return 结果
     */
    public int deleteOtherfeePaymentDeductionDetailById(Long id);
}

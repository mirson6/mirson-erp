package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.OutsourcingPaymentDeductionDetail;

/**
 * 委外付款单扣款明细Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
public interface OutsourcingPaymentDeductionDetailMapper 
{
    /**
     * 查询委外付款单扣款明细
     * 
     * @param id 委外付款单扣款明细主键
     * @return 委外付款单扣款明细
     */
    public OutsourcingPaymentDeductionDetail selectOutsourcingPaymentDeductionDetailById(Long id);


    /**
     * 根据委外付款单ID查询委外付款单扣款明细
     * @param outsourcingPaymentBillId
     * @return
     */
    public List<OutsourcingPaymentDeductionDetail> selectOutsourcingPaymentDeductionDetailByOutsourcingPaymentBillId(Long outsourcingPaymentBillId);


    /**
     * 查询委外付款单扣款明细列表
     * 
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 委外付款单扣款明细集合
     */
    public List<OutsourcingPaymentDeductionDetail> selectOutsourcingPaymentDeductionDetailList(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail);

    /**
     * 新增委外付款单扣款明细
     * 
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 结果
     */
    public int insertOutsourcingPaymentDeductionDetail(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail);

    /**
     * 修改委外付款单扣款明细
     * 
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 结果
     */
    public int updateOutsourcingPaymentDeductionDetail(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail);


    /**
     * 修改委外付款单扣款明细
     *
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 结果
     */
    public int updateOutsourcingPaymentDeductionDetailWithoutNullCheck(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail);


    /**
     * 删除委外付款单扣款明细
     * 
     * @param id 委外付款单扣款明细主键
     * @return 结果
     */
    public int deleteOutsourcingPaymentDeductionDetailById(Long id);

    /**
     * 批量删除委外付款单扣款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOutsourcingPaymentDeductionDetailByIds(Long[] ids);
}

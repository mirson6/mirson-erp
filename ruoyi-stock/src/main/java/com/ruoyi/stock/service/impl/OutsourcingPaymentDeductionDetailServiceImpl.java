package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.OutsourcingPaymentDeductionDetailMapper;
import com.ruoyi.stock.domain.OutsourcingPaymentDeductionDetail;
import com.ruoyi.stock.service.IOutsourcingPaymentDeductionDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 委外付款单扣款明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
@Service
public class OutsourcingPaymentDeductionDetailServiceImpl implements IOutsourcingPaymentDeductionDetailService 
{
    private static final Logger log = LoggerFactory.getLogger(OutsourcingPaymentDeductionDetailServiceImpl.class);

    @Autowired
    private OutsourcingPaymentDeductionDetailMapper outsourcingPaymentDeductionDetailMapper;

    /**
     * 查询委外付款单扣款明细
     * 
     * @param id 委外付款单扣款明细主键
     * @return 委外付款单扣款明细
     */
    @Override
    public OutsourcingPaymentDeductionDetail selectOutsourcingPaymentDeductionDetailById(Long id)
    {
        return outsourcingPaymentDeductionDetailMapper.selectOutsourcingPaymentDeductionDetailById(id);
    }

    /**
     * 查询委外付款单扣款明细列表
     * 
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 委外付款单扣款明细
     */
    @Override
    public List<OutsourcingPaymentDeductionDetail> selectOutsourcingPaymentDeductionDetailList(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail)
    {
        return outsourcingPaymentDeductionDetailMapper.selectOutsourcingPaymentDeductionDetailList(outsourcingPaymentDeductionDetail);
    }

    /**
     * 新增委外付款单扣款明细
     * 
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 结果
     */
    @Override
    public int insertOutsourcingPaymentDeductionDetail(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail)
    {
        return outsourcingPaymentDeductionDetailMapper.insertOutsourcingPaymentDeductionDetail(outsourcingPaymentDeductionDetail);
    }

    /**
     * 修改委外付款单扣款明细
     * 
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 结果
     */
    @Override
    public int updateOutsourcingPaymentDeductionDetail(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail)
    {
        return outsourcingPaymentDeductionDetailMapper.updateOutsourcingPaymentDeductionDetail(outsourcingPaymentDeductionDetail);
    }

    /**
     * 更新表单状态
     * @param  outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail, String opt){
        OutsourcingPaymentDeductionDetail updateOutsourcingPaymentDeductionDetail = new OutsourcingPaymentDeductionDetail();
        updateOutsourcingPaymentDeductionDetail.setId(outsourcingPaymentDeductionDetail.getId());
        updateOutsourcingPaymentDeductionDetail.setFormStatus(outsourcingPaymentDeductionDetail.getFormStatus());
        updateOutsourcingPaymentDeductionDetail.setUpdateBy(outsourcingPaymentDeductionDetail.getUpdateBy());
        updateOutsourcingPaymentDeductionDetail.setUpdateTime(outsourcingPaymentDeductionDetail.getUpdateTime());
        return outsourcingPaymentDeductionDetailMapper.updateOutsourcingPaymentDeductionDetail(updateOutsourcingPaymentDeductionDetail);
    }

    /**
     * 修改委外付款单扣款明细
     *
     * @param outsourcingPaymentDeductionDetail 委外付款单扣款明细
     * @return 结果
     */
    @Override
    public int updateOutsourcingPaymentDeductionDetailWithoutNullCheck(OutsourcingPaymentDeductionDetail outsourcingPaymentDeductionDetail)
    {
        return outsourcingPaymentDeductionDetailMapper.updateOutsourcingPaymentDeductionDetailWithoutNullCheck(outsourcingPaymentDeductionDetail);
    }


    /**
     * 批量删除委外付款单扣款明细
     * 
     * @param ids 需要删除的委外付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deleteOutsourcingPaymentDeductionDetailByIds(Long[] ids)
    {
        return outsourcingPaymentDeductionDetailMapper.deleteOutsourcingPaymentDeductionDetailByIds(ids);
    }

    /**
     * 删除委外付款单扣款明细信息
     * 
     * @param id 委外付款单扣款明细主键
     * @return 结果
     */
    @Override
    public int deleteOutsourcingPaymentDeductionDetailById(Long id)
    {
        return outsourcingPaymentDeductionDetailMapper.deleteOutsourcingPaymentDeductionDetailById(id);
    }
}

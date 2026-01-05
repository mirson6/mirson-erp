package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.OtherfeePaymentBill;
import com.ruoyi.stock.domain.OtherfeePaymentDetail;

/**
 * 其他费用付款单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-23
 */
public interface OtherfeePaymentBillMapper 
{
    /**
     * 查询其他费用付款单
     * 
     * @param id 其他费用付款单主键
     * @return 其他费用付款单
     */
    public OtherfeePaymentBill selectOtherfeePaymentBillById(Long id);

    /**
     * 查询其他费用付款单列表
     * 
     * @param otherfeePaymentBill 其他费用付款单
     * @return 其他费用付款单集合
     */
    public List<OtherfeePaymentBill> selectOtherfeePaymentBillList(OtherfeePaymentBill otherfeePaymentBill);

    /**
     * 新增其他费用付款单
     * 
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    public int insertOtherfeePaymentBill(OtherfeePaymentBill otherfeePaymentBill);

    /**
     * 修改其他费用付款单
     * 
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    public int updateOtherfeePaymentBill(OtherfeePaymentBill otherfeePaymentBill);


    /**
     * 修改其他费用付款单
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    public int updateOtherfeePaymentBillWithoutNullCheck(OtherfeePaymentBill otherfeePaymentBill);


    /**
     * 删除其他费用付款单
     * 
     * @param id 其他费用付款单主键
     * @return 结果
     */
    public int deleteOtherfeePaymentBillById(Long id);

    /**
     * 批量删除其他费用付款单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOtherfeePaymentBillByIds(Long[] ids);

    /**
     * 批量删除其他费用付款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOtherfeePaymentDetailByOtherPaymentBillIds(Long[] ids);
    
    /**
     * 批量新增其他费用付款明细
     * 
     * @param otherfeePaymentDetailList 其他费用付款明细列表
     * @return 结果
     */
    public int batchOtherfeePaymentDetail(List<OtherfeePaymentDetail> otherfeePaymentDetailList);
    

    /**
     * 通过其他费用付款单主键删除其他费用付款明细信息
     * 
     * @param id 其他费用付款单ID
     * @return 结果
     */
    public int deleteOtherfeePaymentDetailByOtherPaymentBillId(Long id);

    /**
     * 通过其他费用付款单主键删除其他费用扣款明细信息
     * @param id
     * @return
     */
    public int deleteOtherfeePaymentDeductionDetailByOtherPaymentBillId(Long id);

    /**
     * 通过其他费用付款单主键批量删除其他费用付款明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOtherfeePaymentDeductionDetailByOtherPaymentBillIds(Long[] ids);


}

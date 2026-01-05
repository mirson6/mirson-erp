package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.stock.domain.OtherfeePaymentBill;

/**
 * 其他费用付款单Service接口
 * 
 * @author ruoyi
 * @date 2024-06-23
 */
public interface IOtherfeePaymentBillService 
{
    /**
     * 查询其他费用付款单
     * 
     * @param id 其他费用付款单主键
     * @return 其他费用付款单
     */
    public OtherfeePaymentBill selectOtherfeePaymentBillById(String source, Long id);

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
    public int insertOtherfeePaymentBill(OtherfeePaymentBill otherfeePaymentBill, LoginUser loginUser);

    int approve(OtherfeePaymentBill otherfeePaymentBill, String opt);

    /**
     * 修改其他费用付款单
     * 
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    public int updateOtherfeePaymentBill(OtherfeePaymentBill otherfeePaymentBill);

    /**
     * 更新表单状态
     * @param  otherfeePaymentBill 其他费用付款单
     * @param opt
     * @return
     */
    public int updateFormStatus(OtherfeePaymentBill otherfeePaymentBill, String opt);

    /**
     * 修改其他费用付款单
     *
     * @param otherfeePaymentBill 其他费用付款单
     * @return 结果
     */
    public int updateOtherfeePaymentBillWithoutNullCheck(OtherfeePaymentBill otherfeePaymentBill);

    /**
     * 批量删除其他费用付款单
     * 
     * @param ids 需要删除的其他费用付款单主键集合
     * @return 结果
     */
    public int deleteOtherfeePaymentBillByIds(Long[] ids);

    /**
     * 删除其他费用付款单信息
     * 
     * @param id 其他费用付款单主键
     * @return 结果
     */
    public int deleteOtherfeePaymentBillById(Long id);
}

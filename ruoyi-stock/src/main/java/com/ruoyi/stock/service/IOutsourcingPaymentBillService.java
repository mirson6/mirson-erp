package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.OutsourcingPaymentBill;
import org.springframework.transaction.annotation.Transactional;

/**
 * 委外付款单Service接口
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
public interface IOutsourcingPaymentBillService 
{
    /**
     * 查询委外付款单
     *
     * @param id     委外付款单主键
     * @param source
     * @return 委外付款单
     */
    public OutsourcingPaymentBill selectOutsourcingPaymentBillById(Long id, String source);

    /**
     * 查询委外付款单列表
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 委外付款单集合
     */
    public List<OutsourcingPaymentBill> selectOutsourcingPaymentBillList(OutsourcingPaymentBill outsourcingPaymentBill);

    /**
     * 新增委外付款单
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    public int insertOutsourcingPaymentBill(OutsourcingPaymentBill outsourcingPaymentBill);

    @Transactional
    int insertOutsourcingPaymentBillByBackground(OutsourcingPaymentBill outsourcingPaymentBill);

    /**
     * 修改委外付款单
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    public int updateOutsourcingPaymentBill(OutsourcingPaymentBill outsourcingPaymentBill);

    /**
     * 更新表单状态
     * @param  outsourcingPaymentBill 委外付款单
     * @param opt
     * @return
     */
    public int updateFormStatus(OutsourcingPaymentBill outsourcingPaymentBill, String opt);

    @Transactional
    int generateMonthStatement(Long id, String username);

    int approve(OutsourcingPaymentBill outsourcingPaymentBill, String opt);

    int updatePaymentStatus(OutsourcingPaymentBill outsourcingPaymentBill);

    /**
     * 修改委外付款单
     *
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    public int updateOutsourcingPaymentBillWithoutNullCheck(OutsourcingPaymentBill outsourcingPaymentBill);

    /**
     * 批量删除委外付款单
     * 
     * @param ids 需要删除的委外付款单主键集合
     * @return 结果
     */
    public int deleteOutsourcingPaymentBillByIds(Long[] ids);

    /**
     * 删除委外付款单信息
     * 
     * @param id 委外付款单主键
     * @return 结果
     */
    public int deleteOutsourcingPaymentBillById(Long id);
}

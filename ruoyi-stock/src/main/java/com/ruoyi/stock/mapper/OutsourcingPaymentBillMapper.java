package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.OutsourcingPaymentBill;
import com.ruoyi.stock.domain.OutsourcingPaymentDetail;
import org.apache.ibatis.annotations.Param;

/**
 * 委外付款单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
public interface OutsourcingPaymentBillMapper 
{
    /**
     * 查询委外付款单
     * 
     * @param id 委外付款单主键
     * @return 委外付款单
     */
    public OutsourcingPaymentBill selectOutsourcingPaymentBillById(Long id);

    /**
     * 根据月结日期查询委外付款单
     * @param startMonthDate
     * @param endMonthDate
     * @return
     */
    public OutsourcingPaymentBill selectOutsourcingPaymentBillBySettlement(@Param("startMonthDate") String startMonthDate,
                                                                           @Param("endMonthDate")String endMonthDate);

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

    /**
     * 修改委外付款单
     * 
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    public int updateOutsourcingPaymentBill(OutsourcingPaymentBill outsourcingPaymentBill);


    /**
     * 修改委外付款单
     *
     * @param outsourcingPaymentBill 委外付款单
     * @return 结果
     */
    public int updateOutsourcingPaymentBillWithoutNullCheck(OutsourcingPaymentBill outsourcingPaymentBill);


    /**
     * 删除委外付款单
     * 
     * @param id 委外付款单主键
     * @return 结果
     */
    public int deleteOutsourcingPaymentBillById(Long id);

    /**
     * 更新委外付款明细的已付款信息
     * @param outsourcingProcessingOrdersId
     * @return
     */
    public int updateOutsourcingPaymentDetailPaymentInfoByOutsourcingOrderId(Long outsourcingProcessingOrdersId);

    /**
     * 批量删除委外付款单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOutsourcingPaymentBillByIds(Long[] ids);

    /**
     * 批量删除委外付款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOutsourcingPaymentDetailByOutsourcingPaymentBillIds(Long[] ids);
    
    /**
     * 批量新增委外付款明细
     * 
     * @param outsourcingPaymentDetailList 委外付款明细列表
     * @return 结果
     */
    public int batchOutsourcingPaymentDetail(List<OutsourcingPaymentDetail> outsourcingPaymentDetailList);
    

    /**
     * 通过委外付款单主键删除委外付款明细信息
     * 
     * @param id 委外付款单ID
     * @return 结果
     */
    public int deleteOutsourcingPaymentDetailByOutsourcingPaymentBillId(Long id);

    /**
     * 通过委外付款单主键删除委外扣款明细信息
     * @param id
     * @return
     */
    public int deleteOutsourcingPaymentDeductionDetailByOutsourcingPaymentBillId(Long id);

}

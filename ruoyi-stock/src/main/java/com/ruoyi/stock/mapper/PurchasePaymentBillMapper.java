package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PurchasePaymentBill;
import com.ruoyi.stock.domain.PurchasePaymentDetail;
import org.apache.ibatis.annotations.Param;

/**
 * 采购付款单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-21
 */
public interface PurchasePaymentBillMapper 
{
    /**
     * 查询采购付款单
     * 
     * @param id 采购付款单主键
     * @return 采购付款单
     */
    public PurchasePaymentBill selectPurchasePaymentBillById(Long id);

    public PurchasePaymentBill selectPurchasePaymentBillBySettlement(@Param("startMonthDate") String startMonthDate,
                                                                     @Param("endMonthDate")String endMonthDate);

    /**
     * 查询采购付款单列表
     * 
     * @param purchasePaymentBill 采购付款单
     * @return 采购付款单集合
     */
    public List<PurchasePaymentBill> selectPurchasePaymentBillList(PurchasePaymentBill purchasePaymentBill);

    /**
     * 新增采购付款单
     * 
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    public int insertPurchasePaymentBill(PurchasePaymentBill purchasePaymentBill);

    /**
     * 修改采购付款单
     * 
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    public int updatePurchasePaymentBill(PurchasePaymentBill purchasePaymentBill);


    /**
     * 修改采购付款单
     *
     * @param purchasePaymentBill 采购付款单
     * @return 结果
     */
    public int updatePurchasePaymentBillWithoutNullCheck(PurchasePaymentBill purchasePaymentBill);


    /**
     * 删除采购付款单
     * 
     * @param id 采购付款单主键
     * @return 结果
     */
    public int deletePurchasePaymentBillById(Long id);

    /**
     * 批量删除采购付款单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchasePaymentBillByIds(Long[] ids);

    /**
     * 批量删除采购付款明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchasePaymentDetailByPurchasePaymentBillIds(Long[] ids);
    
    /**
     * 批量新增采购付款明细
     * 
     * @param purchasePaymentDetailList 采购付款明细列表
     * @return 结果
     */
    public int batchPurchasePaymentDetail(List<PurchasePaymentDetail> purchasePaymentDetailList);
    

    /**
     * 通过采购付款单主键删除采购付款明细信息
     * 
     * @param id 采购付款单ID
     * @return 结果
     */
    public int deletePurchasePaymentDetailByPurchasePaymentBillId(Long id);

    /**
     * 通过采购付款单主键删除采购扣款明细信息
     *
     * @param id 采购付款单ID
     * @return 结果
     */
    public int deletePurchasePaymentDeductionDetailByPurchasePaymentBillId(Long id);

    /**
     * 通过采购付款单主键批量删除采购付款明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchasePaymentDeductionDetailByPurchasePaymentBillIds(Long[] ids);


    /**
     * 根据采购订单明细ID更新付款信息
     * @param purchaseOrderDetailsId
     * @return
     */
    public int updatePurchasePaymentDetailPaymentInfoByOrderDetailId(Long purchaseOrderDetailsId);
}

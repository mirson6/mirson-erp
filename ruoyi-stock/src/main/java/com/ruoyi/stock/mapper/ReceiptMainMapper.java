package com.ruoyi.stock.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.stock.domain.ReceiptMain;
import com.ruoyi.stock.domain.ReceiptProductDetails;
import org.apache.ibatis.annotations.Param;

/**
 * 收款单管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
public interface ReceiptMainMapper 
{
    /**
     * 查询收款单管理
     * 
     * @param id 收款单管理主键
     * @return 收款单管理
     */
    public ReceiptMain selectReceiptMainById(Long id);

    /**
     * 查询收款单管理列表
     * 
     * @param receiptMain 收款单管理
     * @return 收款单管理集合
     */
    public List<ReceiptMain> selectReceiptMainList(ReceiptMain receiptMain);

    /**
     * 新增收款单管理
     * 
     * @param receiptMain 收款单管理
     * @return 结果
     */
    public int insertReceiptMain(ReceiptMain receiptMain);

    /**
     * 修改收款单管理
     * 
     * @param receiptMain 收款单管理
     * @return 结果
     */
    public int updateReceiptMain(ReceiptMain receiptMain);


    /**
     * 修改收款单管理
     *
     * @param receiptMain 收款单管理
     * @return 结果
     */
    public int updateReceiptMainWithoutNullCheck(ReceiptMain receiptMain);


    /**
     * 删除收款单管理
     * 
     * @param id 收款单管理主键
     * @return 结果
     */
    public int deleteReceiptMainById(Long id);

    /**
     * 批量删除收款单管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteReceiptMainByIds(Long[] ids);

    /**
     * 批量删除收款产品明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteReceiptProductDetailsByReceiptMainIds(Long[] ids);
    
    /**
     * 批量新增收款产品明细
     * 
     * @param receiptProductDetailsList 收款产品明细列表
     * @return 结果
     */
    public int batchReceiptProductDetails(List<ReceiptProductDetails> receiptProductDetailsList);
    

    /**
     * 通过收款单管理主键删除收款产品明细信息
     * 
     * @param id 收款单管理ID
     * @return 结果
     */
    public int deleteReceiptProductDetailsByReceiptMainId(Long id);

    public int deleteReceiptPaymentDetailsByReceiptMainId(Long id);

    public int deleteReceiptPaymentDetailsByReceiptMainIds(Long[] id);

    public int deleteReceiptExpenseDetailsByReceiptMainId(Long id);

    public int deleteReceiptExpenseDetailsByReceiptMainIds(Long[] id);


    /**
     * 根据销售合同更新收款产品明细的收款金额
     * @param salesMainId
     * @param receivedAmount
     * @param unreceivedAmount
     * @return
     */
    public int updateReceiptProductReceiveAmount(@Param("salesMainId") Long salesMainId, @Param("receivedAmount")BigDecimal receivedAmount,
                                                 @Param("unreceivedAmount")BigDecimal unreceivedAmount);

}

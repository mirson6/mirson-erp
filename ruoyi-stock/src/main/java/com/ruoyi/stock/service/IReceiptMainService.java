package com.ruoyi.stock.service;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.stock.domain.ReceiptMain;
import org.springframework.transaction.annotation.Transactional;

/**
 * 收款单管理Service接口
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
public interface IReceiptMainService 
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
     * 更新表单状态
     * @param  receiptMain 收款单管理
     * @param opt
     * @return
     */
    public int updateFormStatus(ReceiptMain receiptMain, String opt);

    int approve(ReceiptMain receiptMain, String opt);

    @Transactional
    int completeVerification(Long id, BigDecimal amount, String username);

    /**
     * 修改收款单管理
     *
     * @param receiptMain 收款单管理
     * @return 结果
     */
    public int updateReceiptMainWithoutNullCheck(ReceiptMain receiptMain);

    /**
     * 批量删除收款单管理
     * 
     * @param ids 需要删除的收款单管理主键集合
     * @return 结果
     */
    public int deleteReceiptMainByIds(Long[] ids);

    /**
     * 删除收款单管理信息
     * 
     * @param id 收款单管理主键
     * @return 结果
     */
    public int deleteReceiptMainById(Long id);
}

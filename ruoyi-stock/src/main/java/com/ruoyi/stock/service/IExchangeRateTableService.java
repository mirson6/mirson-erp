package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.ExchangeRateTable;

/**
 * 汇率Service接口
 * 
 * @author ruoyi
 * @date 2024-03-21
 */
public interface IExchangeRateTableService 
{
    /**
     * 查询汇率
     * 
     * @param id 汇率主键
     * @return 汇率
     */
    public ExchangeRateTable selectExchangeRateTableById(Long id);

    /**
     * 查询汇率列表
     * 
     * @param exchangeRateTable 汇率
     * @return 汇率集合
     */
    public List<ExchangeRateTable> selectExchangeRateTableList(ExchangeRateTable exchangeRateTable);

    /**
     * 新增汇率
     * 
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    public int insertExchangeRateTable(ExchangeRateTable exchangeRateTable);

    /**
     * 修改汇率
     * 
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    public int updateExchangeRateTable(ExchangeRateTable exchangeRateTable);

    /**
     * 更新表单状态
     * @param  exchangeRateTable 汇率
     * @param opt
     * @return
     */
    public int updateFormStatus(ExchangeRateTable exchangeRateTable, String opt);

    /**
     * 修改汇率
     *
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    public int updateExchangeRateTableWithoutNullCheck(ExchangeRateTable exchangeRateTable);

    /**
     * 批量删除汇率
     * 
     * @param ids 需要删除的汇率主键集合
     * @return 结果
     */
    public int deleteExchangeRateTableByIds(Long[] ids);

    /**
     * 删除汇率信息
     * 
     * @param id 汇率主键
     * @return 结果
     */
    public int deleteExchangeRateTableById(Long id);
}

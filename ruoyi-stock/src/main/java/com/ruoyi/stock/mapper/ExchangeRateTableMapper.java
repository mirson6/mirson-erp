package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ExchangeRateTable;

/**
 * 汇率Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-21
 */
public interface ExchangeRateTableMapper 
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
     * 修改汇率
     *
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    public int updateExchangeRateTableWithoutNullCheck(ExchangeRateTable exchangeRateTable);


    /**
     * 删除汇率
     * 
     * @param id 汇率主键
     * @return 结果
     */
    public int deleteExchangeRateTableById(Long id);

    /**
     * 批量删除汇率
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteExchangeRateTableByIds(Long[] ids);
}

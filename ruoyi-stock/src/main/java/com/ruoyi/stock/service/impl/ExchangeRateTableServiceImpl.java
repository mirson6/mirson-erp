package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ExchangeRateTableMapper;
import com.ruoyi.stock.domain.ExchangeRateTable;
import com.ruoyi.stock.service.IExchangeRateTableService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 汇率Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-21
 */
@Service
public class ExchangeRateTableServiceImpl implements IExchangeRateTableService 
{
    private static final Logger log = LoggerFactory.getLogger(ExchangeRateTableServiceImpl.class);

    @Autowired
    private ExchangeRateTableMapper exchangeRateTableMapper;

    /**
     * 查询汇率
     * 
     * @param id 汇率主键
     * @return 汇率
     */
    @Override
    public ExchangeRateTable selectExchangeRateTableById(Long id)
    {
        return exchangeRateTableMapper.selectExchangeRateTableById(id);
    }

    /**
     * 查询汇率列表
     * 
     * @param exchangeRateTable 汇率
     * @return 汇率
     */
    @Override
    public List<ExchangeRateTable> selectExchangeRateTableList(ExchangeRateTable exchangeRateTable)
    {
        return exchangeRateTableMapper.selectExchangeRateTableList(exchangeRateTable);
    }

    /**
     * 新增汇率
     * 
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    @Override
    public int insertExchangeRateTable(ExchangeRateTable exchangeRateTable)
    {
        return exchangeRateTableMapper.insertExchangeRateTable(exchangeRateTable);
    }

    /**
     * 修改汇率
     * 
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    @Override
    public int updateExchangeRateTable(ExchangeRateTable exchangeRateTable)
    {
        return exchangeRateTableMapper.updateExchangeRateTable(exchangeRateTable);
    }

    /**
     * 更新表单状态
     * @param  exchangeRateTable 汇率
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ExchangeRateTable exchangeRateTable, String opt){
        ExchangeRateTable updateExchangeRateTable = new ExchangeRateTable();
        updateExchangeRateTable.setId(exchangeRateTable.getId());
        updateExchangeRateTable.setFormStatus(exchangeRateTable.getFormStatus());
        updateExchangeRateTable.setUpdateBy(exchangeRateTable.getUpdateBy());
        updateExchangeRateTable.setUpdateTime(exchangeRateTable.getUpdateTime());
        updateExchangeRateTable.setApprover(exchangeRateTable.getApprover());
        updateExchangeRateTable.setApprovalDate(exchangeRateTable.getApprovalDate());
        return exchangeRateTableMapper.updateExchangeRateTable(exchangeRateTable);
    }

    /**
     * 修改汇率
     *
     * @param exchangeRateTable 汇率
     * @return 结果
     */
    @Override
    public int updateExchangeRateTableWithoutNullCheck(ExchangeRateTable exchangeRateTable)
    {
        return exchangeRateTableMapper.updateExchangeRateTableWithoutNullCheck(exchangeRateTable);
    }


    /**
     * 批量删除汇率
     * 
     * @param ids 需要删除的汇率主键
     * @return 结果
     */
    @Override
    public int deleteExchangeRateTableByIds(Long[] ids)
    {
        return exchangeRateTableMapper.deleteExchangeRateTableByIds(ids);
    }

    /**
     * 删除汇率信息
     * 
     * @param id 汇率主键
     * @return 结果
     */
    @Override
    public int deleteExchangeRateTableById(Long id)
    {
        return exchangeRateTableMapper.deleteExchangeRateTableById(id);
    }
}

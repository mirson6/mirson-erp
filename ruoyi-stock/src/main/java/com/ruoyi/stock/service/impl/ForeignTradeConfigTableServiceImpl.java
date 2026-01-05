package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ForeignTradeConfigTableMapper;
import com.ruoyi.stock.domain.ForeignTradeConfigTable;
import com.ruoyi.stock.service.IForeignTradeConfigTableService;

/**
 * 洋行配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
@Service
public class ForeignTradeConfigTableServiceImpl implements IForeignTradeConfigTableService 
{
    @Autowired
    private ForeignTradeConfigTableMapper foreignTradeConfigTableMapper;

    /**
     * 查询洋行配置
     * 
     * @param id 洋行配置主键
     * @return 洋行配置
     */
    @Override
    public ForeignTradeConfigTable selectForeignTradeConfigTableById(Long id)
    {
        return foreignTradeConfigTableMapper.selectForeignTradeConfigTableById(id);
    }

    /**
     * 查询洋行配置列表
     * 
     * @param foreignTradeConfigTable 洋行配置
     * @return 洋行配置
     */
    @Override
    public List<ForeignTradeConfigTable> selectForeignTradeConfigTableList(ForeignTradeConfigTable foreignTradeConfigTable)
    {
        return foreignTradeConfigTableMapper.selectForeignTradeConfigTableList(foreignTradeConfigTable);
    }

    /**
     * 新增洋行配置
     * 
     * @param foreignTradeConfigTable 洋行配置
     * @return 结果
     */
    @Override
    public int insertForeignTradeConfigTable(ForeignTradeConfigTable foreignTradeConfigTable)
    {
        return foreignTradeConfigTableMapper.insertForeignTradeConfigTable(foreignTradeConfigTable);
    }

    /**
     * 修改洋行配置
     * 
     * @param foreignTradeConfigTable 洋行配置
     * @return 结果
     */
    @Override
    public int updateForeignTradeConfigTable(ForeignTradeConfigTable foreignTradeConfigTable)
    {
        return foreignTradeConfigTableMapper.updateForeignTradeConfigTable(foreignTradeConfigTable);
    }

    /**
     * 批量删除洋行配置
     * 
     * @param ids 需要删除的洋行配置主键
     * @return 结果
     */
    @Override
    public int deleteForeignTradeConfigTableByIds(Long[] ids)
    {
        return foreignTradeConfigTableMapper.deleteForeignTradeConfigTableByIds(ids);
    }

    /**
     * 删除洋行配置信息
     * 
     * @param id 洋行配置主键
     * @return 结果
     */
    @Override
    public int deleteForeignTradeConfigTableById(Long id)
    {
        return foreignTradeConfigTableMapper.deleteForeignTradeConfigTableById(id);
    }
}

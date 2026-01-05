package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ForeignTradeConfigTable;

/**
 * 洋行配置Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
public interface ForeignTradeConfigTableMapper 
{
    /**
     * 查询洋行配置
     * 
     * @param id 洋行配置主键
     * @return 洋行配置
     */
    public ForeignTradeConfigTable selectForeignTradeConfigTableById(Long id);

    /**
     * 查询洋行配置列表
     * 
     * @param foreignTradeConfigTable 洋行配置
     * @return 洋行配置集合
     */
    public List<ForeignTradeConfigTable> selectForeignTradeConfigTableList(ForeignTradeConfigTable foreignTradeConfigTable);

    /**
     * 新增洋行配置
     * 
     * @param foreignTradeConfigTable 洋行配置
     * @return 结果
     */
    public int insertForeignTradeConfigTable(ForeignTradeConfigTable foreignTradeConfigTable);

    /**
     * 修改洋行配置
     * 
     * @param foreignTradeConfigTable 洋行配置
     * @return 结果
     */
    public int updateForeignTradeConfigTable(ForeignTradeConfigTable foreignTradeConfigTable);

    /**
     * 删除洋行配置
     * 
     * @param id 洋行配置主键
     * @return 结果
     */
    public int deleteForeignTradeConfigTableById(Long id);

    /**
     * 批量删除洋行配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteForeignTradeConfigTableByIds(Long[] ids);
}

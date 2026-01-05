package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PrintTemplate;

/**
 * 打印模板Mapper接口
 * 
 * @author ruoyi
 * @date 2024-09-21
 */
public interface PrintTemplateMapper 
{
    /**
     * 查询打印模板
     * 
     * @param id 打印模板主键
     * @return 打印模板
     */
    public PrintTemplate selectPrintTemplateById(Long id);


    /**
     * 根据模板类型查找打印模板
     * @param templateType
     * @return
     */
    public PrintTemplate selectPrintTemplateByType(String templateType);

    /**
     * 查询打印模板列表
     * 
     * @param printTemplate 打印模板
     * @return 打印模板集合
     */
    public List<PrintTemplate> selectPrintTemplateList(PrintTemplate printTemplate);

    /**
     * 新增打印模板
     * 
     * @param printTemplate 打印模板
     * @return 结果
     */
    public int insertPrintTemplate(PrintTemplate printTemplate);

    /**
     * 修改打印模板
     * 
     * @param printTemplate 打印模板
     * @return 结果
     */
    public int updatePrintTemplate(PrintTemplate printTemplate);


    /**
     * 修改打印模板
     *
     * @param printTemplate 打印模板
     * @return 结果
     */
    public int updatePrintTemplateWithoutNullCheck(PrintTemplate printTemplate);


    /**
     * 删除打印模板
     * 
     * @param id 打印模板主键
     * @return 结果
     */
    public int deletePrintTemplateById(Long id);

    /**
     * 批量删除打印模板
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePrintTemplateByIds(Long[] ids);
}

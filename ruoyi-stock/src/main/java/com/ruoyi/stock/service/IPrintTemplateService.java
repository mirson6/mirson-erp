package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.PrintTemplate;

/**
 * 打印模板Service接口
 * 
 * @author ruoyi
 * @date 2024-09-21
 */
public interface IPrintTemplateService 
{
    /**
     * 查询打印模板
     * 
     * @param id 打印模板主键
     * @return 打印模板
     */
    public PrintTemplate selectPrintTemplateById(Long id);

    PrintTemplate selectPrintTemplateByType(String templateType);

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
     * 更新表单状态
     * @param  printTemplate 打印模板
     * @param opt
     * @return
     */
    public int updateFormStatus(PrintTemplate printTemplate, String opt);

    /**
     * 修改打印模板
     *
     * @param printTemplate 打印模板
     * @return 结果
     */
    public int updatePrintTemplateWithoutNullCheck(PrintTemplate printTemplate);

    /**
     * 批量删除打印模板
     * 
     * @param ids 需要删除的打印模板主键集合
     * @return 结果
     */
    public int deletePrintTemplateByIds(Long[] ids);

    /**
     * 删除打印模板信息
     * 
     * @param id 打印模板主键
     * @return 结果
     */
    public int deletePrintTemplateById(Long id);
}

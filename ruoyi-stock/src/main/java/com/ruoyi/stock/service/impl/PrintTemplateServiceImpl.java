package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.PrintTemplateMapper;
import com.ruoyi.stock.domain.PrintTemplate;
import com.ruoyi.stock.service.IPrintTemplateService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 打印模板Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-09-21
 */
@Service
public class PrintTemplateServiceImpl implements IPrintTemplateService 
{
    private static final Logger log = LoggerFactory.getLogger(PrintTemplateServiceImpl.class);

    @Autowired
    private PrintTemplateMapper printTemplateMapper;

    /**
     * 查询打印模板
     * 
     * @param id 打印模板主键
     * @return 打印模板
     */
    @Override
    public PrintTemplate selectPrintTemplateById(Long id)
    {
        return printTemplateMapper.selectPrintTemplateById(id);
    }


    /**
     * 根据模板类型查询打印模板
     *
     * @param id 打印模板主键
     * @return 打印模板
     */
    @Override
    public PrintTemplate selectPrintTemplateByType(String templateType)
    {
        return printTemplateMapper.selectPrintTemplateByType(templateType);
    }

    /**
     * 查询打印模板列表
     * 
     * @param printTemplate 打印模板
     * @return 打印模板
     */
    @Override
    public List<PrintTemplate> selectPrintTemplateList(PrintTemplate printTemplate)
    {
        return printTemplateMapper.selectPrintTemplateList(printTemplate);
    }

    /**
     * 新增打印模板
     * 
     * @param printTemplate 打印模板
     * @return 结果
     */
    @Override
    public int insertPrintTemplate(PrintTemplate printTemplate)
    {
        return printTemplateMapper.insertPrintTemplate(printTemplate);
    }

    /**
     * 修改打印模板
     * 
     * @param printTemplate 打印模板
     * @return 结果
     */
    @Override
    public int updatePrintTemplate(PrintTemplate printTemplate)
    {
        return printTemplateMapper.updatePrintTemplate(printTemplate);
    }

    /**
     * 更新表单状态
     * @param  printTemplate 打印模板
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(PrintTemplate printTemplate, String opt){
        PrintTemplate updatePrintTemplate = new PrintTemplate();
        updatePrintTemplate.setId(printTemplate.getId());
        updatePrintTemplate.setUpdateBy(printTemplate.getUpdateBy());
        updatePrintTemplate.setUpdateTime(printTemplate.getUpdateTime());
        return printTemplateMapper.updatePrintTemplate(updatePrintTemplate);
    }

    /**
     * 修改打印模板
     *
     * @param printTemplate 打印模板
     * @return 结果
     */
    @Override
    public int updatePrintTemplateWithoutNullCheck(PrintTemplate printTemplate)
    {
        return printTemplateMapper.updatePrintTemplateWithoutNullCheck(printTemplate);
    }


    /**
     * 批量删除打印模板
     * 
     * @param ids 需要删除的打印模板主键
     * @return 结果
     */
    @Override
    public int deletePrintTemplateByIds(Long[] ids)
    {
        return printTemplateMapper.deletePrintTemplateByIds(ids);
    }

    /**
     * 删除打印模板信息
     * 
     * @param id 打印模板主键
     * @return 结果
     */
    @Override
    public int deletePrintTemplateById(Long id)
    {
        return printTemplateMapper.deletePrintTemplateById(id);
    }
}

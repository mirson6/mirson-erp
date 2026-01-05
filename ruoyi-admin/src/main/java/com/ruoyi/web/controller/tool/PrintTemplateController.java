package com.ruoyi.web.controller.tool;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.print.PrintTemplateConvert;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.domain.PrintTemplate;
import com.ruoyi.stock.service.IPrintTemplateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 打印模板Controller
 * 
 * @author ruoyi
 * @date 2024-09-21
 */
@Api("打印模板")
@RestController
@RequestMapping("/stock/printTemplate")
public class PrintTemplateController extends BaseController
{
    @Autowired
    private IPrintTemplateService printTemplateService;

    /**
     * 查询打印模板列表
     */
    @ApiOperation("获取打印模板列表")
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:query')")
    @GetMapping("/list")
    public TableDataInfo list(PrintTemplate printTemplate)
    {
        startPage();
        List<PrintTemplate> list = printTemplateService.selectPrintTemplateList(printTemplate);
        return getDataTable(list);
    }

    /**
     * 导出打印模板列表
     */
    @ApiOperation("导出打印模板列表")
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:export')")
    @Log(title = "导出打印模板", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PrintTemplate printTemplate)
    {
        List<PrintTemplate> list = printTemplateService.selectPrintTemplateList(printTemplate);
        ExcelUtil<PrintTemplate> util = new ExcelUtil<PrintTemplate>(PrintTemplate.class);
        util.exportExcel(response, list, "打印模板数据");
    }

    /**
     * 获取打印模板详细信息
     */
    @ApiOperation("获取打印模板详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(printTemplateService.selectPrintTemplateById(id));
    }

    /**
     * 获取打印模板详细信息
     */
    @ApiOperation("根据模板类型获取打印模板详细信息")
    @ApiImplicitParam(name = "templateType", value = "模板类型", required = true, dataType = "string", paramType = "path", dataTypeClass = String.class)
    @GetMapping(value = "/findByType/{templateType}")
    public AjaxResult findByType(@PathVariable("templateType") String templateType)
    {
        PrintTemplateConvert printTemplateConvert = null;
        PrintTemplate printTemplate = printTemplateService.selectPrintTemplateByType(templateType);
        if(null != printTemplate) {
            printTemplateConvert = new PrintTemplateConvert();
            printTemplateConvert.setTitle(printTemplate.getTemplateName());
            printTemplateConvert.setType(printTemplate.getTemplateType());
            printTemplateConvert.setHeight(printTemplate.getTemplateHeight());
            printTemplateConvert.setWidth(printTemplate.getTemplateWidth());
            printTemplateConvert.setPageHeight(printTemplate.getTemplatePaperHeight());
            printTemplateConvert.setPageWidth(printTemplate.getTemplatePaperWidth());
            printTemplateConvert.setTempItems(JSON.parseArray(printTemplate.getTemplateContent()));
        }

        return AjaxResult.success(printTemplateConvert);
    }

    /**
     * 新增打印模板
     */
    @ApiOperation("新增打印模板")
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:add')")
    @Log(title = "新增打印模板", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PrintTemplate printTemplate)
    {
        printTemplate.setCreator(getUsername());
        printTemplate.setModifier(getUsername());
        printTemplate.setCreationTime(DateUtils.getNowDate());
        printTemplate.setModificationTime(DateUtils.getNowDate());
        printTemplateService.insertPrintTemplate(printTemplate);
        return AjaxResult.success(printTemplate.getId());
    }

    /**
     * 修改打印模板
     */
    @ApiOperation("修改打印模板")
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:edit')")
    @Log(title = "修改打印模板", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PrintTemplate printTemplate)
    {
        printTemplate.setModifier(getUsername());
        printTemplate.setModificationTime(DateUtils.getNowDate());
        return toAjax(printTemplateService.updatePrintTemplateWithoutNullCheck(printTemplate));
    }

    /**
     * 删除打印模板
     */
    @ApiOperation("删除打印模板")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:remove')")
    @Log(title = "删除打印模板", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(printTemplateService.deletePrintTemplateByIds(ids));
    }

    /**
     * 审批打印模板
     */
    @ApiOperation("审批打印模板")
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:audit')")
    @Log(title = "审批打印模板", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PrintTemplate printTemplate, @RequestParam String opt)
    {
        printTemplate.setModifier(getUsername());
        printTemplate.setModificationTime(DateUtils.getNowDate());
        return toAjax(printTemplateService.updateFormStatus(printTemplate, opt));
    }

    /**
     * 提交打印模板
     */
    @ApiOperation("提交打印模板")
    @PreAuthorize("@ss.hasPermi('stock:printTemplate:edit')")
    @Log(title = "提交打印模板", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PrintTemplate printTemplate, @RequestParam String opt)
    {
        printTemplate.setModifier(getUsername());
        printTemplate.setModificationTime(DateUtils.getNowDate());
        if(printTemplate.getId() == null) {
            printTemplate.setCreator(getUsername());
            printTemplate.setCreationTime(DateUtils.getNowDate());
            printTemplateService.insertPrintTemplate(printTemplate);
            return AjaxResult.success(printTemplate.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
            }else {
                return toAjax(printTemplateService.updateFormStatus(printTemplate, opt));
            }
            return toAjax(printTemplateService.updatePrintTemplateWithoutNullCheck(printTemplate));
        }
    }

}

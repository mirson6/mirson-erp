package com.ruoyi.web.controller.basic;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.ruoyi.stock.domain.CommonUnitConversion;
import com.ruoyi.stock.service.ICommonUnitConversionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 常用单位转换Controller
 * 
 * @author ruoyi
 * @date 2024-03-22
 */
@Api("常用单位转换")
@RestController
@RequestMapping("/stock/commonUnitConversion")
public class CommonUnitConversionController extends BaseController
{
    @Autowired
    private ICommonUnitConversionService commonUnitConversionService;

    /**
     * 查询常用单位转换列表
     */
    @ApiOperation("获取常用单位转换列表")
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:query')")
    @GetMapping("/list")
    public TableDataInfo list(CommonUnitConversion commonUnitConversion)
    {
        startPage();
        List<CommonUnitConversion> list = commonUnitConversionService.selectCommonUnitConversionList(commonUnitConversion);
        return getDataTable(list);
    }

    /**
     * 导出常用单位转换列表
     */
    @ApiOperation("导出常用单位转换列表")
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:export')")
    @Log(title = "导出常用单位转换", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CommonUnitConversion commonUnitConversion)
    {
        List<CommonUnitConversion> list = commonUnitConversionService.selectCommonUnitConversionList(commonUnitConversion);
        ExcelUtil<CommonUnitConversion> util = new ExcelUtil<CommonUnitConversion>(CommonUnitConversion.class);
        util.exportExcel(response, list, "常用单位转换数据");
    }

    /**
     * 获取常用单位转换详细信息
     */
    @ApiOperation("获取常用单位转换详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(commonUnitConversionService.selectCommonUnitConversionById(id));
    }

    /**
     * 新增常用单位转换
     */
    @ApiOperation("新增常用单位转换")
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:add')")
    @Log(title = "新增常用单位转换", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CommonUnitConversion commonUnitConversion)
    {
        commonUnitConversion.setCreator(getUsername());
        commonUnitConversion.setModifier(getUsername());
        commonUnitConversion.setCreationTime(DateUtils.getNowDate());
        commonUnitConversion.setModificationTime(DateUtils.getNowDate());
        commonUnitConversionService.insertCommonUnitConversion(commonUnitConversion);
        return AjaxResult.success(commonUnitConversion.getId());
    }

    /**
     * 修改常用单位转换
     */
    @ApiOperation("修改常用单位转换")
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:edit')")
    @Log(title = "修改常用单位转换", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CommonUnitConversion commonUnitConversion)
    {
        commonUnitConversion.setModifier(getUsername());
        commonUnitConversion.setModificationTime(DateUtils.getNowDate());
        return toAjax(commonUnitConversionService.updateCommonUnitConversionWithoutNullCheck(commonUnitConversion));
    }

    /**
     * 删除常用单位转换
     */
    @ApiOperation("删除常用单位转换")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:remove')")
    @Log(title = "删除常用单位转换", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(commonUnitConversionService.deleteCommonUnitConversionByIds(ids));
    }

    /**
     * 审批常用单位转换
     */
    @ApiOperation("审批常用单位转换")
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:audit')")
    @Log(title = "审批常用单位转换", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody CommonUnitConversion commonUnitConversion, @RequestParam String opt)
    {
        commonUnitConversion.setModifier(getUsername());
        commonUnitConversion.setModificationTime(DateUtils.getNowDate());
        commonUnitConversion.setApprover(getUsername());
        commonUnitConversion.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            commonUnitConversion.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            commonUnitConversion.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(commonUnitConversionService.updateFormStatus(commonUnitConversion, opt));
    }

    /**
     * 提交常用单位转换
     */
    @ApiOperation("提交常用单位转换")
    @PreAuthorize("@ss.hasPermi('stock:commonUnitConversion:edit')")
    @Log(title = "提交常用单位转换", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody CommonUnitConversion commonUnitConversion, @RequestParam String opt)
    {
        commonUnitConversion.setModifier(getUsername());
        commonUnitConversion.setModificationTime(DateUtils.getNowDate());
        if(commonUnitConversion.getId() == null) {
            commonUnitConversion.setCreator(getUsername());
            commonUnitConversion.setCreationTime(DateUtils.getNowDate());
            commonUnitConversion.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(commonUnitConversionService.insertCommonUnitConversion(commonUnitConversion));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                commonUnitConversion.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                commonUnitConversion.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(commonUnitConversionService.updateFormStatus(commonUnitConversion, opt));
            }
            return toAjax(commonUnitConversionService.updateCommonUnitConversionWithoutNullCheck(commonUnitConversion));
        }
    }

}

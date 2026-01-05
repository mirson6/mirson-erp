package com.ruoyi.web.controller.system;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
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

import com.ruoyi.stock.domain.WarehouseConfiguration;
import com.ruoyi.stock.service.IWarehouseConfigurationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 仓库配置Controller
 * 
 * @author ruoyi
 * @date 2024-04-28
 */
@Api("仓库配置")
@RestController
@RequestMapping("/stock/warehouseConfiguration")
public class WarehouseConfigurationController extends BaseController
{
    @Autowired
    private IWarehouseConfigurationService warehouseConfigurationService;

    /**
     * 查询仓库配置列表
     */
    @ApiOperation("获取仓库配置列表")
//    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:query')")
    @GetMapping("/list")
    public TableDataInfo list(WarehouseConfiguration warehouseConfiguration)
    {
        startPage();
        List<WarehouseConfiguration> list = warehouseConfigurationService.selectWarehouseConfigurationList(warehouseConfiguration);
        return getDataTable(list);
    }

    /**
     * 导出仓库配置列表
     */
    @ApiOperation("导出仓库配置列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:export')")
    @Log(title = "导出仓库配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WarehouseConfiguration warehouseConfiguration)
    {
        List<WarehouseConfiguration> list = warehouseConfigurationService.selectWarehouseConfigurationList(warehouseConfiguration);
        ExcelUtil<WarehouseConfiguration> util = new ExcelUtil<WarehouseConfiguration>(WarehouseConfiguration.class);
        util.exportExcel(response, list, "仓库配置数据");
    }

    /**
     * 获取仓库配置详细信息
     */
    @ApiOperation("获取仓库配置详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(warehouseConfigurationService.selectWarehouseConfigurationById(id));
    }

    /**
     * 新增仓库配置
     */
    @ApiOperation("新增仓库配置")
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:add')")
    @Log(title = "新增仓库配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WarehouseConfiguration warehouseConfiguration)
    {
        warehouseConfiguration.setCreator(getUsername());
        warehouseConfiguration.setModifier(getUsername());
        warehouseConfiguration.setCreationTime(DateUtils.getNowDate());
        warehouseConfiguration.setModificationTime(DateUtils.getNowDate());
        warehouseConfigurationService.insertWarehouseConfiguration(warehouseConfiguration);
        return AjaxResult.success(warehouseConfiguration.getId());
    }

    /**
     * 修改仓库配置
     */
    @ApiOperation("修改仓库配置")
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:edit')")
    @Log(title = "修改仓库配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WarehouseConfiguration warehouseConfiguration)
    {
        warehouseConfiguration.setModifier(getUsername());
        warehouseConfiguration.setModificationTime(DateUtils.getNowDate());
        return toAjax(warehouseConfigurationService.updateWarehouseConfigurationWithoutNullCheck(warehouseConfiguration));
    }

    /**
     * 删除仓库配置
     */
    @ApiOperation("删除仓库配置")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:remove')")
    @Log(title = "删除仓库配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(warehouseConfigurationService.deleteWarehouseConfigurationByIds(ids));
    }

    /**
     * 审批仓库配置
     */
    @ApiOperation("审批仓库配置")
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:audit')")
    @Log(title = "审批仓库配置", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody WarehouseConfiguration warehouseConfiguration, @RequestParam String opt)
    {
        warehouseConfiguration.setModifier(getUsername());
        warehouseConfiguration.setModificationTime(DateUtils.getNowDate());
        warehouseConfiguration.setApprover(getUsername());
        warehouseConfiguration.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            warehouseConfiguration.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            warehouseConfiguration.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(warehouseConfigurationService.updateFormStatus(warehouseConfiguration, opt));
    }

    /**
     * 提交仓库配置
     */
    @ApiOperation("提交仓库配置")
    @PreAuthorize("@ss.hasPermi('stock:warehouseConfiguration:edit')")
    @Log(title = "提交仓库配置", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody WarehouseConfiguration warehouseConfiguration, @RequestParam String opt)
    {
        warehouseConfiguration.setModifier(getUsername());
        warehouseConfiguration.setModificationTime(DateUtils.getNowDate());
        if(warehouseConfiguration.getId() == null) {
            warehouseConfiguration.setCreator(getUsername());
            warehouseConfiguration.setCreationTime(DateUtils.getNowDate());
            warehouseConfiguration.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            warehouseConfigurationService.insertWarehouseConfiguration(warehouseConfiguration);
            return AjaxResult.success(warehouseConfiguration.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                warehouseConfiguration.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                warehouseConfiguration.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(warehouseConfigurationService.updateFormStatus(warehouseConfiguration, opt));
            }
            return toAjax(warehouseConfigurationService.updateWarehouseConfigurationWithoutNullCheck(warehouseConfiguration));
        }
    }

}

package com.ruoyi.web.controller.productionWork;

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

import com.ruoyi.stock.domain.HourlyUnitPrice;
import com.ruoyi.stock.service.IHourlyUnitPriceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 计时单价Controller
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
@Api("计时单价")
@RestController
@RequestMapping("/stock/hourlyUnitPrice")
public class HourlyUnitPriceController extends BaseController
{
    @Autowired
    private IHourlyUnitPriceService hourlyUnitPriceService;

    /**
     * 查询计时单价列表
     */
    @ApiOperation("获取计时单价列表")
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:query')")
    @GetMapping("/list")
    public TableDataInfo list(HourlyUnitPrice hourlyUnitPrice)
    {
        startPage();
        List<HourlyUnitPrice> list = hourlyUnitPriceService.selectHourlyUnitPriceList(hourlyUnitPrice);
        return getDataTable(list);
    }

    /**
     * 导出计时单价列表
     */
    @ApiOperation("导出计时单价列表")
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:export')")
    @Log(title = "导出计时单价", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HourlyUnitPrice hourlyUnitPrice)
    {
        List<HourlyUnitPrice> list = hourlyUnitPriceService.selectHourlyUnitPriceList(hourlyUnitPrice);
        ExcelUtil<HourlyUnitPrice> util = new ExcelUtil<HourlyUnitPrice>(HourlyUnitPrice.class);
        util.exportExcel(response, list, "计时单价数据");
    }

    /**
     * 获取计时单价详细信息
     */
    @ApiOperation("获取计时单价详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(hourlyUnitPriceService.selectHourlyUnitPriceById(id));
    }

    /**
     * 新增计时单价
     */
    @ApiOperation("新增计时单价")
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:add')")
    @Log(title = "新增计时单价", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HourlyUnitPrice hourlyUnitPrice)
    {
        hourlyUnitPrice.setCreator(getUsername());
        hourlyUnitPrice.setModifier(getUsername());
        hourlyUnitPrice.setCreationTime(DateUtils.getNowDate());
        hourlyUnitPrice.setModificationTime(DateUtils.getNowDate());
        hourlyUnitPriceService.insertHourlyUnitPrice(hourlyUnitPrice);
        return AjaxResult.success(hourlyUnitPrice.getId());
    }

    /**
     * 修改计时单价
     */
    @ApiOperation("修改计时单价")
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:edit')")
    @Log(title = "修改计时单价", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HourlyUnitPrice hourlyUnitPrice)
    {
        hourlyUnitPrice.setModifier(getUsername());
        hourlyUnitPrice.setModificationTime(DateUtils.getNowDate());
        return toAjax(hourlyUnitPriceService.updateHourlyUnitPriceWithoutNullCheck(hourlyUnitPrice));
    }

    /**
     * 删除计时单价
     */
    @ApiOperation("删除计时单价")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:remove')")
    @Log(title = "删除计时单价", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hourlyUnitPriceService.deleteHourlyUnitPriceByIds(ids));
    }

    /**
     * 审批计时单价
     */
    @ApiOperation("审批计时单价")
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:audit')")
    @Log(title = "审批计时单价", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody HourlyUnitPrice hourlyUnitPrice, @RequestParam String opt)
    {
        hourlyUnitPrice.setModifier(getUsername());
        hourlyUnitPrice.setModificationTime(DateUtils.getNowDate());
        hourlyUnitPrice.setApprover(getUsername());
        hourlyUnitPrice.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            hourlyUnitPrice.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            hourlyUnitPrice.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(hourlyUnitPriceService.updateFormStatus(hourlyUnitPrice, opt));
    }

    /**
     * 提交计时单价
     */
    @ApiOperation("提交计时单价")
    @PreAuthorize("@ss.hasPermi('stock:hourlyUnitPrice:edit')")
    @Log(title = "提交计时单价", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody HourlyUnitPrice hourlyUnitPrice, @RequestParam String opt)
    {
        hourlyUnitPrice.setModifier(getUsername());
        hourlyUnitPrice.setModificationTime(DateUtils.getNowDate());
        if(hourlyUnitPrice.getId() == null) {
            hourlyUnitPrice.setCreator(getUsername());
            hourlyUnitPrice.setCreationTime(DateUtils.getNowDate());
            hourlyUnitPrice.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(hourlyUnitPriceService.insertHourlyUnitPrice(hourlyUnitPrice));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                hourlyUnitPrice.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                hourlyUnitPrice.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(hourlyUnitPriceService.updateFormStatus(hourlyUnitPrice, opt));
            }
            return toAjax(hourlyUnitPriceService.updateHourlyUnitPriceWithoutNullCheck(hourlyUnitPrice));
        }
    }

}

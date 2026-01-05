package com.ruoyi.web.controller.productionWork;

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

import com.ruoyi.stock.domain.ReportworkTimeWageDetails;
import com.ruoyi.stock.service.IReportworkTimeWageDetailsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 计时报工明细Controller
 * 
 * @author mirson
 * @date 2025-03-16
 */
@Api("计时报工明细")
@RestController
@RequestMapping("/stock/reportworkTimeWageDetails")
public class ReportworkTimeWageDetailsController extends BaseController
{
    @Autowired
    private IReportworkTimeWageDetailsService reportworkTimeWageDetailsService;

    /**
     * 查询计时报工明细列表
     */
    @ApiOperation("获取计时报工明细列表")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:query')")
    @GetMapping("/list")
    public TableDataInfo list(ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        startPage();
        List<ReportworkTimeWageDetails> list = reportworkTimeWageDetailsService.selectReportworkTimeWageDetailsList(reportworkTimeWageDetails);
        return getDataTable(list);
    }

    /**
     * 导出计时报工明细列表
     */
    @ApiOperation("导出计时报工明细列表")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:export')")
    @Log(title = "导出计时报工明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        List<ReportworkTimeWageDetails> list = reportworkTimeWageDetailsService.selectReportworkTimeWageDetailsList(reportworkTimeWageDetails);
        ExcelUtil<ReportworkTimeWageDetails> util = new ExcelUtil<ReportworkTimeWageDetails>(ReportworkTimeWageDetails.class);
        util.exportExcel(response, list, "计时报工明细数据");
    }

    /**
     * 获取计时报工明细详细信息
     */
    @ApiOperation("获取计时报工明细详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(reportworkTimeWageDetailsService.selectReportworkTimeWageDetailsById(id));
    }

    /**
     * 新增计时报工明细
     */
    @ApiOperation("新增计时报工明细")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:add')")
    @Log(title = "新增计时报工明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        reportworkTimeWageDetails.setCreator(getUsername());
        reportworkTimeWageDetails.setModifier(getUsername());
        reportworkTimeWageDetails.setCreationDate(DateUtils.getNowDate());
        reportworkTimeWageDetails.setModificationDate(DateUtils.getNowDate());
        reportworkTimeWageDetailsService.insertReportworkTimeWageDetails(reportworkTimeWageDetails);
        return AjaxResult.success(reportworkTimeWageDetails.getId());
    }

    /**
     * 修改计时报工明细
     */
    @ApiOperation("修改计时报工明细")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:edit')")
    @Log(title = "修改计时报工明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        reportworkTimeWageDetails.setModifier(getUsername());
        reportworkTimeWageDetails.setModificationDate(DateUtils.getNowDate());
        return toAjax(reportworkTimeWageDetailsService.updateReportworkTimeWageDetailsWithoutNullCheck(reportworkTimeWageDetails));
    }

    /**
     * 删除计时报工明细
     */
    @ApiOperation("删除计时报工明细")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:remove')")
    @Log(title = "删除计时报工明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(reportworkTimeWageDetailsService.deleteReportworkTimeWageDetailsByIds(ids));
    }


    /**
     * 提交计时报工明细
     */
    @ApiOperation("提交计时报工明细")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWageDetails:edit')")
    @Log(title = "提交计时报工明细", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ReportworkTimeWageDetails reportworkTimeWageDetails, @RequestParam String opt)
    {
        reportworkTimeWageDetails.setModifier(getUsername());
        reportworkTimeWageDetails.setModificationDate(DateUtils.getNowDate());
        if(reportworkTimeWageDetails.getId() == null) {
            reportworkTimeWageDetails.setCreator(getUsername());
            reportworkTimeWageDetails.setCreationDate(DateUtils.getNowDate());
            reportworkTimeWageDetailsService.insertReportworkTimeWageDetails(reportworkTimeWageDetails);
            return AjaxResult.success(reportworkTimeWageDetails.getId());
        }else {
            return toAjax(reportworkTimeWageDetailsService.updateReportworkTimeWageDetailsWithoutNullCheck(reportworkTimeWageDetails));
        }
    }

}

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

import com.ruoyi.stock.domain.ExchangeRateTable;
import com.ruoyi.stock.service.IExchangeRateTableService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 汇率Controller
 * 
 * @author ruoyi
 * @date 2024-03-21
 */
@Api("汇率")
@RestController
@RequestMapping("/stock/exchangeRate")
public class ExchangeRateTableController extends BaseController
{
    @Autowired
    private IExchangeRateTableService exchangeRateTableService;

    /**
     * 查询汇率列表
     */
    @ApiOperation("获取汇率列表")
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:query')")
    @GetMapping("/list")
    public TableDataInfo list(ExchangeRateTable exchangeRateTable)
    {
        startPage();
        List<ExchangeRateTable> list = exchangeRateTableService.selectExchangeRateTableList(exchangeRateTable);
        return getDataTable(list);
    }

    /**
     * 导出汇率列表
     */
    @ApiOperation("导出汇率列表")
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:export')")
    @Log(title = "导出汇率", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ExchangeRateTable exchangeRateTable)
    {
        List<ExchangeRateTable> list = exchangeRateTableService.selectExchangeRateTableList(exchangeRateTable);
        ExcelUtil<ExchangeRateTable> util = new ExcelUtil<ExchangeRateTable>(ExchangeRateTable.class);
        util.exportExcel(response, list, "汇率数据");
    }

    /**
     * 获取汇率详细信息
     */
    @ApiOperation("获取汇率详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(exchangeRateTableService.selectExchangeRateTableById(id));
    }

    /**
     * 新增汇率
     */
    @ApiOperation("新增汇率")
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:add')")
    @Log(title = "新增汇率", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ExchangeRateTable exchangeRateTable)
    {
        exchangeRateTable.setCreator(getUsername());
        exchangeRateTable.setModifier(getUsername());
        exchangeRateTable.setCreationTime(DateUtils.getNowDate());
        exchangeRateTable.setModificationTime(DateUtils.getNowDate());
        return toAjax(exchangeRateTableService.insertExchangeRateTable(exchangeRateTable));
    }

    /**
     * 修改汇率
     */
    @ApiOperation("修改汇率")
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:edit')")
    @Log(title = "修改汇率", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ExchangeRateTable exchangeRateTable)
    {
        exchangeRateTable.setModifier(getUsername());
        exchangeRateTable.setModificationTime(DateUtils.getNowDate());
        return toAjax(exchangeRateTableService.updateExchangeRateTableWithoutNullCheck(exchangeRateTable));
    }

    /**
     * 删除汇率
     */
    @ApiOperation("删除汇率")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:remove')")
    @Log(title = "删除汇率", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(exchangeRateTableService.deleteExchangeRateTableByIds(ids));
    }

    /**
     * 审批汇率
     */
    @ApiOperation("审批汇率")
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:audit')")
    @Log(title = "审批汇率", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ExchangeRateTable exchangeRateTable, @RequestParam String opt)
    {
        exchangeRateTable.setModifier(getUsername());
        exchangeRateTable.setModificationTime(DateUtils.getNowDate());
        exchangeRateTable.setApprover(getUsername());
        exchangeRateTable.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            exchangeRateTable.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            exchangeRateTable.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(exchangeRateTableService.updateFormStatus(exchangeRateTable, opt));
    }

    /**
     * 提交汇率
     */
    @ApiOperation("提交汇率")
    @PreAuthorize("@ss.hasPermi('stock:exchangeRate:edit')")
    @Log(title = "提交汇率", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ExchangeRateTable exchangeRateTable, @RequestParam String opt)
    {
        exchangeRateTable.setModifier(getUsername());
        exchangeRateTable.setModificationTime(DateUtils.getNowDate());
        if(exchangeRateTable.getId() == null) {
            exchangeRateTable.setCreator(getUsername());
            exchangeRateTable.setCreationTime(DateUtils.getNowDate());
            exchangeRateTable.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(exchangeRateTableService.insertExchangeRateTable(exchangeRateTable));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                exchangeRateTable.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                exchangeRateTable.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(exchangeRateTableService.updateFormStatus(exchangeRateTable, opt));
            }
            return toAjax(exchangeRateTableService.updateExchangeRateTableWithoutNullCheck(exchangeRateTable));
        }
    }

}

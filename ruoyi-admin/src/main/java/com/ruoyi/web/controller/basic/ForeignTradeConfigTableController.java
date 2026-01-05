package com.ruoyi.web.controller.basic;

import java.util.List;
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

import com.ruoyi.stock.domain.ForeignTradeConfigTable;
import com.ruoyi.stock.service.IForeignTradeConfigTableService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 洋行配置Controller
 * 
 * @author ruoyi
 * @date 2024-01-16
 */
@Api("洋行配置")
@RestController
@RequestMapping("/stock/foreignTradeConfigTable")
public class ForeignTradeConfigTableController extends BaseController
{
    @Autowired
    private IForeignTradeConfigTableService foreignTradeConfigTableService;

    /**
     * 查询洋行配置列表
     */
    @ApiOperation("获取洋行配置列表")
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:query')")
    @GetMapping("/list")
    public TableDataInfo list(ForeignTradeConfigTable foreignTradeConfigTable)
    {

        startPage();
        List<ForeignTradeConfigTable> list = foreignTradeConfigTableService.selectForeignTradeConfigTableList(foreignTradeConfigTable);
        return getDataTable(list);
    }

    /**
     * 导出洋行配置列表
     */
    @ApiOperation("导出洋行配置列表")
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:export')")
    @Log(title = "导出洋行配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ForeignTradeConfigTable foreignTradeConfigTable)
    {
        List<ForeignTradeConfigTable> list = foreignTradeConfigTableService.selectForeignTradeConfigTableList(foreignTradeConfigTable);
        ExcelUtil<ForeignTradeConfigTable> util = new ExcelUtil<ForeignTradeConfigTable>(ForeignTradeConfigTable.class);
        util.exportExcel(response, list, "洋行配置数据");
    }

    /**
     * 获取洋行配置详细信息
     */
    @ApiOperation("获取洋行配置详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(foreignTradeConfigTableService.selectForeignTradeConfigTableById(id));
    }

    /**
     * 新增洋行配置
     */
    @ApiOperation("新增洋行配置")
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:add')")
    @Log(title = "新增洋行配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ForeignTradeConfigTable foreignTradeConfigTable)
    {
        foreignTradeConfigTable.setCreator(getUsername());
        foreignTradeConfigTable.setModifier(getUsername());
        foreignTradeConfigTable.setCreationDate(DateUtils.getNowDate());
        foreignTradeConfigTable.setModificationDate(DateUtils.getNowDate());
        return toAjax(foreignTradeConfigTableService.insertForeignTradeConfigTable(foreignTradeConfigTable));
    }

    /**
     * 修改洋行配置
     */
    @ApiOperation("修改洋行配置")
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:edit')")
    @Log(title = "修改洋行配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ForeignTradeConfigTable foreignTradeConfigTable)
    {
        foreignTradeConfigTable.setModifier(getUsername());
        foreignTradeConfigTable.setModificationDate(DateUtils.getNowDate());
        return toAjax(foreignTradeConfigTableService.updateForeignTradeConfigTable(foreignTradeConfigTable));
    }

    /**
     * 删除洋行配置
     */
    @ApiOperation("删除洋行配置")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:remove')")
    @Log(title = "删除洋行配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(foreignTradeConfigTableService.deleteForeignTradeConfigTableByIds(ids));
    }

    /**
     * 审批洋行配置
     */
    @ApiOperation("审批洋行配置")
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:audit')")
    @Log(title = "审批洋行配置", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ForeignTradeConfigTable foreignTradeConfigTable, @RequestParam String opt)
    {
        foreignTradeConfigTable.setModifier(getUsername());
        foreignTradeConfigTable.setModificationDate(DateUtils.getNowDate());
//        if("Y".equalsIgnoreCase(opt)) {
//            foreignTradeConfigTable.set(Constants.BILL_STATUS_APPROVED);
//        }else {
//            foreignTradeConfigTable.setBillStatus(Constants.BILL_STATUS_INIT);
//        }
        return toAjax(foreignTradeConfigTableService.updateForeignTradeConfigTable(foreignTradeConfigTable));
    }

    /**
     * 提交洋行配置
     */
    @ApiOperation("提交洋行配置")
    @PreAuthorize("@ss.hasPermi('stock:foreignTradeConfigTable:edit')")
    @Log(title = "提交洋行配置", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ForeignTradeConfigTable foreignTradeConfigTable, @RequestParam String opt)
    {
        foreignTradeConfigTable.setModifier(getUsername());
        foreignTradeConfigTable.setModificationDate(DateUtils.getNowDate());
        if(foreignTradeConfigTable.getId() == null) {
            foreignTradeConfigTable.setCreator(getUsername());
            foreignTradeConfigTable.setCreationDate(DateUtils.getNowDate());
            foreignTradeConfigTable.setBillStatus(Constants.BILL_STATUS_INIT);
            return toAjax(foreignTradeConfigTableService.insertForeignTradeConfigTable(foreignTradeConfigTable));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                foreignTradeConfigTable.setBillStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                foreignTradeConfigTable.setBillStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(foreignTradeConfigTableService.updateForeignTradeConfigTable(foreignTradeConfigTable));
        }
    }

}

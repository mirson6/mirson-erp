package com.ruoyi.web.controller.warehouse;

import java.io.IOException;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.ImportWarehouseInboundDetail;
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
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.domain.WarehouseInbound;
import com.ruoyi.stock.service.IWarehouseInboundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 入库Controller
 * 
 * @author ruoyi
 * @date 2024-04-18
 */
@Api("入库")
@RestController
@RequestMapping("/stock/warehouseInbound")
public class WarehouseInboundController extends BaseController
{
    @Autowired
    private IWarehouseInboundService warehouseInboundService;

    /**
     * 查询入库列表
     */
    @ApiOperation("获取入库列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:query')")
    @GetMapping("/list")
    public TableDataInfo list(WarehouseInbound warehouseInbound)
    {
        startPage();
        List<WarehouseInbound> list = warehouseInboundService.selectWarehouseInboundList(warehouseInbound);
        return getDataTable(list);
    }

    /**
     * 导出入库列表
     */
    @ApiOperation("导出入库列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:export')")
    @Log(title = "导出入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WarehouseInbound warehouseInbound)
    {
        List<WarehouseInbound> list = warehouseInboundService.selectWarehouseInboundList(warehouseInbound);
        ExcelUtil<WarehouseInbound> util = new ExcelUtil<WarehouseInbound>(WarehouseInbound.class);
        util.exportExcel(response, list, "入库数据");
    }

    /**
     * 获取入库详细信息
     */
    @ApiOperation("获取入库详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(warehouseInboundService.selectWarehouseInboundById(id, source));
    }

    /**
     * 新增入库
     */
    @ApiOperation("新增入库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:add')")
    @Log(title = "新增入库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WarehouseInbound warehouseInbound)
    {
        warehouseInbound.setCreator(getUsername());
        warehouseInbound.setModifier(getUsername());
        warehouseInbound.setCreationTime(DateUtils.getNowDate());
        warehouseInbound.setModificationTime(DateUtils.getNowDate());
        warehouseInbound.setInboundPerson(getUsername());
        warehouseInbound.setInboundDate(DateUtils.getNowDate());
        warehouseInboundService.insertWarehouseInbound(warehouseInbound);
        return AjaxResult.success(warehouseInbound.getId());
    }

    /**
     * 修改入库
     */
    @ApiOperation("修改入库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:edit')")
    @Log(title = "修改入库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WarehouseInbound warehouseInbound)
    {
        warehouseInbound.setModifier(getUsername());
        warehouseInbound.setModificationTime(DateUtils.getNowDate());
        return toAjax(warehouseInboundService.updateWarehouseInboundWithoutNullCheck(warehouseInbound));
    }

    /**
     * 删除入库
     */
    @ApiOperation("删除入库")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:remove')")
    @Log(title = "删除入库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(warehouseInboundService.deleteWarehouseInboundByIds(ids));
    }

    /**
     * 审批入库
     */
    @ApiOperation("审批入库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:audit')")
    @Log(title = "审批入库", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody WarehouseInbound warehouseInbound, @RequestParam String opt)
    {
        warehouseInbound.setModifier(getUsername());
        warehouseInbound.setModificationTime(DateUtils.getNowDate());
        warehouseInbound.setApprover(getUsername());
        warehouseInbound.setApprovalDate(DateUtils.getNowDate());
        return toAjax(warehouseInboundService.approve(warehouseInbound, opt));
    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportWarehouseInboundDetail> util = new ExcelUtil<ImportWarehouseInboundDetail>(ImportWarehouseInboundDetail.class);
        util.importTemplateExcel(response, "入库明细数据");
    }

    /**
     * 提交入库
     */
    @ApiOperation("提交入库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseInbound:edit')")
    @Log(title = "提交入库", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody WarehouseInbound warehouseInbound, @RequestParam String opt)
    {
        warehouseInboundService.submit(warehouseInbound, opt, getUsername());
        return AjaxResult.success(warehouseInbound.getId());
    }

}

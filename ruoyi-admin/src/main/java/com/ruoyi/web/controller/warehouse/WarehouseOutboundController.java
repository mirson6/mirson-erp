package com.ruoyi.web.controller.warehouse;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.service.IPurchaseTaskService;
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

import com.ruoyi.stock.domain.WarehouseOutbound;
import com.ruoyi.stock.service.IWarehouseOutboundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出库Controller
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
@Api("出库")
@RestController
@RequestMapping("/stock/warehouseOutbound")
public class WarehouseOutboundController extends BaseController
{
    @Autowired
    private IWarehouseOutboundService warehouseOutboundService;

    @Autowired
    private IPurchaseTaskService purchaseTaskService;

    /**
     * 查询出库列表
     */
    @ApiOperation("获取出库列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:query')")
    @GetMapping("/list")
    public TableDataInfo list(WarehouseOutbound warehouseOutbound)
    {
        startPage();
        List<WarehouseOutbound> list = warehouseOutboundService.selectWarehouseOutboundList(warehouseOutbound);
        return getDataTable(list);
    }


    /**
     * 导出出库列表
     */
    @ApiOperation("导出出库列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:export')")
    @Log(title = "导出出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WarehouseOutbound warehouseOutbound)
    {
        List<WarehouseOutbound> list = warehouseOutboundService.selectWarehouseOutboundList(warehouseOutbound);
        ExcelUtil<WarehouseOutbound> util = new ExcelUtil<WarehouseOutbound>(WarehouseOutbound.class);
        util.exportExcel(response, list, "出库数据");
    }

    /**
     * 获取出库详细信息
     */
    @ApiOperation("获取出库详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:query')")
    @RequestMapping(value = "/get/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id, @RequestParam("ids") Long[] ids)
    {
        WarehouseOutbound warehouseOutbound = null;
        if("purchaseTask".equals(source)) {
            // 采购任务单生成出库单
            warehouseOutbound = purchaseTaskService.convertWarehouseOutbound(ids, getUsername());
        }else if("outbound".equals(source) || "outboundBack".equals(source)) {
            // 物料发货单和退货单打印
            warehouseOutbound = warehouseOutboundService.selectWarehouseOutboundById(id, source);
        }else {
            warehouseOutbound = warehouseOutboundService.selectWarehouseOutboundById(id);
        }
        // 填补仓库信息
        warehouseOutboundService.fillWarehouseInfos(warehouseOutbound);
        return AjaxResult.success(warehouseOutbound);

    }



    /**
     * 新增出库
     */
    @ApiOperation("新增出库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:add')")
    @Log(title = "新增出库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WarehouseOutbound warehouseOutbound)
    {
        warehouseOutbound.setCreator(getUsername());
        warehouseOutbound.setModifier(getUsername());
        warehouseOutbound.setCreationTime(DateUtils.getNowDate());
        warehouseOutbound.setModificationTime(DateUtils.getNowDate());
        warehouseOutboundService.insertWarehouseOutbound(warehouseOutbound);
        return AjaxResult.success(warehouseOutbound.getId());
    }

    /**
     * 修改出库
     */
    @ApiOperation("修改出库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:edit')")
    @Log(title = "修改出库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WarehouseOutbound warehouseOutbound)
    {
        warehouseOutbound.setModifier(getUsername());
        warehouseOutbound.setModificationTime(DateUtils.getNowDate());
        return toAjax(warehouseOutboundService.updateWarehouseOutboundWithoutNullCheck(warehouseOutbound));
    }

    /**
     * 删除出库
     */
    @ApiOperation("删除出库")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:remove')")
    @Log(title = "删除出库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(warehouseOutboundService.deleteWarehouseOutboundByIds(ids));
    }

    /**
     * 审批出库
     */
    @ApiOperation("审批出库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:audit')")
    @Log(title = "审批出库", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody WarehouseOutbound warehouseOutbound, @RequestParam String opt)
    {
        warehouseOutbound.setModifier(getUsername());
        warehouseOutbound.setModificationTime(DateUtils.getNowDate());
        warehouseOutbound.setApprover(getUsername());
        warehouseOutbound.setApprovalDate(DateUtils.getNowDate());
        return toAjax(warehouseOutboundService.approve(warehouseOutbound, opt));
    }

    /**
     * 提交出库
     */
    @ApiOperation("提交出库")
    @PreAuthorize("@ss.hasPermi('stock:warehouseOutbound:edit')")
    @Log(title = "提交出库", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody WarehouseOutbound warehouseOutbound, @RequestParam String opt)
    {
        warehouseOutbound.setModifier(getUsername());
        warehouseOutbound.setModificationTime(DateUtils.getNowDate());
        if(warehouseOutbound.getId() == null) {
            warehouseOutbound.setCreator(getUsername());
            warehouseOutbound.setCreationTime(DateUtils.getNowDate());
            warehouseOutbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(warehouseOutboundService.insertWarehouseOutbound(warehouseOutbound));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                warehouseOutbound.setFormStatus((Constants.BILL_STATUS_SUBMIT));
            }else {
                warehouseOutbound.setFormStatus((Constants.BILL_STATUS_INIT));
                return toAjax(warehouseOutboundService.updateFormStatus(warehouseOutbound, opt));
            }
            return toAjax(warehouseOutboundService.updateWarehouseOutboundWithoutNullCheck(warehouseOutbound));
        }
    }

}

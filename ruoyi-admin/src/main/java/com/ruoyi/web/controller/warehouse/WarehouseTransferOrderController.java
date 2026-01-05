package com.ruoyi.web.controller.warehouse;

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

import com.ruoyi.stock.domain.WarehouseTransferOrder;
import com.ruoyi.stock.service.IWarehouseTransferOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 调拨单Controller
 * 
 * @author ruoyi
 * @date 2024-06-09
 */
@Api("调拨单")
@RestController
@RequestMapping("/stock/warehouseTransferOrder")
public class WarehouseTransferOrderController extends BaseController
{
    @Autowired
    private IWarehouseTransferOrderService warehouseTransferOrderService;

    /**
     * 查询调拨单列表
     */
    @ApiOperation("获取调拨单列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:query')")
    @GetMapping("/list")
    public TableDataInfo list(WarehouseTransferOrder warehouseTransferOrder)
    {
        startPage();
        List<WarehouseTransferOrder> list = warehouseTransferOrderService.selectWarehouseTransferOrderList(warehouseTransferOrder);
        return getDataTable(list);
    }

    /**
     * 导出调拨单列表
     */
    @ApiOperation("导出调拨单列表")
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:export')")
    @Log(title = "导出调拨单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, WarehouseTransferOrder warehouseTransferOrder)
    {
        List<WarehouseTransferOrder> list = warehouseTransferOrderService.selectWarehouseTransferOrderList(warehouseTransferOrder);
        ExcelUtil<WarehouseTransferOrder> util = new ExcelUtil<WarehouseTransferOrder>(WarehouseTransferOrder.class);
        util.exportExcel(response, list, "调拨单数据");
    }

    /**
     * 获取调拨单详细信息
     */
    @ApiOperation("获取调拨单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(warehouseTransferOrderService.selectWarehouseTransferOrderById(id));
    }

    /**
     * 新增调拨单
     */
    @ApiOperation("新增调拨单")
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:add')")
    @Log(title = "新增调拨单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody WarehouseTransferOrder warehouseTransferOrder)
    {
        warehouseTransferOrder.setCreator(getUsername());
        warehouseTransferOrder.setModifier(getUsername());
        warehouseTransferOrder.setCreationTime(DateUtils.getNowDate());
        warehouseTransferOrder.setModificationTime(DateUtils.getNowDate());
        warehouseTransferOrderService.insertWarehouseTransferOrder(warehouseTransferOrder);
        return AjaxResult.success(warehouseTransferOrder.getId());
    }

    /**
     * 修改调拨单
     */
    @ApiOperation("修改调拨单")
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:edit')")
    @Log(title = "修改调拨单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody WarehouseTransferOrder warehouseTransferOrder)
    {
        warehouseTransferOrder.setModifier(getUsername());
        warehouseTransferOrder.setModificationTime(DateUtils.getNowDate());
        return toAjax(warehouseTransferOrderService.updateWarehouseTransferOrderWithoutNullCheck(warehouseTransferOrder));
    }

    /**
     * 删除调拨单
     */
    @ApiOperation("删除调拨单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:remove')")
    @Log(title = "删除调拨单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(warehouseTransferOrderService.deleteWarehouseTransferOrderByIds(ids));
    }

    /**
     * 审批调拨单
     */
    @ApiOperation("审批调拨单")
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:audit')")
    @Log(title = "审批调拨单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody WarehouseTransferOrder warehouseTransferOrder, @RequestParam String opt)
    {
        warehouseTransferOrder.setModifier(getUsername());
        warehouseTransferOrder.setModificationTime(DateUtils.getNowDate());
        warehouseTransferOrder.setApprover(getUsername());
        warehouseTransferOrder.setApprovalDate(DateUtils.getNowDate());
        return toAjax(warehouseTransferOrderService.approve(warehouseTransferOrder, opt));
    }

    /**
     * 提交调拨单
     */
    @ApiOperation("提交调拨单")
    @PreAuthorize("@ss.hasPermi('stock:warehouseTransferOrder:edit')")
    @Log(title = "提交调拨单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody WarehouseTransferOrder warehouseTransferOrder, @RequestParam String opt)
    {
        warehouseTransferOrder.setModifier(getUsername());
        warehouseTransferOrder.setModificationTime(DateUtils.getNowDate());
        if(warehouseTransferOrder.getId() == null) {
            warehouseTransferOrder.setCreator(getUsername());
            warehouseTransferOrder.setCreationTime(DateUtils.getNowDate());
            warehouseTransferOrder.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            warehouseTransferOrderService.insertWarehouseTransferOrder(warehouseTransferOrder);
            return AjaxResult.success(warehouseTransferOrder.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                warehouseTransferOrder.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                warehouseTransferOrder.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(warehouseTransferOrderService.updateFormStatus(warehouseTransferOrder, opt));
            }
            return toAjax(warehouseTransferOrderService.updateWarehouseTransferOrderWithoutNullCheck(warehouseTransferOrder));
        }
    }

}

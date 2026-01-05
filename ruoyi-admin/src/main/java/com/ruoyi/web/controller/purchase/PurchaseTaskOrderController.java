package com.ruoyi.web.controller.purchase;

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

import com.ruoyi.stock.domain.PurchaseTaskOrder;
import com.ruoyi.stock.service.IPurchaseTaskOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购任务下单Controller
 * 
 * @author ruoyi
 * @date 2024-05-27
 */
@Api("采购任务下单")
@RestController
@RequestMapping("/stock/purchaseTaskOrder")
public class PurchaseTaskOrderController extends BaseController
{
    @Autowired
    private IPurchaseTaskOrderService purchaseTaskOrderService;

    /**
     * 查询采购任务下单列表
     */
    @ApiOperation("获取采购任务下单列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:query')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseTaskOrder purchaseTaskOrder)
    {
        startPage();
        List<PurchaseTaskOrder> list = purchaseTaskOrderService.selectPurchaseTaskOrderList(purchaseTaskOrder);
        return getDataTable(list);
    }

    /**
     * 导出采购任务下单列表
     */
    @ApiOperation("导出采购任务下单列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:export')")
    @Log(title = "导出采购任务下单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseTaskOrder purchaseTaskOrder)
    {
        List<PurchaseTaskOrder> list = purchaseTaskOrderService.selectPurchaseTaskOrderList(purchaseTaskOrder);
        ExcelUtil<PurchaseTaskOrder> util = new ExcelUtil<PurchaseTaskOrder>(PurchaseTaskOrder.class);
        util.exportExcel(response, list, "采购任务下单数据");
    }

    /**
     * 获取采购任务下单详细信息
     */
    @ApiOperation("获取采购任务下单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(purchaseTaskOrderService.selectPurchaseTaskOrderById(id));
    }

    /**
     * 新增采购任务下单
     */
    @ApiOperation("新增采购任务下单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:add')")
    @Log(title = "新增采购任务下单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseTaskOrder purchaseTaskOrder)
    {
        purchaseTaskOrder.setCreator(getUsername());
        purchaseTaskOrder.setModifier(getUsername());
        purchaseTaskOrder.setCreationTime(DateUtils.getNowDate());
        purchaseTaskOrder.setModificationTime(DateUtils.getNowDate());
        purchaseTaskOrderService.insertPurchaseTaskOrder(purchaseTaskOrder);
        return AjaxResult.success(purchaseTaskOrder.getId());
    }

    /**
     * 修改采购任务下单
     */
    @ApiOperation("修改采购任务下单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:edit')")
    @Log(title = "修改采购任务下单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseTaskOrder purchaseTaskOrder)
    {
        purchaseTaskOrder.setModifier(getUsername());
        purchaseTaskOrder.setModificationTime(DateUtils.getNowDate());
        return toAjax(purchaseTaskOrderService.updatePurchaseTaskOrderWithoutNullCheck(purchaseTaskOrder));
    }

    /**
     * 删除采购任务下单
     */
    @ApiOperation("删除采购任务下单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:remove')")
    @Log(title = "删除采购任务下单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(purchaseTaskOrderService.deletePurchaseTaskOrderByIds(ids));
    }


    /**
     * 合并采购任务下单
     */
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:add')")
    @PostMapping(value = "/mergePurchaseTaskOrder")
    @Log(title = "合并采购任务下单", businessType = BusinessType.UPDATE)
    public AjaxResult mergePurchaseTaskOrder(@RequestParam("purchaseTaskIds") Long[] purchaseTaskIds, @RequestParam("purchaseTaskOrderIds") Long[] purchaseTaskOrderIds)
    {
        return toAjax(purchaseTaskOrderService.mergePurchaseTaskOrder(purchaseTaskIds, purchaseTaskOrderIds, getUsername()));
    }

    /**
     * 审批采购任务下单
     */
    @ApiOperation("审批采购任务下单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:audit')")
    @Log(title = "审批采购任务下单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PurchaseTaskOrder purchaseTaskOrder, @RequestParam String opt)
    {
        purchaseTaskOrder.setModifier(getUsername());
        purchaseTaskOrder.setModificationTime(DateUtils.getNowDate());
        purchaseTaskOrder.setApprover(getUsername());
        purchaseTaskOrder.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            purchaseTaskOrder.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            purchaseTaskOrder.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(purchaseTaskOrderService.updateFormStatus(purchaseTaskOrder, opt));
    }



    /**
     * 提交采购任务下单
     */
    @ApiOperation("提交采购任务下单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTaskOrder:edit')")
    @Log(title = "提交采购任务下单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PurchaseTaskOrder purchaseTaskOrder, @RequestParam String opt)
    {
        purchaseTaskOrder.setModifier(getUsername());
        purchaseTaskOrder.setModificationTime(DateUtils.getNowDate());
        if(purchaseTaskOrder.getId() == null) {
            purchaseTaskOrder.setCreator(getUsername());
            purchaseTaskOrder.setCreationTime(DateUtils.getNowDate());
            purchaseTaskOrder.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            purchaseTaskOrderService.insertPurchaseTaskOrder(purchaseTaskOrder);
            return AjaxResult.success(purchaseTaskOrder.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                purchaseTaskOrder.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                purchaseTaskOrder.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(purchaseTaskOrderService.updateFormStatus(purchaseTaskOrder, opt));
            }
            return toAjax(purchaseTaskOrderService.updatePurchaseTaskOrderWithoutNullCheck(purchaseTaskOrder));
        }
    }

}

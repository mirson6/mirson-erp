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

import com.ruoyi.stock.domain.PurchaseTask;
import com.ruoyi.stock.service.IPurchaseTaskService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购任务Controller
 * 
 * @author ruoyi
 * @date 2024-05-25
 */
@Api("采购任务")
@RestController
@RequestMapping("/stock/purchaseTask")
public class PurchaseTaskController extends BaseController
{
    @Autowired
    private IPurchaseTaskService purchaseTaskService;

    /**
     * 查询采购任务列表
     */
    @ApiOperation("获取采购任务列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:query')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseTask purchaseTask)
    {
        startPage();
        List<PurchaseTask> list = purchaseTaskService.selectPurchaseTaskList(purchaseTask);
        return getDataTable(list);
    }


    /**
     * 生成采购任务下单数据
     */
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:add')")
    @PostMapping(value = "/generatePurchaseTaskOrder")
    public AjaxResult generatePurchaseTaskOrder(@RequestParam Long[] ids)
    {
        return AjaxResult.success(purchaseTaskService.generatePurchaseTaskOrder(ids, getUsername()));
    }

    /**
     * 完成采购任务下单数据
     */
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:complete')")
    @PostMapping(value = "/completePurchaseTaskOrder")
    public AjaxResult completePurchaseTaskOrder(@RequestParam Long[] ids)
    {
        return AjaxResult.success(purchaseTaskService.completePurchaseTaskOrder(ids, getUsername()));
    }



    /**
     * 导出采购任务列表
     */
    @ApiOperation("导出采购任务列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:export')")
    @Log(title = "导出采购任务", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseTask purchaseTask)
    {
        List<PurchaseTask> list = purchaseTaskService.selectPurchaseTaskList(purchaseTask);
        ExcelUtil<PurchaseTask> util = new ExcelUtil<PurchaseTask>(PurchaseTask.class);
        util.exportExcel(response, list, "采购任务数据");
    }

    /**
     * 获取采购任务详细信息
     */
    @ApiOperation("获取采购任务详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(purchaseTaskService.selectPurchaseTaskById(id));
    }

    /**
     * 新增采购任务
     */
    @ApiOperation("新增采购任务")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:add')")
    @Log(title = "新增采购任务", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseTask purchaseTask)
    {
        purchaseTask.setCreator(getUsername());
        purchaseTask.setModifier(getUsername());
        purchaseTask.setCreationTime(DateUtils.getNowDate());
        purchaseTask.setModificationTime(DateUtils.getNowDate());
        purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_INIT);
        purchaseTaskService.insertPurchaseTask(purchaseTask);
        return AjaxResult.success(purchaseTask.getId());
    }

    /**
     * 修改采购任务
     */
    @ApiOperation("修改采购任务")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:edit')")
    @Log(title = "修改采购任务", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseTask purchaseTask)
    {
        purchaseTask.setModifier(getUsername());
        purchaseTask.setModificationTime(DateUtils.getNowDate());
        return toAjax(purchaseTaskService.updatePurchaseTaskWithoutNullCheck(purchaseTask));
    }

    /**
     * 删除采购任务
     */
    @ApiOperation("删除采购任务")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:remove')")
    @Log(title = "删除采购任务", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(purchaseTaskService.deletePurchaseTaskByIds(ids));
    }

    /**
     * 审批采购任务
     */
    @ApiOperation("审批采购任务")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:audit')")
    @Log(title = "审批采购任务", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PurchaseTask purchaseTask, @RequestParam String opt)
    {
        purchaseTask.setModifier(getUsername());
        purchaseTask.setModificationTime(DateUtils.getNowDate());
        purchaseTask.setApprover(getUsername());
        purchaseTask.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            purchaseTask.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            purchaseTask.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(purchaseTaskService.updateFormStatus(purchaseTask, opt));
    }

    /**
     * 提交采购任务
     */
    @ApiOperation("提交采购任务")
    @PreAuthorize("@ss.hasPermi('stock:purchaseTask:edit')")
    @Log(title = "提交采购任务", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PurchaseTask purchaseTask, @RequestParam String opt)
    {
        purchaseTask.setModifier(getUsername());
        purchaseTask.setModificationTime(DateUtils.getNowDate());
        if(purchaseTask.getId() == null) {
            purchaseTask.setCreator(getUsername());
            purchaseTask.setCreationTime(DateUtils.getNowDate());
            purchaseTask.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            purchaseTaskService.insertPurchaseTask(purchaseTask);
            return AjaxResult.success(purchaseTask.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                purchaseTask.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                purchaseTask.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(purchaseTaskService.updateFormStatus(purchaseTask, opt));
            }
            return toAjax(purchaseTaskService.updatePurchaseTaskWithoutNullCheck(purchaseTask));
        }
    }

}

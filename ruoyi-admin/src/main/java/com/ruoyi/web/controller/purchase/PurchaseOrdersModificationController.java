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

import com.ruoyi.stock.domain.PurchaseOrdersModification;
import com.ruoyi.stock.service.IPurchaseOrdersModificationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购订单变更Controller
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
@Api("采购订单变更")
@RestController
@RequestMapping("/stock/purchaseOrdersModification")
public class PurchaseOrdersModificationController extends BaseController
{
    @Autowired
    private IPurchaseOrdersModificationService purchaseOrdersModificationService;

    /**
     * 查询采购订单变更列表
     */
    @ApiOperation("获取采购订单变更列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:query')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrdersModification purchaseOrdersModification)
    {
        startPage();
        List<PurchaseOrdersModification> list = purchaseOrdersModificationService.selectPurchaseOrdersModificationList(purchaseOrdersModification);
        return getDataTable(list);
    }

    /**
     * 导出采购订单变更列表
     */
    @ApiOperation("导出采购订单变更列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:export')")
    @Log(title = "导出采购订单变更", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrdersModification purchaseOrdersModification)
    {
        List<PurchaseOrdersModification> list = purchaseOrdersModificationService.selectPurchaseOrdersModificationList(purchaseOrdersModification);
        ExcelUtil<PurchaseOrdersModification> util = new ExcelUtil<PurchaseOrdersModification>(PurchaseOrdersModification.class);
        util.exportExcel(response, list, "采购订单变更数据");
    }

    /**
     * 获取采购订单变更详细信息
     */
    @ApiOperation("获取采购订单变更详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(purchaseOrdersModificationService.selectPurchaseOrdersModificationById(id));
    }

    /**
     * 新增采购订单变更
     */
    @ApiOperation("新增采购订单变更")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:add')")
    @Log(title = "新增采购订单变更", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrdersModification purchaseOrdersModification)
    {
        purchaseOrdersModification.setCreator(getUsername());
        purchaseOrdersModification.setModifier(getUsername());
        purchaseOrdersModification.setCreationTime(DateUtils.getNowDate());
        purchaseOrdersModification.setModificationTime(DateUtils.getNowDate());
        purchaseOrdersModificationService.insertPurchaseOrdersModification(purchaseOrdersModification);
        return AjaxResult.success(purchaseOrdersModification.getId());
    }

    /**
     * 修改采购订单变更
     */
    @ApiOperation("修改采购订单变更")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:edit')")
    @Log(title = "修改采购订单变更", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrdersModification purchaseOrdersModification)
    {
        purchaseOrdersModification.setModifier(getUsername());
        purchaseOrdersModification.setModificationTime(DateUtils.getNowDate());
        return toAjax(purchaseOrdersModificationService.updatePurchaseOrdersModificationWithoutNullCheck(purchaseOrdersModification));
    }

    /**
     * 删除采购订单变更
     */
    @ApiOperation("删除采购订单变更")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:remove')")
    @Log(title = "删除采购订单变更", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(purchaseOrdersModificationService.deletePurchaseOrdersModificationByIds(ids));
    }

    /**
     * 审批采购订单变更
     */
    @ApiOperation("审批采购订单变更")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:audit')")
    @Log(title = "审批采购订单变更", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PurchaseOrdersModification purchaseOrdersModification, @RequestParam String opt)
    {
        purchaseOrdersModification.setModifier(getUsername());
        purchaseOrdersModification.setModificationTime(DateUtils.getNowDate());
        purchaseOrdersModification.setApprover(getUsername());
        purchaseOrdersModification.setApprovalDate(DateUtils.getNowDate());
        return toAjax(purchaseOrdersModificationService.approve(purchaseOrdersModification, opt));
    }

    /**
     * 提交采购订单变更
     */
    @ApiOperation("提交采购订单变更")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrdersModification:edit')")
    @Log(title = "提交采购订单变更", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PurchaseOrdersModification purchaseOrdersModification, @RequestParam String opt)
    {
        purchaseOrdersModification.setModifier(getUsername());
        purchaseOrdersModification.setModificationTime(DateUtils.getNowDate());
        if(purchaseOrdersModification.getId() == null) {
            purchaseOrdersModification.setCreator(getUsername());
            purchaseOrdersModification.setCreationTime(DateUtils.getNowDate());
            purchaseOrdersModification.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            purchaseOrdersModificationService.insertPurchaseOrdersModification(purchaseOrdersModification);
            return AjaxResult.success(purchaseOrdersModification.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                purchaseOrdersModification.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                purchaseOrdersModification.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(purchaseOrdersModificationService.updateFormStatus(purchaseOrdersModification, opt));
            }
            return toAjax(purchaseOrdersModificationService.updatePurchaseOrdersModificationWithoutNullCheck(purchaseOrdersModification));
        }
    }

}

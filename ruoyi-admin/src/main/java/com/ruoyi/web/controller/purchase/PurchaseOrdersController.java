package com.ruoyi.web.controller.purchase;

import java.io.IOException;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.ImportPurchaseOrders;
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
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.domain.PurchaseOrders;
import com.ruoyi.stock.service.IPurchaseOrdersService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购订单Controller
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
@Api("采购订单")
@RestController
@RequestMapping("/stock/purchaseOrders")
public class PurchaseOrdersController extends BaseController
{
    @Autowired
    private IPurchaseOrdersService purchaseOrdersService;

    /**
     * 查询采购订单列表
     */
    @ApiOperation("获取采购订单列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:query')")
    @GetMapping("/list")
    public TableDataInfo list(PurchaseOrders purchaseOrders)
    {
        startPage();
        List<PurchaseOrders> list = purchaseOrdersService.selectPurchaseOrdersList(purchaseOrders);
        return getDataTable(list);
    }

    /**
     * 导出采购订单列表
     */
    @ApiOperation("导出采购订单列表")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:export')")
    @Log(title = "导出采购订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchaseOrders purchaseOrders)
    {
        List<PurchaseOrders> list = purchaseOrdersService.selectPurchaseOrdersList(purchaseOrders);
        ExcelUtil<PurchaseOrders> util = new ExcelUtil<PurchaseOrders>(PurchaseOrders.class);
        util.exportExcel(response, list, "采购订单数据");
    }

    /**
     * 获取采购订单详细信息
     */
    @ApiOperation("获取采购订单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:query')")
    @GetMapping(value = "/get/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id, @RequestParam("ids") Long[] ids)
    {
        if("purchaseTaskOrder".equals(source)){
            // 采购任务下单生成采购单
            return AjaxResult.success(purchaseOrdersService.convertPurchaseOrders(ids, getUsername()));
        }else if("purchasePrint".equals(source) || "purchaseIronPrint".equals(source)){
            // 采购任务下单生成采购单
            return AjaxResult.success(purchaseOrdersService.selectPurchaseOrdersByIdPrint(id, source));
        } else {
            return AjaxResult.success(purchaseOrdersService.selectPurchaseOrdersById(id));
        }
    }

    /**
     * 新增采购订单
     */
    @ApiOperation("新增采购订单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:add')")
    @Log(title = "新增采购订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchaseOrders purchaseOrders)
    {
        purchaseOrders.setCreator(getUsername());
        purchaseOrders.setModifier(getUsername());
        purchaseOrders.setCreationTime(DateUtils.getNowDate());
        purchaseOrders.setModificationTime(DateUtils.getNowDate());
        purchaseOrdersService.insertPurchaseOrders(purchaseOrders);
        return AjaxResult.success(purchaseOrders.getId());
    }

    /**
     * 修改采购订单
     */
    @ApiOperation("修改采购订单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:edit')")
    @Log(title = "修改采购订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchaseOrders purchaseOrders)
    {
        purchaseOrders.setModifier(getUsername());
        purchaseOrders.setModificationTime(DateUtils.getNowDate());
        return toAjax(purchaseOrdersService.updatePurchaseOrdersWithoutNullCheck(purchaseOrders));
    }

    /**
     * 删除采购订单
     */
    @ApiOperation("删除采购订单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:remove')")
    @Log(title = "删除采购订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(purchaseOrdersService.deletePurchaseOrdersByIds(ids));
    }


    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportPurchaseOrders> util = new ExcelUtil<ImportPurchaseOrders>(ImportPurchaseOrders.class);
        util.importTemplateExcel(response, "采购明细数据");
    }

    /**
     * 审批采购订单
     */
    @ApiOperation("审批采购订单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:audit')")
    @Log(title = "审批采购订单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PurchaseOrders purchaseOrders, @RequestParam String opt)
    {
        purchaseOrders.setModifier(getUsername());
        purchaseOrders.setModificationTime(DateUtils.getNowDate());
        purchaseOrders.setApprover(getUsername());
        purchaseOrders.setApprovalDate(DateUtils.getNowDate());
        return toAjax(purchaseOrdersService.approve(purchaseOrders, opt));
    }

    /**
     * 提交采购订单
     */
    @ApiOperation("提交采购订单")
    @PreAuthorize("@ss.hasPermi('stock:purchaseOrders:edit')")
    @Log(title = "提交采购订单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PurchaseOrders purchaseOrders, @RequestParam String opt)
    {
        purchaseOrders.setModifier(getUsername());
        purchaseOrders.setModificationTime(DateUtils.getNowDate());
        if(purchaseOrders.getId() == null) {
            purchaseOrders.setCreator(getUsername());
            purchaseOrders.setCreationTime(DateUtils.getNowDate());
            purchaseOrders.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            purchaseOrdersService.insertPurchaseOrders(purchaseOrders);
            return AjaxResult.success(purchaseOrders.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                purchaseOrders.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                purchaseOrders.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(purchaseOrdersService.updateFormStatus(purchaseOrders, opt));
            }
            return toAjax(purchaseOrdersService.updatePurchaseOrdersWithoutNullCheck(purchaseOrders));
        }
    }

}

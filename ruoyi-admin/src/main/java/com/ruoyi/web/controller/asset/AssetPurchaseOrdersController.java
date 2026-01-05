package com.ruoyi.web.controller.asset;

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

import com.ruoyi.stock.domain.AssetPurchaseOrders;
import com.ruoyi.stock.service.IAssetPurchaseOrdersService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 资产采购订单Controller
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
@Api("资产采购订单")
@RestController
@RequestMapping("/stock/assetPurchaseOrders")
public class AssetPurchaseOrdersController extends BaseController
{
    @Autowired
    private IAssetPurchaseOrdersService assetPurchaseOrdersService;

    /**
     * 查询资产采购订单列表
     */
    @ApiOperation("获取资产采购订单列表")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetPurchaseOrders assetPurchaseOrders)
    {
        startPage();
        List<AssetPurchaseOrders> list = assetPurchaseOrdersService.selectAssetPurchaseOrdersList(assetPurchaseOrders);
        return getDataTable(list);
    }

    /**
     * 导出资产采购订单列表
     */
    @ApiOperation("导出资产采购订单列表")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:export')")
    @Log(title = "导出资产采购订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetPurchaseOrders assetPurchaseOrders)
    {
        List<AssetPurchaseOrders> list = assetPurchaseOrdersService.selectAssetPurchaseOrdersList(assetPurchaseOrders);
        ExcelUtil<AssetPurchaseOrders> util = new ExcelUtil<AssetPurchaseOrders>(AssetPurchaseOrders.class);
        util.exportExcel(response, list, "资产采购订单数据");
    }

    /**
     * 获取资产采购订单详细信息
     */
    @ApiOperation("获取资产采购订单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(assetPurchaseOrdersService.selectAssetPurchaseOrdersById(id));
    }

    /**
     * 新增资产采购订单
     */
    @ApiOperation("新增资产采购订单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:add')")
    @Log(title = "新增资产采购订单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetPurchaseOrders assetPurchaseOrders)
    {
        assetPurchaseOrders.setCreator(getUsername());
        assetPurchaseOrders.setModifier(getUsername());
        assetPurchaseOrders.setCreationTime(DateUtils.getNowDate());
        assetPurchaseOrders.setModificationTime(DateUtils.getNowDate());
        assetPurchaseOrdersService.insertAssetPurchaseOrders(assetPurchaseOrders);
        return AjaxResult.success(assetPurchaseOrders.getId());
    }

    /**
     * 修改资产采购订单
     */
    @ApiOperation("修改资产采购订单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:edit')")
    @Log(title = "修改资产采购订单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetPurchaseOrders assetPurchaseOrders)
    {
        assetPurchaseOrders.setModifier(getUsername());
        assetPurchaseOrders.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetPurchaseOrdersService.updateAssetPurchaseOrdersWithoutNullCheck(assetPurchaseOrders));
    }

    /**
     * 删除资产采购订单
     */
    @ApiOperation("删除资产采购订单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:remove')")
    @Log(title = "删除资产采购订单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetPurchaseOrdersService.deleteAssetPurchaseOrdersByIds(ids));
    }

    /**
     * 审批资产采购订单
     */
    @ApiOperation("审批资产采购订单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:audit')")
    @Log(title = "审批资产采购订单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetPurchaseOrders assetPurchaseOrders, @RequestParam String opt)
    {
        assetPurchaseOrders.setModifier(getUsername());
        assetPurchaseOrders.setModificationTime(DateUtils.getNowDate());
        assetPurchaseOrders.setApprover(getUsername());
        assetPurchaseOrders.setApprovalDate(DateUtils.getNowDate());
        return toAjax(assetPurchaseOrdersService.approve(assetPurchaseOrders, opt));
    }

    /**
     * 提交资产采购订单
     */
    @ApiOperation("提交资产采购订单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchaseOrders:edit')")
    @Log(title = "提交资产采购订单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetPurchaseOrders assetPurchaseOrders, @RequestParam String opt)
    {
        assetPurchaseOrders.setModifier(getUsername());
        assetPurchaseOrders.setModificationTime(DateUtils.getNowDate());
        if(assetPurchaseOrders.getId() == null) {
            assetPurchaseOrders.setCreator(getUsername());
            assetPurchaseOrders.setCreationTime(DateUtils.getNowDate());
            assetPurchaseOrders.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            assetPurchaseOrdersService.insertAssetPurchaseOrders(assetPurchaseOrders);
            return AjaxResult.success(assetPurchaseOrders.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetPurchaseOrders.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetPurchaseOrders.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetPurchaseOrdersService.updateFormStatus(assetPurchaseOrders, opt));
            }
            return toAjax(assetPurchaseOrdersService.updateAssetPurchaseOrdersWithoutNullCheck(assetPurchaseOrders));
        }
    }

}

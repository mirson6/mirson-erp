package com.ruoyi.web.controller.asset;

import java.util.Date;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.PurchasePaymentBill;
import com.ruoyi.stock.domain.PurchasePaymentDeductionDetail;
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

import com.ruoyi.stock.domain.AssetPurchasePaymentBill;
import com.ruoyi.stock.service.IAssetPurchasePaymentBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 资产采购付款单Controller
 * 
 * @author mirson
 * @date 2025-05-10
 */
@Api("资产采购付款单")
@RestController
@RequestMapping("/stock/assetPurchasePaymentBill")
public class AssetPurchasePaymentBillController extends BaseController
{
    @Autowired
    private IAssetPurchasePaymentBillService assetPurchasePaymentBillService;

    /**
     * 查询资产采购付款单列表
     */
    @ApiOperation("获取资产采购付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        startPage();
        List<AssetPurchasePaymentBill> list = assetPurchasePaymentBillService.selectAssetPurchasePaymentBillList(assetPurchasePaymentBill);
        return getDataTable(list);
    }

    /**
     * 导出资产采购付款单列表
     */
    @ApiOperation("导出资产采购付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:export')")
    @Log(title = "导出资产采购付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        List<AssetPurchasePaymentBill> list = assetPurchasePaymentBillService.selectAssetPurchasePaymentBillList(assetPurchasePaymentBill);
        ExcelUtil<AssetPurchasePaymentBill> util = new ExcelUtil<AssetPurchasePaymentBill>(AssetPurchasePaymentBill.class);
        util.exportExcel(response, list, "资产采购付款单数据");
    }

    /**
     * 获取资产采购付款单详细信息
     */
    @ApiOperation("获取资产采购付款单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(assetPurchasePaymentBillService.selectAssetPurchasePaymentBillById(source, id));
    }


    /**
     * 新增资产采购付款单
     */
    @ApiOperation("新增资产采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:add')")
    @Log(title = "新增资产采购付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        assetPurchasePaymentBill.setCreator(getUsername());
        assetPurchasePaymentBill.setModifier(getUsername());
        assetPurchasePaymentBill.setCreationTime(DateUtils.getNowDate());
        assetPurchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        assetPurchasePaymentBillService.insertAssetPurchasePaymentBill(assetPurchasePaymentBill);
        return AjaxResult.success(assetPurchasePaymentBill.getId());
    }

    /**
     * 修改资产采购付款单
     */
    @ApiOperation("修改资产采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:edit')")
    @Log(title = "修改资产采购付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetPurchasePaymentBill assetPurchasePaymentBill)
    {
        assetPurchasePaymentBill.setModifier(getUsername());
        assetPurchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetPurchasePaymentBillService.updateAssetPurchasePaymentBillWithoutNullCheck(assetPurchasePaymentBill));
    }

    /**
     * 删除资产采购付款单
     */
    @ApiOperation("删除资产采购付款单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:remove')")
    @Log(title = "删除资产采购付款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetPurchasePaymentBillService.deleteAssetPurchasePaymentBillByIds(ids));
    }

    /**
     * 审批资产采购付款单
     */
    @ApiOperation("审批资产采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:audit')")
    @Log(title = "审批资产采购付款单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetPurchasePaymentBill assetPurchasePaymentBill, @RequestParam String opt)
    {
        assetPurchasePaymentBill.setModifier(getUsername());
        assetPurchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        assetPurchasePaymentBill.setApprover(getUsername());
        assetPurchasePaymentBill.setApprovalDate(DateUtils.getNowDate());
        return toAjax(assetPurchasePaymentBillService.approve(assetPurchasePaymentBill, opt));

    }

    /**
     * 付款完成
     */
    @ApiOperation("采购付款完成操作")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:audit')")
    @Log(title = "采购付款完成操作", businessType = BusinessType.APPROVE)
    @PostMapping("/paymentCompleted")
    public AjaxResult paymentCompleted(@RequestBody PurchasePaymentBill purchasePaymentBill)
    {
        purchasePaymentBill.setModifier(getUsername());
        purchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        purchasePaymentBill.setPaymentStatus(Constants.PAYMENT_COMPLETE);
        purchasePaymentBill.setPaymentDate(DateUtils.getNowDate());
        return toAjax(assetPurchasePaymentBillService.updatePaymentStatus(purchasePaymentBill));
    }

    /**
     * 提交资产采购付款单
     */
    @ApiOperation("提交资产采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:assetPurchasePaymentBill:edit')")
    @Log(title = "提交资产采购付款单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetPurchasePaymentBill assetPurchasePaymentBill, @RequestParam String opt)
    {
        assetPurchasePaymentBill.setModifier(getUsername());
        assetPurchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        if(assetPurchasePaymentBill.getId() == null) {
            assetPurchasePaymentBill.setCreator(getUsername());
            assetPurchasePaymentBill.setCreationTime(DateUtils.getNowDate());
            assetPurchasePaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            assetPurchasePaymentBillService.insertAssetPurchasePaymentBill(assetPurchasePaymentBill);
            return AjaxResult.success(assetPurchasePaymentBill.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetPurchasePaymentBill.setApplicant(assetPurchasePaymentBill.getCreator());
                assetPurchasePaymentBill.setDocumentDate(new Date());
                assetPurchasePaymentBill.setPaymentStatus(Constants.PAYMENT_INIT);
                assetPurchasePaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetPurchasePaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetPurchasePaymentBillService.updateFormStatus(assetPurchasePaymentBill, opt));
            }
            return toAjax(assetPurchasePaymentBillService.updateAssetPurchasePaymentBillWithoutNullCheck(assetPurchasePaymentBill));
        }
    }

}

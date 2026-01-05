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

import com.ruoyi.stock.domain.AssetPurchasePaymentDetail;
import com.ruoyi.stock.service.IAssetPurchasePaymentDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 资产采购付款明细Controller
 * 
 * @author mirson
 * @date 2025-05-12
 */
@Api("资产采购付款明细")
@RestController
@RequestMapping("/stock/AssetPurchasePaymentBillDetail")
public class AssetPurchasePaymentDetailController extends BaseController
{
    @Autowired
    private IAssetPurchasePaymentDetailService assetPurchasePaymentDetailService;

    /**
     * 查询资产采购付款明细列表
     */
    @ApiOperation("获取资产采购付款明细列表")
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        startPage();
        List<AssetPurchasePaymentDetail> list = assetPurchasePaymentDetailService.selectAssetPurchasePaymentDetailList(assetPurchasePaymentDetail);
        return getDataTable(list);
    }

    /**
     * 导出资产采购付款明细列表
     */
    @ApiOperation("导出资产采购付款明细列表")
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:export')")
    @Log(title = "导出资产采购付款明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        List<AssetPurchasePaymentDetail> list = assetPurchasePaymentDetailService.selectAssetPurchasePaymentDetailList(assetPurchasePaymentDetail);
        ExcelUtil<AssetPurchasePaymentDetail> util = new ExcelUtil<AssetPurchasePaymentDetail>(AssetPurchasePaymentDetail.class);
        util.exportExcel(response, list, "资产采购付款明细数据");
    }

    /**
     * 获取资产采购付款明细详细信息
     */
    @ApiOperation("获取资产采购付款明细详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(assetPurchasePaymentDetailService.selectAssetPurchasePaymentDetailById(id));
    }

    /**
     * 新增资产采购付款明细
     */
    @ApiOperation("新增资产采购付款明细")
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:add')")
    @Log(title = "新增资产采购付款明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        assetPurchasePaymentDetail.setCreator(getUsername());
        assetPurchasePaymentDetail.setModifier(getUsername());
        assetPurchasePaymentDetail.setCreationTime(DateUtils.getNowDate());
        assetPurchasePaymentDetail.setModificationTime(DateUtils.getNowDate());
        assetPurchasePaymentDetailService.insertAssetPurchasePaymentDetail(assetPurchasePaymentDetail);
        return AjaxResult.success(assetPurchasePaymentDetail.getId());
    }

    /**
     * 修改资产采购付款明细
     */
    @ApiOperation("修改资产采购付款明细")
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:edit')")
    @Log(title = "修改资产采购付款明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetPurchasePaymentDetail assetPurchasePaymentDetail)
    {
        assetPurchasePaymentDetail.setModifier(getUsername());
        assetPurchasePaymentDetail.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetPurchasePaymentDetailService.updateAssetPurchasePaymentDetailWithoutNullCheck(assetPurchasePaymentDetail));
    }

    /**
     * 删除资产采购付款明细
     */
    @ApiOperation("删除资产采购付款明细")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:remove')")
    @Log(title = "删除资产采购付款明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetPurchasePaymentDetailService.deleteAssetPurchasePaymentDetailByIds(ids));
    }

    /**
     * 审批资产采购付款明细
     */
    @ApiOperation("审批资产采购付款明细")
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:audit')")
    @Log(title = "审批资产采购付款明细", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetPurchasePaymentDetail assetPurchasePaymentDetail, @RequestParam String opt)
    {
        assetPurchasePaymentDetail.setModifier(getUsername());
        assetPurchasePaymentDetail.setModificationTime(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            assetPurchasePaymentDetail.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            assetPurchasePaymentDetail.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(assetPurchasePaymentDetailService.updateFormStatus(assetPurchasePaymentDetail, opt));
    }

    /**
     * 提交资产采购付款明细
     */
    @ApiOperation("提交资产采购付款明细")
    @PreAuthorize("@ss.hasPermi('stock:AssetPurchasePaymentBillDetail:edit')")
    @Log(title = "提交资产采购付款明细", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetPurchasePaymentDetail assetPurchasePaymentDetail, @RequestParam String opt)
    {
        assetPurchasePaymentDetail.setModifier(getUsername());
        assetPurchasePaymentDetail.setModificationTime(DateUtils.getNowDate());
        if(assetPurchasePaymentDetail.getId() == null) {
            assetPurchasePaymentDetail.setCreator(getUsername());
            assetPurchasePaymentDetail.setCreationTime(DateUtils.getNowDate());
            assetPurchasePaymentDetail.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            assetPurchasePaymentDetailService.insertAssetPurchasePaymentDetail(assetPurchasePaymentDetail);
            return AjaxResult.success(assetPurchasePaymentDetail.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetPurchasePaymentDetail.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetPurchasePaymentDetail.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetPurchasePaymentDetailService.updateFormStatus(assetPurchasePaymentDetail, opt));
            }
            return toAjax(assetPurchasePaymentDetailService.updateAssetPurchasePaymentDetailWithoutNullCheck(assetPurchasePaymentDetail));
        }
    }

}

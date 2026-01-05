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

import com.ruoyi.stock.domain.AssetWarehouseOutbound;
import com.ruoyi.stock.service.IAssetWarehouseOutboundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 资产出库Controller
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
@Api("资产出库")
@RestController
@RequestMapping("/stock/assetWarehouseOutbound")
public class AssetWarehouseOutboundController extends BaseController
{
    @Autowired
    private IAssetWarehouseOutboundService assetWarehouseOutboundService;

    /**
     * 查询资产出库列表
     */
    @ApiOperation("获取资产出库列表")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetWarehouseOutbound assetWarehouseOutbound)
    {
        startPage();
        List<AssetWarehouseOutbound> list = assetWarehouseOutboundService.selectAssetWarehouseOutboundList(assetWarehouseOutbound);
        return getDataTable(list);
    }

    /**
     * 导出资产出库列表
     */
    @ApiOperation("导出资产出库列表")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:export')")
    @Log(title = "导出资产出库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetWarehouseOutbound assetWarehouseOutbound)
    {
        List<AssetWarehouseOutbound> list = assetWarehouseOutboundService.selectAssetWarehouseOutboundList(assetWarehouseOutbound);
        ExcelUtil<AssetWarehouseOutbound> util = new ExcelUtil<AssetWarehouseOutbound>(AssetWarehouseOutbound.class);
        util.exportExcel(response, list, "资产出库数据");
    }

    /**
     * 获取资产出库详细信息
     */
    @ApiOperation("获取资产出库详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(assetWarehouseOutboundService.selectAssetWarehouseOutboundById(id));
    }

    /**
     * 新增资产出库
     */
    @ApiOperation("新增资产出库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:add')")
    @Log(title = "新增资产出库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetWarehouseOutbound assetWarehouseOutbound)
    {
        assetWarehouseOutbound.setCreator(getUsername());
        assetWarehouseOutbound.setModifier(getUsername());
        assetWarehouseOutbound.setCreationTime(DateUtils.getNowDate());
        assetWarehouseOutbound.setModificationTime(DateUtils.getNowDate());
        assetWarehouseOutboundService.insertAssetWarehouseOutbound(assetWarehouseOutbound);
        return AjaxResult.success(assetWarehouseOutbound.getId());
    }

    /**
     * 修改资产出库
     */
    @ApiOperation("修改资产出库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:edit')")
    @Log(title = "修改资产出库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetWarehouseOutbound assetWarehouseOutbound)
    {
        assetWarehouseOutbound.setModifier(getUsername());
        assetWarehouseOutbound.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetWarehouseOutboundService.updateAssetWarehouseOutboundWithoutNullCheck(assetWarehouseOutbound));
    }

    /**
     * 删除资产出库
     */
    @ApiOperation("删除资产出库")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:remove')")
    @Log(title = "删除资产出库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetWarehouseOutboundService.deleteAssetWarehouseOutboundByIds(ids));
    }

    /**
     * 审批资产出库
     */
    @ApiOperation("审批资产出库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:audit')")
    @Log(title = "审批资产出库", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetWarehouseOutbound assetWarehouseOutbound, @RequestParam String opt)
    {
        assetWarehouseOutbound.setModifier(getUsername());
        assetWarehouseOutbound.setModificationTime(DateUtils.getNowDate());
        assetWarehouseOutbound.setApprover(getUsername());
        assetWarehouseOutbound.setApprovalDate(DateUtils.getNowDate());
        return toAjax(assetWarehouseOutboundService.approve(assetWarehouseOutbound, opt));
    }

    /**
     * 提交资产出库
     */
    @ApiOperation("提交资产出库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseOutbound:edit')")
    @Log(title = "提交资产出库", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetWarehouseOutbound assetWarehouseOutbound, @RequestParam String opt)
    {
        assetWarehouseOutbound.setModifier(getUsername());
        assetWarehouseOutbound.setModificationTime(DateUtils.getNowDate());
        if(assetWarehouseOutbound.getId() == null) {
            assetWarehouseOutbound.setCreator(getUsername());
            assetWarehouseOutbound.setCreationTime(DateUtils.getNowDate());
            assetWarehouseOutbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            assetWarehouseOutboundService.insertAssetWarehouseOutbound(assetWarehouseOutbound);
            return AjaxResult.success(assetWarehouseOutbound.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetWarehouseOutbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetWarehouseOutbound.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetWarehouseOutboundService.updateFormStatus(assetWarehouseOutbound, opt));
            }
            return toAjax(assetWarehouseOutboundService.updateAssetWarehouseOutboundWithoutNullCheck(assetWarehouseOutbound));
        }
    }

}

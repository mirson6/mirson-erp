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

import com.ruoyi.stock.domain.AssetWarehouseInbound;
import com.ruoyi.stock.service.IAssetWarehouseInboundService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 资产入库Controller
 * 
 * @author ruoyi
 * @date 2024-06-12
 */
@Api("资产入库")
@RestController
@RequestMapping("/stock/assetWarehouseInbound")
public class AssetWarehouseInboundController extends BaseController
{
    @Autowired
    private IAssetWarehouseInboundService assetWarehouseInboundService;

    /**
     * 查询资产入库列表
     */
    @ApiOperation("获取资产入库列表")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetWarehouseInbound assetWarehouseInbound)
    {
        startPage();
        List<AssetWarehouseInbound> list = assetWarehouseInboundService.selectAssetWarehouseInboundList(assetWarehouseInbound);
        return getDataTable(list);
    }

    /**
     * 导出资产入库列表
     */
    @ApiOperation("导出资产入库列表")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:export')")
    @Log(title = "导出资产入库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetWarehouseInbound assetWarehouseInbound)
    {
        List<AssetWarehouseInbound> list = assetWarehouseInboundService.selectAssetWarehouseInboundList(assetWarehouseInbound);
        ExcelUtil<AssetWarehouseInbound> util = new ExcelUtil<AssetWarehouseInbound>(AssetWarehouseInbound.class);
        util.exportExcel(response, list, "资产入库数据");
    }

    /**
     * 获取资产入库详细信息
     */
    @ApiOperation("获取资产入库详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(assetWarehouseInboundService.selectAssetWarehouseInboundById(id));
    }

    /**
     * 新增资产入库
     */
    @ApiOperation("新增资产入库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:add')")
    @Log(title = "新增资产入库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetWarehouseInbound assetWarehouseInbound)
    {
        assetWarehouseInbound.setCreator(getUsername());
        assetWarehouseInbound.setModifier(getUsername());
        assetWarehouseInbound.setCreationTime(DateUtils.getNowDate());
        assetWarehouseInbound.setModificationTime(DateUtils.getNowDate());
        assetWarehouseInboundService.insertAssetWarehouseInbound(assetWarehouseInbound);
        return AjaxResult.success(assetWarehouseInbound.getId());
    }

    /**
     * 修改资产入库
     */
    @ApiOperation("修改资产入库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:edit')")
    @Log(title = "修改资产入库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetWarehouseInbound assetWarehouseInbound)
    {
        assetWarehouseInbound.setModifier(getUsername());
        assetWarehouseInbound.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetWarehouseInboundService.updateAssetWarehouseInboundWithoutNullCheck(assetWarehouseInbound));
    }

    /**
     * 删除资产入库
     */
    @ApiOperation("删除资产入库")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:remove')")
    @Log(title = "删除资产入库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetWarehouseInboundService.deleteAssetWarehouseInboundByIds(ids));
    }

    /**
     * 审批资产入库
     */
    @ApiOperation("审批资产入库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:audit')")
    @Log(title = "审批资产入库", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetWarehouseInbound assetWarehouseInbound, @RequestParam String opt)
    {
        assetWarehouseInbound.setModifier(getUsername());
        assetWarehouseInbound.setModificationTime(DateUtils.getNowDate());
        assetWarehouseInbound.setApprover(getUsername());
        assetWarehouseInbound.setApprovalDate(DateUtils.getNowDate());
        return toAjax(assetWarehouseInboundService.approve(assetWarehouseInbound, opt));
    }

    /**
     * 提交资产入库
     */
    @ApiOperation("提交资产入库")
    @PreAuthorize("@ss.hasPermi('stock:assetWarehouseInbound:edit')")
    @Log(title = "提交资产入库", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetWarehouseInbound assetWarehouseInbound, @RequestParam String opt)
    {
        assetWarehouseInbound.setModifier(getUsername());
        assetWarehouseInbound.setModificationTime(DateUtils.getNowDate());
        if(assetWarehouseInbound.getId() == null) {
            assetWarehouseInbound.setCreator(getUsername());
            assetWarehouseInbound.setCreationTime(DateUtils.getNowDate());
            assetWarehouseInbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            assetWarehouseInboundService.insertAssetWarehouseInbound(assetWarehouseInbound);
            return AjaxResult.success(assetWarehouseInbound.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetWarehouseInbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetWarehouseInbound.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetWarehouseInboundService.updateFormStatus(assetWarehouseInbound, opt));
            }
            return toAjax(assetWarehouseInboundService.updateAssetWarehouseInboundWithoutNullCheck(assetWarehouseInbound));
        }
    }

}

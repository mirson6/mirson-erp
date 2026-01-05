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

import com.ruoyi.stock.domain.AssetManagement;
import com.ruoyi.stock.service.IAssetManagementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 资产管理Controller
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
@Api("资产管理")
@RestController
@RequestMapping("/stock/assetManagement")
public class AssetManagementController extends BaseController
{
    @Autowired
    private IAssetManagementService assetManagementService;

    /**
     * 查询资产管理列表
     */
    @ApiOperation("获取资产管理列表")
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetManagement assetManagement)
    {
        startPage();
        List<AssetManagement> list = assetManagementService.selectAssetManagementList(assetManagement);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('stock:assetManagement:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = assetManagementService.importData(sheetName, file);
        return AjaxResult.success(message);
    }

    /**
     * 导出资产管理列表
     */
    @ApiOperation("导出资产管理列表")
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:export')")
    @Log(title = "导出资产管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetManagement assetManagement)
    {
        List<AssetManagement> list = assetManagementService.selectAssetManagementList(assetManagement);
        ExcelUtil<AssetManagement> util = new ExcelUtil<AssetManagement>(AssetManagement.class);
        util.exportExcel(response, list, "资产管理数据");
    }

    /**
     * 获取资产管理详细信息
     */
    @ApiOperation("获取资产管理详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(assetManagementService.selectAssetManagementById(id));
    }

    /**
     * 新增资产管理
     */
    @ApiOperation("新增资产管理")
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:add')")
    @Log(title = "新增资产管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetManagement assetManagement)
    {
        assetManagement.setCreator(getUsername());
        assetManagement.setModifier(getUsername());
        assetManagement.setCreationTime(DateUtils.getNowDate());
        assetManagement.setModificationTime(DateUtils.getNowDate());
        assetManagementService.insertAssetManagement(assetManagement);
        return AjaxResult.success(assetManagement.getId());
    }

    /**
     * 修改资产管理
     */
    @ApiOperation("修改资产管理")
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:edit')")
    @Log(title = "修改资产管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetManagement assetManagement)
    {
        assetManagement.setModifier(getUsername());
        assetManagement.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetManagementService.updateAssetManagementWithoutNullCheck(assetManagement));
    }

    /**
     * 删除资产管理
     */
    @ApiOperation("删除资产管理")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:remove')")
    @Log(title = "删除资产管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetManagementService.deleteAssetManagementByIds(ids));
    }

    /**
     * 审批资产管理
     */
    @ApiOperation("审批资产管理")
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:audit')")
    @Log(title = "审批资产管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetManagement assetManagement, @RequestParam String opt)
    {
        assetManagement.setModifier(getUsername());
        assetManagement.setModificationTime(DateUtils.getNowDate());
        assetManagement.setApprover(getUsername());
        assetManagement.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            assetManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            assetManagement.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(assetManagementService.updateFormStatus(assetManagement, opt));
    }

    /**
     * 提交资产管理
     */
    @ApiOperation("提交资产管理")
    @PreAuthorize("@ss.hasPermi('stock:assetManagement:edit')")
    @Log(title = "提交资产管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetManagement assetManagement, @RequestParam String opt)
    {
        assetManagement.setModifier(getUsername());
        assetManagement.setModificationTime(DateUtils.getNowDate());
        if(assetManagement.getId() == null) {
            assetManagement.setCreator(getUsername());
            assetManagement.setCreationTime(DateUtils.getNowDate());
            assetManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(assetManagementService.insertAssetManagement(assetManagement));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetManagement.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetManagementService.updateFormStatus(assetManagement, opt));
            }
            return toAjax(assetManagementService.updateAssetManagementWithoutNullCheck(assetManagement));
        }
    }

}

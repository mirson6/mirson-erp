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

import com.ruoyi.stock.domain.AssetManagementInventory;
import com.ruoyi.stock.service.IAssetManagementInventoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 资产库存Controller
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
@Api("资产库存")
@RestController
@RequestMapping("/stock/assetManagementInventory")
public class AssetManagementInventoryController extends BaseController
{
    @Autowired
    private IAssetManagementInventoryService assetManagementInventoryService;

    /**
     * 查询资产库存列表
     */
    @ApiOperation("获取资产库存列表")
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:query')")
    @GetMapping("/list")
    public TableDataInfo list(AssetManagementInventory assetManagementInventory)
    {
        startPage();
        List<AssetManagementInventory> list = assetManagementInventoryService.selectAssetManagementInventoryList(assetManagementInventory);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = assetManagementInventoryService.importData(sheetName, file);
        return AjaxResult.success(message);
    }

    /**
     * 导出资产库存列表
     */
    @ApiOperation("导出资产库存列表")
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:export')")
    @Log(title = "导出资产库存", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AssetManagementInventory assetManagementInventory)
    {
        List<AssetManagementInventory> list = assetManagementInventoryService.selectAssetManagementInventoryList(assetManagementInventory);
        ExcelUtil<AssetManagementInventory> util = new ExcelUtil<AssetManagementInventory>(AssetManagementInventory.class);
        util.exportExcel(response, list, "资产库存数据");
    }

    /**
     * 获取资产库存详细信息
     */
    @ApiOperation("获取资产库存详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(assetManagementInventoryService.selectAssetManagementInventoryById(id));
    }

    /**
     *  根据资产和仓库获取库存信息
     */
    @ApiOperation("根据资产和仓库获取库存信息")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class),
        @ApiImplicitParam(name = "warehouseCode", value = "仓库代码", required = true, dataType = "string",  dataTypeClass = String.class)
    })
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:query')")
    @GetMapping(value = "/inventory/{id}/{warehouseCode}")
    public AjaxResult getInventoryInfo(@PathVariable("id") Long id, @PathVariable("warehouseCode") String warehouseCode)
    {
        return AjaxResult.success(assetManagementInventoryService.selectAssetManagementInventoryByAsset(id, warehouseCode));
    }

    /**
     * 新增资产库存
     */
    @ApiOperation("新增资产库存")
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:add')")
    @Log(title = "新增资产库存", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AssetManagementInventory assetManagementInventory)
    {
        assetManagementInventory.setCreator(getUsername());
        assetManagementInventory.setModifier(getUsername());
        assetManagementInventory.setCreationTime(DateUtils.getNowDate());
        assetManagementInventory.setModificationTime(DateUtils.getNowDate());
        assetManagementInventoryService.insertAssetManagementInventory(assetManagementInventory);
        return AjaxResult.success(assetManagementInventory.getId());
    }

    /**
     * 修改资产库存
     */
    @ApiOperation("修改资产库存")
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:edit')")
    @Log(title = "修改资产库存", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AssetManagementInventory assetManagementInventory)
    {
        assetManagementInventory.setModifier(getUsername());
        assetManagementInventory.setModificationTime(DateUtils.getNowDate());
        return toAjax(assetManagementInventoryService.updateAssetManagementInventoryWithoutNullCheck(assetManagementInventory));
    }

    /**
     * 删除资产库存
     */
    @ApiOperation("删除资产库存")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:remove')")
    @Log(title = "删除资产库存", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assetManagementInventoryService.deleteAssetManagementInventoryByIds(ids));
    }

    /**
     * 审批资产库存
     */
    @ApiOperation("审批资产库存")
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:audit')")
    @Log(title = "审批资产库存", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody AssetManagementInventory assetManagementInventory, @RequestParam String opt)
    {
        assetManagementInventory.setModifier(getUsername());
        assetManagementInventory.setModificationTime(DateUtils.getNowDate());
        assetManagementInventory.setApprover(getUsername());
        assetManagementInventory.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            assetManagementInventory.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            assetManagementInventory.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(assetManagementInventoryService.updateFormStatus(assetManagementInventory, opt));
    }

    /**
     * 提交资产库存
     */
    @ApiOperation("提交资产库存")
    @PreAuthorize("@ss.hasPermi('stock:assetManagementInventory:edit')")
    @Log(title = "提交资产库存", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody AssetManagementInventory assetManagementInventory, @RequestParam String opt)
    {
        assetManagementInventory.setModifier(getUsername());
        assetManagementInventory.setModificationTime(DateUtils.getNowDate());
        if(assetManagementInventory.getId() == null) {
            assetManagementInventory.setCreator(getUsername());
            assetManagementInventory.setCreationTime(DateUtils.getNowDate());
            assetManagementInventory.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            assetManagementInventoryService.insertAssetManagementInventory(assetManagementInventory);
            return AjaxResult.success(assetManagementInventory.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                assetManagementInventory.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                assetManagementInventory.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(assetManagementInventoryService.updateFormStatus(assetManagementInventory, opt));
            }
            return toAjax(assetManagementInventoryService.updateAssetManagementInventoryWithoutNullCheck(assetManagementInventory));
        }
    }

}

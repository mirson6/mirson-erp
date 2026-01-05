package com.ruoyi.web.controller.warehouse;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.WarehouseOutbound;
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

import com.ruoyi.stock.domain.InventoryManagement;
import com.ruoyi.stock.service.IInventoryManagementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 库存管理Controller
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
@Api("库存管理")
@RestController
@RequestMapping("/stock/inventoryManagement")
public class InventoryManagementController extends BaseController
{
    @Autowired
    private IInventoryManagementService inventoryManagementService;

    /**
     * 查询库存管理列表
     */
    @ApiOperation("获取库存管理列表")
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:query')")
    @GetMapping("/list")
    public TableDataInfo list(InventoryManagement inventoryManagement)
    {
        startPage();
        List<InventoryManagement> list = inventoryManagementService.selectInventoryManagementList(inventoryManagement);
        return getDataTable(list);
    }

    /**
     * 导出库存管理列表
     */
    @ApiOperation("导出库存管理列表")
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:export')")
    @Log(title = "导出库存管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, InventoryManagement inventoryManagement)
    {
        List<InventoryManagement> list = inventoryManagementService.selectInventoryManagementList(inventoryManagement);
        ExcelUtil<InventoryManagement> util = new ExcelUtil<InventoryManagement>(InventoryManagement.class);
        util.exportExcel(response, list, "库存管理数据");
    }


    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = inventoryManagementService.importData(sheetName, file);
        return AjaxResult.success(message);
    }


    /**
     * 获取库存管理详细信息
     */
    @ApiOperation("获取库存管理详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(inventoryManagementService.selectInventoryManagementById(id));
    }

    /**
     * 获取物料与仓库获取库存管理详细信息
     */
    @ApiOperation("获取物料与仓库获取库存管理详细信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "materialId", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class),
            @ApiImplicitParam(name = "inWarehouseCode", value = "入库仓库代码", required = true, dataType = "string",  dataTypeClass = String.class),
            @ApiImplicitParam(name = "outWarehouseCode", value = "出库仓库代码", required = true, dataType = "string", dataTypeClass = String.class)
    })
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:query')")
    @PostMapping(value = "/getInventoryManagementByMaterialWarehouse")
    public AjaxResult getInventoryManagementByMaterialWarehouse(Long materialId, String inWarehouseCode, String outWarehouseCode)
    {
        return AjaxResult.success(inventoryManagementService.selectInventoryManagementByMaterialWarehouse(materialId, inWarehouseCode, outWarehouseCode));
    }


    /**
     * 根据物料ID获取库存信息
     */
    @ApiOperation("根据物料ID获取库存信息")
    @ApiImplicitParam(name = "materialId", value = "物料ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:query')")
    @GetMapping("/getInventoryManagementByMaterialId/{materialId}")
    public AjaxResult getInventoryManagementByMaterialId(@PathVariable("materialId") Long materialId)
    {
        List<InventoryManagement> list = inventoryManagementService.selectInventoryManagementByMaterialId(materialId);
        return AjaxResult.success(list);
    }

    /**
     * 新增库存管理
     */
    @ApiOperation("新增库存管理")
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:add')")
    @Log(title = "新增库存管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody InventoryManagement inventoryManagement)
    {
        inventoryManagement.setCreator(getUsername());
        inventoryManagement.setModifier(getUsername());
        inventoryManagement.setCreationTime(DateUtils.getNowDate());
        inventoryManagement.setModificationTime(DateUtils.getNowDate());
        inventoryManagementService.insertInventoryManagement(inventoryManagement);
        return AjaxResult.success(inventoryManagement.getId());
    }

    /**
     * 修改库存管理
     */
    @ApiOperation("修改库存管理")
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:edit')")
    @Log(title = "修改库存管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody InventoryManagement inventoryManagement)
    {
        inventoryManagement.setModifier(getUsername());
        inventoryManagement.setModificationTime(DateUtils.getNowDate());
        return toAjax(inventoryManagementService.updateInventoryManagementWithoutNullCheck(inventoryManagement));
    }

    /**
     * 删除库存管理
     */
    @ApiOperation("删除库存管理")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:remove')")
    @Log(title = "删除库存管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(inventoryManagementService.deleteInventoryManagementByIds(ids));
    }

    /**
     * 审批库存管理
     */
    @ApiOperation("审批库存管理")
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:audit')")
    @Log(title = "审批库存管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody InventoryManagement inventoryManagement, @RequestParam String opt)
    {
        inventoryManagement.setModifier(getUsername());
        inventoryManagement.setModificationTime(DateUtils.getNowDate());
        inventoryManagement.setApprover(getUsername());
        inventoryManagement.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            inventoryManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            inventoryManagement.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(inventoryManagementService.updateFormStatus(inventoryManagement, opt));
    }

    /**
     * 提交库存管理
     */
    @ApiOperation("提交库存管理")
    @PreAuthorize("@ss.hasPermi('stock:inventoryManagement:edit')")
    @Log(title = "提交库存管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody InventoryManagement inventoryManagement, @RequestParam String opt)
    {
        inventoryManagement.setModifier(getUsername());
        inventoryManagement.setModificationTime(DateUtils.getNowDate());
        if(inventoryManagement.getId() == null) {
            inventoryManagement.setCreator(getUsername());
            inventoryManagement.setCreationTime(DateUtils.getNowDate());
            inventoryManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            inventoryManagementService.insertInventoryManagement(inventoryManagement);
            return AjaxResult.success(inventoryManagement.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                inventoryManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                inventoryManagement.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(inventoryManagementService.updateFormStatus(inventoryManagement, opt));
            }
            return toAjax(inventoryManagementService.updateInventoryManagementWithoutNullCheck(inventoryManagement));
        }
    }

}

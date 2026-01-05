package com.ruoyi.web.controller.purchase;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.ImportPurchaseOrders;
import com.ruoyi.stock.domain.ImportPurchasePriceMaintenance;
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

import com.ruoyi.stock.domain.PurchasePriceMaintenance;
import com.ruoyi.stock.service.IPurchasePriceMaintenanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 采购单价维护Controller
 * 
 * @author ruoyi
 * @date 2024-04-22
 */
@Api("采购单价维护")
@RestController
@RequestMapping("/stock/purchasePriceMaintenance")
public class PurchasePriceMaintenanceController extends BaseController
{
    @Autowired
    private IPurchasePriceMaintenanceService purchasePriceMaintenanceService;

    /**
     * 查询采购单价维护列表
     */
    @ApiOperation("获取采购单价维护列表")
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:query')")
    @GetMapping("/list")
    public TableDataInfo list(PurchasePriceMaintenance purchasePriceMaintenance)
    {
        startPage();
        List<PurchasePriceMaintenance> list = purchasePriceMaintenanceService.selectPurchasePriceMaintenanceList(purchasePriceMaintenance);
        return getDataTable(list);
    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportPurchasePriceMaintenance> util = new ExcelUtil<ImportPurchasePriceMaintenance>(ImportPurchasePriceMaintenance.class);
        util.importTemplateExcel(response, "采购单价数据");
    }


    /**
     * 获取导入数据，自动带出的数据信息
     * @return
     */
    @RequestMapping(value = "/importDataSearch")
    public AjaxResult importDataSearch(String materialCodes, String supplierCodes)
    {
        // 转换参数
        List<String> materialCodesList = new ArrayList<>();
        if(!StringUtils.isEmpty(materialCodes)){
            if(materialCodes.indexOf(",") != -1) {
                String[] saleNumberArr = materialCodes.split(",");
                for(String str : saleNumberArr) {
                    materialCodesList.add(str.trim());
                }
            }else {
                materialCodesList.add(materialCodes);
            }
        }

        // 转换参数
        List<String> supplierCodesList = new ArrayList<>();
        if(!StringUtils.isEmpty(supplierCodes)){
            if(supplierCodes.indexOf(",") != -1) {
                String[] saleNumberArr = supplierCodes.split(",");
                for(String str : saleNumberArr) {
                    supplierCodesList.add(str.trim());
                }
            }else {
                supplierCodesList.add(supplierCodes);
            }
        }
        return AjaxResult.success(purchasePriceMaintenanceService.selectImportDataSearch(materialCodesList, supplierCodesList));
    }




    /**
     * 导入
     */
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:import')")
    @Log(title = "导入", businessType = BusinessType.SUBMIT)
    @PostMapping("import")
    public AjaxResult importData(@RequestBody List<ImportPurchasePriceMaintenance> importPurchasePriceMaintenanceList)
    {
        int result = purchasePriceMaintenanceService.importPurchasePriceMaintenance(importPurchasePriceMaintenanceList, getUsername());
        return toAjax(result);
    }


    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:excelImport')")
    @PostMapping("/importExcelData")
    public AjaxResult importExcelData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = purchasePriceMaintenanceService.importData(sheetName, file);
        return AjaxResult.success(message);
    }


    /**
     * 导出采购单价维护列表
     */
    @ApiOperation("导出采购单价维护列表")
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:export')")
    @Log(title = "导出采购单价维护", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchasePriceMaintenance purchasePriceMaintenance)
    {
        List<PurchasePriceMaintenance> list = purchasePriceMaintenanceService.selectPurchasePriceMaintenanceList(purchasePriceMaintenance);
        ExcelUtil<PurchasePriceMaintenance> util = new ExcelUtil<PurchasePriceMaintenance>(PurchasePriceMaintenance.class);
        util.exportExcel(response, list, "采购单价维护数据");
    }

    /**
     * 获取采购单价维护详细信息
     */
    @ApiOperation("获取采购单价维护详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(purchasePriceMaintenanceService.selectPurchasePriceMaintenanceById(id));
    }

    /**
     * 获取采购价情况
     */
    @ApiOperation("获取采购价情况")
    @ApiImplicitParam(name = "materialCode", value = "物料编码", required = true, dataType = "string", paramType = "path", dataTypeClass = String.class)
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:query')")
    @GetMapping(value = "/getPurchasePrice/{materialCode}/{supplierCode}")
    public AjaxResult getPurchasePrice(@PathVariable("materialCode") String materialCode, @PathVariable("supplierCode") String supplierCode )
    {
        return AjaxResult.success(purchasePriceMaintenanceService.getPurchasePriceByMaterialCode(materialCode, supplierCode));
    }


    /**
     * 获取供应商的物料采购价信息
     */
    @ApiOperation("获取供应商的物料采购价信息")
    @ApiImplicitParam(name = "materialCode", value = "物料编码", required = true, dataType = "string", paramType = "path", dataTypeClass = String.class)
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:query')")
    @PostMapping(value = "/getSupplierPurchasePrice")
    public AjaxResult getSupplierPurchasePrice(String supplierCode, String materialCode)
    {
        return AjaxResult.success(purchasePriceMaintenanceService.getSupplierPurchasePrice(supplierCode, materialCode));
    }



    /**
     * 新增采购单价维护
     */
    @ApiOperation("新增采购单价维护")
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:add')")
    @Log(title = "新增采购单价维护", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchasePriceMaintenance purchasePriceMaintenance)
    {
        purchasePriceMaintenance.setCreator(getUsername());
        purchasePriceMaintenance.setModifier(getUsername());
        purchasePriceMaintenance.setCreationTime(DateUtils.getNowDate());
        purchasePriceMaintenance.setModificationTime(DateUtils.getNowDate());
        purchasePriceMaintenanceService.insertPurchasePriceMaintenance(purchasePriceMaintenance);
        return AjaxResult.success(purchasePriceMaintenance.getId());
    }

    /**
     * 修改采购单价维护
     */
    @ApiOperation("修改采购单价维护")
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:edit')")
    @Log(title = "修改采购单价维护", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchasePriceMaintenance purchasePriceMaintenance)
    {
        purchasePriceMaintenance.setModifier(getUsername());
        purchasePriceMaintenance.setModificationTime(DateUtils.getNowDate());
        return toAjax(purchasePriceMaintenanceService.updatePurchasePriceMaintenanceWithoutNullCheck(purchasePriceMaintenance));
    }

    /**
     * 删除采购单价维护
     */
    @ApiOperation("删除采购单价维护")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:remove')")
    @Log(title = "删除采购单价维护", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(purchasePriceMaintenanceService.deletePurchasePriceMaintenanceByIds(ids));
    }

    /**
     * 审批采购单价维护
     */
    @ApiOperation("审批采购单价维护")
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:audit')")
    @Log(title = "审批采购单价维护", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PurchasePriceMaintenance purchasePriceMaintenance, @RequestParam String opt)
    {
        purchasePriceMaintenance.setModifier(getUsername());
        purchasePriceMaintenance.setModificationTime(DateUtils.getNowDate());
        purchasePriceMaintenance.setApprover(getUsername());
        purchasePriceMaintenance.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(purchasePriceMaintenanceService.updateFormStatus(purchasePriceMaintenance, opt));
    }

    /**
     * 提交采购单价维护
     */
    @ApiOperation("提交采购单价维护")
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:edit')")
    @Log(title = "提交采购单价维护", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PurchasePriceMaintenance purchasePriceMaintenance, @RequestParam String opt)
    {
        purchasePriceMaintenance.setModifier(getUsername());
        purchasePriceMaintenance.setModificationTime(DateUtils.getNowDate());
        if(purchasePriceMaintenance.getId() == null) {
            purchasePriceMaintenance.setCreator(getUsername());
            purchasePriceMaintenance.setCreationTime(DateUtils.getNowDate());
            purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(purchasePriceMaintenanceService.insertPurchasePriceMaintenance(purchasePriceMaintenance));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                purchasePriceMaintenance.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(purchasePriceMaintenanceService.updateFormStatus(purchasePriceMaintenance, opt));
            }
            return toAjax(purchasePriceMaintenanceService.updatePurchasePriceMaintenanceWithoutNullCheck(purchasePriceMaintenance));
        }
    }

}

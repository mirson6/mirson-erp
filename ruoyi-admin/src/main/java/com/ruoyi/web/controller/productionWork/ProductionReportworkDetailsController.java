package com.ruoyi.web.controller.productionWork;

import java.io.IOException;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.ImportProductionReportworkDetails;
import com.ruoyi.stock.domain.ImportSampleInfo;
import com.ruoyi.stock.domain.SampleInfo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.ruoyi.stock.domain.ProductionReportworkDetails;
import com.ruoyi.stock.service.IProductionReportworkDetailsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产报工明细Controller
 * 
 * @author ruoyi
 * @date 2024-04-12
 */
@Api("生产报工明细")
@RestController
@RequestMapping("/stock/productionReportworkDetails")
public class ProductionReportworkDetailsController extends BaseController
{
    @Autowired
    private IProductionReportworkDetailsService productionReportworkDetailsService;

    /**
     * 查询生产报工明细列表
     */
    @ApiOperation("获取生产报工明细列表")
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:query')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionReportworkDetails productionReportworkDetails)
    {
        startPage();
        List<ProductionReportworkDetails> list = productionReportworkDetailsService.selectProductionReportworkDetailsList(productionReportworkDetails);
        return getDataTable(list);
    }

    /**
     * 导出生产报工明细列表
     */
    @ApiOperation("导出生产报工明细列表")
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:export')")
    @Log(title = "导出生产报工明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionReportworkDetails productionReportworkDetails)
    {
        List<ProductionReportworkDetails> list = productionReportworkDetailsService.selectProductionReportworkDetailsList(productionReportworkDetails);
        ExcelUtil<ProductionReportworkDetails> util = new ExcelUtil<ProductionReportworkDetails>(ProductionReportworkDetails.class);
        util.exportExcel(response, list, "生产报工明细数据");
    }

    /**
     * 获取生产报工明细详细信息
     */
    @ApiOperation("获取生产报工明细详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(productionReportworkDetailsService.selectProductionReportworkDetailsById(id));
    }

    /**
     * 新增生产报工明细
     */
    @ApiOperation("新增生产报工明细")
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:add')")
    @Log(title = "新增生产报工明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionReportworkDetails productionReportworkDetails)
    {
        productionReportworkDetails.setCreator(getUsername());
        productionReportworkDetails.setModifier(getUsername());
        productionReportworkDetails.setCreationDate(DateUtils.getNowDate());
        productionReportworkDetails.setModificationDate(DateUtils.getNowDate());
        productionReportworkDetailsService.insertProductionReportworkDetails(productionReportworkDetails);
        return AjaxResult.success(productionReportworkDetails.getId());
    }

    /**
     * 修改生产报工明细
     */
    @ApiOperation("修改生产报工明细")
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:edit')")
    @Log(title = "修改生产报工明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionReportworkDetails productionReportworkDetails)
    {
        productionReportworkDetails.setModifier(getUsername());
        productionReportworkDetails.setModificationDate(DateUtils.getNowDate());
        return toAjax(productionReportworkDetailsService.updateProductionReportworkDetailsWithoutNullCheck(productionReportworkDetails));
    }

    /**
     * 删除生产报工明细
     */
    @ApiOperation("删除生产报工明细")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:remove')")
    @Log(title = "删除生产报工明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productionReportworkDetailsService.deleteProductionReportworkDetailsByIds(ids));
    }

    /**
     * 审批生产报工明细
     */
    @ApiOperation("审批生产报工明细")
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:audit')")
    @Log(title = "审批生产报工明细", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ProductionReportworkDetails productionReportworkDetails, @RequestParam String opt)
    {
        productionReportworkDetails.setModifier(getUsername());
        productionReportworkDetails.setModificationDate(DateUtils.getNowDate());
        productionReportworkDetails.setApprover(getUsername());
        productionReportworkDetails.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            productionReportworkDetails.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            productionReportworkDetails.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(productionReportworkDetailsService.updateFormStatus(productionReportworkDetails, opt));
    }

    /**
     * 批量审批
     */
    @ApiOperation("批量审批")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:batchAudit')")
    @Log(title = "批量审批", businessType = BusinessType.APPROVE)
    @PostMapping("/batchApprove")
    public AjaxResult batchApprove(@RequestParam Long[] ids)
    {
        int result = productionReportworkDetailsService.approve(ids, "Y", getUsername());
        return toAjax(result);
    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportProductionReportworkDetails> util = new ExcelUtil<ImportProductionReportworkDetails>(ImportProductionReportworkDetails.class);
        util.importTemplateExcel(response, "生产报工数据");
    }

    /**
     * 导入生产报工
     */
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:import')")
    @Log(title = "导入生产报工", businessType = BusinessType.SUBMIT)
    @PostMapping("import")
    public AjaxResult importData(@RequestBody List<ImportProductionReportworkDetails> importProductionReportworkDetailsList)
    {
        int result = productionReportworkDetailsService.importProductionReportworkDetails(importProductionReportworkDetailsList, getUsername());
        return toAjax(result);

    }
    /**
     * 提交生产报工明细
     */
    @ApiOperation("提交生产报工明细")
    @PreAuthorize("@ss.hasPermi('stock:productionReportworkDetails:edit')")
    @Log(title = "提交生产报工明细", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ProductionReportworkDetails productionReportworkDetails, @RequestParam String opt)
    {
        productionReportworkDetails.setModifier(getUsername());
        productionReportworkDetails.setModificationDate(DateUtils.getNowDate());
        if(productionReportworkDetails.getId() == null) {
            productionReportworkDetails.setCreator(getUsername());
            productionReportworkDetails.setCreationDate(DateUtils.getNowDate());
            productionReportworkDetails.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(productionReportworkDetailsService.insertProductionReportworkDetails(productionReportworkDetails));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                productionReportworkDetails.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                productionReportworkDetails.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(productionReportworkDetailsService.updateFormStatus(productionReportworkDetails, opt));
            }
            return toAjax(productionReportworkDetailsService.updateProductionReportworkDetailsWithoutNullCheck(productionReportworkDetails));
        }
    }

}

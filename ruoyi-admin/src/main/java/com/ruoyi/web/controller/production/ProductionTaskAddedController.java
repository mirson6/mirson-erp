package com.ruoyi.web.controller.production;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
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

import com.ruoyi.stock.domain.ProductionTaskAdded;
import com.ruoyi.stock.service.IProductionTaskAddedService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产任务新增记录Controller
 *
 * @author ruoyi
 * @date 2024-04-04
 */
@Api("生产任务新增记录")
@RestController
@RequestMapping("/stock/productionTaskAdded")
public class ProductionTaskAddedController extends BaseController
{
    @Autowired
    private IProductionTaskAddedService productionTaskAddedService;

    /**
     * 查询生产任务新增记录列表
     */
    @ApiOperation("获取生产任务新增记录列表")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:query')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionTaskAdded productionTaskAdded)
    {
        startPage();
        List<ProductionTaskAdded> list = productionTaskAddedService.selectProductionTaskAddedList(productionTaskAdded);
        return getDataTable(list);
    }

    /**
     * 导出生产任务新增记录列表
     */
    @ApiOperation("导出生产任务新增记录列表")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:export')")
    @Log(title = "导出生产任务新增记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionTaskAdded productionTaskAdded)
    {
        List<ProductionTaskAdded> list = productionTaskAddedService.selectProductionTaskAddedList(productionTaskAdded);
        ExcelUtil<ProductionTaskAdded> util = new ExcelUtil<ProductionTaskAdded>(ProductionTaskAdded.class);
        util.exportExcel(response, list, "生产任务新增记录数据");
    }

    /**
     * 获取生产任务新增记录详细信息
     */
    @ApiOperation("获取生产任务新增记录详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(productionTaskAddedService.selectProductionTaskAddedById(id));
    }

    /**
     * 新增生产任务新增记录
     */
    @ApiOperation("新增生产任务新增记录")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:add')")
    @Log(title = "新增生产任务新增记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionTaskAdded productionTaskAdded)
    {
        productionTaskAdded.setCreator(getUsername());
        productionTaskAdded.setModifier(getUsername());
        productionTaskAdded.setCreationDate(DateUtils.getNowDate());
        productionTaskAdded.setModificationDate(DateUtils.getNowDate());
        return toAjax(productionTaskAddedService.insertProductionTaskAdded(productionTaskAdded));
    }

    /**
     * 修改生产任务新增记录
     */
    @ApiOperation("修改生产任务新增记录")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:edit')")
    @Log(title = "修改生产任务新增记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionTaskAdded productionTaskAdded)
    {
        productionTaskAdded.setModifier(getUsername());
        productionTaskAdded.setModificationDate(DateUtils.getNowDate());
        return toAjax(productionTaskAddedService.updateProductionTaskAddedWithoutNullCheck(productionTaskAdded));
    }

    /**
     * 删除生产任务新增记录
     */
    @ApiOperation("删除生产任务新增记录")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:remove')")
    @Log(title = "删除生产任务新增记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productionTaskAddedService.deleteProductionTaskAddedByIds(ids));
    }

    /**
     * 审批生产任务新增记录
     */
    @ApiOperation("审批生产任务新增记录")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:audit')")
    @Log(title = "审批生产任务新增记录", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ProductionTaskAdded productionTaskAdded, @RequestParam String opt)
    {
        productionTaskAdded.setModifier(getUsername());
        productionTaskAdded.setModificationDate(DateUtils.getNowDate());
        productionTaskAdded.setApprover(getUsername());
        productionTaskAdded.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            productionTaskAdded.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            productionTaskAdded.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(productionTaskAddedService.updateFormStatus(productionTaskAdded, opt));
    }

    /**
     * 提交生产任务新增记录
     */
    @ApiOperation("提交生产任务新增记录")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskAdded:edit')")
    @Log(title = "提交生产任务新增记录", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ProductionTaskAdded productionTaskAdded, @RequestParam String opt)
    {
        productionTaskAdded.setModifier(getUsername());
        productionTaskAdded.setModificationDate(DateUtils.getNowDate());
        if(productionTaskAdded.getId() == null) {
            productionTaskAdded.setCreator(getUsername());
            productionTaskAdded.setCreationDate(DateUtils.getNowDate());
            if("Y".equalsIgnoreCase(opt)) {
                productionTaskAdded.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
                return toAjax(productionTaskAddedService.insertProductionTaskAdded(productionTaskAdded));
            }else {
                productionTaskAdded.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(productionTaskAddedService.updateFormStatus(productionTaskAdded, opt));
            }
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                productionTaskAdded.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                productionTaskAdded.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(productionTaskAddedService.updateFormStatus(productionTaskAdded, opt));
            }
            return toAjax(productionTaskAddedService.updateProductionTaskAddedWithoutNullCheck(productionTaskAdded));
        }
    }

}

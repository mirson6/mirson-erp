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

import com.ruoyi.stock.domain.ProductionTaskTransfer;
import com.ruoyi.stock.service.IProductionTaskTransferService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产任务转单Controller
 * 
 * @author ruoyi
 * @date 2024-04-07
 */
@Api("生产任务转单")
@RestController
@RequestMapping("/stock/productionTaskTransfer")
public class ProductionTaskTransferController extends BaseController
{
    @Autowired
    private IProductionTaskTransferService productionTaskTransferService;

    /**
     * 查询生产任务转单列表
     */
    @ApiOperation("获取生产任务转单列表")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:query')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionTaskTransfer productionTaskTransfer)
    {
        startPage();
        List<ProductionTaskTransfer> list = productionTaskTransferService.selectProductionTaskTransferList(productionTaskTransfer);
        return getDataTable(list);
    }

    /**
     * 导出生产任务转单列表
     */
    @ApiOperation("导出生产任务转单列表")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:export')")
    @Log(title = "导出生产任务转单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionTaskTransfer productionTaskTransfer)
    {
        List<ProductionTaskTransfer> list = productionTaskTransferService.selectProductionTaskTransferList(productionTaskTransfer);
        ExcelUtil<ProductionTaskTransfer> util = new ExcelUtil<ProductionTaskTransfer>(ProductionTaskTransfer.class);
        util.exportExcel(response, list, "生产任务转单数据");
    }

    /**
     * 获取生产任务转单详细信息
     */
    @ApiOperation("获取生产任务转单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(productionTaskTransferService.selectProductionTaskTransferById(id));
    }

    /**
     * 新增生产任务转单
     */
    @ApiOperation("新增生产任务转单")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:add')")
    @Log(title = "新增生产任务转单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionTaskTransfer productionTaskTransfer)
    {
        productionTaskTransfer.setCreator(getUsername());
        productionTaskTransfer.setModifier(getUsername());
        productionTaskTransfer.setCreationDate(DateUtils.getNowDate());
        productionTaskTransfer.setModificationDate(DateUtils.getNowDate());
        productionTaskTransferService.insertProductionTaskTransfer(productionTaskTransfer);
        return AjaxResult.success(productionTaskTransfer.getId());
    }

    /**
     * 修改生产任务转单
     */
    @ApiOperation("修改生产任务转单")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:edit')")
    @Log(title = "修改生产任务转单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionTaskTransfer productionTaskTransfer)
    {
        productionTaskTransfer.setModifier(getUsername());
        productionTaskTransfer.setModificationDate(DateUtils.getNowDate());
        return toAjax(productionTaskTransferService.updateProductionTaskTransferWithoutNullCheck(productionTaskTransfer));
    }

    /**
     * 删除生产任务转单
     */
    @ApiOperation("删除生产任务转单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:remove')")
    @Log(title = "删除生产任务转单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productionTaskTransferService.deleteProductionTaskTransferByIds(ids));
    }

    /**
     * 审批生产任务转单
     */
    @ApiOperation("审批生产任务转单")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:audit')")
    @Log(title = "审批生产任务转单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ProductionTaskTransfer productionTaskTransfer, @RequestParam String opt)
    {
        productionTaskTransfer.setModifier(getUsername());
        productionTaskTransfer.setModificationDate(DateUtils.getNowDate());
        productionTaskTransfer.setApprover(getUsername());
        productionTaskTransfer.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            productionTaskTransfer.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            productionTaskTransfer.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(productionTaskTransferService.approveProductionTaskTransfer(productionTaskTransfer, opt));
    }

    /**
     * 提交生产任务转单
     */
    @ApiOperation("提交生产任务转单")
    @PreAuthorize("@ss.hasPermi('stock:productionTaskTransfer:edit')")
    @Log(title = "提交生产任务转单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ProductionTaskTransfer productionTaskTransfer, @RequestParam String opt)
    {
        productionTaskTransfer.setModifier(getUsername());
        productionTaskTransfer.setModificationDate(DateUtils.getNowDate());
        if(productionTaskTransfer.getId() == null) {
            productionTaskTransfer.setCreator(getUsername());
            productionTaskTransfer.setCreationDate(DateUtils.getNowDate());
            productionTaskTransfer.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            productionTaskTransferService.insertProductionTaskTransfer(productionTaskTransfer);
            return AjaxResult.success(productionTaskTransfer.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                productionTaskTransfer.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                productionTaskTransfer.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(productionTaskTransferService.updateFormStatus(productionTaskTransfer, opt));
            }
            return toAjax(productionTaskTransferService.updateProductionTaskTransferWithoutNullCheck(productionTaskTransfer));
        }
    }

}

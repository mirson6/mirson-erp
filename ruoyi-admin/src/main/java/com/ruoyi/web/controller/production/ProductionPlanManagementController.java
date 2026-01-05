package com.ruoyi.web.controller.production;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.ProductionPlanManagement;
import com.ruoyi.stock.service.IProductionPlanManagementService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.util.List;

/**
 * 生产任务管理Controller
 * 
 * @author ruoyi
 * @date 2024-03-09
 */
@Api("生产任务管理")
@RestController
@RequestMapping("/stock/productionPlanManagement")
public class ProductionPlanManagementController extends BaseController
{
    @Autowired
    private IProductionPlanManagementService productionPlanManagementService;

    /**
     * 查询生产任务管理列表
     */
    @ApiOperation("获取生产任务管理列表")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:query')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionPlanManagement productionPlanManagement)
    {
        startPage();
        List<ProductionPlanManagement> list = productionPlanManagementService.selectProductionPlanManagementList(productionPlanManagement);
        return getDataTable(list);
    }

    /**
     * 导出生产任务管理列表
     */
    @ApiOperation("导出生产任务管理列表")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:export')")
    @Log(title = "导出生产任务管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Long[] ids, String layoutStyle)
    {

        Workbook workbook = productionPlanManagementService.generateExportWorkbook(ids, layoutStyle);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        OutputStream out = null;
        try {
            out = response.getOutputStream();
            if(null != workbook) {
                workbook.write(out);
            }
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        } finally {
            IOUtils.closeQuietly(workbook);
            IOUtils.closeQuietly(out);
        }
    }

    /**
     * 获取生产任务管理详细信息
     */
    @ApiOperation("获取生产任务管理详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(productionPlanManagementService.selectProductionPlanManagementById(id));
    }


    /**
     * 获取生产任务管理详细信息
     */
    @ApiOperation("获取生产任务管理的初始化信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:query')")
    @GetMapping(value = "/getProductionPlanData")
    public AjaxResult getProductionPlanData(@RequestParam("productionPlanId") Long productionPlanId, @RequestParam("salesDetailId")Long salesDetailId, @RequestParam("opt") String opt)
    {
        return AjaxResult.success(productionPlanManagementService.initProductionPlanManagementById(productionPlanId, salesDetailId, opt));
    }



    /**
     * 新增生产任务管理
     */
    @ApiOperation("新增生产任务管理")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:add')")
    @Log(title = "新增生产任务管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionPlanManagement productionPlanManagement)
    {
        productionPlanManagement.setCreator(getUsername());
        productionPlanManagement.setModifier(getUsername());
        productionPlanManagement.setCreationDate(DateUtils.getNowDate());
        productionPlanManagement.setModificationDate(DateUtils.getNowDate());
        productionPlanManagement.setFormStatus(Constants.BILL_STATUS_INIT);
        return toAjax(productionPlanManagementService.insertProductionPlanManagement(productionPlanManagement));
    }

    /**
     * 修改生产任务管理
     */
    @ApiOperation("修改生产任务管理")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:edit')")
    @Log(title = "修改生产任务管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionPlanManagement productionPlanManagement)
    {

        productionPlanManagement.setModifier(getUsername());
        productionPlanManagement.setModificationDate(DateUtils.getNowDate());
        productionPlanManagement.setFormStatus(Constants.BILL_STATUS_INIT);
        return toAjax(productionPlanManagementService.updateProductionPlanManagement(productionPlanManagement));
    }

    /**
     * 重置生产任务管理
     */
    @ApiOperation("重置生产任务管理")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:reset')")
    @Log(title = "重置生产任务管理", businessType = BusinessType.RESET)
    @GetMapping("/reset/{ids}")
    public AjaxResult reset(@PathVariable Long[] ids)
    {
        return toAjax(productionPlanManagementService.resetProductionPlanManagementByIds(ids, getUsername()));
    }

    @Log(title = "重置生产任务管理所有信息", businessType = BusinessType.DELETE)
    @GetMapping("/resetall/{ids}")
    public AjaxResult resetAll(@PathVariable Long[] ids)
    {
        return toAjax(productionPlanManagementService.resetAllProductionPlanManagementByIds(ids, getUsername()));
    }

    /**
     * 删除生产任务管理
     */
    @ApiOperation("删除生产任务管理")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:remove')")
    @Log(title = "删除生产任务管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productionPlanManagementService.deleteProductionPlanManagementByIds(ids));
    }

    /**
     * 审批生产任务管理
     */
    @ApiOperation("审批生产任务管理")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:audit')")
    @Log(title = "审批生产任务管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ProductionPlanManagement productionPlanManagement, @RequestParam String opt)
    {
        productionPlanManagement.setModifier(getUsername());
        productionPlanManagement.setModificationDate(DateUtils.getNowDate());
        productionPlanManagement.setApprover(getUsername());
        productionPlanManagement.setApprovalDate(DateUtils.getNowDate());
        return toAjax(productionPlanManagementService.approve(productionPlanManagement, opt));
    }

    /**
     * 提交生产任务管理
     */
    @ApiOperation("提交生产任务管理")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:edit')")
    @Log(title = "提交生产任务管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ProductionPlanManagement productionPlanManagement, @RequestParam String opt)
    {
        productionPlanManagement.setModifier(getUsername());
        productionPlanManagement.setModificationDate(DateUtils.getNowDate());
        if(productionPlanManagement.getId() == null) {
            productionPlanManagement.setCreator(getUsername());
            productionPlanManagement.setCreationDate(DateUtils.getNowDate());
            productionPlanManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(productionPlanManagementService.insertProductionPlanManagement(productionPlanManagement));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                productionPlanManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                productionPlanManagement.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(productionPlanManagementService.updateProductionPlanManagement(productionPlanManagement));
        }
    }


    /**
     * 提交生产任务管理
     */
    @ApiOperation("生产任务计划完成")
    @PreAuthorize("@ss.hasPermi('stock:productionPlanManagement:complete')")
    @Log(title = "生产任务计划完成", businessType = BusinessType.SUBMIT)
    @PostMapping("/complete")
    public AjaxResult complete(@RequestBody ProductionPlanManagement productionPlanManagement)
    {
        productionPlanManagement.setCreator(getUsername());
        productionPlanManagement.setCreationDate(DateUtils.getNowDate());
        productionPlanManagement.setModifier(getUsername());
        productionPlanManagement.setModificationDate(DateUtils.getNowDate());
        productionPlanManagement.setOrderStatus(Constants.PLAN_COMPLETE);
        return toAjax(productionPlanManagementService.completeProductionPlanManagement(productionPlanManagement));
    }

}

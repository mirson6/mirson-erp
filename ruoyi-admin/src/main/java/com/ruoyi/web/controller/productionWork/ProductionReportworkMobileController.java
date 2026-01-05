package com.ruoyi.web.controller.productionWork;

import com.github.pagehelper.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.MobileDataInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.ProductionReportwork;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import com.ruoyi.stock.service.IProductionReportworkService;
import com.ruoyi.stock.service.IProductionTaskDetailService;
import com.ruoyi.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 生产报工Controller
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
@Api("生产报工移动端")
@RestController
@RequestMapping("/stock/productionReportworkMobile")
public class ProductionReportworkMobileController extends BaseController
{
    @Autowired
    private IProductionReportworkService productionReportworkService;

    @Autowired
    private IProductionTaskDetailService productionTaskDetailService;

    @Autowired
    private ISysUserService userService;

    /**
     * 查询生产报工列表
     */
    @ApiOperation("获取生产报工列表")
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:query')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionReportwork productionReportwork)
    {
        startPage();
        List<ProductionReportwork> list = productionReportworkService.selectProductionReportworkList(productionReportwork);
        return getDataTable(list);
    }

    /**
     * 导出生产报工列表
     */
    @ApiOperation("导出生产报工列表")
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:export')")
    @Log(title = "导出生产报工", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionReportwork productionReportwork)
    {
        List<ProductionReportwork> list = productionReportworkService.selectProductionReportworkList(productionReportwork);
        ExcelUtil<ProductionReportwork> util = new ExcelUtil<ProductionReportwork>(ProductionReportwork.class);
        util.exportExcel(response, list, "生产报工数据");
    }

    /**
     * 获取生产报工详细信息
     */
    @ApiOperation("获取生产报工详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(productionReportworkService.selectProductionReportworkById(id));
    }

    /**
     * 获取用户列表
     */
    @PreAuthorize("@ss.hasPermi('system:user:query')")
    @RequestMapping("/listUser")
    public TableDataInfo listUser(String keyword) {
        List<SysUser> list = userService.selectUserListMobile(keyword);
        return getDataTable(list);
    }

    /**
     * 获取报工数据
     */
    @ApiOperation("获取生产报工详细信息")
    @ApiImplicitParam(name = "id", value = "生产任务明细ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:add')")
    @GetMapping(value = "/getAddProductionReportwork/{id}")
    public AjaxResult getAddProductionReportwork(@PathVariable("id") Long id)
    {
        ProductionReportwork reportwork = productionReportworkService.getAddProductionReportwork(id, Constants.REPORTWORK_PRODUCTION);
        if(null == reportwork) {
            ProductionTaskDetail productionTaskDetail = productionTaskDetailService.selectProductionTaskDetailById(id);
            return AjaxResult.success(productionTaskDetail);
        }else {
            ProductionTaskDetail productionTaskDetail = productionTaskDetailService.selectProductionTaskDetailById(id);
            if(null != productionTaskDetail) {
                reportwork.setRemainingQuantity(productionTaskDetail.getRemainingQuantity());
                reportwork.setUnit(productionTaskDetail.getUnit());
                reportwork.setUnitPrice(productionTaskDetail.getUnitPrice());
                reportwork.setExcessQuantity(productionTaskDetail.getExcessQuantity());
                reportwork.setSilkScreenCount(productionTaskDetail.getSilkScreenCount());
                reportwork.setProducedQuantity(productionTaskDetail.getProducedQuantity());
                reportwork.setColor(productionTaskDetail.getColor());
                reportwork.setProductionQuantity(productionTaskDetail.getProductionQuantity());
            }

            return AjaxResult.success(reportwork);
        }

    }

    /**
     * 新增生产报工
     */
    @ApiOperation("新增生产报工")
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:add')")
    @Log(title = "新增生产报工", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionReportwork productionReportwork)
    {
        productionReportwork.setCreator(getUsername());
        productionReportwork.setModifier(getUsername());
        productionReportwork.setCreationDate(DateUtils.getNowDate());
        productionReportwork.setModificationDate(DateUtils.getNowDate());
        productionReportwork.setReportworkType(Constants.REPORTWORK_PRODUCTION);
        productionReportworkService.insertProductionReportwork(productionReportwork);
        return AjaxResult.success(productionReportwork.getId());
    }

    /**
     * 修改生产报工
     */
    @ApiOperation("修改生产报工")
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:edit')")
    @Log(title = "修改生产报工", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionReportwork productionReportwork)
    {
        if(productionReportwork.getId() == null) {
            // 新增
            productionReportwork.setCreator(getUsername());
            productionReportwork.setModifier(getUsername());
            productionReportwork.setCreationDate(DateUtils.getNowDate());
            productionReportwork.setModificationDate(DateUtils.getNowDate());
            productionReportwork.setReportworkType(Constants.REPORTWORK_PRODUCTION);
            productionReportworkService.insertProductionReportwork(productionReportwork);
            return AjaxResult.success(productionReportwork.getId());
        }else {
            productionReportwork.setReportworkType(Constants.REPORTWORK_PRODUCTION);
            productionReportwork.setModifier(getUsername());
            productionReportwork.setModificationDate(DateUtils.getNowDate());
            return toAjax(productionReportworkService.updateProductionReportworkByMobile(productionReportwork));
        }
    }

    /**
     * 删除生产报工
     */
    @ApiOperation("删除生产报工")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:remove')")
    @Log(title = "删除生产报工", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productionReportworkService.deleteProductionReportworkByIds(ids));
    }

    /**
     * 审批生产报工
     */
    @ApiOperation("审批生产报工")
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:audit')")
    @Log(title = "审批生产报工", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ProductionReportwork productionReportwork, @RequestParam String opt)
    {
        productionReportwork.setModifier(getUsername());
        productionReportwork.setModificationDate(DateUtils.getNowDate());
        productionReportwork.setApprover(getUsername());
        productionReportwork.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            productionReportwork.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            productionReportwork.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(productionReportworkService.approve(productionReportwork, opt));
    }

    /**
     * 提交生产报工
     */
    @ApiOperation("提交生产报工")
    @PreAuthorize("@ss.hasPermi('stock:productionReportwork:edit')")
    @Log(title = "提交生产报工", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ProductionReportwork productionReportwork, @RequestParam String opt)
    {
        productionReportwork.setModifier(getUsername());
        productionReportwork.setModificationDate(DateUtils.getNowDate());
        if(productionReportwork.getId() == null) {
            productionReportwork.setCreator(getUsername());
            productionReportwork.setCreationDate(DateUtils.getNowDate());
            productionReportwork.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            productionReportwork.setReportworkType(Constants.REPORTWORK_PRODUCTION);
            productionReportworkService.insertProductionReportwork(productionReportwork);
            return AjaxResult.success(productionReportwork.getId());
        }else {
            productionReportwork.setReportworkType(Constants.REPORTWORK_PRODUCTION);
            if("Y".equalsIgnoreCase(opt)) {
                productionReportwork.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                productionReportwork.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(productionReportworkService.updateFormStatus(productionReportwork, opt));
            }
            return toAjax(productionReportworkService.updateProductionReportworkWithoutNullCheck(productionReportwork));
        }
    }

}

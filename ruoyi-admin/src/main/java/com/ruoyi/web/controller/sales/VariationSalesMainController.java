package com.ruoyi.web.controller.sales;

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

import com.ruoyi.stock.domain.VariationSalesMain;
import com.ruoyi.stock.service.IVariationSalesMainService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售合同修改Controller
 * 
 * @author ruoyi
 * @date 2024-02-14
 */
@Api("销售合同修改")
@RestController
@RequestMapping("/stock/variationSaleContract")
public class VariationSalesMainController extends BaseController
{
    @Autowired
    private IVariationSalesMainService variationSalesMainService;

    /**
     * 查询销售合同修改列表
     */
    @ApiOperation("获取销售合同修改列表")
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:query')")
    @GetMapping("/list")
    public TableDataInfo list(VariationSalesMain variationSalesMain)
    {
        startPage();
        List<VariationSalesMain> list = variationSalesMainService.selectVariationSalesMainList(variationSalesMain);
        return getDataTable(list);
    }

    /**
     * 导出销售合同修改列表
     */
    @ApiOperation("导出销售合同修改列表")
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:export')")
    @Log(title = "导出销售合同修改", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, VariationSalesMain variationSalesMain)
    {
        List<VariationSalesMain> list = variationSalesMainService.selectVariationSalesMainList(variationSalesMain);
        ExcelUtil<VariationSalesMain> util = new ExcelUtil<VariationSalesMain>(VariationSalesMain.class);
        util.exportExcel(response, list, "销售合同修改数据");
    }

    /**
     * 获取销售合同修改详细信息
     */
    @ApiOperation("获取销售合同修改详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(variationSalesMainService.selectVariationSalesMainById(id));
    }

    /**
     * 新增销售合同修改
     */
    @ApiOperation("新增销售合同修改")
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:add')")
    @Log(title = "新增销售合同修改", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody VariationSalesMain variationSalesMain)
    {
        variationSalesMain.setCreator(getUsername());
        variationSalesMain.setModifier(getUsername());
        variationSalesMain.setCreationTime(DateUtils.getNowDate());
        variationSalesMain.setModificationTime(DateUtils.getNowDate());
        variationSalesMain.setFormStatus(Constants.BILL_STATUS_INIT);
        return toAjax(variationSalesMainService.insertVariationSalesMain(variationSalesMain));
    }

    /**
     * 修改销售合同修改
     */
    @ApiOperation("修改销售合同修改")
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:edit')")
    @Log(title = "修改销售合同修改", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody VariationSalesMain variationSalesMain)
    {
        variationSalesMain.setModifier(getUsername());
        variationSalesMain.setModificationTime(DateUtils.getNowDate());
        return toAjax(variationSalesMainService.updateVariationSalesMainWithoutNullCheck(variationSalesMain));
    }

    /**
     * 删除销售合同修改
     */
    @ApiOperation("删除销售合同修改")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:remove')")
    @Log(title = "删除销售合同修改", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(variationSalesMainService.deleteVariationSalesMainByIds(ids));
    }

    /**
     * 审批销售合同修改
     */
    @ApiOperation("审批销售合同修改")
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:audit')")
    @Log(title = "审批销售合同修改", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody VariationSalesMain variationSalesMain, @RequestParam String opt)
    {
        variationSalesMain.setModifier(getUsername());
        variationSalesMain.setModificationTime(DateUtils.getNowDate());
        variationSalesMain.setApprover(getUsername());
        variationSalesMain.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            variationSalesMain.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            variationSalesMain.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(variationSalesMainService.updateVariationSalesMain(variationSalesMain));
    }

    /**
     * 提交销售合同修改
     */
    @ApiOperation("提交销售合同修改")
    @PreAuthorize("@ss.hasPermi('stock:variationSaleContract:edit')")
    @Log(title = "提交销售合同修改", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody VariationSalesMain variationSalesMain, @RequestParam String opt)
    {
        variationSalesMain.setModifier(getUsername());
        variationSalesMain.setModificationTime(DateUtils.getNowDate());
        if(variationSalesMain.getId() == null) {
            variationSalesMain.setCreator(getUsername());
            variationSalesMain.setCreationTime(DateUtils.getNowDate());
            variationSalesMain.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(variationSalesMainService.insertVariationSalesMain(variationSalesMain));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                variationSalesMain.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                variationSalesMain.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(variationSalesMainService.updateVariationSalesMainWithoutNullCheck(variationSalesMain));
        }
    }

}

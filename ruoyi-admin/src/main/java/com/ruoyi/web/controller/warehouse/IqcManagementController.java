package com.ruoyi.web.controller.warehouse;

import java.io.IOException;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.ImportIqcManagementDetails;
import com.ruoyi.stock.service.IAssistService;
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
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.domain.IqcManagement;
import com.ruoyi.stock.service.IIqcManagementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * IQC管理Controller
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
@Api("IQC管理")
@RestController
@RequestMapping("/stock/iqcManagement")
public class IqcManagementController extends BaseController
{
    @Autowired
    private IIqcManagementService iqcManagementService;

    @Autowired
    private IAssistService assistService;

    /**
     * 查询IQC管理列表
     */
    @ApiOperation("获取IQC管理列表")
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:query')")
    @GetMapping("/list")
    public TableDataInfo list(IqcManagement iqcManagement)
    {
        startPage();
        List<IqcManagement> list = iqcManagementService.selectIqcManagementList(iqcManagement);
        return getDataTable(list);
    }

    /**
     * 导出IQC管理列表
     */
    @ApiOperation("导出IQC管理列表")
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:export')")
    @Log(title = "导出IQC管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, IqcManagement iqcManagement)
    {
        List<IqcManagement> list = iqcManagementService.selectIqcManagementList(iqcManagement);
        ExcelUtil<IqcManagement> util = new ExcelUtil<IqcManagement>(IqcManagement.class);
        util.exportExcel(response, list, "IQC管理数据");
    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportIqcManagementDetails> util = new ExcelUtil<ImportIqcManagementDetails>(ImportIqcManagementDetails.class);
        util.importTemplateExcel(response, "IQC数据");
    }

    /**
     * 获取IQC管理详细信息
     */
    @ApiOperation("获取IQC管理详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:query')")
    @GetMapping(value = "/{type}/{id}")
    public AjaxResult getInfo(@PathVariable("type") String type, @PathVariable("id") Long id, @RequestParam("ids") Long[] ids)
    {
        if("print".equals(type)) {
            return AjaxResult.success(iqcManagementService.selectIqcManagementById(ids, type));
        }else {
            return AjaxResult.success(iqcManagementService.selectIqcManagementById(id, type));
        }

    }

    /**
     * 新增IQC管理
     */
    @ApiOperation("新增IQC管理")
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:add')")
    @Log(title = "新增IQC管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody IqcManagement iqcManagement)
    {
        iqcManagement.setCreator(getUsername());
        iqcManagement.setModifier(getUsername());
        iqcManagement.setCreationTime(DateUtils.getNowDate());
        iqcManagement.setModificationTime(DateUtils.getNowDate());
        iqcManagementService.insertIqcManagement(iqcManagement);
        return AjaxResult.success(iqcManagement.getId());
    }

    /**
     * 修改IQC管理
     */
    @ApiOperation("修改IQC管理")
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:edit')")
    @Log(title = "修改IQC管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody IqcManagement iqcManagement)
    {
        iqcManagement.setModifier(getUsername());
        iqcManagement.setModificationTime(DateUtils.getNowDate());
        return toAjax(iqcManagementService.updateIqcManagementWithoutNullCheck(iqcManagement));
    }

    /**
     * 删除IQC管理
     */
    @ApiOperation("删除IQC管理")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:remove')")
    @Log(title = "删除IQC管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(iqcManagementService.deleteIqcManagementByIds(ids));
    }

    /**
     * 审批IQC管理
     */
    @ApiOperation("审批IQC管理")
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:audit')")
    @Log(title = "审批IQC管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody IqcManagement iqcManagement, @RequestParam String opt)
    {
        iqcManagement.setModifier(getUsername());
        iqcManagement.setModificationTime(DateUtils.getNowDate());
        iqcManagement.setApprover(getUsername());
        iqcManagement.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            iqcManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            iqcManagement.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(iqcManagementService.updateFormStatus(iqcManagement, opt));
    }

    /**
     * 提交IQC管理
     */
    @ApiOperation("提交IQC管理")
    @PreAuthorize("@ss.hasPermi('stock:iqcManagement:edit')")
    @Log(title = "提交IQC管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody IqcManagement iqcManagement, @RequestParam String opt)
    {
        iqcManagement.setModifier(getUsername());
        iqcManagement.setModificationTime(DateUtils.getNowDate());
        if(iqcManagement.getId() == null) {
            iqcManagement.setCreator(getUsername());
            iqcManagement.setCreationTime(DateUtils.getNowDate());
            iqcManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            iqcManagementService.insertIqcManagement(iqcManagement);
            return AjaxResult.success(iqcManagement.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                iqcManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                iqcManagement.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(iqcManagementService.updateFormStatus(iqcManagement, opt));
            }
            return toAjax(iqcManagementService.updateIqcManagementWithoutNullCheck(iqcManagement));
        }


    }

}

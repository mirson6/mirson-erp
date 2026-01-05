package com.ruoyi.web.controller.mold;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.constant.Constants;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.stock.domain.MoldManagement;
import com.ruoyi.stock.service.IMoldManagementService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工模管理Controller
 * 
 * @author ruoyi
 * @date 2023-12-31
 */
@Api("工模借用记录")
@RestController
@RequestMapping("/stock/moldManagement")
public class MoldManagementController extends BaseController
{
    @Autowired
    private IMoldManagementService moldManagementService;

    /**
     * 查询工模管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:query')")
    @GetMapping("/list")
    public TableDataInfo list(MoldManagement moldManagement)
    {
        startPage();
        List<MoldManagement> list = moldManagementService.selectMoldManagementList(moldManagement);
        return getDataTable(list);
    }

    /**
     * 导出工模管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:export')")
    @Log(title = "工模管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoldManagement moldManagement)
    {
        List<MoldManagement> list = moldManagementService.selectMoldManagementList(moldManagement);
        ExcelUtil<MoldManagement> util = new ExcelUtil<MoldManagement>(MoldManagement.class);
        util.exportExcel(response, list, "工模管理数据");
    }

    @PreAuthorize("@ss.hasPermi('stock:moldManagement:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception {
        ExcelUtil<MoldManagement> util = new ExcelUtil<MoldManagement>(MoldManagement.class);
        List<MoldManagement> moldManagementList = util.importExcel("工模管理", file.getInputStream(), 0);
        String message =  moldManagementService.importMoldManagement(moldManagementList, updateSupport);
        return AjaxResult.success(message);
    }

    /**
     * 获取工模管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(moldManagementService.selectMoldManagementById(id));
    }

    /**
     * 新增工模管理
     */
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:add')")
    @Log(title = "工模管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoldManagement moldManagement)
    {
        moldManagement.setCreator(getUsername());
        moldManagement.setModifier(getUsername());
        moldManagement.setCreationDate(DateUtils.getNowDate());
        moldManagement.setModificationDate(DateUtils.getNowDate());
        moldManagementService.insertMoldManagement(moldManagement);
        return AjaxResult.success(moldManagement.getId());

    }

    /**
     * 修改工模管理
     */
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:edit')")
    @Log(title = "工模管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoldManagement moldManagement)
    {
        moldManagement.setModifier(getUsername());
        moldManagement.setModificationDate(DateUtils.getNowDate());
        return toAjax(moldManagementService.updateMoldManagement(moldManagement));
    }

    /**
     * 删除工模管理
     */
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:remove')")
    @Log(title = "工模管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moldManagementService.deleteMoldManagementByIds(ids));
    }

    /**
     * 审批工模管理
     */
    @ApiOperation("审批工模管理")
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:audit')")
    @Log(title = "审批工模管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody MoldManagement moldManagement, @RequestParam String opt)
    {
        moldManagement.setModifier(getUsername());
        moldManagement.setModificationDate(DateUtils.getNowDate());
        moldManagement.setApprover(getUsername());
        moldManagement.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            moldManagement.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            moldManagement.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(moldManagementService.updateFormStatus(moldManagement, opt));
    }

    /**
     * 提交工模管理
     */
    @ApiOperation("提交工模管理")
    @PreAuthorize("@ss.hasPermi('stock:moldManagement:edit')")
    @Log(title = "提交工模管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody MoldManagement moldManagement, @RequestParam String opt)
    {
        moldManagement.setModifier(getUsername());
        moldManagement.setModificationDate(DateUtils.getNowDate());
        if(moldManagement.getId() == null) {
            moldManagement.setCreator(getUsername());
            moldManagement.setCreationDate(DateUtils.getNowDate());
            moldManagement.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            moldManagementService.insertMoldManagement(moldManagement);
            return AjaxResult.success(moldManagement.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                moldManagement.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                moldManagement.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(moldManagementService.updateFormStatus(moldManagement, opt));
            }
            return toAjax(moldManagementService.updateMoldManagementWithoutNullCheck(moldManagement));
        }
    }
}

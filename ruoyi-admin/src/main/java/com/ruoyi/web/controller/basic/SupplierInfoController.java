package com.ruoyi.web.controller.basic;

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

import com.ruoyi.stock.domain.SupplierInfo;
import com.ruoyi.stock.service.ISupplierInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 供应商信息Controller
 * 
 * @author ruoyi
 * @date 2024-03-03
 */
@Api("供应商信息")
@RestController
@RequestMapping("/stock/supplierInfo")
public class SupplierInfoController extends BaseController
{
    @Autowired
    private ISupplierInfoService supplierInfoService;

    /**
     * 查询供应商信息列表
     */
    @ApiOperation("获取供应商信息列表")
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:query')")
    @GetMapping("/list")
    public TableDataInfo list(SupplierInfo supplierInfo)
    {
        startPage();
        List<SupplierInfo> list = supplierInfoService.selectSupplierInfoList(supplierInfo);
        return getDataTable(list);
    }

    /**
     * 导出供应商信息列表
     */
    @ApiOperation("导出供应商信息列表")
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:export')")
    @Log(title = "导出供应商信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SupplierInfo supplierInfo)
    {
        List<SupplierInfo> list = supplierInfoService.selectSupplierInfoList(supplierInfo);
        ExcelUtil<SupplierInfo> util = new ExcelUtil<SupplierInfo>(SupplierInfo.class);
        util.exportExcel(response, list, "供应商信息数据");
    }


    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = supplierInfoService.importData(sheetName, file);
        return AjaxResult.success(message);
    }


    /**
     * 获取供应商信息详细信息
     */
    @ApiOperation("获取供应商信息详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(supplierInfoService.selectSupplierInfoById(id));
    }

    /**
     * 获取供应商信息详细信息
     */
    @ApiOperation("获取供应商信息详细信息")
    @ApiImplicitParam(name = "code", value = "供应商编码", required = true, dataType = "string", paramType = "path", dataTypeClass = String.class)
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:query')")
    @GetMapping(value = "/getInfoByCode/{code}")
    public AjaxResult getInfoByCode(@PathVariable("code") String code)
    {
        return AjaxResult.success(supplierInfoService.selectSupplierInfoByCode(code, getLoginUser()));
    }

    /**
     * 新增供应商信息
     */
    @ApiOperation("新增供应商信息")
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:add')")
    @Log(title = "新增供应商信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SupplierInfo supplierInfo)
    {
        supplierInfo.setCreator(getUsername());
        supplierInfo.setModifier(getUsername());
        supplierInfo.setCreationTime(DateUtils.getNowDate());
        supplierInfo.setModificationTime(DateUtils.getNowDate());
        return toAjax(supplierInfoService.insertSupplierInfo(supplierInfo));
    }

    /**
     * 修改供应商信息
     */
    @ApiOperation("修改供应商信息")
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:edit')")
    @Log(title = "修改供应商信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SupplierInfo supplierInfo)
    {
        supplierInfo.setModifier(getUsername());
        supplierInfo.setModificationTime(DateUtils.getNowDate());
        return toAjax(supplierInfoService.updateSupplierInfoWithoutNullCheck(supplierInfo));
    }

    /**
     * 删除供应商信息
     */
    @ApiOperation("删除供应商信息")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:remove')")
    @Log(title = "删除供应商信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(supplierInfoService.deleteSupplierInfoByIds(ids));
    }

    /**
     * 审批供应商信息
     */
    @ApiOperation("审批供应商信息")
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:audit')")
    @Log(title = "审批供应商信息", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody SupplierInfo supplierInfo, @RequestParam String opt)
    {
        supplierInfo.setModifier(getUsername());
        supplierInfo.setModificationTime(DateUtils.getNowDate());
        supplierInfo.setApprover(getUsername());
        supplierInfo.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            supplierInfo.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            supplierInfo.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(supplierInfoService.updateFormStatus(supplierInfo, opt));
    }

    /**
     * 提交供应商信息
     */
    @ApiOperation("提交供应商信息")
    @PreAuthorize("@ss.hasPermi('stock:supplierInfo:edit')")
    @Log(title = "提交供应商信息", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody SupplierInfo supplierInfo, @RequestParam String opt)
    {
        supplierInfo.setModifier(getUsername());
        supplierInfo.setModificationTime(DateUtils.getNowDate());
        if(supplierInfo.getId() == null) {
            supplierInfo.setCreator(getUsername());
            supplierInfo.setCreationTime(DateUtils.getNowDate());
            supplierInfo.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(supplierInfoService.insertSupplierInfo(supplierInfo));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                supplierInfo.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                supplierInfo.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(supplierInfoService.updateFormStatus(supplierInfo, opt));
            }
            return toAjax(supplierInfoService.updateSupplierInfoWithoutNullCheck(supplierInfo));
        }
    }

}

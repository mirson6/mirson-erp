package com.ruoyi.web.controller.finance;

import java.math.BigDecimal;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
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

import com.ruoyi.stock.domain.ReceiptMain;
import com.ruoyi.stock.service.IReceiptMainService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收款单管理Controller
 * 
 * @author ruoyi
 * @date 2024-06-25
 */
@Api("收款单管理")
@RestController
@RequestMapping("/stock/receiptMain")
public class ReceiptMainController extends BaseController
{
    @Autowired
    private IReceiptMainService receiptMainService;

    /**
     * 查询收款单管理列表
     */
    @ApiOperation("获取收款单管理列表")
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:query')")
    @GetMapping("/list")
    public TableDataInfo list(ReceiptMain receiptMain)
    {
        startPage();
        List<ReceiptMain> list = receiptMainService.selectReceiptMainList(receiptMain);
        return getDataTable(list);
    }

    /**
     * 导出收款单管理列表
     */
    @ApiOperation("导出收款单管理列表")
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:export')")
    @Log(title = "导出收款单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReceiptMain receiptMain)
    {
        List<ReceiptMain> list = receiptMainService.selectReceiptMainList(receiptMain);
        ExcelUtil<ReceiptMain> util = new ExcelUtil<ReceiptMain>(ReceiptMain.class);
        util.exportExcel(response, list, "收款单管理数据");
    }

    /**
     * 获取收款单管理详细信息
     */
    @ApiOperation("获取收款单管理详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(receiptMainService.selectReceiptMainById(id));
    }

    /**
     * 新增收款单管理
     */
    @ApiOperation("新增收款单管理")
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:add')")
    @Log(title = "新增收款单管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReceiptMain receiptMain)
    {
        receiptMain.setCreator(getUsername());
        receiptMain.setModifier(getUsername());
        receiptMain.setCreationTime(DateUtils.getNowDate());
        receiptMain.setModificationTime(DateUtils.getNowDate());
        receiptMainService.insertReceiptMain(receiptMain);
        return AjaxResult.success(receiptMain.getId());
    }

    /**
     * 修改收款单管理
     */
    @ApiOperation("修改收款单管理")
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:edit')")
    @Log(title = "修改收款单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReceiptMain receiptMain)
    {
        receiptMain.setModifier(getUsername());
        receiptMain.setModificationTime(DateUtils.getNowDate());
        return toAjax(receiptMainService.updateReceiptMainWithoutNullCheck(receiptMain));
    }

    /**
     * 删除收款单管理
     */
    @ApiOperation("删除收款单管理")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:remove')")
    @Log(title = "删除收款单管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(receiptMainService.deleteReceiptMainByIds(ids));
    }

    /**
     * 审批收款单管理
     */
    @ApiOperation("审批收款单管理")
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:audit')")
    @Log(title = "审批收款单管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ReceiptMain receiptMain, @RequestParam String opt)
    {
        receiptMain.setModifier(getUsername());
        receiptMain.setModificationTime(DateUtils.getNowDate());
        receiptMain.setApprover(getUsername());
        receiptMain.setApprovalDate(DateUtils.getNowDate());
        return toAjax(receiptMainService.approve(receiptMain, opt));
    }

    /**
     * 核销完成收款单
     */
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:add')")
    @PostMapping(value = "/completeVerification")
    public AjaxResult completeVerification(Long id, BigDecimal amount)
    {
        return AjaxResult.success(receiptMainService.completeVerification(id, amount, getUsername() ));
    }


    /**
     * 提交收款单管理
     */
    @ApiOperation("提交收款单管理")
    @PreAuthorize("@ss.hasPermi('stock:receiptMain:edit')")
    @Log(title = "提交收款单管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ReceiptMain receiptMain, @RequestParam String opt)
    {
        receiptMain.setModifier(getUsername());
        receiptMain.setModificationTime(DateUtils.getNowDate());
        if(receiptMain.getId() == null) {
            receiptMain.setCreator(getUsername());
            receiptMain.setCreationTime(DateUtils.getNowDate());
            receiptMain.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            receiptMainService.insertReceiptMain(receiptMain);
            return AjaxResult.success(receiptMain.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                receiptMain.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                receiptMain.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(receiptMainService.updateFormStatus(receiptMain, opt));
            }
            return toAjax(receiptMainService.updateReceiptMainWithoutNullCheck(receiptMain));
        }
    }

}

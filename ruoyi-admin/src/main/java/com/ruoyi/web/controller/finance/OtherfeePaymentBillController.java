package com.ruoyi.web.controller.finance;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.ConstantsUtil;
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
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.domain.OtherfeePaymentBill;
import com.ruoyi.stock.service.IOtherfeePaymentBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 其他费用付款单Controller
 * 
 * @author ruoyi
 * @date 2024-06-23
 */
@Api("其他费用付款单")
@RestController
@RequestMapping("/stock/otherfeePaymentBill")
public class OtherfeePaymentBillController extends BaseController
{
    @Autowired
    private IOtherfeePaymentBillService otherfeePaymentBillService;

    /**
     * 查询其他费用付款单列表
     */
    @ApiOperation("获取其他费用付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:query')")
    @GetMapping("/list")
    public TableDataInfo list(OtherfeePaymentBill otherfeePaymentBill)
    {
        startPage();
        List<OtherfeePaymentBill> list = otherfeePaymentBillService.selectOtherfeePaymentBillList(otherfeePaymentBill);
        return getDataTable(list);
    }

    /**
     * 导出其他费用付款单列表
     */
    @ApiOperation("导出其他费用付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:export')")
    @Log(title = "导出其他费用付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OtherfeePaymentBill otherfeePaymentBill)
    {
        List<OtherfeePaymentBill> list = otherfeePaymentBillService.selectOtherfeePaymentBillList(otherfeePaymentBill);
        if(null != list && list.size() > 0) {
            for(OtherfeePaymentBill bill : list) {
                bill.setFormStatus(ConstantsUtil.cvt2Status(bill.getFormStatus()));
            }
        }
        ExcelUtil<OtherfeePaymentBill> util = new ExcelUtil<OtherfeePaymentBill>(OtherfeePaymentBill.class);
        util.exportExcel(response, list, "其他费用付款单数据");
    }

    /**
     * 获取其他费用付款单详细信息
     */
    @ApiOperation("获取其他费用付款单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(otherfeePaymentBillService.selectOtherfeePaymentBillById(source, id));
    }

    /**
     * 新增其他费用付款单
     */
    @ApiOperation("新增其他费用付款单")
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:add')")
    @Log(title = "新增其他费用付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OtherfeePaymentBill otherfeePaymentBill)
    {
        otherfeePaymentBill.setCreator(getUsername());
        otherfeePaymentBill.setModifier(getUsername());
        otherfeePaymentBill.setCreationTime(DateUtils.getNowDate());
        otherfeePaymentBill.setModificationTime(DateUtils.getNowDate());
        otherfeePaymentBillService.insertOtherfeePaymentBill(otherfeePaymentBill, getLoginUser());
        return AjaxResult.success(otherfeePaymentBill.getId());
    }

    /**
     * 修改其他费用付款单
     */
    @ApiOperation("修改其他费用付款单")
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:edit')")
    @Log(title = "修改其他费用付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OtherfeePaymentBill otherfeePaymentBill)
    {
        otherfeePaymentBill.setModifier(getUsername());
        otherfeePaymentBill.setModificationTime(DateUtils.getNowDate());
        return toAjax(otherfeePaymentBillService.updateOtherfeePaymentBillWithoutNullCheck(otherfeePaymentBill));
    }

    /**
     * 删除其他费用付款单
     */
    @ApiOperation("删除其他费用付款单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:remove')")
    @Log(title = "删除其他费用付款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(otherfeePaymentBillService.deleteOtherfeePaymentBillByIds(ids));
    }

    /**
     * 审批其他费用付款单
     */
    @ApiOperation("审批其他费用付款单")
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:audit')")
    @Log(title = "审批其他费用付款单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody OtherfeePaymentBill otherfeePaymentBill, @RequestParam String opt)
    {
        otherfeePaymentBill.setModifier(getUsername());
        otherfeePaymentBill.setModificationTime(DateUtils.getNowDate());
        otherfeePaymentBill.setApprover(getUsername());
        otherfeePaymentBill.setApprovalDate(DateUtils.getNowDate());
        return toAjax(otherfeePaymentBillService.approve(otherfeePaymentBill, opt));
    }

    /**
     * 提交其他费用付款单
     */
    @ApiOperation("提交其他费用付款单")
    @PreAuthorize("@ss.hasPermi('stock:otherfeePaymentBill:edit')")
    @Log(title = "提交其他费用付款单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody OtherfeePaymentBill otherfeePaymentBill, @RequestParam String opt)
    {
        otherfeePaymentBill.setModifier(getUsername());
        otherfeePaymentBill.setModificationTime(DateUtils.getNowDate());
        if(otherfeePaymentBill.getId() == null) {
            otherfeePaymentBill.setCreator(getUsername());
            otherfeePaymentBill.setCreationTime(DateUtils.getNowDate());
            otherfeePaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            otherfeePaymentBillService.insertOtherfeePaymentBill(otherfeePaymentBill, getLoginUser());
            return AjaxResult.success(otherfeePaymentBill.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                otherfeePaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                otherfeePaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(otherfeePaymentBillService.updateFormStatus(otherfeePaymentBill, opt));
            }
            return toAjax(otherfeePaymentBillService.updateOtherfeePaymentBillWithoutNullCheck(otherfeePaymentBill));
        }
    }

}

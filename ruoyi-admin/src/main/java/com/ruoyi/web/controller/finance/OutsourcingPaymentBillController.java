package com.ruoyi.web.controller.finance;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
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

import com.ruoyi.stock.domain.OutsourcingPaymentBill;
import com.ruoyi.stock.service.IOutsourcingPaymentBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 委外付款单Controller
 * 
 * @author ruoyi
 * @date 2024-05-02
 */
@Api("委外付款单")
@RestController
@RequestMapping("/stock/outsourcingPaymentBill")
public class OutsourcingPaymentBillController extends BaseController
{
    @Autowired
    private IOutsourcingPaymentBillService outsourcingPaymentBillService;

    @Autowired
    private IAssistService assistService;

    /**
     * 查询委外付款单列表
     */
    @ApiOperation("获取委外付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:query')")
    @GetMapping("/list")
    public TableDataInfo list(OutsourcingPaymentBill outsourcingPaymentBill)
    {
        startPage();
        List<OutsourcingPaymentBill> list = outsourcingPaymentBillService.selectOutsourcingPaymentBillList(outsourcingPaymentBill);
        return getDataTable(list);
    }

    /**
     * 导出委外付款单列表
     */
    @ApiOperation("导出委外付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:export')")
    @Log(title = "导出委外付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutsourcingPaymentBill outsourcingPaymentBill)
    {
        List<OutsourcingPaymentBill> list = outsourcingPaymentBillService.selectOutsourcingPaymentBillList(outsourcingPaymentBill);
        ExcelUtil<OutsourcingPaymentBill> util = new ExcelUtil<OutsourcingPaymentBill>(OutsourcingPaymentBill.class);
        util.exportExcel(response, list, "委外付款单数据");
    }


    /**
     * 生成月结单
     */
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:generate')")
    @PostMapping(value = "/generateMonthStatement")
    public AjaxResult generateMonthStatement(Long id)
    {
        return AjaxResult.success(outsourcingPaymentBillService.generateMonthStatement(id, getUsername() ));
    }


    /**
     * 获取委外付款单详细信息
     */
    @ApiOperation("获取委外付款单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(outsourcingPaymentBillService.selectOutsourcingPaymentBillById(id, source));
    }

    /**
     * 新增委外付款单
     */
    @ApiOperation("新增委外付款单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:add')")
    @Log(title = "新增委外付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutsourcingPaymentBill outsourcingPaymentBill)
    {
        outsourcingPaymentBill.setCreator(getUsername());
        outsourcingPaymentBill.setModifier(getUsername());
        outsourcingPaymentBill.setCreationTime(DateUtils.getNowDate());
        outsourcingPaymentBill.setModificationTime(DateUtils.getNowDate());
        outsourcingPaymentBillService.insertOutsourcingPaymentBill(outsourcingPaymentBill);
        return AjaxResult.success(outsourcingPaymentBill.getId());
    }

    /**
     * 修改委外付款单
     */
    @ApiOperation("修改委外付款单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:edit')")
    @Log(title = "修改委外付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutsourcingPaymentBill outsourcingPaymentBill)
    {
        outsourcingPaymentBill.setModifier(getUsername());
        outsourcingPaymentBill.setModificationTime(DateUtils.getNowDate());
        return toAjax(outsourcingPaymentBillService.updateOutsourcingPaymentBillWithoutNullCheck(outsourcingPaymentBill));
    }

    /**
     * 删除委外付款单
     */
    @ApiOperation("删除委外付款单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:remove')")
    @Log(title = "删除委外付款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(outsourcingPaymentBillService.deleteOutsourcingPaymentBillByIds(ids));
    }

    /**
     * 审批委外付款单
     */
    @ApiOperation("审批委外付款单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:audit')")
    @Log(title = "审批委外付款单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody OutsourcingPaymentBill outsourcingPaymentBill, @RequestParam String opt)
    {
        outsourcingPaymentBill.setModifier(getUsername());
        outsourcingPaymentBill.setModificationTime(DateUtils.getNowDate());
        outsourcingPaymentBill.setApprover(getUsername());
        outsourcingPaymentBill.setApprovalDate(DateUtils.getNowDate());
        return toAjax(outsourcingPaymentBillService.approve(outsourcingPaymentBill, opt));
    }

    /**
     * 付款完成
     */
    @ApiOperation("委外付款完成操作")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:complete')")
    @Log(title = "委外付款完成操作", businessType = BusinessType.APPROVE)
    @PostMapping("/paymentCompleted")
    public AjaxResult paymentCompleted(@RequestBody OutsourcingPaymentBill outsourcingPaymentBill)
    {
        outsourcingPaymentBill.setModifier(getUsername());
        outsourcingPaymentBill.setModificationTime(DateUtils.getNowDate());
        outsourcingPaymentBill.setPaymentStatus(Constants.PAYMENT_COMPLETE);
        outsourcingPaymentBill.setPaymentDate(DateUtils.getNowDate());
        return toAjax(outsourcingPaymentBillService.updatePaymentStatus(outsourcingPaymentBill));
    }



    /**
     * 提交委外付款单
     */
    @ApiOperation("提交委外付款单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:edit')")
    @Log(title = "提交委外付款单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody OutsourcingPaymentBill outsourcingPaymentBill, @RequestParam String opt)
    {
        outsourcingPaymentBill.setModifier(getUsername());
        outsourcingPaymentBill.setModificationTime(DateUtils.getNowDate());
        if(outsourcingPaymentBill.getId() == null) {
            outsourcingPaymentBill.setCreator(getUsername());
            outsourcingPaymentBill.setCreationTime(DateUtils.getNowDate());
            outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            outsourcingPaymentBill.setPaymentNumber(assistService.getAndUpdatePaymentNo());
            outsourcingPaymentBillService.insertOutsourcingPaymentBill(outsourcingPaymentBill);
            return AjaxResult.success(outsourcingPaymentBill.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                outsourcingPaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(outsourcingPaymentBillService.updateFormStatus(outsourcingPaymentBill, opt));
            }
            return toAjax(outsourcingPaymentBillService.updateOutsourcingPaymentBillWithoutNullCheck(outsourcingPaymentBill));
        }
    }

}

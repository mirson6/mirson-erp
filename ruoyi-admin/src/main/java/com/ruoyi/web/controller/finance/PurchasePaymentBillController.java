package com.ruoyi.web.controller.finance;

import java.util.Date;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.ConstantsUtil;
import com.ruoyi.stock.domain.OutsourcingPaymentBill;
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

import com.ruoyi.stock.domain.PurchasePaymentBill;
import com.ruoyi.stock.service.IPurchasePaymentBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 采购付款单Controller
 * 
 * @author ruoyi
 * @date 2024-06-21
 */
@Api("采购付款单")
@RestController
@RequestMapping("/stock/purchasePaymentBill")
public class PurchasePaymentBillController extends BaseController
{
    @Autowired
    private IPurchasePaymentBillService purchasePaymentBillService;

    /**
     * 查询采购付款单列表
     */
    @ApiOperation("获取采购付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:query')")
    @GetMapping("/list")
    public TableDataInfo list(PurchasePaymentBill purchasePaymentBill)
    {
        startPage();
        List<PurchasePaymentBill> list = purchasePaymentBillService.selectPurchasePaymentBillList(purchasePaymentBill);
        return getDataTable(list);
    }

    /**
     * 生成月结单
     */
    @PreAuthorize("@ss.hasPermi('stock:outsourcingPaymentBill:generate')")
    @PostMapping(value = "/generateMonthStatement")
    public AjaxResult generateMonthStatement(Long id)
    {
        return AjaxResult.success(purchasePaymentBillService.generateMonthStatement(id, getUsername() ));
    }

    /**
     * 导出采购付款单列表
     */
    @ApiOperation("导出采购付款单列表")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:export')")
    @Log(title = "导出采购付款单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, PurchasePaymentBill purchasePaymentBill)
    {
        List<PurchasePaymentBill> list = purchasePaymentBillService.selectPurchasePaymentBillList(purchasePaymentBill);
        if(null != list && list.size() > 0) {
            for(PurchasePaymentBill bill : list) {
                bill.setFormStatus(ConstantsUtil.cvt2Status(bill.getFormStatus()));
            }
        }
        ExcelUtil<PurchasePaymentBill> util = new ExcelUtil<PurchasePaymentBill>(PurchasePaymentBill.class);
        util.exportExcel(response, list, "采购付款单数据");
    }

    /**
     * 获取采购付款单详细信息
     */
    @ApiOperation("获取采购付款单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(purchasePaymentBillService.selectPurchasePaymentBillById(source, id));
    }

    /**
     * 新增采购付款单
     */
    @ApiOperation("新增采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:add')")
    @Log(title = "新增采购付款单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody PurchasePaymentBill purchasePaymentBill)
    {
        purchasePaymentBill.setCreator(getUsername());
        purchasePaymentBill.setModifier(getUsername());
        purchasePaymentBill.setCreationTime(DateUtils.getNowDate());
        purchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        purchasePaymentBillService.insertPurchasePaymentBill(purchasePaymentBill);
        return AjaxResult.success(purchasePaymentBill.getId());
    }

    /**
     * 修改采购付款单
     */
    @ApiOperation("修改采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:edit')")
    @Log(title = "修改采购付款单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody PurchasePaymentBill purchasePaymentBill)
    {
        purchasePaymentBill.setModifier(getUsername());
        purchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        return toAjax(purchasePaymentBillService.updatePurchasePaymentBillWithoutNullCheck(purchasePaymentBill));
    }

    /**
     * 删除采购付款单
     */
    @ApiOperation("删除采购付款单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:remove')")
    @Log(title = "删除采购付款单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(purchasePaymentBillService.deletePurchasePaymentBillByIds(ids));
    }

    /**
     * 审批采购付款单
     */
    @ApiOperation("审批采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:audit')")
    @Log(title = "审批采购付款单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody PurchasePaymentBill purchasePaymentBill, @RequestParam String opt)
    {
        purchasePaymentBill.setModifier(getUsername());
        purchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        purchasePaymentBill.setApprover(getUsername());
        purchasePaymentBill.setApprovalDate(DateUtils.getNowDate());
        return toAjax(purchasePaymentBillService.approve(purchasePaymentBill, opt));
    }

    /**
     * 付款完成
     */
    @ApiOperation("采购付款完成操作")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:audit')")
    @Log(title = "采购付款完成操作", businessType = BusinessType.APPROVE)
    @PostMapping("/paymentCompleted")
    public AjaxResult paymentCompleted(@RequestBody PurchasePaymentBill purchasePaymentBill)
    {
        purchasePaymentBill.setModifier(getUsername());
        purchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        purchasePaymentBill.setPaymentStatus(Constants.PAYMENT_COMPLETE);
        purchasePaymentBill.setPaymentDate(DateUtils.getNowDate());
        return toAjax(purchasePaymentBillService.updatePaymentStatus(purchasePaymentBill));
    }

    /**
     * 提交采购付款单
     */
    @ApiOperation("提交采购付款单")
    @PreAuthorize("@ss.hasPermi('stock:purchasePaymentBill:edit')")
    @Log(title = "提交采购付款单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody PurchasePaymentBill purchasePaymentBill, @RequestParam String opt)
    {
        purchasePaymentBill.setModifier(getUsername());
        purchasePaymentBill.setModificationTime(DateUtils.getNowDate());
        if(purchasePaymentBill.getId() == null) {
            purchasePaymentBill.setCreator(getUsername());
            purchasePaymentBill.setCreationTime(DateUtils.getNowDate());
            purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            purchasePaymentBillService.insertPurchasePaymentBill(purchasePaymentBill);
            return AjaxResult.success(purchasePaymentBill.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                purchasePaymentBill.setApplicant(purchasePaymentBill.getCreator());
                purchasePaymentBill.setDocumentDate(new Date());
                purchasePaymentBill.setPaymentStatus(Constants.PAYMENT_INIT);
                purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                purchasePaymentBill.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(purchasePaymentBillService.updateFormStatus(purchasePaymentBill, opt));
            }
            return toAjax(purchasePaymentBillService.updatePurchasePaymentBillWithoutNullCheck(purchasePaymentBill));
        }
    }

}

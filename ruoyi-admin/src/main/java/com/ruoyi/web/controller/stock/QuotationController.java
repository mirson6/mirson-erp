package com.ruoyi.web.controller.stock;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;

import com.github.pagehelper.Page;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.page.MobileDataInfo;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.stock.domain.BomMain;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import com.ruoyi.stock.domain.QuotationDetails;
import com.ruoyi.stock.service.IBomMainService;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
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

import com.ruoyi.stock.domain.Quotation;
import com.ruoyi.stock.service.IQuotationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 报价单Controller
 *
 * @author ruoyi
 * @date 2024-02-11
 */
@Api("报价单")
@RestController
@RequestMapping("/stock/quotationMain")
public class QuotationController extends BaseController
{
    @Autowired
    private IQuotationService quotationService;

    @Autowired
    private IBomMainService bomMainService;


    /**
     * 查询报价单列表
     */
    @ApiOperation("获取报价单列表")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:query')")
    @GetMapping("/list")
    public TableDataInfo list(Quotation quotation)
    {
        startPage();
        List<Quotation> list = quotationService.selectQuotationList(quotation);
        return getDataTable(list);
    }


    /**
     * 查询报价单列表(移动端)
     */
    @ApiOperation("获取报价单列表")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:query')")
    @GetMapping("/mlist")
    public AjaxResult mlist(Quotation quotation)
    {
        Page page = startPage();
        List<Quotation> list = quotationService.selectQuotationList(quotation);
        getDataTable(list);
        MobileDataInfo mobileDataInfo = new MobileDataInfo(page);
        return AjaxResult.success(mobileDataInfo);
    }


    /**
     * 导出报价单列表
     */
    @ApiOperation("导出报价单列表")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:export')")
    @Log(title = "导出报价单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Quotation quotation)
    {
        Workbook workbook = quotationService.generateExportWorkbook(quotation);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        try {
            if(null != workbook) {
                workbook.write(response.getOutputStream());
            }
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        } finally {
            IOUtils.closeQuietly(workbook);
        }
    }

    /**
     * 获取报价单详细信息
     */
    @ApiOperation("获取报价单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(quotationService.selectQuotationById(id));
    }


    /**
     * 扫描获取产品货号详细信息(移动端)
     */
    @ApiOperation("扫描获取产品货号详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:query')")
    @RequestMapping(value = "/product/mobile")
    public AjaxResult getProductMobile(@RequestParam("keyword") String keyword)
    {
        BomMain bomMain = new BomMain();
        bomMain.setMaterialCode(keyword);
        List<BomMain> bomMainList = bomMainService.selectSalesBomMainList(bomMain);
        if(null != bomMainList && bomMainList.size() > 0) {
            bomMain = bomMainList.get(0);
            QuotationDetails details = new QuotationDetails();
            details.setProductNumber(bomMain.getMaterialCode());
            details.setProductColorNumber(bomMain.getProductColorNumber());
            details.setMaterialDescription(bomMain.getMaterialDescription() == null ? bomMain.getMaterialName() : bomMain.getMaterialDescription());
            return AjaxResult.success(details);
        }
        return AjaxResult.error("没有找到产品货号.");
    }


    /**
     * 新增报价单
     */
    @ApiOperation("新增报价单")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:add')")
    @Log(title = "新增报价单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Quotation quotation)
    {
        quotation.setCreator(getUsername());
        quotation.setModifier(getUsername());
        quotation.setCreationTime(DateUtils.getNowDate());
        quotation.setModificationTime(DateUtils.getNowDate());
        quotationService.insertQuotation(quotation);
        return AjaxResult.success(quotation.getId());
    }

    /**
     * 新增报价单(移动端)
     */
    @ApiOperation("新增报价单(移动端)")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:add')")
    @Log(title = "新增报价单(移动端)", businessType = BusinessType.INSERT)
    @PostMapping("/mobile")
    public AjaxResult addMobile(@RequestBody Quotation quotation)
    {
        quotation.setCreator(getUsername());
        quotation.setModifier(getUsername());
        quotation.setCreationTime(DateUtils.getNowDate());
        quotation.setModificationTime(DateUtils.getNowDate());
        quotationService.insertQuotationMobile(quotation);
        return AjaxResult.success(quotation.getId());
    }

    /**
     * 修改报价单
     */
    @ApiOperation("修改报价单")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:edit')")
    @Log(title = "修改报价单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Quotation quotation)
    {
        quotation.setModifier(getUsername());
        quotation.setModificationTime(DateUtils.getNowDate());
        return toAjax(quotationService.updateQuotationWithoutNullCheck(quotation));
    }

    /**
     * 修改报价单(移动端)
     */
    @ApiOperation("修改报价单(移动端)")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:edit')")
    @Log(title = "修改报价单(移动端)", businessType = BusinessType.UPDATE)
    @PutMapping("/mobile")
    public AjaxResult editMobile(@RequestBody Quotation quotation)
    {
        quotation.setModifier(getUsername());
        quotation.setModificationTime(DateUtils.getNowDate());
        return toAjax(quotationService.updateQuotationMobile(quotation));
    }


    /**
     * 删除报价单
     */
    @ApiOperation("删除报价单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:remove')")
    @Log(title = "删除报价单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(quotationService.deleteQuotationByIds(ids));
    }

    /**
     * 审批报价单
     */
    @ApiOperation("审批报价单")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:audit')")
    @Log(title = "审批报价单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody Quotation quotation, @RequestParam String opt)
    {
        quotation.setModifier(getUsername());
        quotation.setModificationTime(DateUtils.getNowDate());
        quotation.setApprover(getUsername());
        quotation.setApprovalDate(DateUtils.getNowDate());

        if("Y".equalsIgnoreCase(opt)) {
            quotation.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            quotation.setFormStatus(Constants.BILL_STATUS_INIT);
        }
        return toAjax(quotationService.updateQuotation(quotation));
    }

    /**
     * 提交报价单
     */
    @ApiOperation("提交报价单")
    @PreAuthorize("@ss.hasPermi('stock:quotationMain:edit')")
    @Log(title = "提交报价单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody Quotation quotation, @RequestParam String opt)
    {
        quotation.setModifier(getUsername());
        quotation.setModificationTime(DateUtils.getNowDate());
        if(quotation.getId() == null) {
            quotation.setCreator(getUsername());
            quotation.setCreationTime(DateUtils.getNowDate());
            quotation.setFormStatus(Constants.BILL_STATUS_INIT);
            quotationService.insertQuotation(quotation);
            return AjaxResult.success(quotation.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                quotation.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                quotation.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(quotationService.updateQuotationWithoutNullCheck(quotation));
        }
    }

}

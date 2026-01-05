package com.ruoyi.web.controller.stock;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.CommonUtils;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.Quotation;
import com.ruoyi.stock.domain.vo.QuotationDetailVO;
import com.ruoyi.stock.domain.vo.export.ExportQuotationDetail;
import com.ruoyi.stock.service.IQuotationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 报价单明细Controller
 *
 * @author ruoyi
 * @date 2023-12-21
 */
@RestController
@RequestMapping("/stock/quotationDetail")
public class QuotationDetailController extends BaseController
{
    @Autowired
    private IQuotationService quotationService;

    /**
     * 查询报价单列表
     */
    @PreAuthorize("@ss.hasPermi('stock:quotationDetail:query')")
    @GetMapping("/list")
    public TableDataInfo list(Quotation quotation)
    {
        startPage();
        List<QuotationDetailVO> list = quotationService.selectQuotationDetailList(quotation);
        return getDataTable(list);
    }

    /**
     * 导出报价单列表
     */
    @PreAuthorize("@ss.hasPermi('stock:quotationDetail:export')")
    @Log(title = "报价单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Quotation quotation)
    {
        List<QuotationDetailVO> list = quotationService.selectQuotationDetailList(quotation);
        List<ExportQuotationDetail> exportList = new ArrayList<>();
        if(null != list && list.size() > 0) {
            for(QuotationDetailVO vo : list) {
                ExportQuotationDetail export = new ExportQuotationDetail();
                BeanUtils.copyBeanProp(export, vo);
                export.setFormStatus(CommonUtils.convertStatus(vo.getMainFormStatus()));
                exportList.add(export);
            }
        }
        ExcelUtil<ExportQuotationDetail> util = new ExcelUtil<ExportQuotationDetail>(ExportQuotationDetail.class);
        util.exportExcel(response, exportList, "报价单数据");
    }

    /**
     * 获取报价单详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:quotationDetail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(quotationService.selectQuotationById(id));
    }

    /**
     * 新增报价单
     */
    @PreAuthorize("@ss.hasPermi('stock:quotationDetail:add')")
    @Log(title = "报价单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Quotation quotation)
    {
        quotation.setCreator(getUsername());
        quotation.setModifier(getUsername());
        quotation.setCreationTime(DateUtils.getNowDate());
        quotation.setModificationTime(DateUtils.getNowDate());
        return toAjax(quotationService.insertQuotation(quotation));
    }

    /**
     * 修改报价单
     */
    @PreAuthorize("@ss.hasPermi('stock:quotationDetail:edit')")
    @Log(title = "报价单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Quotation quotation)
    {
        quotation.setModifier(getUsername());
        quotation.setModificationTime(DateUtils.getNowDate());
        return toAjax(quotationService.updateQuotation(quotation));
    }

    /**
     * 删除报价单
     */
    @PreAuthorize("@ss.hasPermi('stock:quotationDetail:remove')")
    @Log(title = "报价单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(quotationService.deleteQuotationByIds(ids));
    }
}

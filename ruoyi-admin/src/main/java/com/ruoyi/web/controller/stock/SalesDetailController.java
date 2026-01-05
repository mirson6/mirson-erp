package com.ruoyi.web.controller.stock;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.vo.SalesDetailVO;
import com.ruoyi.stock.service.ISalesDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 销售订单明细查询Controller
 * 
 * @author ruoyi
 * @date 2023-12-22
 */
@RestController
@RequestMapping("/stock/salesDetail")
public class SalesDetailController extends BaseController
{
    @Autowired
    private ISalesDetailService salesDetailService;

    /**
     * 查询销售订单明细查询列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesDetail:query')")
    @GetMapping("/list")
    public TableDataInfo list(SalesDetailVO salesDetailVO)
    {
        startPage();
        List<SalesDetailVO> list = salesDetailService.selectSalesDetailList(salesDetailVO);
        return getDataTable(list);
    }

    /**
     * 导出销售订单明细查询列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesDetail:export')")
    @Log(title = "销售订单明细查询", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesDetailVO salesDetailVO)
    {
        List<SalesDetailVO> list = salesDetailService.selectSalesDetailList(salesDetailVO);
        ExcelUtil<SalesDetailVO> util = new ExcelUtil<SalesDetailVO>(SalesDetailVO.class);
        util.exportExcel(response, list, "销售订单明细查询数据");
    }

    /**
     * 获取销售订单明细查询详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:salesDetail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(salesDetailService.selectSalesDetailById(id));
    }

    /**
     * 新增销售订单明细查询
     */
    @PreAuthorize("@ss.hasPermi('stock:salesDetail:add')")
    @Log(title = "销售订单明细查询", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesDetail salesDetail)
    {
        salesDetail.setCreator(getUsername());
        salesDetail.setModifier(getUsername());
        salesDetail.setCreationTime(DateUtils.getNowDate());
        salesDetail.setModificationTime(DateUtils.getNowDate());
        return toAjax(salesDetailService.insertSalesDetail(salesDetail));
    }

    /**
     * 修改销售订单明细查询
     */
    @PreAuthorize("@ss.hasPermi('stock:salesDetail:edit')")
    @Log(title = "销售订单明细查询", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesDetail salesDetail)
    {
        salesDetail.setModifier(getUsername());
        salesDetail.setModificationTime(DateUtils.getNowDate());
        return toAjax(salesDetailService.updateSalesDetail(salesDetail));
    }

    /**
     * 删除销售订单明细查询
     */
    @PreAuthorize("@ss.hasPermi('stock:salesDetail:remove')")
    @Log(title = "销售订单明细查询", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(salesDetailService.deleteSalesDetailByIds(ids));
    }
}

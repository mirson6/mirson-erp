package com.ruoyi.web.controller.sales;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.SalesMain;
import com.ruoyi.stock.service.ISalesMainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 销售合同修改Controller
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
@RestController
@RequestMapping("/stock/salesContractModification")
public class SalesContractModificationController extends BaseController
{
    @Autowired
    private ISalesMainService salesMainService;

    /**
     * 查询销售合同管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesContractModification:query')")
    @GetMapping("/list")
    public TableDataInfo list(SalesMain salesMain)
    {
        startPage();
        List<SalesMain> list = salesMainService.selectSalesMainList(salesMain);
        return getDataTable(list);
    }

    /**
     * 导出销售合同管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesContractModification:export')")
    @Log(title = "销售合同管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesMain salesMain)
    {
        List<SalesMain> list = salesMainService.selectSalesMainList(salesMain);
        ExcelUtil<SalesMain> util = new ExcelUtil<SalesMain>(SalesMain.class);
        util.exportExcel(response, list, "销售合同管理数据");
    }

    /**
     * 获取销售合同管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:salesContractModification:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(salesMainService.selectSalesMainById(id));
    }

    /**
     * 新增销售合同管理
     */
    @PreAuthorize("@ss.hasPermi('stock:salesContractModification:add')")
    @Log(title = "销售合同管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesMain salesMain)
    {
        return toAjax(salesMainService.insertSalesMain(salesMain));
    }

    /**
     * 修改销售合同管理
     */
    @PreAuthorize("@ss.hasPermi('stock:salesContractModification:edit')")
    @Log(title = "销售合同管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesMain salesMain)
    {
        return toAjax(salesMainService.updateSalesMain(salesMain));
    }

    /**
     * 删除销售合同管理
     */
    @PreAuthorize("@ss.hasPermi('stock:salesContractModification:remove')")
    @Log(title = "销售合同管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(salesMainService.deleteSalesMainByIds(ids));
    }
}

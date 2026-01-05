package com.ruoyi.web.controller.sample;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.vo.SalesDetailVO;
import com.ruoyi.stock.service.ISalesDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 历史下单明细查询Controller
 * 
 * @author ruoyi
 * @date 2023-12-22
 */
@RestController
@RequestMapping("/stock/sampleHistory")
public class SampleHistoryController extends BaseController
{
    @Autowired
    private ISalesDetailService salesDetailService;

    /**
     * 查询历史下单明细查询列表
     */
    @PreAuthorize("@ss.hasPermi('stock:sampleHistory:query')")
    @GetMapping("/list")
    public TableDataInfo list(SalesDetailVO salesDetailVO)
    {
        startPage();
        List<SalesDetailVO> list = salesDetailService.selectSampleHistoryList(salesDetailVO);
        return getDataTable(list);
    }

    /**
     * 导出历史下单明细查询列表
     */
    @PreAuthorize("@ss.hasPermi('stock:sampleHistory:export')")
    @Log(title = "历史下单明细查询", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesDetailVO sampleHistoryVO)
    {
        List<SalesDetailVO> list = salesDetailService.selectSalesDetailList(sampleHistoryVO);
        ExcelUtil<SalesDetailVO> util = new ExcelUtil<SalesDetailVO>(SalesDetailVO.class);
        util.exportExcel(response, list, "历史下单明细查询数据");
    }

    /**
     * 获取历史下单明细查询详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sampleHistory:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(salesDetailService.selectSalesDetailById(id));
    }

}

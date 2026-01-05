package com.ruoyi.web.controller.sales;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.SalesMain;
import com.ruoyi.stock.service.ISalesMainService;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/**
 * 销售合同管理Controller
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
@RestController
@RequestMapping("/stock/saleContract")
public class SalesContractController extends BaseController
{
    @Autowired
    private ISalesMainService salesMainService;

    /**
     * 查询销售合同管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:query')")
    @GetMapping("/list")
    public TableDataInfo list(SalesMain salesMain)
    {
        startPage();
        List<SalesMain> list = salesMainService.selectSalesMainList(salesMain);
        return getDataTable(list);
    }

    /**
     * 根据销售合同ID获取销售明细数据
     */
    @GetMapping(value = "/getSalesDetailList/{id}")
    public AjaxResult getSalesDetailList(@PathVariable("id") Long id){
        return AjaxResult.success(salesMainService.getSalesDetailList(id));
    }

    /**
     * 导出销售合同管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:export')")
    @Log(title = "销售合同管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesMain salesMain, Long id, String layoutStyle)
    {
        Workbook workbook = salesMainService.generateExportWorkbook(id, layoutStyle);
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
     * 获取销售合同管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(salesMainService.selectSalesMainById(id));
    }

    /**
     * 新增销售合同管理
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:add')")
    @Log(title = "销售合同管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesMain salesMain)
    {
        salesMain.setCreator(getUsername());
        salesMain.setCreationTime(DateUtils.getNowDate());
        salesMainService.insertSalesMain(salesMain);
        return AjaxResult.success(salesMain.getId());
    }

    /**
     * 修改销售合同管理
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:edit')")
    @Log(title = "销售合同管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesMain salesMain)
    {
        salesMain.setUpdateBy(getUsername());
        salesMain.setUpdateTime(DateUtils.getNowDate());
        return toAjax(salesMainService.updateSalesMain(salesMain));
    }

    /**
     * 提交销售合同
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:edit')")
    @Log(title = "销售合同管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody SalesMain salesMain, @RequestParam String opt)
    {
        salesMain.setModifier(getUsername());
        salesMain.setModificationTime(DateUtils.getNowDate());
        if(salesMain.getId() == null) {
            salesMain.setCreator(getUsername());
            salesMain.setCreationTime(DateUtils.getNowDate());
            salesMain.setFormStatus(Constants.BILL_STATUS_INIT);
            return toAjax(salesMainService.insertSalesMain(salesMain));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                salesMain.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                salesMain.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(salesMainService.updateSalesMain(salesMain));
        }
    }

    /**
     * 审批销售合同
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:audit')")
    @Log(title = "销售合同管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody SalesMain salesMain, @RequestParam String opt)
    {
        salesMain.setModifier(getUsername());
        salesMain.setModificationTime(DateUtils.getNowDate());
        salesMain.setApprover(getUsername());
        salesMain.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            salesMain.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            salesMain.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(salesMainService.approveSalesMain(salesMain));

    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<SalesDetail> util = new ExcelUtil<SalesDetail>(SalesDetail.class);
        util.importTemplateExcel(response, "销售明细");
    }

    /**
     * 删除销售合同管理
     */
    @PreAuthorize("@ss.hasPermi('stock:saleContract:remove')")
    @Log(title = "销售合同管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(salesMainService.deleteSalesMainByIds(ids));
    }
}

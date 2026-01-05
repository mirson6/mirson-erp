package com.ruoyi.web.controller.sales;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.framework.web.exception.GlobalExceptionHandler;
import com.ruoyi.stock.domain.SalesCartonManagement;
import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.service.ISalesCartonManagementService;
import io.swagger.annotations.ApiOperation;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 纸箱管理Controller
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
@RestController
@RequestMapping("/stock/salesCartonManagement")
public class SalesCartonManagementController extends BaseController
{
    private static final Logger log = LoggerFactory.getLogger(SalesCartonManagementController.class);

    @Autowired
    private ISalesCartonManagementService salesCartonManagementService;

    /**
     * 查询纸箱管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:query')")
    @GetMapping("/list")
    public TableDataInfo list(SalesCartonManagement salesCartonManagement)
    {
        startPage();
        List<SalesCartonManagement> list = salesCartonManagementService.selectSalesCartonManagementList(salesCartonManagement);
        return getDataTable(list);
    }

    /**
     * 导出纸箱管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:export')")
    @Log(title = "纸箱管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Long id, String layoutStyle, Long[] ids)
    {
        if(null != ids) {
            Workbook workbook = salesCartonManagementService.batchExport(ids, layoutStyle);
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            try {
                if (null != workbook) {
                    workbook.write(response.getOutputStream());
                }
            } catch (Exception e) {
                log.error("导出Excel异常{}", e.getMessage());
            } finally {
                IOUtils.closeQuietly(workbook);
            }
        }else {
            SalesCartonManagement salesCartonManagement = salesCartonManagementService.selectSalesCartonManagementById(id);
            salesCartonManagement.setLayoutStyle(layoutStyle);
            Workbook workbook = salesCartonManagementService.generateExportWorkbook(salesCartonManagement);
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            try {
                if (null != workbook) {
                    workbook.write(response.getOutputStream());
                }
            } catch (Exception e) {
                log.error("导出Excel异常{}", e.getMessage());
            } finally {
                IOUtils.closeQuietly(workbook);
            }
        }
    }

    /**
     * 获取纸箱管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(salesCartonManagementService.selectSalesCartonManagementById(id));
    }

    /**
     * 新增纸箱管理
     */
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:add')")
    @Log(title = "纸箱管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesCartonManagement salesCartonManagement)
    {
        salesCartonManagement.setCreator(getUsername());
        salesCartonManagement.setModifier(getUsername());
        salesCartonManagement.setCreationTime(DateUtils.getNowDate());
        salesCartonManagement.setModificationTime(DateUtils.getNowDate());
        return toAjax(salesCartonManagementService.insertSalesCartonManagement(salesCartonManagement));
    }

    /**
     * 修改纸箱管理
     */
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:edit')")
    @Log(title = "纸箱管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesCartonManagement salesCartonManagement)
    {
        salesCartonManagement.setModifier(getUsername());
        salesCartonManagement.setModificationTime(DateUtils.getNowDate());
        return toAjax(salesCartonManagementService.updateSalesCartonManagement(salesCartonManagement));
    }

    /**
     * 删除纸箱管理
     */
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:remove')")
    @Log(title = "纸箱管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(salesCartonManagementService.deleteSalesCartonManagementByIds(ids));
    }


    /**
     * 审批纸箱管理
     */
    @ApiOperation("审批纸箱管理")
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:audit')")
    @Log(title = "审批纸箱管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody SalesCartonManagement salesCartonManagement, @RequestParam String opt)
    {
        salesCartonManagement.setModifier(getUsername());
        salesCartonManagement.setModificationTime(DateUtils.getNowDate());
        salesCartonManagement.setApprover(getUsername());
        salesCartonManagement.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            salesCartonManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            salesCartonManagement.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(salesCartonManagementService.updateSalesCartonManagement(salesCartonManagement));
    }

    /**
     * 提交纸箱管理
     */
    @ApiOperation("提交纸箱管理")
    @PreAuthorize("@ss.hasPermi('stock:salesCartonManagement:edit')")
    @Log(title = "提交纸箱管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody SalesCartonManagement salesCartonManagement, @RequestParam String opt)
    {
        salesCartonManagement.setModifier(getUsername());
        salesCartonManagement.setModificationTime(DateUtils.getNowDate());
        if(salesCartonManagement.getId() == null) {
            salesCartonManagement.setCreator(getUsername());
            salesCartonManagement.setCreationTime(DateUtils.getNowDate());
            salesCartonManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(salesCartonManagementService.insertSalesCartonManagement(salesCartonManagement));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                salesCartonManagement.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                salesCartonManagement.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(salesCartonManagementService.updateSalesCartonManagementWithoutNullCheck(salesCartonManagement));
        }
    }
}

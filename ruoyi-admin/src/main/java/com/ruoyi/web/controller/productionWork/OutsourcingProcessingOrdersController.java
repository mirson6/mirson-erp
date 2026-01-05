package com.ruoyi.web.controller.productionWork;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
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
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.domain.OutsourcingProcessingOrders;
import com.ruoyi.stock.service.IOutsourcingProcessingOrdersService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 委外加工单Controller
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
@Api("委外加工单")
@RestController
@RequestMapping("/stock/outsourcingProcessingOrders")
public class OutsourcingProcessingOrdersController extends BaseController
{
    @Autowired
    private IOutsourcingProcessingOrdersService outsourcingProcessingOrdersService;

    /**
     * 查询委外加工单列表
     */
    @ApiOperation("获取委外加工单列表")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:query')")
    @GetMapping("/list")
    public TableDataInfo list(OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        startPage();
        List<OutsourcingProcessingOrders> list = outsourcingProcessingOrdersService.selectOutsourcingProcessingOrdersList(outsourcingProcessingOrders);
        return getDataTable(list);
    }

    /**
     * 导出委外加工单列表
     */
    @ApiOperation("导出委外加工单列表")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:export')")
    @Log(title = "导出委外加工单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, OutsourcingProcessingOrders outsourcingProcessingOrders,
                       Long id, String layoutStyle, Long[] ids)
    {
        Workbook workbook = outsourcingProcessingOrdersService.generateExportWorkbook(ids, layoutStyle, outsourcingProcessingOrders);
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
     * 获取委外加工单详细信息
     */
    @ApiOperation("获取委外加工单详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(outsourcingProcessingOrdersService.selectOutsourcingProcessingOrdersById(id));
    }

    /**
     * 新增委外加工单
     */
    @ApiOperation("新增委外加工单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:add')")
    @Log(title = "新增委外加工单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        outsourcingProcessingOrders.setCreator(getUsername());
        outsourcingProcessingOrders.setModifier(getUsername());
        outsourcingProcessingOrders.setCreationTime(DateUtils.getNowDate());
        outsourcingProcessingOrders.setModificationTime(DateUtils.getNowDate());
        outsourcingProcessingOrdersService.insertOutsourcingProcessingOrders(outsourcingProcessingOrders);
        return AjaxResult.success(outsourcingProcessingOrders.getId());
    }

    /**
     * 修改委外加工单
     */
    @ApiOperation("修改委外加工单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:edit')")
    @Log(title = "修改委外加工单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        outsourcingProcessingOrders.setModifier(getUsername());
        outsourcingProcessingOrders.setModificationTime(DateUtils.getNowDate());
        return toAjax(outsourcingProcessingOrdersService.updateOutsourcingProcessingOrdersWithoutNullCheck(outsourcingProcessingOrders));
    }

    /**
     * 删除委外加工单
     */
    @ApiOperation("删除委外加工单")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:remove')")
    @Log(title = "删除委外加工单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(outsourcingProcessingOrdersService.deleteOutsourcingProcessingOrdersByIds(ids));
    }

    /**
     * 审批委外加工单
     */
    @ApiOperation("审批委外加工单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:audit')")
    @Log(title = "审批委外加工单", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody OutsourcingProcessingOrders outsourcingProcessingOrders, @RequestParam String opt)
    {
        outsourcingProcessingOrders.setModifier(getUsername());
        outsourcingProcessingOrders.setModificationTime(DateUtils.getNowDate());
        outsourcingProcessingOrders.setApprover(getUsername());
        outsourcingProcessingOrders.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            outsourcingProcessingOrders.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            outsourcingProcessingOrders.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(outsourcingProcessingOrdersService.approve(outsourcingProcessingOrders, opt));
    }

    /**
     * 生成委外加工明细数据
     */
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:add')")
    @GetMapping(value = "/generateOutsourcingOrdersDetails/{id}")
    public AjaxResult generateOutsourcingOrdersDetails(@PathVariable("id") Long id)
    {
        return AjaxResult.success(outsourcingProcessingOrdersService.generateOutsourcingOrdersDetails(id));
    }

    /**
     * 生产发料
     */
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:issue')")
    @Log(title = "生产发料", businessType = BusinessType.SUBMIT)
    @PostMapping(value = "/productionIssue")
    public AjaxResult productionIssue(@RequestBody OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        return AjaxResult.success(outsourcingProcessingOrdersService.productionIssue(outsourcingProcessingOrders, getUsername()));
    }


    /**
     * 提交委外加工单
     */
    @ApiOperation("提交委外加工单")
    @PreAuthorize("@ss.hasPermi('stock:outsourcingProcessingOrders:edit')")
    @Log(title = "提交委外加工单", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody OutsourcingProcessingOrders outsourcingProcessingOrders, @RequestParam String opt)
    {

        outsourcingProcessingOrdersService.submit(outsourcingProcessingOrders, opt, getUsername());
        return AjaxResult.success(outsourcingProcessingOrders.getId());
    }

}

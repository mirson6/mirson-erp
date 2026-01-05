package com.ruoyi.web.controller.production;

import com.github.pagehelper.Page;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.MobileDataInfo;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import com.ruoyi.stock.domain.WarehouseInbound;
import com.ruoyi.stock.service.IProductionTaskDetailService;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 生产任务明细Controller
 * 
 * @author ruoyi
 * @date 2023-12-29
 */
@RestController
@RequestMapping("/stock/productionTaskDetail")
public class ProductionTaskDetailController extends BaseController
{
    @Autowired
    private IProductionTaskDetailService productionTaskDetailService;

    /**
     * 查询生产任务明细列表
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:query')")
    @GetMapping("/list")
    public TableDataInfo list(ProductionTaskDetail productionTaskDetail)
    {
        startPage();
        List<ProductionTaskDetail> list = productionTaskDetailService.selectProductionTaskDetailList(productionTaskDetail);
        return getDataTable(list);
    }

    /**
     * 查询生产任务明细列表(移动端)
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:query')")
    @RequestMapping("/mlist")
    public AjaxResult mlist(ProductionTaskDetail productionTaskDetail)
    {

        Page page = startPage();
        List<ProductionTaskDetail> list = productionTaskDetailService.selectProductionTaskDetailList(productionTaskDetail);
        getDataTable(list);
        MobileDataInfo mobileDataInfo = new MobileDataInfo(page);
        return AjaxResult.success(mobileDataInfo);
    }

    /**
     * 导出生产任务明细列表
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:export')")
    @Log(title = "生产任务明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProductionTaskDetail productionTaskDetail,
                       Long id, String layoutStyle, Long[] ids)
    {
        Workbook workbook = productionTaskDetailService.generateExportWorkbook(ids, layoutStyle, productionTaskDetail);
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
     * 获取生产任务明细详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(productionTaskDetailService.selectProductionTaskDetailById(id));
    }

    /**
     * 根据生产任务明细获取转单数据
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:add')")
    @GetMapping(value = "/getTransferData/{id}")
    public AjaxResult getTransferData(@PathVariable("id") Long id)
    {
        return AjaxResult.success(productionTaskDetailService.getProductionTaskTransferByTaskDetail(id));
    }

    /**
     * 保存生产任务的附件信息
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:add')")
    @PostMapping(value = "/saveAttachment")
    public AjaxResult saveAttachment(Long id, String attachmentPath)
    {
        return AjaxResult.success(productionTaskDetailService.saveAttachmentPath(id, attachmentPath));
    }

    /**
     * 完成生产任务
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:add')")
    @PostMapping(value = "/completeProductionTask")
    public AjaxResult completeProductionTask(@RequestParam Long[] ids)
    {
        return AjaxResult.success(productionTaskDetailService.completeProductionTaskDetail(ids));
    }


    /**
     * 新增生产任务明细
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:add')")
    @Log(title = "生产任务明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProductionTaskDetail productionTaskDetail)
    {
        productionTaskDetail.setCreator(getUsername());
        productionTaskDetail.setModifier(getUsername());
        productionTaskDetail.setCreationDate(DateUtils.getNowDate());
        productionTaskDetail.setModificationDate(DateUtils.getNowDate());
        return toAjax(productionTaskDetailService.insertProductionTaskDetail(productionTaskDetail));
    }

    /**
     * 修改生产任务明细
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:edit')")
    @Log(title = "生产任务明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProductionTaskDetail productionTaskDetail)
    {
        productionTaskDetail.setModifier(getUsername());
        productionTaskDetail.setModificationDate(DateUtils.getNowDate());
        return toAjax(productionTaskDetailService.updateProductionTaskDetail(productionTaskDetail));
    }

    /**
     * 删除生产任务明细
     */
    @PreAuthorize("@ss.hasPermi('stock:productionTaskDetail:remove')")
    @Log(title = "生产任务明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(productionTaskDetailService.deleteProductionTaskDetailByIds(ids));
    }
}

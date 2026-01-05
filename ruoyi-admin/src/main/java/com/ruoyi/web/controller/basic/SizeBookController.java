package com.ruoyi.web.controller.basic;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.SizeBook;
import com.ruoyi.stock.service.ISizeBookService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 尺码簿Controller
 * 
 * @author ruoyi
 * @date 2023-12-26
 */
@RestController
@RequestMapping("/stock/sizeBook")
public class SizeBookController extends BaseController
{
    @Autowired
    private ISizeBookService sizeBookService;

    /**
     * 查询尺码簿列表
     */
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:query')")
    @GetMapping("/list")
    public TableDataInfo list(SizeBook sizeBook)
    {
        startPage();
        List<SizeBook> list = sizeBookService.selectSizeBookList(sizeBook);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('stock:bomMain:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = sizeBookService.importData(sheetName, file);
        return AjaxResult.success(message);
    }

    /**
     * 导出尺码簿列表
     */
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:export')")
    @Log(title = "尺码簿", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SizeBook sizeBook)
    {
        List<SizeBook> list = sizeBookService.selectSizeBookList(sizeBook);
        ExcelUtil<SizeBook> util = new ExcelUtil<SizeBook>(SizeBook.class);
        util.exportExcel(response, list, "尺码簿数据");
    }

    /**
     * 获取尺码簿详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(sizeBookService.selectSizeBookById(id));
    }

    /**
     * 新增尺码簿
     */
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:add')")
    @Log(title = "尺码簿", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SizeBook sizeBook)
    {
        sizeBook.setCreator(getUsername());
        sizeBook.setModifier(getUsername());
        sizeBook.setCreationDate(DateUtils.getNowDate());
        sizeBook.setModificationDate(DateUtils.getNowDate());
        sizeBookService.insertSizeBook(sizeBook);
        return AjaxResult.success(sizeBook.getId());
    }

    /**
     * 修改尺码簿
     */
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:edit')")
    @Log(title = "尺码簿", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SizeBook sizeBook)
    {
        sizeBook.setModifier(getUsername());
        sizeBook.setModificationDate(DateUtils.getNowDate());
        return toAjax(sizeBookService.updateSizeBook(sizeBook, "N"));
    }

    /**
     * 删除尺码簿
     */
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:remove')")
    @Log(title = "尺码簿", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sizeBookService.deleteSizeBookByIds(ids));
    }


    /**
     * 审批尺码簿
     */
    @ApiOperation("审批尺码簿")
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:audit')")
    @Log(title = "审批尺码簿", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody SizeBook sizeBook, @RequestParam String opt)
    {
        sizeBook.setModifier(getUsername());
        sizeBook.setModificationDate(DateUtils.getNowDate());
        sizeBook.setApprover(getUsername());
        sizeBook.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            sizeBook.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            sizeBook.setFormStatus(Constants.BILL_STATUS_INIT);
        }
        return toAjax(sizeBookService.approveSizeBook(sizeBook));
    }

    /**
     * 提交尺码簿
     */
    @ApiOperation("提交尺码簿")
    @PreAuthorize("@ss.hasPermi('stock:sizeBook:edit')")
    @Log(title = "提交尺码簿", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody SizeBook sizeBook, @RequestParam String opt)
    {
        sizeBook.setModifier(getUsername());
        sizeBook.setModificationDate(DateUtils.getNowDate());
        if(sizeBook.getId() == null) {
            sizeBook.setCreator(getUsername());
            sizeBook.setCreationDate(DateUtils.getNowDate());
            sizeBook.setFormStatus(Constants.BILL_STATUS_INIT);
            return toAjax(sizeBookService.insertSizeBook(sizeBook));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                sizeBook.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                sizeBook.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(sizeBookService.updateSizeBook(sizeBook, "Y"));
        }
    }


}

package com.ruoyi.web.controller.mold;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.print.PrintMoldBorrowingRecords;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.stock.domain.MoldBorrowingRecords;
import com.ruoyi.stock.service.IMoldBorrowingRecordsService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工模借用记录Controller
 * 
 * @author ruoyi
 * @date 2023-12-31
 */
@Api("工模借用记录")
@RestController
@RequestMapping("/stock/moldBorrowRecords")
public class MoldBorrowingRecordsController extends BaseController
{
    @Autowired
    private IMoldBorrowingRecordsService moldBorrowingRecordsService;

    /**
     * 查询工模借用记录列表
     */
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:query')")
    @GetMapping("/list")
    public TableDataInfo list(MoldBorrowingRecords moldBorrowingRecords)
    {
        startPage();
        List<MoldBorrowingRecords> list = moldBorrowingRecordsService.selectMoldBorrowingRecordsList(moldBorrowingRecords);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = moldBorrowingRecordsService.importData(sheetName, file);
        return AjaxResult.success(message);
    }


    /**
     * 导出工模借用记录列表
     */
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:export')")
    @Log(title = "工模借用记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MoldBorrowingRecords moldBorrowingRecords)
    {
        List<MoldBorrowingRecords> list = moldBorrowingRecordsService.selectMoldBorrowingRecordsList(moldBorrowingRecords);
        ExcelUtil<MoldBorrowingRecords> util = new ExcelUtil<MoldBorrowingRecords>(MoldBorrowingRecords.class);
        util.exportExcel(response, list, "工模借用记录数据");
    }

    /**
     * 获取工模借用记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id, @RequestParam("ids") Long[] ids)
    {
        if("moldBorrow".equals(source) || "moldReturn".equals(source)) {
            PrintMoldBorrowingRecords moldBorrowingRecords = moldBorrowingRecordsService.selectMoldBorrowingRecordsById(ids, source);
            moldBorrowingRecords.setCurrentUser(getUsername());
            moldBorrowingRecords.setPrintDate(DateUtils.getDate());
            moldBorrowingRecords.setPrintTime(DateUtils.getTime());
            return AjaxResult.success(moldBorrowingRecords);
        }else{
            return AjaxResult.success(moldBorrowingRecordsService.selectMoldBorrowingRecordsById(id));
        }
    }

    /**
     * 新增工模借用记录
     */
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:add')")
    @Log(title = "工模借用记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MoldBorrowingRecords moldBorrowingRecords)
    {
        moldBorrowingRecords.setCreator(getUsername());
        moldBorrowingRecords.setModifier(getUsername());
        moldBorrowingRecords.setCreationDate(DateUtils.getNowDate());
        moldBorrowingRecords.setModificationDate(DateUtils.getNowDate());
        moldBorrowingRecordsService.insertMoldBorrowingRecords(moldBorrowingRecords);
        return AjaxResult.success(moldBorrowingRecords.getId());
    }

    /**
     * 修改工模借用记录
     */
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:edit')")
    @Log(title = "工模借用记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MoldBorrowingRecords moldBorrowingRecords)
    {
        moldBorrowingRecords.setModifier(getUsername());
        moldBorrowingRecords.setModificationDate(DateUtils.getNowDate());
        return toAjax(moldBorrowingRecordsService.updateMoldBorrowingRecords(moldBorrowingRecords));
    }

    /**
     * 删除工模借用记录
     */
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:remove')")
    @Log(title = "工模借用记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(moldBorrowingRecordsService.deleteMoldBorrowingRecordsByIds(ids));
    }



    /**
     * 批量借还操作
     */
    @ApiOperation("批量借还操作")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @Log(title = "批量借还操作", businessType = BusinessType.OTHER)
    @PostMapping("/borrowOperation")
    public AjaxResult borrowOperation(@RequestParam("ids") Long[] ids, @RequestParam("opt") String opt)
    {

        return toAjax(moldBorrowingRecordsService.borrowOperation(ids, opt, getUsername()));
    }


    /**
     * 审批工模借用记录
     */
    @ApiOperation("审批工模借用记录")
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:audit')")
    @Log(title = "审批工模借用记录", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody MoldBorrowingRecords moldBorrowingRecords, @RequestParam String opt)
    {
        moldBorrowingRecords.setModifier(getUsername());
        moldBorrowingRecords.setModificationDate(DateUtils.getNowDate());
        moldBorrowingRecords.setApprover(getUsername());
        moldBorrowingRecords.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            moldBorrowingRecords.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            moldBorrowingRecords.setDocumentStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(moldBorrowingRecordsService.updateFormStatus(moldBorrowingRecords, opt));
    }

    /**
     * 提交工模借用记录
     */
    @ApiOperation("提交工模借用记录")
    @PreAuthorize("@ss.hasPermi('stock:moldBorrowRecords:edit')")
    @Log(title = "提交工模借用记录", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody MoldBorrowingRecords moldBorrowingRecords, @RequestParam String opt)
    {
        moldBorrowingRecords.setModifier(getUsername());
        moldBorrowingRecords.setModificationDate(DateUtils.getNowDate());
        if(moldBorrowingRecords.getId() == null) {
            moldBorrowingRecords.setCreator(getUsername());
            moldBorrowingRecords.setCreationDate(DateUtils.getNowDate());
            moldBorrowingRecords.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(moldBorrowingRecordsService.insertMoldBorrowingRecords(moldBorrowingRecords));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                moldBorrowingRecords.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                moldBorrowingRecords.setDocumentStatus(Constants.BILL_STATUS_INIT);
                return toAjax(moldBorrowingRecordsService.updateFormStatus(moldBorrowingRecords, opt));
            }
            return toAjax(moldBorrowingRecordsService.updateMoldBorrowingRecordsWithoutNullCheck(moldBorrowingRecords));
        }
    }


}

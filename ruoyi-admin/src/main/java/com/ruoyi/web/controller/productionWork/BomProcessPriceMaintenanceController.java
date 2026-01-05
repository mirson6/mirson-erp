package com.ruoyi.web.controller.productionWork;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.BomDetail;
import com.ruoyi.stock.domain.BomMain;
import com.ruoyi.stock.domain.BomProcessPriceMaintenance;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IBomProcessPriceMaintenanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 工序单价维护Controller
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
@Api("工序单价维护")
@RestController
@RequestMapping("/stock/bomProcessPriceMaintenance")
public class BomProcessPriceMaintenanceController extends BaseController
{
    @Autowired
    private IBomProcessPriceMaintenanceService bomProcessPriceMaintenanceService;

    @Autowired
    private IBomMainService bomMainService;

    /**
     * 查询工序单价维护列表
     */
    @ApiOperation("获取工序单价维护列表")
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:query')")
    @GetMapping("/list")
    public TableDataInfo list(BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        startPage();
        List<BomProcessPriceMaintenance> list = bomProcessPriceMaintenanceService.selectBomProcessPriceMaintenanceList(bomProcessPriceMaintenance);
        return getDataTable(list);
    }


    /**
     * 导入数据
     * @param file
     * @param updateSupport
     * @param sheetName
     * @return
     * @throws Exception
     */
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = bomProcessPriceMaintenanceService.importData(sheetName, file, updateSupport);
        return AjaxResult.success(message);
    }


    /**
     * 导出工序单价维护列表
     */
    @ApiOperation("导出工序单价维护列表")
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:export')")
    @Log(title = "导出工序单价维护", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        List<BomProcessPriceMaintenance> list = bomProcessPriceMaintenanceService.selectBomProcessPriceMaintenanceList(bomProcessPriceMaintenance);
        ExcelUtil<BomProcessPriceMaintenance> util = new ExcelUtil<BomProcessPriceMaintenance>(BomProcessPriceMaintenance.class);
        util.exportExcel(response, list, "工序单价维护数据");
    }

    /**
     * 获取工序单价维护详细信息
     */
    @ApiOperation("获取工序单价维护详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(bomProcessPriceMaintenanceService.selectBomProcessPriceMaintenanceById(id));
    }


    /**
     * 获取物料清单记录
     * @param id
     * @return
     */
    @GetMapping(value = "/bomDetail/{id}")
    public AjaxResult getBomDetail(@PathVariable("id") Long id)
    {
        BomMain bomMain = bomMainService.selectBomMainByIdNoRoute(id);
        if(null != bomMain) {
            List<BomDetail> bomDetailList = bomMain.getBomDetailList();
            if(null != bomDetailList && bomDetailList.size() > 0) {
                return AjaxResult.success(bomDetailList.get(0));
            }
        }
        return AjaxResult.success();
    }

    /**
     * 新增工序单价维护
     */
    @ApiOperation("新增工序单价维护")
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:add')")
    @Log(title = "新增工序单价维护", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        bomProcessPriceMaintenance.setCreator(getUsername());
        bomProcessPriceMaintenance.setModifier(getUsername());
        bomProcessPriceMaintenance.setCreationTime(DateUtils.getNowDate());
        bomProcessPriceMaintenance.setModificationTime(DateUtils.getNowDate());
        bomProcessPriceMaintenanceService.insertBomProcessPriceMaintenance(bomProcessPriceMaintenance);
        return AjaxResult.success(bomProcessPriceMaintenance.getId());
    }

    /**
     * 修改工序单价维护
     */
    @ApiOperation("修改工序单价维护")
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:edit')")
    @Log(title = "修改工序单价维护", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        bomProcessPriceMaintenance.setModifier(getUsername());
        bomProcessPriceMaintenance.setModificationTime(DateUtils.getNowDate());
        return toAjax(bomProcessPriceMaintenanceService.updateBomProcessPriceMaintenanceWithoutNullCheck(bomProcessPriceMaintenance));
    }

    /**
     * 删除工序单价维护
     */
    @ApiOperation("删除工序单价维护")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:remove')")
    @Log(title = "删除工序单价维护", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bomProcessPriceMaintenanceService.deleteBomProcessPriceMaintenanceByIds(ids));
    }

    /**
     * 审批工序单价维护
     */
    @ApiOperation("审批工序单价维护")
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:audit')")
    @Log(title = "审批工序单价维护", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody BomProcessPriceMaintenance bomProcessPriceMaintenance, @RequestParam String opt)
    {
        bomProcessPriceMaintenance.setModifier(getUsername());
        bomProcessPriceMaintenance.setModificationTime(DateUtils.getNowDate());
        bomProcessPriceMaintenance.setApprover(getUsername());
        bomProcessPriceMaintenance.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            bomProcessPriceMaintenance.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            bomProcessPriceMaintenance.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(bomProcessPriceMaintenanceService.updateFormStatus(bomProcessPriceMaintenance, opt));
    }

    /**
     * 提交工序单价维护
     */
    @ApiOperation("提交工序单价维护")
    @PreAuthorize("@ss.hasPermi('stock:bomProcessPriceMaintenance:edit')")
    @Log(title = "提交工序单价维护", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody BomProcessPriceMaintenance bomProcessPriceMaintenance, @RequestParam String opt)
    {
        bomProcessPriceMaintenance.setModifier(getUsername());
        bomProcessPriceMaintenance.setModificationTime(DateUtils.getNowDate());
        if(bomProcessPriceMaintenance.getId() == null) {
            bomProcessPriceMaintenance.setCreator(getUsername());
            bomProcessPriceMaintenance.setCreationTime(DateUtils.getNowDate());
            bomProcessPriceMaintenance.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(bomProcessPriceMaintenanceService.insertBomProcessPriceMaintenance(bomProcessPriceMaintenance));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                bomProcessPriceMaintenance.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                bomProcessPriceMaintenance.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(bomProcessPriceMaintenanceService.updateFormStatus(bomProcessPriceMaintenance, opt));
            }
            return toAjax(bomProcessPriceMaintenanceService.updateBomProcessPriceMaintenanceWithoutNullCheck(bomProcessPriceMaintenance));
        }
    }

}

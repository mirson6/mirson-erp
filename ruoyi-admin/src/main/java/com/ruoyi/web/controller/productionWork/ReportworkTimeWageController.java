package com.ruoyi.web.controller.productionWork;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.ImportReportworkTimeWage;
import com.ruoyi.stock.domain.ReportworkTimeWage;
import com.ruoyi.stock.service.IReportworkTimeWageService;
import com.ruoyi.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 计时报工Controller
 * 
 * @author ruoyi
 * @date 2024-04-30
 */
@Api("计时报工")
@RestController
@RequestMapping("/stock/reportworkTimeWage")
public class ReportworkTimeWageController extends BaseController
{
    @Autowired
    private IReportworkTimeWageService reportworkTimeWageService;

    @Autowired
    private ISysUserService sysUserService;

    /**
     * 查询计时报工列表
     */
    @ApiOperation("获取计时报工列表")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:query')")
    @GetMapping("/list")
    public TableDataInfo list(ReportworkTimeWage reportworkTimeWage)
    {
        startPage();
        List<ReportworkTimeWage> list = reportworkTimeWageService.selectReportworkTimeWageList(reportworkTimeWage);
        return getDataTable(list);
    }

    /**
     * 导出计时报工列表
     */
    @ApiOperation("导出计时报工列表")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:export')")
    @Log(title = "导出计时报工", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ReportworkTimeWage reportworkTimeWage)
    {
        List<ReportworkTimeWage> list = reportworkTimeWageService.selectReportworkTimeWageList(reportworkTimeWage);
        ExcelUtil<ReportworkTimeWage> util = new ExcelUtil<ReportworkTimeWage>(ReportworkTimeWage.class);
        util.exportExcel(response, list, "计时报工数据");
    }

    /**
     * 获取计时报工详细信息
     */
    @ApiOperation("获取计时报工详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(reportworkTimeWageService.selectReportworkTimeWageById(id));
    }

    /**
     * 新增计时报工
     */
    @ApiOperation("新增计时报工")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:add')")
    @Log(title = "新增计时报工", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ReportworkTimeWage reportworkTimeWage)
    {
        reportworkTimeWage.setCreator(getUsername());
        reportworkTimeWage.setModifier(getUsername());
        reportworkTimeWage.setCreationTime(DateUtils.getNowDate());
        reportworkTimeWage.setModificationTime(DateUtils.getNowDate());
        reportworkTimeWageService.insertReportworkTimeWage(reportworkTimeWage);
        return AjaxResult.success(reportworkTimeWage.getId());
    }

    /**
     * 修改计时报工
     */
    @ApiOperation("修改计时报工")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:edit')")
    @Log(title = "修改计时报工", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ReportworkTimeWage reportworkTimeWage)
    {
        reportworkTimeWage.setModifier(getUsername());
        reportworkTimeWage.setModificationTime(DateUtils.getNowDate());
        return toAjax(reportworkTimeWageService.updateReportworkTimeWageWithoutNullCheck(reportworkTimeWage));
    }

    /**
     * 删除计时报工
     */
    @ApiOperation("删除计时报工")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:remove')")
    @Log(title = "删除计时报工", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(reportworkTimeWageService.deleteReportworkTimeWageByIds(ids));
    }

    /**
     * 审批计时报工
     */
    @ApiOperation("审批计时报工")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:audit')")
    @Log(title = "审批计时报工", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody ReportworkTimeWage reportworkTimeWage, @RequestParam String opt)
    {
        reportworkTimeWage.setModifier(getUsername());
        reportworkTimeWage.setModificationTime(DateUtils.getNowDate());
        reportworkTimeWage.setApprover(getUsername());
        reportworkTimeWage.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(reportworkTimeWageService.updateFormStatus(reportworkTimeWage, opt));
    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportReportworkTimeWage> util = new ExcelUtil<ImportReportworkTimeWage>(ImportReportworkTimeWage.class);
        util.importTemplateExcel(response, "计时报工数据");
    }


    /**
     * 批量审批
     */
    @ApiOperation("批量审批")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:audit')")
    @Log(title = "批量审批", businessType = BusinessType.APPROVE)
    @PostMapping("/batchApprove")
    public AjaxResult batchApprove(@RequestParam Long[] ids)
    {

        return toAjax(reportworkTimeWageService.batchApprove(ids, getUsername()));
    }

    /**
     * 提交计时报工
     */
    @ApiOperation("提交计时报工")
    @PreAuthorize("@ss.hasPermi('stock:reportworkTimeWage:edit')")
    @Log(title = "提交计时报工", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody ReportworkTimeWage reportworkTimeWage, @RequestParam String opt)
    {
        reportworkTimeWage.setModifier(getUsername());
        reportworkTimeWage.setModificationTime(DateUtils.getNowDate());
        if(reportworkTimeWage.getId() == null) {
            reportworkTimeWage.setCreator(getUsername());
            reportworkTimeWage.setCreationTime(DateUtils.getNowDate());
            reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            reportworkTimeWageService.insertReportworkTimeWage(reportworkTimeWage);
            return AjaxResult.success(reportworkTimeWage.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(reportworkTimeWageService.updateFormStatus(reportworkTimeWage, opt));
            }
            return toAjax(reportworkTimeWageService.updateReportworkTimeWageWithoutNullCheck(reportworkTimeWage));
        }
    }


    /**
     * 获取导入数据，自动带出的数据信息
     * @return
     */
    @RequestMapping(value = "/importDataSearch")
    public AjaxResult importDataSearch(String userNos)
    {
        // 转换参数
        List<String> userNoList = new ArrayList<>();
        if(!StringUtils.isEmpty(userNos)){
            if(userNos.indexOf(",") != -1) {
                String[] saleNumberArr = userNos.split(",");
                for(String str : saleNumberArr) {
                    userNoList.add(str.trim());
                }
            }else {
                userNoList.add(userNos);
            }
        }

        // 返回用户信息
        List<Map<String, String>> userInfoData = new ArrayList<>();
        if(userNoList.size() > 0) {
            List<SysUser> sysUserList = sysUserService.selectUserListByUserNo(userNoList);
            if (null != sysUserList && sysUserList.size() > 0) {
                for (SysUser sysUser : sysUserList) {
                    Map<String, String> userInfo = new HashMap<>();
                    userInfo.put("userNo", sysUser.getUserNo());
                    userInfo.put("userName", sysUser.getUserName());
                    userInfoData.add(userInfo);
                }
            }
        }

        return AjaxResult.success(userInfoData);
    }

    /**
     * 导入
     */
    @PreAuthorize("@ss.hasPermi('stock:purchasePriceMaintenance:import')")
    @Log(title = "导入", businessType = BusinessType.SUBMIT)
    @PostMapping("import")
    public AjaxResult importData(@RequestBody List<ImportReportworkTimeWage> importReportworkTimeWageList)
    {
        return toAjax(reportworkTimeWageService.importReportworkTimeWageList(importReportworkTimeWageList, getUsername()));
    }



}

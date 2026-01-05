package com.ruoyi.web.controller.system;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;

import com.github.pagehelper.Page;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.page.MobileDataInfo;
import com.ruoyi.system.domain.ApprovalProcessInfo;
import com.ruoyi.system.service.IApprovalProcessInfoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 流程审批Controller
 *
 * @author ruoyi
 * @date 2024-06-27
 */
@Api("流程审批")
@RestController
@RequestMapping("/stock/approvalProcessInfo")
public class ApprovalProcessInfoController extends BaseController
{
    @Autowired
    private IApprovalProcessInfoService approvalProcessInfoService;

    /**
     * 查询流程审批列表
     */
    @ApiOperation("获取流程审批列表")
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:query')")
    @GetMapping("/list")
    public TableDataInfo list(ApprovalProcessInfo approvalProcessInfo)
    {

        approvalProcessInfo.setCurrentUser(getLoginUser().getUser().getUserName());
        approvalProcessInfo.setCurrentUserAndDept(getLoginUser().getUser().getNickName() + "-" + getLoginUser().getUser().getDept().getDeptName());
        startPage();
        List<ApprovalProcessInfo> list = approvalProcessInfoService.selectApprovalProcessInfoList(approvalProcessInfo);
        return getDataTable(list);
    }

    /**
     * 查询审批流程信息列表(移动端)
     */
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:list')")
    @RequestMapping("/mlist")
    public AjaxResult mlist(ApprovalProcessInfo approvalProcessInfo)
    {
        Page page = startPage();
        approvalProcessInfo.setCurrentUser(getLoginUser().getUser().getUserName());
        approvalProcessInfo.setCurrentUserAndDept(getLoginUser().getUser().getNickName() + "-" + getLoginUser().getUser().getDept().getDeptName());
        List<ApprovalProcessInfo> list = approvalProcessInfoService.selectApprovalProcessInfoList(approvalProcessInfo);
        getDataTable(list);
        MobileDataInfo mobileDataInfo = new MobileDataInfo(page);
        return AjaxResult.success(mobileDataInfo);
    }


    /**
     * 导出流程审批列表
     */
    @ApiOperation("导出流程审批列表")
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:export')")
    @Log(title = "导出流程审批", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ApprovalProcessInfo approvalProcessInfo)
    {
        List<ApprovalProcessInfo> list = approvalProcessInfoService.selectApprovalProcessInfoList(approvalProcessInfo);
        ExcelUtil<ApprovalProcessInfo> util = new ExcelUtil<ApprovalProcessInfo>(ApprovalProcessInfo.class);
        util.exportExcel(response, list, "流程审批数据");
    }

    /**
     * 获取流程审批详细信息
     */
    @ApiOperation("获取流程审批详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(approvalProcessInfoService.selectApprovalProcessInfoById(id));
    }

    /**
     * 新增流程审批
     */
    @ApiOperation("新增流程审批")
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:add')")
    @Log(title = "新增流程审批", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ApprovalProcessInfo approvalProcessInfo)
    {
        approvalProcessInfo.setCreator(getUsername());
        approvalProcessInfo.setModifier(getUsername());
        approvalProcessInfo.setCreationTime(DateUtils.getNowDate());
        approvalProcessInfo.setModificationTime(DateUtils.getNowDate());
        approvalProcessInfoService.insertApprovalProcessInfo(approvalProcessInfo);
        return AjaxResult.success(approvalProcessInfo.getId());
    }

    /**
     * 修改流程审批
     */
    @ApiOperation("修改流程审批")
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:edit')")
    @Log(title = "修改流程审批", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ApprovalProcessInfo approvalProcessInfo)
    {
        approvalProcessInfo.setModifier(getUsername());
        approvalProcessInfo.setModificationTime(DateUtils.getNowDate());
        return toAjax(approvalProcessInfoService.updateApprovalProcessInfoWithoutNullCheck(approvalProcessInfo));
    }

    /**
     * 删除流程审批
     */
    @ApiOperation("删除流程审批")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:approvalProcessInfo:remove')")
    @Log(title = "删除流程审批", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(approvalProcessInfoService.deleteApprovalProcessInfoByIds(ids));
    }



}

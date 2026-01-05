package com.ruoyi.web.controller.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.StringUtils;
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

import com.ruoyi.stock.domain.MaterialDefectConfiguration;
import com.ruoyi.stock.service.IMaterialDefectConfigurationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 物料类别不良配置Controller
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
@Api("物料类别不良配置")
@RestController
@RequestMapping("/stock/materialDefectConfiguration")
public class MaterialDefectConfigurationController extends BaseController
{
    @Autowired
    private IMaterialDefectConfigurationService materialDefectConfigurationService;

    /**
     * 根据物料类型获取次品原因
     * @param materialType
     * @param materialCategory
     * @return
     */
    @RequestMapping(value = "/getMaterialDefect")
    public AjaxResult getMaterialDefect(String materialType, String materialCategory)
    {
        MaterialDefectConfiguration materialDefectConfiguration = new MaterialDefectConfiguration();
        materialDefectConfiguration.setMaterialType(materialType);
        materialDefectConfiguration.setMaterialCategory(materialCategory);
        List<MaterialDefectConfiguration> materialDefectConfigurationList = materialDefectConfigurationService.selectMaterialDefectConfigurationList(materialDefectConfiguration);
        if(null != materialDefectConfigurationList && materialDefectConfigurationList.size() > 0) {
            return AjaxResult.success(materialDefectConfigurationList.get(0));
        }
        return AjaxResult.success(null);
    }

    /**
     * 查询物料类别不良配置列表
     */
    @ApiOperation("获取物料类别不良配置列表")
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:query')")
    @GetMapping("/list")
    public TableDataInfo list(MaterialDefectConfiguration materialDefectConfiguration)
    {
        startPage();
        List<MaterialDefectConfiguration> list = materialDefectConfigurationService.selectMaterialDefectConfigurationList(materialDefectConfiguration);
        return getDataTable(list);
    }

    /**
     * 导出物料类别不良配置列表
     */
    @ApiOperation("导出物料类别不良配置列表")
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:export')")
    @Log(title = "导出物料类别不良配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MaterialDefectConfiguration materialDefectConfiguration)
    {
        List<MaterialDefectConfiguration> list = materialDefectConfigurationService.selectMaterialDefectConfigurationList(materialDefectConfiguration);
        ExcelUtil<MaterialDefectConfiguration> util = new ExcelUtil<MaterialDefectConfiguration>(MaterialDefectConfiguration.class);
        util.exportExcel(response, list, "物料类别不良配置数据");
    }

    /**
     * 获取物料类别不良配置详细信息
     */
    @ApiOperation("获取物料类别不良配置详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(materialDefectConfigurationService.selectMaterialDefectConfigurationById(id));
    }

    /**
     * 新增物料类别不良配置
     */
    @ApiOperation("新增物料类别不良配置")
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:add')")
    @Log(title = "新增物料类别不良配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MaterialDefectConfiguration materialDefectConfiguration)
    {
        materialDefectConfiguration.setCreator(getUsername());
        materialDefectConfiguration.setModifier(getUsername());
        materialDefectConfiguration.setCreationTime(DateUtils.getNowDate());
        materialDefectConfiguration.setModificationTime(DateUtils.getNowDate());
        materialDefectConfigurationService.insertMaterialDefectConfiguration(materialDefectConfiguration);
        return AjaxResult.success(materialDefectConfiguration.getId());
    }

    /**
     * 修改物料类别不良配置
     */
    @ApiOperation("修改物料类别不良配置")
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:edit')")
    @Log(title = "修改物料类别不良配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MaterialDefectConfiguration materialDefectConfiguration)
    {
        materialDefectConfiguration.setModifier(getUsername());
        materialDefectConfiguration.setModificationTime(DateUtils.getNowDate());
        return toAjax(materialDefectConfigurationService.updateMaterialDefectConfigurationWithoutNullCheck(materialDefectConfiguration));
    }

    /**
     * 删除物料类别不良配置
     */
    @ApiOperation("删除物料类别不良配置")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:remove')")
    @Log(title = "删除物料类别不良配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(materialDefectConfigurationService.deleteMaterialDefectConfigurationByIds(ids));
    }

    /**
     * 审批物料类别不良配置
     */
    @ApiOperation("审批物料类别不良配置")
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:audit')")
    @Log(title = "审批物料类别不良配置", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody MaterialDefectConfiguration materialDefectConfiguration, @RequestParam String opt)
    {
        materialDefectConfiguration.setModifier(getUsername());
        materialDefectConfiguration.setModificationTime(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            materialDefectConfiguration.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            materialDefectConfiguration.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(materialDefectConfigurationService.updateFormStatus(materialDefectConfiguration, opt));
    }

    /**
     * 提交物料类别不良配置
     */
    @ApiOperation("提交物料类别不良配置")
    @PreAuthorize("@ss.hasPermi('stock:materialDefectConfiguration:edit')")
    @Log(title = "提交物料类别不良配置", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody MaterialDefectConfiguration materialDefectConfiguration, @RequestParam String opt)
    {
        materialDefectConfiguration.setModifier(getUsername());
        materialDefectConfiguration.setModificationTime(DateUtils.getNowDate());
        if(materialDefectConfiguration.getId() == null) {
            materialDefectConfiguration.setCreator(getUsername());
            materialDefectConfiguration.setCreationTime(DateUtils.getNowDate());
            materialDefectConfiguration.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(materialDefectConfigurationService.insertMaterialDefectConfiguration(materialDefectConfiguration));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                materialDefectConfiguration.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                materialDefectConfiguration.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(materialDefectConfigurationService.updateFormStatus(materialDefectConfiguration, opt));
            }
            return toAjax(materialDefectConfigurationService.updateMaterialDefectConfigurationWithoutNullCheck(materialDefectConfiguration));
        }
    }

}

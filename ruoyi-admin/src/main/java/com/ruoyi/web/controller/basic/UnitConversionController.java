package com.ruoyi.web.controller.basic;

import java.io.IOException;
import java.util.*;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.service.IBomMainService;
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
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import com.ruoyi.stock.service.IUnitConversionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 单位转换基础Controller
 * 
 * @author ruoyi
 * @date 2024-03-08
 */
@Api("单位转换基础")
@RestController
@RequestMapping("/stock/unitConversion")
public class UnitConversionController extends BaseController
{
    @Autowired
    private IUnitConversionService unitConversionService;

    @Autowired
    private IBomMainService bomMainService;

    /**
     * 单位转换基础导入
     */
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:import')")
    @Log(title = "单位转换基础导入", businessType = BusinessType.SUBMIT)
    @PostMapping("import")
    public AjaxResult importData(@RequestBody List<ImportUnitConversion> importUnitConversionList)
    {
        int result = 0;
        if(null != importUnitConversionList && importUnitConversionList.size() > 0) {
            Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
            Date curDate = DateUtils.getNowDate();
            for(ImportUnitConversion importUnitConversion : importUnitConversionList) {
                UnitConversion unitConversion = new UnitConversion();
                BeanUtils.copyBeanProp(unitConversion,importUnitConversion);

                BomMain bomMain = bomMainMap.get(unitConversion.getMaterialCode());
                if(null == bomMain) {
                    throw new ServiceException("未找到物料信息: " + unitConversion.getMaterialCode());
                }
                unitConversion.setMaterialId(bomMain.getId());
                unitConversion.setMaterialType(bomMain.getMaterialType());
                unitConversion.setMaterialName(bomMain.getMaterialName());
                unitConversion.setApprover(getUsername());
                unitConversion.setApprovalDate(curDate);
                unitConversion.setCreator(getUsername());
                unitConversion.setCreationTime(curDate);
                unitConversion.setModifier(getUsername());
                unitConversion.setModificationTime(curDate);
                unitConversion.setFormStatus(Constants.BILL_STATUS_APPROVED);
                result = unitConversionService.insertUnitConversion(unitConversion);
            }
        }
        return toAjax(result);
    }

    /**
     * 根据物料编码获取物料信息
     * @param materialCode
     * @return
     */
    @RequestMapping(value = "/getBomInfo")
    public AjaxResult getBomInfo(@RequestBody String materialCode)
    {
        // 转换参数
        List<String> materialCodeList = new ArrayList<>();
        if(!StringUtils.isEmpty(materialCode)){
            if(materialCode.indexOf(",") != -1) {
                String[] materialCodeArr = materialCode.split(",");
                for(String code : materialCodeArr) {
                    if(!"".equals(code.trim())) {
                        materialCodeList.add(code.trim());
                    }
                }
                materialCodeList = Arrays.asList(materialCodeArr);
            }else {
                materialCodeList.add(materialCode);
            }
        }
        return AjaxResult.success(bomMainService.selectBomInfoByCodes(materialCodeList));
    }




    /**
     * 查询单位转换基础列表
     */
    @ApiOperation("获取单位转换基础列表")
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:query')")
    @GetMapping("/list")
    public TableDataInfo list(UnitConversion unitConversion)
    {
        startPage();
        List<UnitConversion> list = unitConversionService.selectUnitConversionList(unitConversion);
        return getDataTable(list);
    }

    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportUnitConversion> util = new ExcelUtil<ImportUnitConversion>(ImportUnitConversion.class);
        util.importTemplateExcel(response, "单位转换基础表");
    }

    /**
     * 导出单位转换基础列表
     */
    @ApiOperation("导出单位转换基础列表")
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:export')")
    @Log(title = "导出单位转换基础", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UnitConversion unitConversion)
    {
        List<UnitConversion> list = unitConversionService.selectUnitConversionList(unitConversion);
        ExcelUtil<UnitConversion> util = new ExcelUtil<UnitConversion>(UnitConversion.class);
        util.exportExcel(response, list, "单位转换基础数据");
    }

    /**
     * 获取单位转换基础详细信息
     */
    @ApiOperation("获取单位转换基础详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(unitConversionService.selectUnitConversionById(id));
    }

    /**
     * 根据物料获取单位转换基础详细信息
     */
    @ApiOperation("根据物料获取单位转换基础详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:query')")
    @GetMapping(value = "/material/{id}")
    public AjaxResult getInfoByMaterial(@PathVariable("id") Long id)
    {
        return AjaxResult.success(unitConversionService.selectUnitConversionByMaterialId(id));
    }


    /**
     * 新增单位转换基础
     */
    @ApiOperation("新增单位转换基础")
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:add')")
    @Log(title = "新增单位转换基础", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UnitConversion unitConversion)
    {
        unitConversion.setCreator(getUsername());
        unitConversion.setModifier(getUsername());
        unitConversion.setCreationTime(DateUtils.getNowDate());
        unitConversion.setModificationTime(DateUtils.getNowDate());
        unitConversionService.insertUnitConversion(unitConversion);
        return AjaxResult.success(unitConversion.getId());
    }

    /**
     * 修改单位转换基础
     */
    @ApiOperation("修改单位转换基础")
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:edit')")
    @Log(title = "修改单位转换基础", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UnitConversion unitConversion)
    {
        unitConversion.setModifier(getUsername());
        unitConversion.setModificationTime(DateUtils.getNowDate());
        return toAjax(unitConversionService.updateUnitConversionWithoutNullCheck(unitConversion));
    }

    /**
     * 删除单位转换基础
     */
    @ApiOperation("删除单位转换基础")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:remove')")
    @Log(title = "删除单位转换基础", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(unitConversionService.deleteUnitConversionByIds(ids));
    }


    /**
     * 批量审批单位转换基础
     */
    @ApiOperation("批量审批单位转换基础")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:approve')")
    @Log(title = "批量审批单位转换基础", businessType = BusinessType.APPROVE)
    @PostMapping("/batchApprove")
    public AjaxResult batchApprove(@RequestParam Long[] ids)
    {
        int result = 0;
        if(null != ids && ids.length > 0) {
            for(Long id: ids) {
                UnitConversion unitConversion = new UnitConversion();
                unitConversion.setId(id);
                unitConversion.setModifier(getUsername());
                unitConversion.setModificationTime(DateUtils.getNowDate());
                unitConversion.setApprover(getUsername());
                unitConversion.setApprovalDate(DateUtils.getNowDate());
                unitConversion.setFormStatus(Constants.BILL_STATUS_APPROVED);
                result = unitConversionService.updateFormStatus(unitConversion, "Y");
            }
        }
        return toAjax(result);
    }

    /**
     * 审批单位转换基础
     */
    @ApiOperation("审批单位转换基础")
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:audit')")
    @Log(title = "审批单位转换基础", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody UnitConversion unitConversion, @RequestParam String opt)
    {
        unitConversion.setModifier(getUsername());
        unitConversion.setModificationTime(DateUtils.getNowDate());
        unitConversion.setApprover(getUsername());
        unitConversion.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            unitConversion.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            unitConversion.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(unitConversionService.updateFormStatus(unitConversion, opt));
    }

    /**
     * 提交单位转换基础
     */
    @ApiOperation("提交单位转换基础")
    @PreAuthorize("@ss.hasPermi('stock:unitConversion:edit')")
    @Log(title = "提交单位转换基础", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody UnitConversion unitConversion, @RequestParam String opt)
    {
        unitConversion.setModifier(getUsername());
        unitConversion.setModificationTime(DateUtils.getNowDate());
        if(unitConversion.getId() == null) {
            unitConversion.setCreator(getUsername());
            unitConversion.setCreationTime(DateUtils.getNowDate());
            unitConversion.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(unitConversionService.insertUnitConversion(unitConversion));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                unitConversion.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                unitConversion.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(unitConversionService.updateFormStatus(unitConversion, opt));
            }
            return toAjax(unitConversionService.updateUnitConversionWithoutNullCheck(unitConversion));
        }
    }

}

package com.ruoyi.stock.controller;

import java.util.List;
import java.lang.Long;
import javax.servlet.http.HttpServletResponse;
import com.ruoyi.common.constant.Constants;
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

import com.ruoyi.stock.domain.BomOperationRoute;
import com.ruoyi.stock.service.IBomOperationRouteService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * BOM工序路线Controller
 *
 * @author ruoyi
 * @date 2024-04-16
 */
@Api("BOM工序路线")
@RestController
@RequestMapping("/stock/bomOperationRoute")
public class BomOperationRouteController extends BaseController
{
    @Autowired
    private IBomOperationRouteService bomOperationRouteService;

    /**
     * 查询BOM工序路线列表
     */
    @ApiOperation("获取BOM工序路线列表")
    @PreAuthorize("@ss.hasPermi('stock:bomMain:query')")
    @GetMapping("/list")
    public TableDataInfo list(BomOperationRoute bomOperationRoute)
    {
        startPage();
        List<BomOperationRoute> list = bomOperationRouteService.selectBomOperationRouteList(bomOperationRoute);
        return getDataTable(list);
    }

    /**
     * 导出BOM工序路线列表
     */
    @ApiOperation("导出BOM工序路线列表")
    @PreAuthorize("@ss.hasPermi('stock:bomOperationRoute:export')")
    @Log(title = "导出BOM工序路线", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BomOperationRoute bomOperationRoute)
    {
        List<BomOperationRoute> list = bomOperationRouteService.selectBomOperationRouteList(bomOperationRoute);
        ExcelUtil<BomOperationRoute> util = new ExcelUtil<BomOperationRoute>(BomOperationRoute.class);
        util.exportExcel(response, list, "BOM工序路线数据");
    }

    /**
     * 获取BOM工序路线详细信息
     */
    @ApiOperation("获取BOM工序路线详细信息")
    @ApiImplicitParam(name = "id", value = "数据ID", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:bomOperationRoute:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(bomOperationRouteService.selectBomOperationRouteById(id));
    }

    /**
     * 新增BOM工序路线
     */
    @ApiOperation("新增BOM工序路线")
    @PreAuthorize("@ss.hasPermi('stock:bomOperationRoute:add')")
    @Log(title = "新增BOM工序路线", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BomOperationRoute bomOperationRoute)
    {
        bomOperationRoute.setCreator(getUsername());
        bomOperationRoute.setModifier(getUsername());
        bomOperationRoute.setCreationDate(DateUtils.getNowDate());
        bomOperationRoute.setModificationDate(DateUtils.getNowDate());
        bomOperationRouteService.insertBomOperationRoute(bomOperationRoute);
        return AjaxResult.success(bomOperationRoute.getId());
    }

    /**
     * 修改BOM工序路线
     */
    @ApiOperation("修改BOM工序路线")
    @PreAuthorize("@ss.hasPermi('stock:bomOperationRoute:edit')")
    @Log(title = "修改BOM工序路线", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BomOperationRoute bomOperationRoute)
    {
        bomOperationRoute.setModifier(getUsername());
        bomOperationRoute.setModificationDate(DateUtils.getNowDate());
        return toAjax(bomOperationRouteService.updateBomOperationRoute(bomOperationRoute));
    }

    /**
     * 删除BOM工序路线
     */
    @ApiOperation("删除BOM工序路线")
    @ApiImplicitParam(name = "ids", value = "数据ID集合", required = true, dataType = "long", paramType = "path", dataTypeClass = Long.class)
    @PreAuthorize("@ss.hasPermi('stock:bomOperationRoute:remove')")
    @Log(title = "删除BOM工序路线", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bomOperationRouteService.deleteBomOperationRouteByIds(ids));
    }


}

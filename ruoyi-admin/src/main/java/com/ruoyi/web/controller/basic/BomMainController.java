package com.ruoyi.web.controller.basic;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.BomMain;
import com.ruoyi.stock.domain.BomOperationRoute;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IBomOperationRouteService;
import com.ruoyi.stock.service.IProductionTaskRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * BOM表物料管理Controller
 * 
 * @author ruoyi
 * @date 2023-12-10
 */
@RestController
@RequestMapping("/stock/bomMain")
public class BomMainController extends BaseController
{
    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private IBomOperationRouteService bomOperationRouteService;

    @Autowired
    private IProductionTaskRouteService productionTaskRouteService;

    /**
     * 查询BOM表物料管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:query')")
    @GetMapping("/list")
    public TableDataInfo list(BomMain bomMain)
    {
        startPage();
        List<BomMain> list = null;
        if(null != bomMain.getProductCategory() && bomMain.getProductCategory().equalsIgnoreCase("salesProduct")){
            // 销售物料查询
            list = bomMainService.selectSalesBomMainList(bomMain);
        }else if("warehouse".equalsIgnoreCase(bomMain.getProductCategory())) {
            // 库存物料查询
            list = bomMainService.selectWarehouseBomMainList(bomMain);
        }else {
            // 物料查询
            list = bomMainService.selectBomMainList(bomMain);
        }

        return getDataTable(list);
    }

    /**
     * 导出BOM表物料管理列表
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:export')")
    @Log(title = "BOM表物料管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BomMain bomMain)
    {
        List<BomMain> list = bomMainService.selectBomMainList(bomMain);
        ExcelUtil<BomMain> util = new ExcelUtil<BomMain>(BomMain.class);
        util.exportExcel(response, list, "BOM表物料管理数据");
    }

    /**
     * 获取BOM表物料管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return AjaxResult.success(bomMainService.selectBomMainById(id));
    }

    /**
     * 获取BOM表物料管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:query')")
    @GetMapping(value = "/getInfoByCode/{code}")
    public AjaxResult getInfoByCode(@PathVariable("code") String code)
    {
        return AjaxResult.success(bomMainService.selectBomMainByCodeNoDetails(code));
    }


    /**
     * 根据工序ID，获取bomRoute的详情
     * @param id
     * @return
     */
    @GetMapping(value = "/getBomRoute/{id}")
    public AjaxResult getBomRoute(@PathVariable("id") Long id)
    {
        BomOperationRoute route = bomOperationRouteService.selectBomOperationRouteById(id);
        if(null != route) {
            // 优先找BOM的工序
            return AjaxResult.success(route);
        }else {
            // 再找新增任务的工序
            return AjaxResult.success(productionTaskRouteService.selectProductionTaskRouteById(id));
        }

    }


    @PreAuthorize("@ss.hasPermi('stock:bomMain:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = bomMainService.importBomMainList(sheetName, file, updateSupport);
        return AjaxResult.success(message);
    }


    /**
     * 新增BOM表物料管理
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:add')")
    @Log(title = "BOM表物料管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BomMain bomMain)
    {

        bomMain.setCreator(getUsername());
        bomMain.setModifier(getUsername());
        bomMain.setCreationTime(DateUtils.getNowDate());
        bomMain.setModificationTime(DateUtils.getNowDate());
        bomMainService.insertBomMain(bomMain);
        return AjaxResult.success(bomMain.getId());
    }

    /**
     * 修改BOM表物料管理
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:edit')")
    @Log(title = "BOM表物料管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BomMain bomMain)
    {
        bomMain.setModifier(getUsername());
        bomMain.setModificationTime(DateUtils.getNowDate());
        return toAjax(bomMainService.updateBomMain(bomMain));
    }


    /**
     * 修改BOM表物料管理(复制到BOM)
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:edit')")
    @Log(title = "BOM表物料管理(复制到BOM)", businessType = BusinessType.UPDATE)
    @PutMapping("/copyBomDetail")
    public AjaxResult copyBomDetail(@RequestBody BomMain bomMain, @RequestParam Integer bomSelectFlag,
                                    @RequestParam String[] materialCodes, @RequestParam Long[] detailIds)
    {
        if(null == materialCodes || materialCodes.length < 1) {
            throw new ServiceException("请选择需要复制的物料!");
        }
        if(null == detailIds  || detailIds.length < 1) {
            throw new ServiceException("请选择需要复制的物料明细或工序!");
        }
        bomMain.setModifier(getUsername());
        bomMain.setModificationTime(DateUtils.getNowDate());
        return toAjax(bomMainService.copyBomMain(bomMain, bomSelectFlag, materialCodes, detailIds));
    }

    /**
     * 审批BOM表物料管理
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:audit')")
    @Log(title = "审批BOM表物料管理", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody BomMain bomMain, @RequestParam String opt)
    {
        bomMain.setModifier(getUsername());
        bomMain.setModificationTime(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            bomMain.setBillStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            bomMain.setBillStatus(Constants.BILL_STATUS_REJECTED);
        }
        return toAjax(bomMainService.updateBomMain(bomMain));
    }

    /**
     * 提交BOM表物料管理
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:edit')")
    @Log(title = "BOM表物料管理", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody BomMain bomMain, @RequestParam String opt)
    {
        bomMain.setModifier(getUsername());
        bomMain.setModificationTime(DateUtils.getNowDate());
        if(bomMain.getId() == null) {
            bomMain.setCreator(getUsername());
            bomMain.setCreationTime(DateUtils.getNowDate());
            bomMain.setBillStatus(Constants.BILL_STATUS_INIT);
            return toAjax(bomMainService.insertBomMain(bomMain));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                bomMain.setBillStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                bomMain.setBillStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(bomMainService.updateBomMain(bomMain));
        }
    }


    /**
     * 删除BOM表物料管理
     */
    @PreAuthorize("@ss.hasPermi('stock:bomMain:remove')")
    @Log(title = "BOM表物料管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bomMainService.deleteBomMainByIds(ids));
    }
}

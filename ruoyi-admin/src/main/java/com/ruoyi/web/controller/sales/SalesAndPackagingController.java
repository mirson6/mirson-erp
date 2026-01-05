package com.ruoyi.web.controller.sales;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.service.ISalesAndPackagingService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.*;

/**
 * 销售货号及包装Controller
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
@RestController
@RequestMapping("/stock/salesPackaging")
public class SalesAndPackagingController extends BaseController
{
    @Autowired
    private ISalesAndPackagingService salesAndPackagingService;

    /**
     * 查询销售货号及包装列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:query')")
    @GetMapping("/list")
    public TableDataInfo list(SalesAndPackaging salesAndPackaging)
    {
        startPage();
        List<SalesAndPackaging> list = salesAndPackagingService.selectSalesAndPackagingList(salesAndPackaging);
        return getDataTable(list);
    }

    /**
     * 根据产品货号查找销售货号与包装列表
     */
    @GetMapping("/getSalesNumberByCustomer")
    public AjaxResult getSalesNumberByCustomer(@RequestParam String customer)
    {
        String seq = salesAndPackagingService.getSalesNumberByCustomer(customer);
        return AjaxResult.success("success", seq);
    }

    /**
     * 根据产品货号查找销售货号与包装列表
     */
    @GetMapping("/getSalesNumber")
    public AjaxResult getSalesNumber(@RequestParam String productNumber)
    {
        String seq = salesAndPackagingService.getSalesNumberByProductNumber(productNumber);
        return AjaxResult.success("success", seq);
    }

    /**
     * 生成销售货号及包装的BOM
     * @param id
     * @return
     */
    @GetMapping("/generateSalesPackagingBom/{id}")
    public AjaxResult generateSalesPackagingBom(@PathVariable Integer id) {

        return toAjax(salesAndPackagingService.generateSalesAndPackagingBom(id));
    }


    /**
     * 审批销售货号及包装
     */
    @ApiOperation("审批销售货号及包装")
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:audit')")
    @Log(title = "审批销售货号及包装", businessType = BusinessType.APPROVE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody SalesAndPackaging salesAndPackaging, @RequestParam String opt)
    {
        salesAndPackaging.setModifier(getUsername());
        salesAndPackaging.setModificationDate(DateUtils.getNowDate());
        salesAndPackaging.setApprover(getUsername());
        salesAndPackaging.setApprovalDate(DateUtils.getNowDate());
        if("Y".equalsIgnoreCase(opt)) {
            salesAndPackaging.setFormStatus(Constants.BILL_STATUS_APPROVED);
        }else {
            salesAndPackaging.setFormStatus(Constants.BILL_STATUS_INIT);
        }
        return toAjax(salesAndPackagingService.updateFormStatus(salesAndPackaging, opt));
    }

    /**
     * 提交销售货号及包装
     */
    @ApiOperation("提交销售货号及包装")
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:edit')")
    @Log(title = "提交销售货号及包装", businessType = BusinessType.SUBMIT)
    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody SalesAndPackaging salesAndPackaging, @RequestParam String opt)
    {
        salesAndPackaging.setModifier(getUsername());
        salesAndPackaging.setModificationDate(DateUtils.getNowDate());
        if(salesAndPackaging.getId() == null) {
            salesAndPackaging.setCreator(getUsername());
            salesAndPackaging.setCreationDate(DateUtils.getNowDate());
            salesAndPackaging.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            return toAjax(salesAndPackagingService.insertSalesAndPackaging(salesAndPackaging));
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                salesAndPackaging.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                salesAndPackaging.setFormStatus(Constants.BILL_STATUS_INIT);
                return toAjax(salesAndPackagingService.updateFormStatus(salesAndPackaging, opt));
            }
            return toAjax(salesAndPackagingService.updateSalesAndPackaging(salesAndPackaging, opt));
        }
    }

    /**
     * 导出销售货号及包装列表
     */
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:export')")
    @Log(title = "销售货号及包装", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SalesAndPackaging salesAndPackaging)
    {
        List<SalesAndPackaging> list = salesAndPackagingService.selectSalesAndPackagingList(salesAndPackaging);
        ExcelUtil<SalesAndPackaging> util = new ExcelUtil<SalesAndPackaging>(SalesAndPackaging.class);
        util.exportExcel(response, list, "销售货号及包装数据");
    }

    /**
     * 获取销售货号及包装详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Integer id)
    {
        return AjaxResult.success(salesAndPackagingService.selectSalesAndPackagingById(id));
    }

    /**
     * 根据尺码簿的ID获取包装物料信息
     */
    @GetMapping(value = "/getPackagingMaterialList/{id}")
    public AjaxResult getPackagingMaterialList(@PathVariable("id") Long id){
        return AjaxResult.success(salesAndPackagingService.selectPackagingMaterialListBySizeBookId(id));
    }

    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:import')")
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport, String sheetName) throws Exception {
        String message = salesAndPackagingService.importData(sheetName, file);
        return AjaxResult.success(message);
    }


    /**
     * 根据销售编号获取销售货号及包装详细信息
     * @param saleNumbers
     * @return
     */
    @RequestMapping(value = "/getSalesPackageProduct")
    public AjaxResult getSalesPackageProduct(@RequestBody String saleNumbers)
    {
        // 转换参数
        List<String> saleNumberList = new ArrayList<>();
        if(!StringUtils.isEmpty(saleNumbers)){
            if(saleNumbers.indexOf(",") != -1) {
                String[] saleNumberArr = saleNumbers.split(",");
                for(String str : saleNumberArr) {
                    saleNumberList.add(str.trim());
                }
            }else {
                saleNumberList.add(saleNumbers);
            }
        }
        return AjaxResult.success(salesAndPackagingService.selectSalesPackagingProductRelationBySalesNumber(saleNumberList));
    }

    /**
     * 新增销售货号及包装
     */
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:add')")
    @Log(title = "销售货号及包装", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SalesAndPackaging salesAndPackaging)
    {
        salesAndPackaging.setCreator(getUsername());
        salesAndPackaging.setModifier(getUsername());
        salesAndPackaging.setCreationDate(DateUtils.getNowDate());
        salesAndPackaging.setModificationDate(DateUtils.getNowDate());
        salesAndPackagingService.insertSalesAndPackaging(salesAndPackaging);
        return AjaxResult.success(salesAndPackaging.getId());
    }

    /**
     * 修改销售货号及包装
     */
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:edit')")
    @Log(title = "销售货号及包装", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SalesAndPackaging salesAndPackaging)
    {
        salesAndPackaging.setModifier(getUsername());
        salesAndPackaging.setModificationDate(DateUtils.getNowDate());
        return toAjax(salesAndPackagingService.updateSalesAndPackaging(salesAndPackaging, "N"));
    }

    /**
     * 删除销售货号及包装
     */
    @PreAuthorize("@ss.hasPermi('stock:salesPackaging:remove')")
    @Log(title = "销售货号及包装", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(salesAndPackagingService.deleteSalesAndPackagingByIds(ids));
    }
}

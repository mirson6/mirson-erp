package com.ruoyi.web.controller.sample;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.bean.PdfOneData;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.service.PDFService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.ImportSampleInfo;
import com.ruoyi.stock.domain.SampleInfo;
import com.ruoyi.stock.service.ISampleInfoService;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 样品信息Controller
 * 
 * @author admin
 * @date 2023-11-29
 */
@RestController
@RequestMapping("/stock/sample")
public class SampleInfoController extends BaseController
{
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private ISampleInfoService sampleInfoService;

    @Autowired
    private PDFService pdfService;

    /**
     * 查询样品信息列表
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:query')")
    @GetMapping("/list")
    public TableDataInfo list(SampleInfo sampleInfo)
    {
        startPage();
        List<SampleInfo> list = sampleInfoService.selectSampleInfoList(sampleInfo);
        return getDataTable(list);
    }

    /**
     * 导出样品信息列表
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:export')")
    @Log(title = "样品信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SampleInfo sampleInfo)
    {
        List<SampleInfo> list = sampleInfoService.selectSampleInfoList(sampleInfo);
        ExcelUtil<SampleInfo> util = new ExcelUtil<SampleInfo>(SampleInfo.class);
        util.exportExcel(response, list, "样品信息数据");
    }

    /**
     * 获取样品信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:query')")
    @GetMapping(value = "/{source}/{id}")
    public AjaxResult getInfo(@PathVariable("source") String source, @PathVariable("id") Long id)
    {
        return AjaxResult.success(sampleInfoService.selectSampleInfoById(source, id));
    }

    /**
     * 新增样品信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:add')")
    @Log(title = "新增样品信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SampleInfo sampleInfo)
    {
        sampleInfo.setCreator(getUsername());
        sampleInfo.setModifier(getUsername());
        sampleInfo.setCreationDate(DateUtils.getNowDate());
        sampleInfo.setModificationDate(DateUtils.getNowDate());
        sampleInfo.setBillStatus(Constants.BILL_STATUS_INIT);
        sampleInfoService.insertSampleInfo(sampleInfo);
        return AjaxResult.success(sampleInfo.getId());
    }

    /**
     * 导入样品信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:import')")
    @Log(title = "导入样品信息", businessType = BusinessType.SUBMIT)
    @PostMapping("import")
    public AjaxResult importData(@RequestBody List<ImportSampleInfo> importSampleInfoList)
    {
        int result = 0;
        if(null != importSampleInfoList && importSampleInfoList.size() > 0) {
            for(ImportSampleInfo importSampleInfo : importSampleInfoList) {
                SampleInfo sampleInfo = new SampleInfo();
                BeanUtils.copyBeanProp(sampleInfo,importSampleInfo);
                sampleInfo.setCreator(getUsername());
                sampleInfo.setCreationDate(DateUtils.getNowDate());
                sampleInfo.setModifier(getUsername());
                sampleInfo.setModificationDate(DateUtils.getNowDate());
                sampleInfo.setBillStatus(Constants.BILL_STATUS_SUBMIT);
                result = sampleInfoService.insertSampleInfo(sampleInfo);
            }
        }
        return toAjax(result);
    }

    /**
     * 提交样品信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:edit')")
    @Log(title = "提交样品信息", businessType = BusinessType.SUBMIT)
    @PostMapping("submit")
    public AjaxResult submit(@RequestBody SampleInfo sampleInfo, @RequestParam String opt)
    {

        sampleInfo.setModifier(getUsername());
        sampleInfo.setModificationDate(DateUtils.getNowDate());
        if(sampleInfo.getId() == null) {
            sampleInfo.setCreator(getUsername());
            sampleInfo.setCreationDate(DateUtils.getNowDate());
            sampleInfo.setBillStatus(Constants.BILL_STATUS_SUBMIT);
            sampleInfoService.insertSampleInfo(sampleInfo);
            return AjaxResult.success(sampleInfo.getId());
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                // 提交
                sampleInfo.setBillStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                // 撤回
                sampleInfo.setBillStatus(Constants.BILL_STATUS_INIT);
            }
            return toAjax(sampleInfoService.updateSampleInfo(sampleInfo));
        }

    }

    /**
     * 修改样品信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:edit')")
    @Log(title = "样品信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SampleInfo sampleInfo)
    {
        sampleInfo.setModifier(getUsername());
        sampleInfo.setModificationDate(DateUtils.getNowDate());
        sampleInfo.setBillStatus(Constants.BILL_STATUS_INIT);
        return toAjax(sampleInfoService.updateSampleInfo(sampleInfo));
    }

    /**
     * 审批操作
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:audit')")
    @Log(title = "审批操作", businessType = BusinessType.APPROVE)
    @PostMapping("approve")
    public AjaxResult approve(@RequestBody SampleInfo sampleInfo, @RequestParam String opt)
    {
        return toAjax(sampleInfoService.approve(sampleInfo.getId(),opt,getUsername()));
    }


    //模板下载
    @RequestMapping("downloadTemplate")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        ExcelUtil<ImportSampleInfo> util = new ExcelUtil<ImportSampleInfo>(ImportSampleInfo.class);
        util.importTemplateExcel(response, "样品数据");
    }

    /**
     * 删除样品信息
     */
    @PreAuthorize("@ss.hasPermi('stock:sample:remove')")
    @Log(title = "样品信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sampleInfoService.deleteSampleInfoByIds(ids));
    }

    /**
     * 打印物料标签(批量)
     */
    @RequestMapping("printLabelBatch/{labelIds}")
    public void printLabelBatch(HttpServletResponse response, @PathVariable Long[] labelIds) {
        List<PdfOneData> pdfDataList = new ArrayList<>();
        OutputStream out = null;
        InputStream in = null;
        try{
            out = response.getOutputStream();
            for(Long labelId : labelIds){
                SampleInfo sampleInfo = sampleInfoService.selectSampleInfoById(null, labelId);
                PdfOneData pdfOneData = new PdfOneData();
                pdfOneData.setBarCode(sampleInfo.getProductNo());
                pdfDataList.add(pdfOneData);
            }
            in = new FileInputStream(new File(pdfService.printSampleBatch(pdfDataList)));
            int len = 0;
            byte[] buffer = new byte[1024];
            while ((len = in.read(buffer)) > 0) {
                out.write(buffer, 0, len);
            }
            response.setContentType("application/pdf");
        }catch (Exception e){
            logger.error(e.getMessage(), e);
        }finally {
            try {
                IOUtils.close(out);
                IOUtils.close(in);
            } catch (Exception e) {
                logger.error(e.getMessage(), e);
            }
        }
    }
}

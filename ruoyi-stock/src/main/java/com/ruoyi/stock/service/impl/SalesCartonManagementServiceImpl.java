package com.ruoyi.stock.service.impl;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.bean.WorksheetParams;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.vo.carton.CartonData;
import com.ruoyi.stock.domain.vo.carton.CartonDetail;
import com.ruoyi.stock.domain.vo.carton.CartonStructure;
import com.ruoyi.stock.service.ISalesAndPackagingService;
import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.WorkbookUtil;
import org.apache.poi.xssf.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.SalesCartonManagementMapper;
import com.ruoyi.stock.domain.SalesCartonManagement;
import com.ruoyi.stock.service.ISalesCartonManagementService;

/**
 * 纸箱管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
@Service
public class SalesCartonManagementServiceImpl implements ISalesCartonManagementService 
{
    private static final Logger log = LoggerFactory.getLogger(SalesCartonManagementServiceImpl.class);

    @Autowired
    private SalesCartonManagementMapper salesCartonManagementMapper;

    @Autowired
    private ISalesAndPackagingService salesAndPackagingService;

    /**
     * 查询纸箱管理
     * 
     * @param id 纸箱管理主键
     * @return 纸箱管理
     */
    @Override
    public SalesCartonManagement selectSalesCartonManagementById(Long id)
    {
        SalesCartonManagement salesCartonManagement = salesCartonManagementMapper.selectSalesCartonManagementById(id);
        if(null != salesCartonManagement && !StringUtils.isEmpty(salesCartonManagement.getJsonParameters())) {
            CartonData cartonData = JSON.parseObject(salesCartonManagement.getJsonParameters(), CartonData.class);
            salesCartonManagement.setCartonData(cartonData);
        }
        return salesCartonManagement;
    }

    /**
     * 批量导出
     * @param ids
     * @param layoutStyle
     * @return
     */
    @Override
    public Workbook batchExport(Long[] ids, String layoutStyle) {
        // 用于按salesNumber分组的Map


        List<SalesCartonManagement> salesCartonManagementList = new ArrayList<>();
        // 按salesNumber分组，将生成的Workbook放入Map
        for (Long dataId : ids) {
            SalesCartonManagement salesCartonManagement = selectSalesCartonManagementById(dataId);
            salesCartonManagement.setLayoutStyle(layoutStyle);
            if(StringUtils.isEmpty(salesCartonManagement.getSalesNumber())) {
                throw new ServiceException("销售货号不能为空, dataId: " + dataId);
            }
            salesCartonManagementList.add(salesCartonManagement);

        }

        Workbook workbook = generateBatchExportWorkbook(salesCartonManagementList);

//        // 创建最终的合并Workbook
//        Workbook mergedWorkbook =  new XSSFWorkbook();
//
//
//        // 遍历分组后的 Map 并合并到 finalWorkbook 中
//        for (Map.Entry<String, List<Workbook>> entry : workbooksBySalesNumber.entrySet()) {
//            String salesNumber = entry.getKey();
//            List<Workbook> workbooks = entry.getValue();
//
//            // 合并所有工作簿的 Sheet
//            for (Workbook workbook : workbooks) {
////                mergeSheets(mergedWorkbook, workbook, salesNumber);
//                for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
//                    Sheet sourceSheet = workbook.getSheetAt(i);
//                    Sheet targetSheet = mergedWorkbook.createSheet(WorkbookUtil.createSafeSheetName(salesNumber));
//
//                    try {
//                        copySheet(sourceSheet, targetSheet, mergedWorkbook, workbook);
//                    } catch (Exception e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//
////                copySheet(sourceSheet, targetSheet, finalWorkbook, workbook);
//
//            }
//        }
        return workbook;

    }




    /**
     * 生成导出的唛头
     * @param salesCartonManagementList
     * @return
     */
    @Override
    public Workbook generateBatchExportWorkbook(List<SalesCartonManagement> salesCartonManagementList) {
        Workbook workbook = null;
        Map<String, List<WorksheetParams>> worksheetParamsMap = new HashMap<>();
        String layoutStyle = null;
        for(SalesCartonManagement salesCartonManagement : salesCartonManagementList) {
            WorksheetParams worksheetParams = new WorksheetParams();
            Map<String, String> staticSource = new HashMap<>();
            CartonData cartonData = salesCartonManagement.getCartonData();
            if("常规版唛头".equals(salesCartonManagement.getLayoutStyle())) {
                staticSource = generateParams(cartonData.getNormalCartonDetail(), cartonData.getNormalCartonDetail().getCartonStructures());
            }else if("超小箱唛头".equals(salesCartonManagement.getLayoutStyle())){
                staticSource = generateParams(cartonData.getSmallCartonDetail(), cartonData.getSmallCartonDetail().getCartonStructures());
                staticSource.put("po", cartonData.getSmallCartonDetail().getOutPo());
            }else if("美国唛头".equals(salesCartonManagement.getLayoutStyle())){
                staticSource = generateParams(cartonData.getAmericaCartonDetail(), cartonData.getAmericaCartonDetail().getCartonStructures());
            }else if("墨西哥唛头".equals(salesCartonManagement.getLayoutStyle())){
                staticSource = generateParams(cartonData.getAmericaCartonDetail(), cartonData.getAmericaCartonDetail().getCartonStructures());
            }else if("意大利唛头".equals(salesCartonManagement.getLayoutStyle())){
                staticSource = generateParams(cartonData.getAmericaCartonDetail(), cartonData.getAmericaCartonDetail().getCartonStructures());
            }
            staticSource.put("sheetName", salesCartonManagement.getLayoutStyle());
            SalesAndPackaging salesAndPackaging = salesAndPackagingService.selectSalesPackagingProductBySalesNumber(salesCartonManagement.getSalesNumber());
            if(null != salesAndPackaging) {
                staticSource.put("factorySku", salesCartonManagement.getProductItemNumber());
                if(null != salesAndPackaging.getSalesPackagingProductRelationList() && salesAndPackaging.getSalesPackagingProductRelationList().size() > 0) {
                    staticSource.put("factorySku", salesAndPackaging.getSalesPackagingProductRelationList().get(0).getOldProductNo());
                }


            }
            worksheetParams.setStaticSource(staticSource);
            worksheetParams.setNewSheetName(salesCartonManagement.getSalesNumber());
            worksheetParams.setLayoutStyle(salesCartonManagement.getLayoutStyle());
            layoutStyle = salesCartonManagement.getLayoutStyle();

            String salesNumber =  salesCartonManagement.getSalesNumber().length()>15?salesCartonManagement.getSalesNumber().substring(0, 15):salesCartonManagement.getSalesNumber() ;
            worksheetParamsMap
                    .computeIfAbsent(salesNumber, k -> new ArrayList<>())
                    .add(worksheetParams);
        }
        InputStream ins = null;
        try {
            ins = TemplateConvert.class.getResourceAsStream("/excel/唛头模板.xlsx");
            workbook = TemplateConvert.buildByTemplate(ins, worksheetParamsMap, layoutStyle);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }finally {
            IOUtils.closeQuietly(ins);
        }

        return workbook;
    }

    /**
     * 生成导出的唛头
     * @param salesCartonManagement
     * @return
     */
    @Override
    public Workbook generateExportWorkbook(SalesCartonManagement salesCartonManagement) {
        Workbook workbook = null;
        Map<String, String> staticSource = new HashMap<>();
        CartonData cartonData = salesCartonManagement.getCartonData();
        if("常规版唛头".equals(salesCartonManagement.getLayoutStyle())) {
            staticSource = generateParams(cartonData.getNormalCartonDetail(), cartonData.getNormalCartonDetail().getCartonStructures());
        }else if("超小箱唛头".equals(salesCartonManagement.getLayoutStyle())){
            staticSource = generateParams(cartonData.getSmallCartonDetail(), cartonData.getSmallCartonDetail().getCartonStructures());
            staticSource.put("po", cartonData.getSmallCartonDetail().getOutPo());
        }else if("美国唛头".equals(salesCartonManagement.getLayoutStyle())){
            staticSource = generateParams(cartonData.getAmericaCartonDetail(), cartonData.getAmericaCartonDetail().getCartonStructures());
        }else if("墨西哥唛头".equals(salesCartonManagement.getLayoutStyle())){
            staticSource = generateParams(cartonData.getAmericaCartonDetail(), cartonData.getAmericaCartonDetail().getCartonStructures());
        }else if("意大利唛头".equals(salesCartonManagement.getLayoutStyle())){
            staticSource = generateParams(cartonData.getAmericaCartonDetail(), cartonData.getAmericaCartonDetail().getCartonStructures());
        }
        staticSource.put("sheetName", salesCartonManagement.getLayoutStyle());
        SalesAndPackaging salesAndPackaging = salesAndPackagingService.selectSalesPackagingProductBySalesNumber(salesCartonManagement.getSalesNumber());
        if(null != salesAndPackaging) {
            staticSource.put("factorySku", salesCartonManagement.getProductItemNumber());
            if(null != salesAndPackaging.getSalesPackagingProductRelationList() && salesAndPackaging.getSalesPackagingProductRelationList().size() > 0) {
                staticSource.put("factorySku", salesAndPackaging.getSalesPackagingProductRelationList().get(0).getOldProductNo());
            }
        }
        try {
            workbook = TemplateConvert.buildByTemplate(TemplateConvert.class.getResourceAsStream("/excel/唛头模板.xlsx"), staticSource, null);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }

        return workbook;
    }

    /**
     * 生成模板参数
     * @param cartonDetail
     * @param cartonStructureList
     * @return
     */
    private static Map<String, String> generateParams(CartonDetail cartonDetail, List<CartonStructure> cartonStructureList) {
        Map<String, String> staticSource = new HashMap<>();
        staticSource.put("sheetName", "常规版唛头");
        staticSource.put("po", cartonDetail.getTopPo());
        staticSource.put("topDept", cartonDetail.getTopDept());
        staticSource.put("topPo", cartonDetail.getTopPo());
        staticSource.put("topSku", cartonDetail.getTopSku());
        staticSource.put("topDesc", cartonDetail.getTopDesc());
        staticSource.put("topColor", cartonDetail.getTopColor());
        staticSource.put("topQty", cartonDetail.getTopQty());
        staticSource.put("outDept", cartonDetail.getOutDept());
        staticSource.put("outType", cartonDetail.getOutType());
        staticSource.put("outPo", cartonDetail.getOutPo());
        staticSource.put("outSku", cartonDetail.getOutSku());
        staticSource.put("outCtn", cartonDetail.getOutCtn());
        staticSource.put("outQty", cartonDetail.getOutQty());
        staticSource.put("outNw", cartonDetail.getOutNw());
        staticSource.put("outGw", cartonDetail.getOutGw());
        staticSource.put("outMeas", cartonDetail.getOutMeas());
        staticSource.put("outDesc", cartonDetail.getOutDesc());
        staticSource.put("outColor", cartonDetail.getOutColor());
        staticSource.put("sideDept", cartonDetail.getSideDept());
        staticSource.put("sidePo", cartonDetail.getSidePo());
        staticSource.put("sideSku", cartonDetail.getSideSku());
        staticSource.put("sideDesc", cartonDetail.getSideDesc());
        staticSource.put("sideColor", cartonDetail.getSideColor());
        staticSource.put("sideQty", cartonDetail.getSideQty());
        staticSource.put("sideNw", cartonDetail.getSideNw());
        staticSource.put("sideGw", cartonDetail.getSideGw());
        staticSource.put("sideMeas", cartonDetail.getSideMeas());
        staticSource.put("sideCtn", cartonDetail.getSideCtn());
        staticSource.put("innerPo", cartonDetail.getInnerPo());
        staticSource.put("innerSku", cartonDetail.getInnerSku());
        staticSource.put("innerDesc", cartonDetail.getInnerDesc());
        staticSource.put("innerColor", cartonDetail.getInnerColor());
        staticSource.put("innerQty", cartonDetail.getInnerQty());
        staticSource.put("innerDept", cartonDetail.getInnerDept());

        if(null != cartonStructureList && cartonStructureList.size()>0) {
            for (int i = 0; i < cartonStructureList.size(); i++) {
                Map<String, String> rowMap = new HashMap<>();
                String flag = "d" + (i + 1) + ".";
                CartonStructure cartonStructure = cartonStructureList.get(i);
                staticSource.put(flag + "cartonType", "" + cartonStructure.getCartonType());
                staticSource.put(flag + "cartonPaper", cartonStructure.getCartonPaper());
                staticSource.put(flag + "length", cartonStructure.getLength());
                staticSource.put(flag + "width", cartonStructure.getWidth());
                staticSource.put(flag + "height", cartonStructure.getHeight());
                staticSource.put(flag + "quantity", cartonStructure.getQuantity());
                staticSource.put(flag + "unit", cartonStructure.getUnit());
            }
        }
        return staticSource;
    }

    /**
     * 查询纸箱管理列表
     * 
     * @param salesCartonManagement 纸箱管理
     * @return 纸箱管理
     */
    @Override
    public List<SalesCartonManagement> selectSalesCartonManagementList(SalesCartonManagement salesCartonManagement)
    {
        List<SalesCartonManagement> salesCartonManagements = salesCartonManagementMapper.selectSalesCartonManagementList(salesCartonManagement);
        if(null != salesCartonManagements && salesCartonManagements.size() > 0 ) {
            for (SalesCartonManagement cartonManagement : salesCartonManagements) {
                String jsonParams = cartonManagement.getJsonParameters();
                if(!StringUtils.isEmpty(jsonParams)) {
                    CartonData cartonData = JSON.parseObject(jsonParams, CartonData.class);
                    List<CartonStructure> structureList = cartonData.getNormalCartonDetail().getCartonStructures();
                    CartonStructure topCartonStructure = null;
                    CartonStructure outCartonStructure = null;
                    for (CartonStructure cartonStructure : structureList) {
                        if("外箱".equals(cartonStructure.getCartonType())) {
                            outCartonStructure = cartonStructure;
                        } else  {
                            topCartonStructure = cartonStructure;
                        }
                    }
                    structureList.clear();
                    structureList = new ArrayList<>();
                    // 调整顺序
                    structureList.add(topCartonStructure);
                    structureList.add(outCartonStructure);
                    cartonData.getNormalCartonDetail().setCartonStructures(structureList);
                    cartonManagement.setCartonData(cartonData);
                }
            }
        }

        return salesCartonManagements;
    }

    /**
     * 新增纸箱管理
     * 
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    @Override
    public int insertSalesCartonManagement(SalesCartonManagement salesCartonManagement)
    {
        return salesCartonManagementMapper.insertSalesCartonManagement(salesCartonManagement);
    }

    /**
     * 修改纸箱管理
     * 
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    @Override
    public int updateSalesCartonManagement(SalesCartonManagement salesCartonManagement)
    {
        CartonData cartonData = salesCartonManagement.getCartonData();
        if(null != cartonData) {
            salesCartonManagement.setJsonParameters(JSON.toJSONString(cartonData));
        }
        return salesCartonManagementMapper.updateSalesCartonManagement(salesCartonManagement);
    }

    /**
     * 批量删除纸箱管理
     * 
     * @param ids 需要删除的纸箱管理主键
     * @return 结果
     */
    @Override
    public int deleteSalesCartonManagementByIds(Long[] ids)
    {
        return salesCartonManagementMapper.deleteSalesCartonManagementByIds(ids);
    }

    /**
     * 修改纸箱管理
     *
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    @Override
    public int updateSalesCartonManagementWithoutNullCheck(SalesCartonManagement salesCartonManagement)
    {
        return salesCartonManagementMapper.updateSalesCartonManagementWithoutNullCheck(salesCartonManagement);
    }

    /**
     * 删除纸箱管理信息
     * 
     * @param id 纸箱管理主键
     * @return 结果
     */
    @Override
    public int deleteSalesCartonManagementById(Long id)
    {
        return salesCartonManagementMapper.deleteSalesCartonManagementById(id);
    }
}

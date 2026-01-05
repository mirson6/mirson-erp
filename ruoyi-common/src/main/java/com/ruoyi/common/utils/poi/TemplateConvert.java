package com.ruoyi.common.utils.poi;


import com.ruoyi.common.bean.WorksheetParams;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import org.apache.poi.hssf.usermodel.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletResponse;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.util.*;

/**
 * Excel模板工具类
 *
 * @author 天罡gg
 * @date 2022/10/12 9:41
 */
public class TemplateConvert {

    private static final Logger log = LoggerFactory.getLogger(TemplateConvert.class);

    private static final int EMU_PER_PIXEL = 9525; // 每像素的EMU值


    public static void main(String[] args) throws Exception {
//        int rows = 10; // 模拟10行
//        List<Map<String, String>> dataList = new ArrayList<>();
//
//        for (int i = 1; i <= rows; i++) {
//            // 一行
//            Map<String, String> rowMap = new HashMap<>();
//            rowMap.put("customNo", "" + i);
//            rowMap.put("productNo", "productNo" + i);
//            rowMap.put("productName", "productName" + (i * 100));
//            dataList.add(rowMap);
//        }
//        List<DynamicSource> dynamicSourceList = DynamicSource.createList("p", dataList);
//        Map<String, String> staticSource = new HashMap<>();
//        staticSource.put("po", "1");
//        staticSource.put("topDept", "2");
//        staticSource.put("topPo", "3");
//        staticSource.put("topSku", "4");
//        staticSource.put("topDesc", "5");
//        staticSource.put("title", "poi-excel-template");
//        Workbook workbook = buildByTemplate(new FileInputStream("d:/temp/test.xlsx"), staticSource, dynamicSourceList);
//        save(workbook, "d:/temp/hetong_convert.xlsx");
        printCustomer();

    }

    public static void printCustomer() throws Exception {
        int rows = 10; // 模拟10行
        List<Map<String, String>> dataList = new ArrayList<>();

        for (int i = 1; i <= rows; i++) {
            // 一行
            Map<String, String> rowMap = new HashMap<>();
            rowMap.put("customNo", "" + i);
            rowMap.put("productNo", "productNo" + i);
            rowMap.put("productName", "productName" + (i * 100));
            rowMap.put("imageTitle", "d:/321.png");
            dataList.add(rowMap);
        }
        List<DynamicSource> dynamicSourceList = DynamicSource.createList("p", dataList);
        Map<String, String> staticSource = new HashMap<>();
        staticSource.put("po", "1");
        staticSource.put("topDept", "2");
        staticSource.put("topPo", "3");
        staticSource.put("topSku", "4");
        staticSource.put("topDesc", "5");
        staticSource.put("title", "poi-excel-template");
        staticSource.put("imageTitle", "d:/321.png");
        Workbook workbook = buildByTemplate(new FileInputStream("d:/temp/合同模版(散客).xlsx"), staticSource, dynamicSourceList);
        save(workbook, "d:/temp/合同模版(散客)_result.xlsx");

    }


    public static Workbook buildByTemplate(URL url
            , Map<String, String> staticSource, List<DynamicSource> dynamicSourceList) throws IOException {
        InputStream inputStream = url.openConnection().getInputStream();
        return buildByTemplate(inputStream, staticSource, dynamicSourceList);
    }

    public static Workbook buildByTemplate(String excelTemplatePath
            , Map<String, String> staticSource, List<DynamicSource> dynamicSourceList) throws IOException {
        InputStream inputStream = new FileInputStream(excelTemplatePath);
        return buildByTemplate(inputStream, staticSource, dynamicSourceList);
    }

    public static Workbook buildByTemplate4ProductionTask(InputStream inputStream
            , Map<String, WorksheetParams> worksheetParamsMap, String layoutStyle) throws Exception {
        if(null == worksheetParamsMap || worksheetParamsMap.size() < 1) {
            return null;
        }
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
        List<String> generateSheetNames = new ArrayList<>();
        for (Map.Entry<String, WorksheetParams> entry : worksheetParamsMap.entrySet()) {
            WorksheetParams worksheetParams = entry.getValue();
            XSSFSheet sheet = workbook.getSheet(worksheetParams.getSheetName());
            if(null == sheet) {
                throw new ServiceException("未找到模板, 页签: " + worksheetParams.getSheetName());
            }
            String newSheetName = worksheetParams.getNewSheetName().replaceAll("部", "");
            if("生产任务生产单-后工序".equals(worksheetParams.getLayoutStyle())) {
                newSheetName = worksheetParams.getNewSheetName();
            }
            XSSFSheet dataSheet = workbook.cloneSheet(workbook.getSheetIndex(sheet.getSheetName()), newSheetName);
            // 按模板处理
            handleSheet(workbook, dataSheet, worksheetParams.getStaticSource(), worksheetParams.getDynamicSourceList());
            if(generateSheetNames.indexOf(newSheetName) == -1) {
                generateSheetNames.add(newSheetName);
            }

        }
        // 清除导出模板原有的标签
        int nums = workbook.getNumberOfSheets();
        List<String> removeSheetNames = new ArrayList<>();
        for (int i = 0; i < nums; i++) {
            XSSFSheet tmpSheet = workbook.getSheetAt(i);
            if(generateSheetNames.indexOf(tmpSheet.getSheetName()) == -1) {
                removeSheetNames.add(tmpSheet.getSheetName());
            };
        }
        // 移除不必要的sheet
        for (String removeSheetName : removeSheetNames) {
            workbook.removeSheetAt(workbook.getSheetIndex(removeSheetName));
        }

        return workbook;
    }

    public static Workbook buildByTemplateMulti(InputStream inputStream
            , Map<String, WorksheetParams> worksheetParamsMap, String layoutStyle) throws Exception {
        if(null == worksheetParamsMap || worksheetParamsMap.size() < 1) {
            return null;
        }
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
//        String layoutStyle = worksheetParamsList.get(0).getLayoutStyle();
        XSSFSheet sheet = workbook.getSheetAt(0);
        if(layoutStyle != null ){
            sheet = workbook.getSheet(layoutStyle);
        }
        // 移除其他的sheet模板
        int nums = workbook.getNumberOfSheets();
        List<String> removeSheetNames = new ArrayList<>();
        for (int i = 0; i < nums; i++) {
            XSSFSheet tmpSheet = workbook.getSheetAt(i);
            if(!sheet.getSheetName().equals(tmpSheet.getSheetName())) {
                removeSheetNames.add(tmpSheet.getSheetName());
            };
        }
        // 移除不必要的sheet
        for (String removeSheetName : removeSheetNames) {
            workbook.removeSheetAt(workbook.getSheetIndex(removeSheetName));
        }

        for (Map.Entry<String, WorksheetParams> entry : worksheetParamsMap.entrySet()) {
            WorksheetParams worksheetParams = entry.getValue();
            XSSFSheet dataSheet = workbook.cloneSheet(workbook.getSheetIndex(sheet.getSheetName()), worksheetParams.getNewSheetName());
            // 按模板处理
            handleSheet(workbook, dataSheet, worksheetParams.getStaticSource(), worksheetParams.getDynamicSourceList());
        }

        // 移除sheet模板
        if(layoutStyle != null ){
            workbook.removeSheetAt(workbook.getSheetIndex(layoutStyle));
        }else {
            workbook.removeSheetAt(0);
        }


        return workbook;
    }

    public static Workbook buildByTemplate(InputStream inputStream
            , Map<String, List<WorksheetParams>> worksheetParamsMap, String layoutStyle) throws Exception {
        if(null == worksheetParamsMap || worksheetParamsMap.size() < 1) {
            return null;
        }
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
//        String layoutStyle = worksheetParamsList.get(0).getLayoutStyle();
        XSSFSheet sheet = workbook.getSheetAt(0);
        if(layoutStyle != null ){
            sheet = workbook.getSheet(layoutStyle);
        }
        // 移除其他的sheet模板
        int nums = workbook.getNumberOfSheets();
        List<String> removeSheetNames = new ArrayList<>();
        for (int i = 0; i < nums; i++) {
            XSSFSheet tmpSheet = workbook.getSheetAt(i);
            if(!sheet.getSheetName().equals(tmpSheet.getSheetName())) {
                removeSheetNames.add(tmpSheet.getSheetName());
            };
        }
        // 移除不必要的sheet
        for (String removeSheetName : removeSheetNames) {
            workbook.removeSheetAt(workbook.getSheetIndex(removeSheetName));
        }

        for (Map.Entry<String, List<WorksheetParams>> entry : worksheetParamsMap.entrySet()) {
            // 创建一个新的sheet用于合并
            XSSFSheet mergedSheet = workbook.createSheet(entry.getKey());
            List<WorksheetParams> worksheetParamsList = entry.getValue();
            int startRow = 0;
            for (WorksheetParams worksheetParams : worksheetParamsList) {
                XSSFSheet dataSheet = workbook.cloneSheet(workbook.getSheetIndex(sheet.getSheetName()), worksheetParams.getNewSheetName());
                // 按模板处理
                handleSheet(workbook, dataSheet, worksheetParams.getStaticSource(), worksheetParams.getDynamicSourceList());
                // 复制内容到mergedSheet
                copySheet(dataSheet, mergedSheet, workbook, startRow);
                // 获取源Sheet的缩放比例
                long zoomScale = dataSheet.getCTWorksheet().getSheetViews().getSheetViewArray(0).getZoomScale();
                // 设置目标Sheet的缩放比例
                mergedSheet.getCTWorksheet().getSheetViews().getSheetViewArray(0).setZoomScale(zoomScale);

                startRow += dataSheet.getLastRowNum() + 1;  // 更新起始行数
                workbook.removeSheetAt(workbook.getSheetIndex(dataSheet.getSheetName()));
            }
        }


        // 移除sheet模板
        if(layoutStyle != null ){
            workbook.removeSheetAt(workbook.getSheetIndex(layoutStyle));
        }else {
            workbook.removeSheetAt(0);
        }


        return workbook;
    }

    // ================== sheet内容复制 ===============================
    private static int copySheet(Sheet sourceSheet, Sheet targetSheet, Workbook targetWorkbook, int startRow) throws Exception {
        // 复制合并单元格
        for (int i = 0; i < sourceSheet.getNumMergedRegions(); i++) {
            CellRangeAddress mergedRegion = sourceSheet.getMergedRegion(i);
            CellRangeAddress newMergedRegion = new CellRangeAddress(
                    mergedRegion.getFirstRow() + startRow,
                    mergedRegion.getLastRow() + startRow,
                    mergedRegion.getFirstColumn(),
                    mergedRegion.getLastColumn()
            );

            // 检查目标 Sheet 是否已经存在相同的合并区域
            if (!isMergedRegionExists(targetSheet, newMergedRegion)) {
                targetSheet.addMergedRegion(newMergedRegion);
            }
        }

        // 复制每一行
        for (int i = 0; i <= sourceSheet.getLastRowNum(); i++) {
            Row sourceRow = sourceSheet.getRow(i);
            Row targetRow = targetSheet.createRow(i + startRow);
            if (sourceRow != null) {
                copyRow(sourceRow, targetRow, targetWorkbook);
            }
        }

        // 复制列宽
        for (int i = 0; i < sourceSheet.getRow(0).getLastCellNum(); i++) {
            targetSheet.setColumnWidth(i, sourceSheet.getColumnWidth(i));
        }

        // 复制图片
        copyPictures(sourceSheet, targetSheet, targetWorkbook, startRow);
        return startRow;
    }



    // 检查合并区域是否已经存在
    private static boolean isMergedRegionExists(Sheet sheet, CellRangeAddress region) {
        for (int i = 0; i < sheet.getNumMergedRegions(); i++) {
            if (sheet.getMergedRegion(i).formatAsString().equals(region.formatAsString())) {
                return true;
            }
        }
        return false;
    }

    private static void copyRow(Row sourceRow, Row targetRow, Workbook targetWorkbook) {
        targetRow.setHeight(sourceRow.getHeight());  // 复制行高

        for (int i = 0; i < sourceRow.getLastCellNum(); i++) {
            Cell sourceCell = sourceRow.getCell(i);
            Cell targetCell = targetRow.createCell(i);

            if (sourceCell != null) {
                copyCell(sourceCell, targetCell, targetWorkbook);
            }
        }
    }

    private static void copyCell(Cell sourceCell, Cell targetCell, Workbook targetWorkbook) {
        // 复制单元格内容
        switch (sourceCell.getCellType()) {
            case STRING:
                targetCell.setCellValue(sourceCell.getStringCellValue());
                break;
            case NUMERIC:
                targetCell.setCellValue(sourceCell.getNumericCellValue());
                break;
            case BOOLEAN:
                targetCell.setCellValue(sourceCell.getBooleanCellValue());
                break;
            case FORMULA:
                targetCell.setCellFormula(sourceCell.getCellFormula());
                break;
            case BLANK:
                targetCell.setBlank();
                break;
            default:
                break;
        }

        // 复制单元格样式
        copyCellStyle(sourceCell, targetCell, targetWorkbook);
    }

    private static void copyCellStyle(Cell sourceCell, Cell targetCell, Workbook targetWorkbook) {
        CellStyle sourceCellStyle = sourceCell.getCellStyle();
        CellStyle targetCellStyle = targetWorkbook.createCellStyle();
        targetCellStyle.cloneStyleFrom(sourceCellStyle);
        targetCell.setCellStyle(targetCellStyle);
    }

    private static void copyPictures(Sheet sourceSheet, Sheet targetSheet, Workbook targetWorkbook, int startRow) throws Exception {
        if (sourceSheet instanceof XSSFSheet && targetSheet instanceof XSSFSheet) {
            XSSFSheet sourceXSSFSheet = (XSSFSheet) sourceSheet;
            XSSFSheet targetXSSFSheet = (XSSFSheet) targetSheet;

            XSSFDrawing sourceDrawing = sourceXSSFSheet.getDrawingPatriarch();
            if (sourceDrawing != null) {
                XSSFDrawing targetDrawing = targetXSSFSheet.createDrawingPatriarch();

                for (XSSFShape shape : sourceDrawing.getShapes()) {
                    if (shape instanceof XSSFPicture) {
                        XSSFPicture sourcePicture = (XSSFPicture) shape;
                        XSSFPictureData pictureData = sourcePicture.getPictureData();
                        XSSFClientAnchor sourceAnchor = (XSSFClientAnchor) sourcePicture.getAnchor();

                        // 计算目标锚点的大小和位置
                        XSSFClientAnchor targetAnchor = new XSSFClientAnchor(
                                sourceAnchor.getDx1(), sourceAnchor.getDy1(),
                                sourceAnchor.getDx2(), sourceAnchor.getDy2(),
                                sourceAnchor.getCol1(), sourceAnchor.getRow1() + startRow,
                                sourceAnchor.getCol2(), sourceAnchor.getRow2() + startRow
                        );
                        targetAnchor.setAnchorType(sourceAnchor.getAnchorType());

                        // 添加图片到目标工作表
                        int pictureIndex = targetWorkbook.addPicture(pictureData.getData(), pictureData.getPictureType());
                        XSSFPicture targetPicture = targetDrawing.createPicture(targetAnchor, pictureIndex);

//                         复制图片的属性（如大小和样式）
//                        targetPicture.resize();  // 根据需要调整图片大小
                    }
                }
            }
        }
    }


    // ================== sheet内容复制  end  ===============================
    public static Workbook buildByTemplate(InputStream inputStream
            , Map<String, String> staticSource, List<DynamicSource> dynamicSourceList) throws IOException {
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
        XSSFSheet sheet = workbook.getSheetAt(0);
        if(staticSource.get("sheetName")!= null ){
            sheet = workbook.getSheet(staticSource.get("sheetName"));
        }
        int nums = workbook.getNumberOfSheets();
        List<String> removeSheetNames = new ArrayList<>();
        for (int i = 0; i < nums; i++) {
            XSSFSheet tmpSheet = workbook.getSheetAt(i);
            if(!sheet.getSheetName().equals(tmpSheet.getSheetName())) {
                removeSheetNames.add(tmpSheet.getSheetName());
            };
        }
        // 移除不必要的sheet
        for (String removeSheetName : removeSheetNames) {
            workbook.removeSheetAt(workbook.getSheetIndex(removeSheetName));
        }

        // 按模板处理
        handleSheet(workbook, sheet, staticSource, dynamicSourceList);
        return workbook;
    }


    public static void replaceImageValue(Cell cell, String imageName, XSSFSheet sheet, XSSFWorkbook workbook, Map<String, String> map) {
        BufferedImage bufferImg = null;//图片
        ByteArrayOutputStream byteArrayOut = null;
        InputStream resource = null;
        try {
            // 先把读进来的图片放到一个ByteArrayOutputStream中，以便产生ByteArray
            byteArrayOut = new ByteArrayOutputStream();
            if(imageName.startsWith("/profile")) {
                imageName = RuoYiConfig.getProfile() + File.separator + imageName.substring(8);
            }
            resource = new FileInputStream(imageName);
            if(resource == null){
                throw new ServiceException("图片资源不存在: " + imageName);
            }
            bufferImg = ImageIO.read(resource);

            // 将图片写入流中
            ImageIO.write(bufferImg, "png", byteArrayOut);

            // 利用HSSFPatriarch将图片写入EXCEL
            XSSFDrawing patriarch = sheet.createDrawingPatriarch();
            String fileName = map.get("fileName") == null? "" : map.get("fileName");
            // 定义单元格位置
            XSSFCreationHelper creationHelper = workbook.getCreationHelper();
            XSSFClientAnchor clientAnchor = creationHelper.createClientAnchor();
            clientAnchor.setCol1(cell.getColumnIndex());
            clientAnchor.setRow1(cell.getRowIndex());
            double scaleX = 1;
            double scaleY = 1;
            clientAnchor.setDx1(0);
            clientAnchor.setDy1(0);
            if(fileName.startsWith("销售合同")) {
                clientAnchor.setCol2(cell.getColumnIndex());
                clientAnchor.setRow2(cell.getRowIndex() + 3);
                scaleX = 0.7;
                scaleY = 0.82;
                // 将像素值转换为EMU单位
                clientAnchor.setDx2(130 * EMU_PER_PIXEL);  // 计算宽度的EMU值
                clientAnchor.setDy2(70 * EMU_PER_PIXEL); // 计算高度的EMU值
            }else if(fileName.startsWith("报价单模板")) {
                clientAnchor.setCol2(cell.getColumnIndex());
                clientAnchor.setRow2(cell.getRowIndex());
                clientAnchor.setDx2(230 * EMU_PER_PIXEL);  // 计算宽度的EMU值
                clientAnchor.setDy2(50 * EMU_PER_PIXEL); // 计算高度的EMU值
                scaleX = 0.5;
                scaleY = 0.5;
            }


            //x1,y1,x2,y2
//            HSSFClientAnchor anchor = new HSSFClientAnchor(x1, y1, x2, y2,
//                    (short)cell.getColumnIndex(), (short)cell.getRowIndex(), (short)cell.getColumnIndex(), (short)cell.getRowIndex());
//            anchor.setAnchorType(ClientAnchor.AnchorType.MOVE_AND_RESIZE);
//            // 设置图片锚定方式
            clientAnchor.setAnchorType(ClientAnchor.AnchorType.MOVE_AND_RESIZE);

//            XSSFPicture picture = patriarch.createPicture(anchor, workbook.addPicture(byteArrayOut
//                    .toByteArray(), HSSFWorkbook.PICTURE_TYPE_PNG));



            // 插入图片  PICTURE_TYPE_PNG是图片的类型
//            int pictureIndex = workbook.addPicture(byteArrayOut.toByteArray(), Workbook.PICTURE_TYPE_PNG);
//            XSSFPicture picture = patriarch.createPicture(clientAnchor, pictureIndex);
//
//            picture.getPreferredSize().setDx1(0);
//            picture.getPreferredSize().setDy1(0);
//            picture.getPreferredSize().setDx2(60 * EMU_PER_PIXEL);
//            picture.getPreferredSize().setDy2(10 * EMU_PER_PIXEL);
//            picture.getPreferredSize().setAnchorType(ClientAnchor.AnchorType.DONT_MOVE_AND_RESIZE);

            XSSFPicture picture = patriarch.createPicture(clientAnchor, workbook.addPicture(byteArrayOut
                    .toByteArray(), HSSFWorkbook.PICTURE_TYPE_PNG));
//            anchor.setAnchorType(ClientAnchor.AnchorType.MOVE_AND_RESIZE);
            // 获取图像的CTBlipFillProperties对象
            picture.resize(scaleX, scaleY);
//            picture.resize();

        } catch (Exception e) {
            log.error("图片写入excel失败", e);
        } finally {
            if (byteArrayOut != null) {
                try {
                    byteArrayOut.close();
                } catch (IOException e) {
                    log.error("关闭流失败", e);
                }
            }
            if (resource != null) {
                try {
                    resource.close();
                } catch (IOException e) {
                    log.error("关闭流失败", e);
                }
            }

        }

    }

    public static Workbook buildByHSSFTemplate(InputStream inputStream
            , Map<String, String> staticSource, List<DynamicSource> dynamicSourceList) throws IOException {
        HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
        HSSFSheet sheet = workbook.getSheetAt(0);
        // 按模板处理
        handleHSSFSheet(workbook, sheet, staticSource, dynamicSourceList);
        return workbook;
    }


    public static void save(Workbook workbook, String excelFilePath) throws IOException {
        FileOutputStream outputStream = new FileOutputStream(excelFilePath);
        save(workbook, outputStream);
    }

    public static void save(Workbook workbook, String excelName, HttpServletResponse response) throws IOException {
        String fileName = System.currentTimeMillis() + "_"
                + new String(excelName.trim().getBytes("iso-8859-1"), "utf-8") + ".xlsx";
        response.setHeader("Content-Disposition", "attachmentuan;filename=" + fileName);
        response.setContentType("application/x-msdownload;charset=utf-8");
        OutputStream outputStream = response.getOutputStream();// 不同类型的文件对应不同的MIME类型
        save(workbook, outputStream);
    }

    public static void save(Workbook workbook, OutputStream outputStream) throws IOException {
        workbook.write(outputStream);
        outputStream.flush();
        outputStream.close();
        workbook.close();
    }

    private static void handleHSSFSheet(Workbook workbook, HSSFSheet sheet, Map<String, String> staticSource, List<DynamicSource> dynamicSourceList) {
        for (int i = sheet.getFirstRowNum(); i <= sheet.getLastRowNum(); i++) {
            HSSFRow row = sheet.getRow(i);
            DynamicSource dynamicSource = parseDynamicRow(row, dynamicSourceList);
            if (dynamicSource != null) {
                i = handleHSSFDynamicRows(workbook, dynamicSource, staticSource, sheet, i);
            } else {
                replaceRowValue(workbook, sheet, row, staticSource, staticSource,  null);
            }
        }
    }

    private static void handleSheet(Workbook workbook, XSSFSheet sheet, Map<String, String> staticSource, List<DynamicSource> dynamicSourceList) {
        for (int i = sheet.getFirstRowNum(); i <= sheet.getLastRowNum(); i++) {
            XSSFRow row = sheet.getRow(i);
            DynamicSource dynamicSource = parseDynamicRow(row, dynamicSourceList);
            if (dynamicSource != null) {
                i = handleDynamicRows(workbook, dynamicSource, staticSource, sheet, i);
            } else {
                replaceRowValue(workbook, sheet,  row, staticSource, staticSource, null);
            }
        }
    }

    private static String getStrCellValue(Cell cell) {
        String value = null;
        switch (cell.getCellType()) {
            case STRING:
                value = cell.getStringCellValue();
                break;
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    value = cell.getDateCellValue().toString();
                } else {
                    value = Double.toString(cell.getNumericCellValue());
                }
                break;
            case BOOLEAN:
                value = Boolean.toString(cell.getBooleanCellValue());
                break;
            case FORMULA:
                switch(cell.getCachedFormulaResultType()) {
                    case NUMERIC:
                        value = Double.toString(cell.getNumericCellValue());
                        break;
                    case STRING:
                        value = cell.getStringCellValue();
                        break;
                }
                break;
            default:
                value = cell.getStringCellValue();
                break;
        }
        return value;
    }

    private static DynamicSource parseDynamicRow(Row row, List<DynamicSource> dynamicSourceList) {
        if (isEmpty(dynamicSourceList) || row == null) {
            return null;
        }
        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if(null != cell) {
                String value = getStrCellValue(cell);
                if (value != null) {
                    for (DynamicSource current : dynamicSourceList) {
                        if (value.indexOf("{{" + current.getId() + ".") != -1) {
                            return current;
                        }
                    }
                }
            }
        }
        return null;
    }

    private static int handleHSSFDynamicRows(Workbook workbook, DynamicSource dynamicSource, Map<String, String> staticSource, HSSFSheet sheet, int rowIndex) {
        if (isEmpty(dynamicSource)) {
            return rowIndex;
        }
        int rows = dynamicSource.getDataList().size();
        // 因为模板行本身占1行，所以-1
        int copyRows = rows - 1;
        if (copyRows > 0) {
            // shiftRows: 从startRow到最后一行，全部向下移copyRows行
            sheet.shiftRows(rowIndex, sheet.getLastRowNum(), copyRows, true, false);
            // 拷贝策略
            CellCopyPolicy cellCopyPolicy = new CellCopyPolicy();
            cellCopyPolicy.setCopyCellValue(true);
            cellCopyPolicy.setCopyCellStyle(true);
            // 这里模板row已经变成了startRow + copyRows,
            int templateRow = rowIndex + copyRows;
            // 因为下移了，所以要把模板row拷贝到所有空行
            for (int i = 0; i < copyRows; i++) {
//                sheet.copyRows(templateRow, templateRow, rowIndex + i, cellCopyPolicy);
            }
        }
        // 替换动态行的值
        for (int j = rowIndex; j < rowIndex + rows; j++) {
            replaceRowValue(workbook, sheet, sheet.getRow(j), dynamicSource.getDataList().get(j - rowIndex),  staticSource,dynamicSource.getId());
        }
        return rowIndex + copyRows;
    }

    private static int handleDynamicRows(Workbook workbook, DynamicSource dynamicSource, Map<String, String> staticSource, XSSFSheet sheet, int rowIndex) {
        if (isEmpty(dynamicSource)) {
            return rowIndex;
        }
        int rows = dynamicSource.getDataList().size();
        // 因为模板行本身占1行，所以-1
        int copyRows = rows - 1;
        if (copyRows > 0) {
            // shiftRows: 从startRow到最后一行，全部向下移copyRows行
            sheet.shiftRows(rowIndex, sheet.getLastRowNum(), copyRows, true, false);
            // 拷贝策略
            CellCopyPolicy cellCopyPolicy = new CellCopyPolicy();
            cellCopyPolicy.setCopyCellValue(true);
            cellCopyPolicy.setCopyCellStyle(true);
            // 这里模板row已经变成了startRow + copyRows,
            int templateRow = rowIndex + copyRows;
            // 因为下移了，所以要把模板row拷贝到所有空行
            for (int i = 0; i < copyRows; i++) {
                sheet.copyRows(templateRow, templateRow, rowIndex + i, cellCopyPolicy);
            }
        }
        // 替换动态行的值
        for (int j = rowIndex; j < rowIndex + rows; j++) {
            replaceRowValue(workbook, sheet, sheet.getRow(j), dynamicSource.getDataList().get(j - rowIndex), staticSource, dynamicSource.getId());
        }
        return rowIndex + copyRows;
    }

    private static void replaceRowValue(Workbook workbook, Sheet sheet, Row row, Map<String, String> map, Map<String, String> staticSource, String prefixKey) {
        if (isEmpty(map) || row == null) {
            return;
        }
        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            boolean result = replaceCellValue(workbook, sheet, cell, map, prefixKey);
            if(!result) {
                // 动态替换不成功， 再采用静态替换
                replaceCellValue(workbook, sheet, cell, staticSource, null);
            }
        }
    }

    /**
     * 替换变量值
     * @param cell
     * @param map
     * @param prefixKey
     * @return
     */
    private static boolean replaceCellValue(Workbook workbook, Sheet sheet, Cell cell,
                                            Map<String, String> map, String prefixKey) {
        if (cell == null) {
            return false;
        }
        String cellValue = getStrCellValue(cell);
        if (isEmpty(cellValue)) {
            return false;
        }
        boolean flag = false;
        prefixKey = isEmpty(prefixKey) ? "" : (prefixKey + ".");
        for (Map.Entry<String, String> current : map.entrySet()) {
            // 循环所有，因为可能一行有多个占位符
            String template = "{{" + prefixKey + current.getKey() + "}}";
            if(cellValue.toLowerCase().indexOf("image") != -1 && cellValue.equals(template)) {
                if(!StringUtils.isEmpty(current.getValue())){
                    replaceImageValue(cell, current.getValue(), (XSSFSheet) sheet, (XSSFWorkbook)workbook, map);
                }
                cell.setCellValue("");
            }else if (cellValue.contains(template)) {
                cellValue = cellValue.replace(template, current.getValue()== null ? "": current.getValue());
                flag = true;
            }
        }
        if (flag) {
            cell.setCellValue(cellValue);
        }
        return flag;
    }

    private static boolean isEmpty(Collection<?> collection) {
        return (collection == null || collection.isEmpty());
    }

    private static boolean isEmpty(Object str) {
        return (str == null || "".equals(str));
    }
}

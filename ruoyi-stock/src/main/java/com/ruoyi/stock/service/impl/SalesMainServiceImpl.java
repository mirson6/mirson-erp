package com.ruoyi.stock.service.impl;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.MoneyUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.DynamicSource;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.domain.vo.carton.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.ISalesAndPackagingService;
import com.ruoyi.stock.service.ISalesMainService;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 销售合同管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
@Service
public class SalesMainServiceImpl implements ISalesMainService 
{
    private static final Logger log = LoggerFactory.getLogger(BomMainServiceImpl.class);

    @Autowired
    private SalesMainMapper salesMainMapper;

    @Autowired
    private SalesDetailMapper salesDetailMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private CustomerMapper customerMapper;

    @Autowired
    private ISalesAndPackagingService salesAndPackagingService;

    @Autowired
    private SalesAndPackagingMapper salesAndPackagingMapper;

    @Autowired
    private SalesCartonManagementMapper salesCartonManagementMapper;

    @Autowired
    private ProductionPlanManagementMapper productionPlanManagementMapper;

    @Autowired
    private ProductionPlanPackagingMaterialMapper productionPlanPackagingMaterialMapper;

    @Autowired
    private ProductionPlanPackagingRouteMapper productionPlanPackagingRouteMapper;

    @Autowired
    private ProductionPlanMaterialMapper productionPlanMaterialMapper;

    @Autowired
    private SizeBookMapper sizeBookMapper;

    @Override
    public List<SalesDetail> getSalesDetailList(Long id) {
        return salesMainMapper.selectSalesDetailBySalesMainId(id);
    }

    /**
     * 查询销售合同管理
     * 
     * @param id 销售合同管理主键
     * @return 销售合同管理
     */
    @Override
    public SalesMain selectSalesMainById(Long id)
    {
        SalesMain salesMain = salesMainMapper.selectSalesMainById(id);
        if(null != salesMain && salesMain.getSalesDetailList() != null) {
            for(SalesDetail salesDetail : salesMain.getSalesDetailList()) {
                if(null == salesDetail.getOuterBoxBranches()) {
                    SalesAndPackaging salesAndPackaging = salesAndPackagingMapper.selectSalesAndPackagingByMaterialCode(salesDetail.getProductItemNumber());
                    if (null != salesAndPackaging) {
                        salesDetail.setOuterBoxBranches(DecimalUtil.long2Decimal(salesAndPackaging.getOuterBoxBranches()));
                    }
                }
            }
        }
        return salesMain;
    }

    /**
     * 查询销售合同管理列表
     * 
     * @param salesMain 销售合同管理
     * @return 销售合同管理
     */
    @Override
    public List<SalesMain> selectSalesMainList(SalesMain salesMain)
    {
        String standardOrder = salesMain.getParams().get("standardOrder") == null? "" : String.valueOf(salesMain.getParams().get("standardOrder"));
        if(standardOrder.indexOf(",")!= -1 ) {
            String[] standardOrderArr = standardOrder.split(",");
            List list = new ArrayList();
            for(String order : standardOrderArr) {
                if(!StringUtils.isEmpty(order)) {
                    list.add(order.trim());
                }
            }
            salesMain.setMultiStandardOrder(list);
        }

        return salesMainMapper.selectSalesMainList(salesMain);
    }

    /**
     * 生成导出的表单
     * @param id
     * @return
     */
    @Override
    public Workbook generateExportWorkbook(Long id, String layoutStyle) {
        SalesMain salesMain = salesMainMapper.selectSalesMainById(id);
        if(null == salesMain) {
            throw new ServiceException("未找到销售合同, ID: " + id);
        }

        List<SalesDetail> salesDetailList = salesMain.getSalesDetailList();
        if(null == salesDetailList  ||  salesDetailList.size() < 1) {
            throw new ServiceException("销售合同没有明细数据, ID: " + id);
        }
        List<String> productItemNumberList = salesDetailList.stream().map(e -> e.getProductItemNumber()).collect(Collectors.toList());
        List<BomMain> bomMainList = bomMainMapper.selectBomInfoByCodes(productItemNumberList);
        if(null == bomMainList || bomMainList.size() < 1) {
            throw new ServiceException("未找到物料信息!");
        }

        for(SalesDetail detail: salesDetailList) {
            Map<String, String> rowMap = new HashMap<>();
            BomMain bomMainInfo = null;
            for (BomMain bomMain : bomMainList) {
                if (bomMain.getMaterialCode().equals(detail.getProductItemNumber())) {
                    bomMainInfo = bomMain;
                    break;
                }
            }
            if (null == bomMainInfo) {
                throw new ServiceException("未找到物料信息: " + bomMainInfo.getMaterialCode());
            }
            detail.setOldProductCode(bomMainInfo.getOldProductCode());
            detail.setBomMain(bomMainInfo);
        }

        if("便条".equals(layoutStyle)) {
            return generateExportWorkbookByNote( id,  layoutStyle, salesMain);
        }else if("大客".equals(layoutStyle) || "散客".equals(layoutStyle)) {
            return generateExportWorkbookByCustomer( id,  layoutStyle, salesMain);
        }

        return null;
    }

    /**
     * 导出销售合同 - 大客
     * @param id
     * @param layoutStyle
     * @return
     */
    public Workbook generateExportWorkbookByCustomer(Long id, String layoutStyle, SalesMain salesMain) {

        String fileName = "销售合同_" + layoutStyle;
        List<Map<String, String>> dataList = new ArrayList<>();
        Map<String, String> staticSource = new HashMap<>();

        Long totalQuantity = 0L;
        BigDecimal totalAmount = BigDecimal.ZERO;
        Long totalCartonNumber = 0L;
        BigDecimal totalPressNumber = BigDecimal.ZERO;
        BigDecimal totalVolumeCubicFeet = BigDecimal.ZERO;
        String labelInstructions = null;
        for (SalesDetail detail : salesMain.getSalesDetailList()) {
            detail.getBomMain().getSizeBookId();
            Map<String, String> rowMap = new HashMap<>();
            rowMap.put("customerItemNumber", detail.getCustomerItemNumber());
            rowMap.put("productOldItemNumber", detail.getOldProductCode());
            rowMap.put("productItemNumber", detail.getProductItemNumber());
//            rowMap.put("customerMaterialColor", StringUtils.null2empty(detail.getCustomerMaterialColor()) + "(" + StringUtils.null2empty(detail.getBomMain().getProductColorNumber()) + ")");
            rowMap.put("customerMaterialColor",  detail.getBomMain().getProductColorNumber());
            rowMap.put("unitPrice", StringUtils.cvtStr(detail.getUnitPrice()));
            rowMap.put("amount", StringUtils.cvtStr(detail.getAmount()));
            rowMap.put("printingSilverCode", detail.getPrintingSilverCode());
            rowMap.put("materialName", detail.getMaterialName());
            rowMap.put("productColorNumber", detail.getBomMain().getProductColorNumber());
            rowMap.put("quantity", StringUtils.cvtStr(detail.getQuantity()));
            rowMap.put("cartonNumber", StringUtils.cvtStr(detail.getCartonNumber()));
            rowMap.put("pressNumber", StringUtils.cvtStr(detail.getPressNumber()));
            rowMap.put("packingRate", detail.getPackingRate());
            rowMap.put("volumeCubicFeet", StringUtils.cvtStr(detail.getVolumeCubicFeet()));
            rowMap.put("totalVolumeCubicFeet", StringUtils.cvtStr(detail.getTotalVolumeCubicFeet()));
            rowMap.put("sizeSequence", detail.getSizeSequence());
            rowMap.put("chineseDescription", detail.getChineseDescription());
            rowMap.put("englishDescription", detail.getEnglishDescription());


            SalesAndPackaging salesAndPackaging = salesAndPackagingService.selectSalesPackagingProductBySalesNumber(detail.getSalesItemNumber());
            if(null == salesAndPackaging || null == salesAndPackaging.getSizeBookId()) {
                throw new ServiceException("未找到销售货号: " + detail.getSalesItemNumber());
            }

            SizeBook sizeBook = sizeBookMapper.selectSizeBookById(salesAndPackaging.getSizeBookId());
            if(null ==  sizeBook) {
                throw new ServiceException("未找到尺码簿, 销售货号:" + detail.getSalesItemNumber() + ", 尺码簿id: " + salesAndPackaging.getSizeBookId());
            }
            boolean hasTapeQuantity = false;
            if(null != sizeBook.getPackagingMaterialList() && sizeBook.getPackagingMaterialList().size() > 0) {
                for(PackagingMaterial material : sizeBook.getPackagingMaterialList()) {
                    if("胶带类".equals(material.getPackagingCategory())) {
                        BigDecimal tapeQuantity =  new BigDecimal(sizeBook.getInnerBoxBranches()).divide(new BigDecimal(material.getQuantityPerInnerBox()), 2, RoundingMode.HALF_UP).setScale(0, RoundingMode.UP);
                        rowMap.put("tapeQuantity", StringUtils.cvtStr(tapeQuantity));
                        hasTapeQuantity = true;
                        break;
                    }
                }
            }
            if(!hasTapeQuantity) {
                rowMap.put("tapeQuantity", "");
            }
            rowMap.put("materialComposition", sizeBook.getMaterialComposition());
            rowMap.put("innerBoxBranches", StringUtils.cvtStr(sizeBook.getInnerBoxBranches()));
            rowMap.put("outerBoxBranches", StringUtils.cvtStr(sizeBook.getOuterBoxBranches()));

            rowMap.put("outerBoxLength", StringUtils.cvtStr(sizeBook.getOuterBoxLength()));
            rowMap.put("outerBoxWidth", StringUtils.cvtStr(sizeBook.getOuterBoxWidth()));
            rowMap.put("outerBoxHeight", StringUtils.cvtStr(sizeBook.getOuterBoxHeight()));

            labelInstructions = detail.getLabelInstructions();

            totalQuantity += detail.getQuantity();
            totalCartonNumber += detail.getCartonNumber();
            totalAmount = totalAmount.add(detail.getAmount());
            totalPressNumber = totalPressNumber.add(detail.getPressNumber());
            totalVolumeCubicFeet = totalVolumeCubicFeet.add(detail.getTotalVolumeCubicFeet());
            dataList.add(rowMap);
        }
        staticSource.put("labelInstructions", labelInstructions);
        staticSource.put("totalQuantity", StringUtils.cvtStr(totalQuantity));
        totalAmount = totalAmount.setScale(2, RoundingMode.UP);
        staticSource.put("totalAmount", StringUtils.cvtStr(totalAmount));
        staticSource.put("totalAmountEng", MoneyUtil.transferMoneyToWord(StringUtils.cvtStr(totalAmount)));
        staticSource.put("totalCartonNumber", StringUtils.cvtStr(totalCartonNumber));
        staticSource.put("totalPressNumber", StringUtils.cvtStr(totalPressNumber));
        staticSource.put("totalCubicFeet", StringUtils.cvtStr(totalVolumeCubicFeet));
        staticSource.put("customerOrderNumber", salesMain.getCustomerOrderNumber());
        staticSource.put("contractNumber", salesMain.getContractNumber());
        staticSource.put("contractShipDate", StringUtils.cvtDate(salesMain.getContractShipDate()));
        staticSource.put("foreignFirmName", salesMain.getForeignFirmName());
        staticSource.put("customerName", salesMain.getCustomerName());
        staticSource.put("creationTime", DateUtils.datePath(salesMain.getCreationTime()));
        staticSource.put("destinationCountry", salesMain.getDestinationCountry());

        Workbook workbook = null;
        List<DynamicSource> dynamicSource = DynamicSource.createList("p", dataList);
        try {
            workbook = TemplateConvert.buildByTemplate(TemplateConvert.class.getResourceAsStream("/excel/" + fileName + ".xlsx"), staticSource, dynamicSource);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }

        return workbook;

    }

    /**
     * 导出销售合同 - 便条
     * @param id
     * @param layoutStyle
     * @return
     */
    public Workbook generateExportWorkbookByNote(Long id, String layoutStyle, SalesMain salesMain ) {
        List<SalesDetail> salesDetailList = salesMain.getSalesDetailList();
        List<Map<String, String>> dataList = new ArrayList<>();
        Map<String, String> staticSource = new HashMap<>();
        Map<String,List<SalesDetail>> map= salesDetailList.stream().collect(Collectors.groupingBy(SalesDetail::getOldProductCode));

        Long totalQuantity = 0L;
        Long totalCartonNumber = 0L;
        BigDecimal totalPressNumber = BigDecimal.ZERO;
        BigDecimal totalVolumeCubicFeet = BigDecimal.ZERO;

        String fileName = "销售合同_" + layoutStyle;

        for(Map.Entry<String, List<SalesDetail>> entry : map.entrySet()) {
            int i=0;
            for(SalesDetail detail: entry.getValue()) {
                Map<String, String> rowMap = new HashMap<>();
                if(i == 0) {
                    rowMap.put("materialImage", getSalesDetailMaterialImage(entry.getValue()));
                }else {
                    rowMap.put("materialImage", "");
                }
                rowMap.put("fileName", fileName);
                rowMap.put("customerItemNumber", detail.getCustomerItemNumber());
                rowMap.put("productOldItemNumber", detail.getOldProductCode());
                rowMap.put("productItemNumber", detail.getProductItemNumber());
                rowMap.put("materialName", detail.getMaterialName());
                rowMap.put("productColorNumber", detail.getBomMain().getProductColorNumber());
                rowMap.put("quantity", StringUtils.cvtStr(detail.getQuantity()));
                rowMap.put("cartonNumber", StringUtils.cvtStr(detail.getCartonNumber()));
                rowMap.put("pressNumber", StringUtils.cvtStr(detail.getPressNumber()));
                rowMap.put("packingRate", detail.getPackingRate());
                rowMap.put("volumeCubicFeet", StringUtils.cvtStr(detail.getVolumeCubicFeet()));
                rowMap.put("totalVolumeCubicFeet", StringUtils.cvtStr(detail.getTotalVolumeCubicFeet()));
                rowMap.put("sizeSequence", detail.getSizeSequence());
                rowMap.put("chineseDescription", detail.getChineseDescription());
                totalQuantity += detail.getQuantity();
                totalCartonNumber += detail.getCartonNumber();
                totalPressNumber = totalPressNumber.add(detail.getPressNumber());
                totalVolumeCubicFeet = totalVolumeCubicFeet.add(detail.getTotalVolumeCubicFeet());
                dataList.add(rowMap);
                i++;
            }
            if(i < 5) {
                for(int j=0; j<5-i; j++) {
                    // 将相同项目置空
                    Map<String, String> rowMap = new HashMap<>();
                    rowMap.put("materialImage", "");
                    rowMap.put("customerItemNumber", "");
                    rowMap.put("productOldItemNumber", "");
                    rowMap.put("productItemNumber", "");
                    rowMap.put("materialName", "");
                    rowMap.put("productColorNumber", "");
                    rowMap.put("quantity", "");
                    rowMap.put("cartonNumber", "");
                    rowMap.put("pressNumber", "");
                    rowMap.put("packingRate", "");
                    rowMap.put("volumeCubicFeet", "");
                    rowMap.put("totalVolumeCubicFeet", "");
                    rowMap.put("sizeSequence", "");
                    rowMap.put("chineseDescription", "");
                    dataList.add(rowMap);
                }
            }
        }

        staticSource.put("totalQuantity", StringUtils.cvtStr(totalQuantity));
        staticSource.put("totalCartonNumber", StringUtils.cvtStr(totalCartonNumber));
        staticSource.put("totalPressNumber", StringUtils.cvtStr(totalPressNumber));
        staticSource.put("totalVolumeCubicFeet", StringUtils.cvtStr(totalVolumeCubicFeet));
        staticSource.put("customerOrderNumber", salesMain.getCustomerOrderNumber());
        staticSource.put("contractNumber", salesMain.getContractNumber());
        staticSource.put("contractShipDate", StringUtils.cvtDate(salesMain.getContractShipDate()));
        staticSource.put("foreignFirmName", salesMain.getForeignFirmName());
        staticSource.put("customerName", salesMain.getCustomerName());
        staticSource.put("creationTime", DateUtils.datePath(salesMain.getCreationTime()));
        staticSource.put("destinationCountry", salesMain.getDestinationCountry());
        Customer customer = customerMapper.selectCustomerByCode(salesMain.getCustomerNumber());
        if(null != customer) {
            staticSource.put("weightUnit", customer.getWeightUnit());
        }
        staticSource.put("date", DateUtils.getDate());
        staticSource.put("fileName", fileName);
        Workbook workbook = null;
        List<DynamicSource> dynamicSource = DynamicSource.createList("p", dataList);
        try {
            workbook = TemplateConvert.buildByTemplate(TemplateConvert.class.getResourceAsStream("/excel/" + fileName + ".xlsx"), staticSource, dynamicSource);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }

        return workbook;
    }


    /**
     * 获取物料图片路径
     * @param salesDetailList
     * @return
     */
    private String getSalesDetailMaterialImage(List<SalesDetail> salesDetailList) {
        for(SalesDetail salesDetail : salesDetailList) {
            if(!StringUtils.isEmpty(salesDetail.getBomMain().getMaterialImagePath())) {
                return salesDetail.getBomMain().getMaterialImagePath();
            }
        }
        return "";
    }


    /**
     * 新增销售合同管理
     * 
     * @param salesMain 销售合同管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertSalesMain(SalesMain salesMain)
    {
        checkContractNumberUnique(salesMain.getContractNumber(), salesMain.getId());
        int rows = salesMainMapper.insertSalesMain(salesMain);
        checkStandardOrderGlobalUnique(salesMain.getSalesDetailList(), salesMain.getId());
        insertSalesDetail(salesMain);
        return rows;
    }

    /**
     * 校验合同编号是否唯一
     * @param contractNumber
     * @param id
     */
    private void checkContractNumberUnique(String contractNumber, Long id) {
        if (StringUtils.isNotEmpty(contractNumber)) {
            int existsCount = salesMainMapper.existsContractNumber(contractNumber, id);
            if (existsCount > 0) {
                throw new ServiceException("合同编号已存在: " + contractNumber);
            }
        }
    }

    /**
     * 校验标准订单号是否全局唯一
     * @param details
     * @param salesMainId
     */
    private void checkStandardOrderGlobalUnique(List<SalesDetail> details, Long salesMainId) {
        // 1. 过滤当前明细中的重复标准订单号（允许同一合同内重复）
        Set<String> uniqueStandardOrders = new HashSet<>();
        for (SalesDetail detail : details) {
            String so = detail.getStandardOrder();
            if (StringUtils.isNotEmpty(so)) {
                uniqueStandardOrders.add(so);
            }
        }

        // 2. 如果存在唯一标准订单号需要校验
        if (!uniqueStandardOrders.isEmpty()) {
            int existsCount = salesDetailMapper.existsStandardOrdersElsewhere(
                    new ArrayList<>(uniqueStandardOrders), salesMainId);
            if (existsCount > 0) {
                throw new ServiceException("存在与其他合同重复的标准订单号: " + uniqueStandardOrders);
            }
        }
    }

    /**
     * 修改销售合同管理
     * 
     * @param salesMain 销售合同管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateSalesMain(SalesMain salesMain)
    {
        checkContractNumberUnique(salesMain.getContractNumber(), salesMain.getId());
        salesMainMapper.deleteSalesDetailBySalesMainId(salesMain.getId());
        checkStandardOrderGlobalUnique(salesMain.getSalesDetailList(), salesMain.getId());
        insertSalesDetail(salesMain);
        return salesMainMapper.updateSalesMain(salesMain);
    }

    /**
     * 审批销售合同
     * @param salesMain
     * @return
     */
    @Transactional
    @Override
    public int approveSalesMain(SalesMain salesMain) {

        return updateSalesMain(salesMain);
    }

    /**
     * 批量删除销售合同管理
     * 
     * @param ids 需要删除的销售合同管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSalesMainByIds(Long[] ids)
    {
        /* 需要关联性删除
        for(Long salesId :ids) {
            // 反审
            List<ProductionPlanManagement> planManagementList = productionPlanManagementMapper.selectProductionPlanManagementBySalesContractId(salesId);
            if(null != planManagementList && planManagementList.size() > 0) {
                for(ProductionPlanManagement planManagement : planManagementList){
                    if(Constants.PLAN_COMPLETE.equals(planManagement.getOrderStatus())) {
                        // 生产任务已下发
                        throw new ServiceException("生产任务已下发完成, 不能删除操作. 标准定单号: " + planManagement.getStandardOrder());
                    }
                }
                // 清除数据
                for(ProductionPlanManagement planManagement : planManagementList){
                    // 删除原有的生产任务信息
                    productionPlanManagementMapper.deleteProductionPlanManagementById(planManagement.getId());
                    productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(planManagement.getId());
                    productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(planManagement.getId());
                    productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(planManagement.getId());
                    productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(planManagement.getId());
                }
            }
        }*/

        salesMainMapper.deleteSalesDetailBySalesMainIds(ids);
        return salesMainMapper.deleteSalesMainByIds(ids);
    }

    /**
     * 删除销售合同管理信息
     * 
     * @param id 销售合同管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSalesMainById(Long id)
    {
        salesMainMapper.deleteSalesDetailBySalesMainId(id);
        return salesMainMapper.deleteSalesMainById(id);
    }

    /**
     * 新增销售明细信息
     * 
     * @param salesMain 销售合同管理对象
     */
    @Transactional
    public void insertSalesDetail(SalesMain salesMain)
    {
        List<SalesDetail> salesDetailList = salesMain.getSalesDetailList();
        Long id = salesMain.getId();
        if (StringUtils.isNotNull(salesDetailList))
        {
            List<ProductionPlanManagement> planManagementList = null;
            if(Constants.BILL_STATUS_APPROVED.equals(salesMain.getFormStatus())) {
                // 删除原有的箱号信息
                salesCartonManagementMapper.deleteSalesCartonManagementBySalesMainId(salesMain.getId());

                planManagementList = productionPlanManagementMapper.selectProductionPlanManagementBySalesContractId(salesMain.getId());
                if(null != planManagementList && planManagementList.size() > 0) {
                    for(ProductionPlanManagement planManagement : planManagementList){
                        if(Constants.PLAN_INIT.equals(planManagement.getOrderStatus())) {
                            // 生产计划未完成， 则删除原有的生产任务信息
                            productionPlanManagementMapper.deleteProductionPlanManagementById(planManagement.getId());
                            productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(planManagement.getId());
                            productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(planManagement.getId());
                            productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(planManagement.getId());
                            productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(planManagement.getId());
                        }
                    }
                }

            }else {
                // 反审
                planManagementList = productionPlanManagementMapper.selectProductionPlanManagementBySalesContractId(salesMain.getId());
                if(null != planManagementList && planManagementList.size() > 0) {
                    for(ProductionPlanManagement planManagement : planManagementList){
                        if(Constants.PLAN_COMPLETE.equals(planManagement.getOrderStatus())) {
                            // 生产任务已下发
                            throw new ServiceException("生产任务已下发完成, 不能反审操作. 标准定单号: " + planManagement.getStandardOrder());
                        }
                    }
                    // 清除数据
                    for(ProductionPlanManagement planManagement : planManagementList){
                        // 删除原有的生产任务信息
                        productionPlanManagementMapper.deleteProductionPlanManagementById(planManagement.getId());
                        productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(planManagement.getId());
                        productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(planManagement.getId());
                        productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(planManagement.getId());
                        productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(planManagement.getId());
                    }
                }
            }

            for (SalesDetail salesDetail : salesDetailList)
            {
                salesDetail.setSalesMainId(id);
                salesDetail.setInnerOrder(salesMain.getInnerOrder());
                salesDetail.setApprovalDate(salesMain.getApprovalDate());
                salesDetail.setApprover(salesMain.getApprover());
                salesDetail.setModifier(salesMain.getModifier());
                salesDetail.setModificationTime(salesMain.getModificationTime());
                salesDetail.setCreationTime(salesMain.getCreationTime());
                salesDetail.setCreator(salesMain.getCreator());
                salesDetailMapper.insertSalesDetail(salesDetail);
                if(Constants.BILL_STATUS_APPROVED.equals(salesMain.getFormStatus())) {
                    // 审批通过, 生成箱号信息
                    SalesAndPackaging salesAndPackaging = salesAndPackagingService.selectSalesPackagingProductBySalesNumber(salesDetail.getSalesItemNumber());
                    if(null != salesAndPackaging) {
                        SalesCartonManagement salesCartonManagement = new SalesCartonManagement();
                        salesCartonManagement.setSalesMainId(id);
                        salesCartonManagement.setSalesDetailId(salesDetail.getId());
                        salesCartonManagement.setContractNumber(salesMain.getContractNumber());
                        salesCartonManagement.setCustomerItemNumber(salesDetail.getCustomerItemNumber());
                        salesCartonManagement.setCustomerNumber(salesMain.getCustomerNumber());
                        salesCartonManagement.setSalesNumber(salesDetail.getSalesItemNumber());
                        salesCartonManagement.setProductItemNumber(salesDetail.getProductItemNumber());
                        salesCartonManagement.setJsonParameters(JSON.toJSON(generateCartonData(salesDetail,salesMain,salesAndPackaging)).toString());
                        salesCartonManagement.setCreator(salesMain.getCreator());
                        salesCartonManagement.setCreationTime(salesMain.getCreationTime());
                        salesCartonManagement.setModifier(salesMain.getModifier());
                        salesCartonManagement.setModificationTime(salesMain.getModificationTime());
                        salesCartonManagementMapper.insertSalesCartonManagement(salesCartonManagement);

                    }

                    // 生成生产任务信息(如果已计划完成， 则不再生成)
                    if(isNeedPlanInit(planManagementList, salesDetail)) {
                        ProductionPlanManagement productPlan = new ProductionPlanManagement();
                        productPlan.setSalesContractId(id);
                        productPlan.setSalesDetailId(salesDetail.getId());
                        if(null == salesAndPackaging) {
                            throw new ServiceException("未找到销售货号包装！销售货号：" + salesDetail.getSalesItemNumber());
                        }
                        productPlan.setSizeBookId(salesAndPackaging.getSizeBookId());
                        productPlan.setSizeBookNumber(salesAndPackaging.getSizeBookNumber());
                        productPlan.setContractNumber(salesMain.getContractNumber());
                        productPlan.setStandardOrder(salesDetail.getStandardOrder());
                        productPlan.setCurrency(salesMain.getCurrency());
                        productPlan.setProductNo(salesDetail.getProductItemNumber());
                        productPlan.setSalesNumber(salesDetail.getSalesItemNumber());
                        productPlan.setMaterialDescription(salesDetail.getChineseDescription());
                        productPlan.setMarking(salesMain.getMarkName());
                        productPlan.setInspectionDate(salesDetail.getInspectionDate());
                        productPlan.setProjectNumber(salesDetail.getProjectNumber());
                        productPlan.setBranchFactory(salesDetail.getFactory());
                        productPlan.setForeignTrade(salesMain.getForeignFirmName());
                        productPlan.setFirmDate(salesDetail.getIronFixedShipDate());
                        productPlan.setOrderStatus(Constants.PLAN_INIT);
                        productPlan.setFormStatus(Constants.BILL_STATUS_INIT);
                        productPlan.setFactoryDataAuditStatus(salesDetail.getFactoryDataAuditStatus());
                        productPlan.setOrderQuantity(salesDetail.getQuantity() == null ? new BigDecimal(0): new BigDecimal(salesDetail.getQuantity()));
                        productPlan.setUnit(salesDetail.getUnit());
                        productPlan.setCreator(salesMain.getCreator());
                        productPlan.setCreationDate(salesMain.getCreationTime());
                        productPlan.setInnerOrder(salesMain.getInnerOrder());
                        productionPlanManagementMapper.insertProductionPlanManagement(productPlan);
                    }

                }
            }
        }
    }


    /**
     * 不存在, 或者计划完成, 不生成计划
     * @param planManagementList
     * @param salesDetail
     * @return
     */
    private boolean isNeedPlanInit(List<ProductionPlanManagement> planManagementList, SalesDetail salesDetail) {
        boolean isNeedPlanInit = true;
        if(null != planManagementList && planManagementList.size() > 0) {
            for(ProductionPlanManagement planManagement : planManagementList) {
                if(salesDetail.getId().equals(planManagement.getSalesDetailId())) {
                    if(Constants.PLAN_COMPLETE.equals(planManagement.getOrderStatus())){
                        return false;
                    }
                }
            }
        }
        return isNeedPlanInit;
    }

    /**
     * 生成纸箱详细数据
     * @param salesDetail
     * @param salesMain
     * @param salesPackaging
     */
    private CartonData generateCartonData(SalesDetail salesDetail, SalesMain salesMain, SalesAndPackaging salesPackaging) {
        CartonData cartonData = new CartonData();
        NormalCartonDetail normalCartonDetail = new NormalCartonDetail();
        SmallCartonDetail smallCartonDetail = new SmallCartonDetail();
        AmericaCartonDetail americaCartonDetail = new AmericaCartonDetail();
        MexicoCartonDetail mexicoCartonDetail = new MexicoCartonDetail();
        ItalyCartonDetail italyCartonDetail = new ItalyCartonDetail();
        cartonData.setNormalCartonDetail(normalCartonDetail);
        cartonData.setSmallCartonDetail(smallCartonDetail);
        cartonData.setAmericaCartonDetail(americaCartonDetail);
        cartonData.setMexicoCartonDetail(mexicoCartonDetail);
        cartonData.setItalyCartonDetail(italyCartonDetail);

        generateNormal(salesDetail, salesMain, salesPackaging, normalCartonDetail);
        generateSmall(salesDetail, salesMain, salesPackaging, smallCartonDetail);
        generateAmerica(salesDetail, salesMain, salesPackaging, americaCartonDetail);
        generateMexico(salesDetail, salesMain, salesPackaging, mexicoCartonDetail);
        generateItaly(salesDetail, salesMain, salesPackaging, italyCartonDetail);

        return cartonData;

    }

    /**
     * 生成意大利箱唛头
     */
    private void generateItaly(SalesDetail salesDetail, SalesMain salesMain, SalesAndPackaging salesPackaging, ItalyCartonDetail italyCartonDetail) {
        italyCartonDetail.setOutPo(salesMain.getCustomerOrderNumber());
        italyCartonDetail.setOutSku(salesDetail.getCustomerItemNumber());
        italyCartonDetail.setOutCtn(toStr(salesDetail.getCartonNumber()));

        italyCartonDetail.setSidePo(salesMain.getCustomerOrderNumber());
        italyCartonDetail.setSideSku(salesDetail.getCustomerItemNumber());
        italyCartonDetail.setSideDesc(salesDetail.getEnglishDescription());
        italyCartonDetail.setSideColor(salesDetail.getCustomerMaterialColor());
        italyCartonDetail.setSideQty(toStr(salesPackaging.getOuterBoxBranches()));

        SizeBook sizeBook = null;
        if(null != salesPackaging.getSizeBookId() ) {
            sizeBook = sizeBookMapper.selectSizeBookById(salesPackaging.getSizeBookId());
        }

        if (null != salesPackaging.getSalesPackagingMaterialRelationList() && salesPackaging.getSalesPackagingMaterialRelationList().size() > 0) {
            for (SalesPackagingMaterial material : salesPackaging.getSalesPackagingMaterialRelationList()) {
                if ("A".equals(material.getNameCode())) {
                    // 外箱
                    italyCartonDetail.setOutNw(toStr(material.getNetWeightP()));
                    italyCartonDetail.setOutGw(toStr(material.getGrossWeightP()));
                    italyCartonDetail.setOutMeas(toStr(material.getLength() + " X " + material.getWidth() + " X " + material.getHeight() + " " + material.getLengthUnit()));

                    if(null != sizeBook) {
                        italyCartonDetail.setOutNw(toStr(DecimalUtil.isEmpty(sizeBook.getNetWeightKg()) ? sizeBook.getNetWeightP() : sizeBook.getNetWeightKg()));
                        italyCartonDetail.setOutGw(toStr(DecimalUtil.isEmpty(sizeBook.getGrossWeightKg()) ? sizeBook.getGrossWeightP() : sizeBook.getGrossWeightKg()));
                        italyCartonDetail.setOutMeas(toStr(sizeBook.getOuterBoxLength() + " X " + sizeBook.getOuterBoxWidth() + " X " + sizeBook.getOuterBoxHeight() + " " + material.getLengthUnit()));
                    }
                }
            }
        }

        italyCartonDetail.setInnerPo(salesMain.getCustomerOrderNumber());
        italyCartonDetail.setInnerSku(salesDetail.getCustomerItemNumber());
        italyCartonDetail.setInnerDesc(salesDetail.getEnglishDescription() == null ? salesDetail.getProductName() : salesDetail.getEnglishDescription());
        italyCartonDetail.setInnerColor(salesDetail.getCustomerMaterialColor());
        italyCartonDetail.setInnerQty(toStr(salesPackaging.getInnerBoxBranches()));
    }

    /**
     * 生成墨西哥箱唛头
     */
    private void generateMexico(SalesDetail salesDetail, SalesMain salesMain, SalesAndPackaging salesPackaging, MexicoCartonDetail mexicoCartonDetail) {

        mexicoCartonDetail.setSidePo(salesMain.getCustomerOrderNumber());
        mexicoCartonDetail.setSideSku(salesDetail.getCustomerItemNumber());
        mexicoCartonDetail.setSideDesc(salesDetail.getEnglishDescription());
        mexicoCartonDetail.setSideColor(salesDetail.getCustomerMaterialColor());
        mexicoCartonDetail.setSideQty(toStr(salesPackaging.getOuterBoxBranches()));
        mexicoCartonDetail.setSideCtn(toStr(salesDetail.getCartonNumber()));

        SizeBook sizeBook = null;
        if(null != salesPackaging.getSizeBookId() ) {
            sizeBook = sizeBookMapper.selectSizeBookById(salesPackaging.getSizeBookId());
        }

        if (null != salesPackaging.getSalesPackagingMaterialRelationList() && salesPackaging.getSalesPackagingMaterialRelationList().size() > 0) {
            for (SalesPackagingMaterial material : salesPackaging.getSalesPackagingMaterialRelationList()) {
                if ("A".equals(material.getNameCode())) {
                    // 外箱
                    mexicoCartonDetail.setOutNw(toStr(material.getNetWeightP()));
                    mexicoCartonDetail.setOutGw(toStr(material.getGrossWeightP()));
                    mexicoCartonDetail.setOutMeas(toStr(material.getLength() + " X " + material.getWidth() + " X " + material.getHeight() + " " + material.getLengthUnit()));

                    if(null != sizeBook) {
                        mexicoCartonDetail.setOutNw(toStr(DecimalUtil.isEmpty(sizeBook.getNetWeightKg()) ? sizeBook.getNetWeightP() : sizeBook.getNetWeightKg()));
                        mexicoCartonDetail.setOutGw(toStr(DecimalUtil.isEmpty(sizeBook.getGrossWeightKg()) ? sizeBook.getGrossWeightP() : sizeBook.getGrossWeightKg()));
                        mexicoCartonDetail.setOutMeas(toStr(sizeBook.getOuterBoxLength() + " X " + sizeBook.getOuterBoxWidth() + " X " + sizeBook.getOuterBoxHeight() + " " + material.getLengthUnit()));

                    }

                }
            }
        }

        mexicoCartonDetail.setInnerPo(salesMain.getCustomerOrderNumber());
        mexicoCartonDetail.setInnerSku(salesDetail.getCustomerItemNumber());
        mexicoCartonDetail.setInnerQty(toStr(salesPackaging.getInnerBoxBranches()));
    }


    /**
     * 生成美国箱唛头
     */
    private void generateAmerica(SalesDetail salesDetail, SalesMain salesMain, SalesAndPackaging salesPackaging, AmericaCartonDetail americaCartonDetail) {
        americaCartonDetail.setOutPo(salesMain.getCustomerOrderNumber());
        americaCartonDetail.setOutSku(salesDetail.getCustomerItemNumber());
        americaCartonDetail.setOutCtn(toStr(salesDetail.getCartonNumber()));

        americaCartonDetail.setSidePo(salesMain.getCustomerOrderNumber());
        americaCartonDetail.setSideSku(salesDetail.getCustomerItemNumber());
        americaCartonDetail.setSideDesc(salesDetail.getEnglishDescription());
        americaCartonDetail.setSideColor(salesDetail.getCustomerMaterialColor());
        americaCartonDetail.setSideQty(toStr(salesPackaging.getOuterBoxBranches()));

        SizeBook sizeBook = null;
        if(null != salesPackaging.getSizeBookId() ) {
            sizeBook = sizeBookMapper.selectSizeBookById(salesPackaging.getSizeBookId());
        }

        if (null != salesPackaging.getSalesPackagingMaterialRelationList() && salesPackaging.getSalesPackagingMaterialRelationList().size() > 0) {
            for (SalesPackagingMaterial material : salesPackaging.getSalesPackagingMaterialRelationList()) {
                if ("A".equals(material.getNameCode())) {
                    // 外箱
                    americaCartonDetail.setOutNw(toStr(material.getNetWeightP()));
                    americaCartonDetail.setOutGw(toStr(material.getGrossWeightP()));
                    americaCartonDetail.setOutMeas(toStr(material.getLength() + " X " + material.getWidth() + " X " + material.getHeight() + " " + material.getLengthUnit()));

                    if(null != sizeBook) {
                        americaCartonDetail.setOutNw(toStr(DecimalUtil.isEmpty(sizeBook.getNetWeightKg()) ? sizeBook.getNetWeightP() : sizeBook.getNetWeightKg()));
                        americaCartonDetail.setOutGw(toStr(DecimalUtil.isEmpty(sizeBook.getGrossWeightKg()) ? sizeBook.getGrossWeightP() : sizeBook.getGrossWeightKg()));
                        americaCartonDetail.setOutMeas(toStr(sizeBook.getOuterBoxLength() + " X " + sizeBook.getOuterBoxWidth() + " X " + sizeBook.getOuterBoxHeight() + " " + material.getLengthUnit()));
                    }

                }
            }
        }

        americaCartonDetail.setInnerPo(salesMain.getCustomerOrderNumber());
        americaCartonDetail.setInnerSku(salesDetail.getCustomerItemNumber());
        americaCartonDetail.setInnerDesc(salesDetail.getEnglishDescription() == null ? salesDetail.getProductName() : salesDetail.getEnglishDescription());
        americaCartonDetail.setInnerColor(salesDetail.getCustomerMaterialColor());
        americaCartonDetail.setInnerQty(toStr(salesPackaging.getInnerBoxBranches()));
    }

    /**
     * 生成超小箱唛头
     */
    private void generateSmall(SalesDetail salesDetail, SalesMain salesMain, SalesAndPackaging salesPackaging, SmallCartonDetail smallCartonDetail) {
        smallCartonDetail.setOutPo(salesMain.getCustomerOrderNumber());
        smallCartonDetail.setOutSku(salesDetail.getCustomerItemNumber());
        smallCartonDetail.setOutCtn(toStr(salesDetail.getCartonNumber()));
        smallCartonDetail.setOutDesc(salesDetail.getEnglishDescription() == null ? salesDetail.getProductName() : salesDetail.getEnglishDescription());
        smallCartonDetail.setOutColor(salesDetail.getCustomerMaterialColor());
        smallCartonDetail.setOutQty(toStr(salesPackaging.getInnerBoxBranches()));
        smallCartonDetail.setCartonStructures(new ArrayList<>());

        if(null != salesPackaging.getSalesPackagingMaterialRelationList() && salesPackaging.getSalesPackagingMaterialRelationList().size() > 0){
            for(SalesPackagingMaterial material : salesPackaging.getSalesPackagingMaterialRelationList()) {
                if("A".equals(material.getNameCode())) {
                    // 外箱
                    CartonStructure cartonStructure = new CartonStructure();
                    cartonStructure.setCartonPaper(material.getSpecification());

                    cartonStructure.setLength(toStr(material.getLength()));
                    cartonStructure.setWidth(toStr(material.getWidth()));
                    cartonStructure.setHeight(toStr(material.getHeight()));
                    SizeBook sizeBook = null;
                    if(null != salesPackaging.getSizeBookId() ) {
                        sizeBook = sizeBookMapper.selectSizeBookById(salesPackaging.getSizeBookId());
                    }
                    smallCartonDetail.getCartonStructures().add(cartonStructure);
                    smallCartonDetail.setOutNw(toStr(material.getNetWeightP()));
                    smallCartonDetail.setOutGw(toStr(material.getGrossWeightP()));
                    smallCartonDetail.setOutMeas(material.getLength() + " X " + material.getWidth() + " X " + material.getHeight() + " " + material.getLengthUnit());

                    if(null != sizeBook) {
                        cartonStructure.setLength(toStr(sizeBook.getOuterBoxLength()));
                        cartonStructure.setWidth(toStr(sizeBook.getOuterBoxWidth()));
                        cartonStructure.setHeight(toStr(sizeBook.getOuterBoxHeight()));
                        smallCartonDetail.setOutNw(toStr(DecimalUtil.isEmpty(sizeBook.getNetWeightKg()) ? sizeBook.getNetWeightP() : sizeBook.getNetWeightKg()));
                        smallCartonDetail.setOutGw(toStr(DecimalUtil.isEmpty(sizeBook.getGrossWeightKg()) ? sizeBook.getGrossWeightP() : sizeBook.getGrossWeightKg()));
                        smallCartonDetail.setOutMeas(toStr(sizeBook.getOuterBoxLength() + " X " + sizeBook.getOuterBoxWidth() + " X " + sizeBook.getOuterBoxHeight() + " " + material.getLengthUnit()));

                    }
                    cartonStructure.setLengthUnit(material.getLengthUnit());
                    cartonStructure.setQuantity(toStr(material.getAccessoryQuantity()));
                    cartonStructure.setCartonType("外箱");
                    cartonStructure.setUnit("个");



                }

            }
        }
    }

    /**
     * 生成常规版
     * @param salesDetail
     * @param salesMain
     * @param salesPackaging
     * @param normalCartonDetail
     */
    private void generateNormal(SalesDetail salesDetail, SalesMain salesMain, SalesAndPackaging salesPackaging, NormalCartonDetail normalCartonDetail) {
        normalCartonDetail.setTopPo(salesMain.getCustomerOrderNumber());
        normalCartonDetail.setTopSku(salesDetail.getCustomerItemNumber());
        normalCartonDetail.setTopDesc(salesDetail.getEnglishDescription());
        normalCartonDetail.setTopColor(salesDetail.getCustomerMaterialColor());
        normalCartonDetail.setTopQty(toStr(salesPackaging.getInnerBoxBranches()));
        normalCartonDetail.setOutPo(salesMain.getCustomerOrderNumber());
        normalCartonDetail.setOutSku(salesDetail.getCustomerItemNumber());
        normalCartonDetail.setOutCtn(toStr(salesDetail.getCartonNumber()));
        normalCartonDetail.setSidePo(salesMain.getCustomerOrderNumber());
        normalCartonDetail.setSideSku(salesDetail.getCustomerItemNumber());
        normalCartonDetail.setSideDesc(salesDetail.getEnglishDescription());
        normalCartonDetail.setSideColor(salesDetail.getCustomerMaterialColor());
        normalCartonDetail.setSideQty(toStr(salesPackaging.getOuterBoxBranches()));
        normalCartonDetail.setCartonStructures(new ArrayList<>());

        if(null != salesPackaging.getSalesPackagingMaterialRelationList() && salesPackaging.getSalesPackagingMaterialRelationList().size() > 0){
            for(SalesPackagingMaterial material : salesPackaging.getSalesPackagingMaterialRelationList()) {
                CartonStructure cartonStructure = new CartonStructure();
                if("英寸".equals(material.getLengthUnit())) {
                    material.setLengthUnit("INCH");
                }
                cartonStructure.setCartonPaper(material.getSpecification());
                cartonStructure.setLengthUnit(material.getLengthUnit());

                SizeBook sizeBook = null;
                if(null != salesPackaging.getSizeBookId() ) {
                    sizeBook = sizeBookMapper.selectSizeBookById(salesPackaging.getSizeBookId());
                }

                cartonStructure.setLength(toStr(material.getLength()));
                cartonStructure.setWidth(toStr(material.getWidth()));
                cartonStructure.setHeight(toStr(material.getHeight()));

                if("A".equals(material.getNameCode())) {
                    // 外箱
                    cartonStructure.setCartonType("外箱");
                    cartonStructure.setUnit("个");
                    cartonStructure.setQuantity(toStr(salesDetail.getCartonNumber()));
                    normalCartonDetail.setSideNw(toStr(DecimalUtil.isEmpty(sizeBook.getNetWeightKg()) ? sizeBook.getNetWeightP() : sizeBook.getNetWeightKg()));
                    normalCartonDetail.setSideGw(toStr(DecimalUtil.isEmpty(sizeBook.getGrossWeightKg()) ? sizeBook.getGrossWeightP(): sizeBook.getGrossWeightKg()));
                    normalCartonDetail.setSideMeas(toStr(material.getLength() + " X " + material.getWidth() + " X " + material.getHeight() + " " + material.getLengthUnit()));
                    if(null != sizeBook) {
                        cartonStructure.setLength(toStr(sizeBook.getOuterBoxLength()));
                        cartonStructure.setWidth(toStr(sizeBook.getOuterBoxWidth()));
                        cartonStructure.setHeight(toStr(sizeBook.getOuterBoxHeight()));
                        normalCartonDetail.setSideMeas(toStr(sizeBook.getOuterBoxLength() + " X " + sizeBook.getOuterBoxWidth() + " X " + sizeBook.getOuterBoxHeight() + " " + material.getLengthUnit()));
                    }


                }else {
                    // 地盒 （B）
                    cartonStructure.setCartonType("天地盒");
                    cartonStructure.setUnit("套");
                    if(null != sizeBook) {
                        cartonStructure.setLength(toStr(sizeBook.getInnerBoxLength()));
                        cartonStructure.setWidth(toStr(sizeBook.getInnerBoxWidth()));
                        cartonStructure.setHeight(toStr(sizeBook.getInnerBoxHeight()));
                    }

                    cartonStructure.setQuantity(toStr(salesPackaging.getBoxesPerInnerBox() * salesDetail.getCartonNumber()));
                }
                normalCartonDetail.getCartonStructures().add(cartonStructure);
            }
        }
    }


    /**
     * 对象转换为字符
     * @param obj
     * @return
     */
    private String toStr(Object obj) {
        if(obj == null ){
            return "";
        }
        if(obj instanceof BigDecimal){
            try {
                BigDecimal bd = (BigDecimal) obj;
                if (bd.scale() > 0) {
                    return bd.setScale(2, BigDecimal.ROUND_HALF_UP).toString();
                } else {
                    return bd.toBigInteger().toString();
                }
            }catch (Exception e) {
                return "";
            }
        }
        return String.valueOf(obj);
    }

}

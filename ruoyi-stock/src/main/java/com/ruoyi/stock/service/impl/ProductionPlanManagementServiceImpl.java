package com.ruoyi.stock.service.impl;

import com.ruoyi.common.bean.WorksheetParams;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.RedissonLock;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.DynamicSource;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.domain.vo.ProductionBomRouteQuantity;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IProductionPlanManagementService;
import com.ruoyi.system.mapper.ApprovalProcessInfoMapper;
import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.util.function.Tuple3;
import reactor.util.function.Tuples;

import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 生产任务管理Service业务层处理
 *
 * @author ruoyi
 * @date 2024-03-09
 */
@Service
public class ProductionPlanManagementServiceImpl implements IProductionPlanManagementService {
    private static final Logger log = LoggerFactory.getLogger(ProductionPlanManagementServiceImpl.class);

    @Autowired
    private ProductionPlanManagementMapper productionPlanManagementMapper;
    @Autowired
    private ProductionPlanMaterialMapper productionPlanMaterialMapper;
    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;
    @Autowired
    private ProductionPlanPackagingMaterialMapper productionPlanPackagingMaterialMapper;
    @Autowired
    private ProductionPlanPackagingRouteMapper productionPlanPackagingRouteMapper;
    @Autowired
    private MoldManagementMapper moldManagementMapper;
    @Autowired
    private PurchaseTaskMapper purchaseTaskMapper;
    @Autowired
    private PurchaseTaskOrderMapper purchaseTaskOrderMapper;
    @Autowired
    private PurchaseOrdersMapper purchaseOrdersMapper;
    @Autowired
    private CommonUnitConversionMapper commonUnitConversionMapper;
    @Autowired
    private ProductionReportworkMapper productionReportworkMapper;
    @Autowired
    private ApprovalProcessInfoMapper approvalProcessInfoMapper;

    private List<CommonUnitConversion> commonUnitConversions;

    @Autowired
    private SalesDetailMapper salesDetailMapper;

    @Autowired
    private SalesMainMapper salesMainMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private BomOperationRouteMapper bomOperationRouteMapper;

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private SizeBookMapper sizeBookMapper;

    @Autowired
    private BomDetailMapper bomDetailMapper;

    @Autowired
    private SalesAndPackagingMapper salesAndPackagingMapper;

    @Autowired
    private RedissonLock redissonLock;

    @Autowired
    private BomProcessPriceMaintenanceMapper bomProcessPriceMaintenanceMapper;


    /**
     * 查询生产任务管理
     *
     * @param id 生产任务管理主键
     * @return 生产任务管理
     */
    @Override
    public ProductionPlanManagement selectProductionPlanManagementById(Long id) {
        ProductionPlanManagement productionPlanManagement = productionPlanManagementMapper.selectProductionPlanManagementById(id);
        if (null != productionPlanManagement) {
            // 查询生产任务物料清单
            ProductionPlanMaterial planMaterial = new ProductionPlanMaterial();
            planMaterial.setProductionPlanId(id);
            List<ProductionPlanMaterial> planMaterialList = productionPlanMaterialMapper.selectProductionPlanMaterialList(planMaterial);
            productionPlanManagement.setProductionPlanMaterialList(planMaterialList);
            // 查询生产任务包装工序
            ProductionPlanPackagingRoute packagingRoute = new ProductionPlanPackagingRoute();
            packagingRoute.setProductionPlanId(id);
            List<ProductionPlanPackagingRoute> packagingRouteList = productionPlanPackagingRouteMapper.selectProductionPlanPackagingRouteList(packagingRoute);
            productionPlanManagement.setProductionPlanPackagingRouteList(packagingRouteList);
            // 查询生产任务包装物料清单
            ProductionPlanPackagingMaterial packagingMaterial = new ProductionPlanPackagingMaterial();
            packagingMaterial.setProductionPlanId(id);
            List<ProductionPlanPackagingMaterial> packagingMaterialList = productionPlanPackagingMaterialMapper.selectProductionPlanPackagingMaterialList(packagingMaterial);
            productionPlanManagement.setProductionPlanPackagingMaterialList(packagingMaterialList);
        }
        return productionPlanManagement;
    }

    /**
     * 初始化生产任务管理
     *
     * @param productionPlanId
     * @param salesDetailId
     * @param opt
     * @return
     */
    @Override
    public ProductionPlanManagement initProductionPlanManagementById(Long productionPlanId, Long salesDetailId, String opt) {
        log.info("初始化生产任务，productionPlanId: " + productionPlanId + ", salesDetailId: " + salesDetailId);
        ProductionPlanManagement productionPlan = null;
        String lockKey = Constants.LOCK_INIT_PRODUCTION_PLAN+productionPlanId+salesDetailId;
        boolean isLocked = false;
        try {
            isLocked = redissonLock.lock(lockKey, 30);
            if (!isLocked) {
                throw new ServiceException("操作正在进行中，请稍后再试。");
            }
            productionPlan = productionPlanManagementMapper.selectProductionPlanManagementById(productionPlanId);
            if (productionPlan.getOrderStatus().equals(Constants.PLAN_COMPLETE)) {
                throw new ServiceException("生产任务状态已完成， 请先重置再操作.");
            }
            SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(salesDetailId);
            commonUnitConversions = commonUnitConversionMapper.selectCommonUnitConversionList(new CommonUnitConversion());
            long productOrder = bomMainService.getSequenceByBizCode(Constants.BIZ_PRODUCT_ORDER);
            AtomicLong productOrderSeq = new AtomicLong(productOrder);
            if (null != salesDetail) {
                // 销售货号信息对应的BOM信息
                BomMain bomMain = bomMainService.selectBomMainByCode(salesDetail.getProductItemNumber());
                SalesMain salesMain = salesMainMapper.selectSalesMainById(salesDetail.getSalesMainId());
                // 初始化生成BOM信息
                generateBomInfo(productionPlanId, productionPlan, salesDetail, bomMain, salesMain, productOrderSeq, opt);
                // 初始化生成包装信息
                generatePackageInfo(productionPlanId, productionPlan, salesDetail, salesMain, productOrderSeq, opt);
            }
        }finally {
            // 确保释放锁（无论是否发生异常）
            if (isLocked) {
                redissonLock.unlock(lockKey);
            }
        }
        return productionPlan;
    }

    /**
     * 初始化生成BOM信息
     *
     * @param productionPlanId
     * @param productionPlan
     * @param salesDetail
     * @param bomMain
     * @param salesMain
     */
    private void generateBomInfo(Long productionPlanId, ProductionPlanManagement productionPlan, SalesDetail salesDetail,
                                 BomMain bomMain, SalesMain salesMain, AtomicLong productOrderSeq, String opt) {
        if (null != bomMain) {
            List<ProductionPlanProcessDetail> planProcessDetailList = new ArrayList<>();
            productionPlan.setProductionPlanProcessDetailList(planProcessDetailList);
            List<ProductionBomRouteQuantity> routeOrderQuantityList = new ArrayList<>();
            ProductionBomRouteQuantity topRouteQuantity = new ProductionBomRouteQuantity();
            topRouteQuantity.setBomCode(bomMain.getMaterialCode());
            topRouteQuantity.setOrderQuantity(new BigDecimal(salesDetail.getQuantity() == null ? 0 : salesDetail.getQuantity()));
            topRouteQuantity.setParentMaterialCode("");
            topRouteQuantity.setProductOrder(productOrderSeq.getAndIncrement());
            topRouteQuantity.setLevel(1);
            routeOrderQuantityList.add(topRouteQuantity);
            // 生产物料清单
            if (null != bomMain.getBomDetailList() && bomMain.getBomDetailList().size() > 0) {
                // 将BomDetail装换为生产物料清单ProductionPlanMaterial
                List<ProductionPlanMaterial> planMaterialList = new ArrayList<>();
                for (BomDetail subBomDetail : bomMain.getBomDetailList()) {
                    BigDecimal totalQuantity = getMaterialQuantity(subBomDetail);
                    BigDecimal routeQuantity = getRouteQuantity(subBomDetail);
                    ProductionBomRouteQuantity bomRouteQuantity = new ProductionBomRouteQuantity();
                    bomRouteQuantity.setBomCode(subBomDetail.getComponentCode());
                    bomRouteQuantity.setOrderQuantity(routeQuantity);
                    bomRouteQuantity.setParentMaterialCode(bomMain.getMaterialCode());
                    bomRouteQuantity.setProductOrder(productOrderSeq.getAndIncrement());
                    bomRouteQuantity.setLevel(1);
                    routeOrderQuantityList.add(bomRouteQuantity);
                    if ("product".equals(opt) || "package".equals(opt)) {
                        // 成品不生成其他物料
                        ProductionPlanMaterial planMaterial = getSingleProductionPlanMaterial(productionPlanId, salesDetail, bomMain, subBomDetail, totalQuantity, bomMain.getMaterialCode(), routeOrderQuantityList);
                        planMaterialList.add(planMaterial);
                    } else {
                        generateSubBomDetails(productionPlanId, salesDetail, bomMain, planMaterialList, subBomDetail, totalQuantity, bomMain.getMaterialCode(), routeOrderQuantityList, planProcessDetailList, productOrderSeq);
                    }
                }
                // 合并物料
                productionPlan.setProductionPlanMaterialList(mergeSubBomDetails(planMaterialList));
            }
            if ("product".equals(opt) || "package".equals(opt)) {
                // 成品不生成工序
            } else {
                // 处理工序明细
                if (null != bomMain.getBomRouteList() && bomMain.getBomRouteList().size() > 0) {
                    for (BomOperationRoute route : bomMain.getBomRouteList()) {
                        generateBomRoute(bomMain, productionPlanId, salesDetail, planProcessDetailList, route, routeOrderQuantityList, "", true);
                    }
                }
            }

        }
    }


    /**
     * 合并相同的物料
     *
     * @param planMaterialList
     */
    public List<ProductionPlanMaterial> mergeSubBomDetails(List<ProductionPlanMaterial> planMaterialList) {
        List<ProductionPlanMaterial> mergeList = new ArrayList<>();
        for (ProductionPlanMaterial planMaterial : planMaterialList) {
            String parentMaterialCode = planMaterial.getParentMaterialCode();
            if (parentMaterialCode.indexOf(">") != -1) {
                parentMaterialCode = parentMaterialCode.substring(parentMaterialCode.lastIndexOf(">") + 1);
            }
            planMaterial.setParentMaterialCode(parentMaterialCode);
            boolean isMatch = false;
            for (ProductionPlanMaterial mergeMaterial : mergeList) {
                // 溯源需求与物料编码一致
                if (parentMaterialCode.equals(mergeMaterial.getParentMaterialCode()) && planMaterial.getMaterialCode().equals(mergeMaterial.getMaterialCode())) {
                    // 合并数量
                    mergeMaterial.setOrderRequirement(mergeMaterial.getOrderRequirement().add(planMaterial.getOrderRequirement()));
                    mergeMaterial.setProductionNumber(mergeMaterial.getProductionNumber().add(planMaterial.getProductionNumber()));
                    isMatch = true;
                    break;
                }

            }
            if (!isMatch) {
                mergeList.add(planMaterial);
            }

        }
        return mergeList;
    }


    /**
     * 生成子物料信息
     *
     * @param productionPlanId
     * @param salesDetail
     * @param bomMain
     * @param planMaterialList
     * @param bomDetail
     */
    private void generateSubBomDetails(Long productionPlanId, SalesDetail salesDetail, BomMain bomMain, List<ProductionPlanMaterial> planMaterialList,
                                       BomDetail bomDetail, BigDecimal totalQuantity, String parentBomInfo,
                                       List<ProductionBomRouteQuantity> routeOrderQuantityList, List<ProductionPlanProcessDetail> planProcessDetailList,
                                       AtomicLong productOrderSeq) {

//        if(bomDetail.getComponentCode().equals("FPER0066")){
//            System.out.println("FPER0066");
//        }
        if ("原材料".equals(bomDetail.getMaterialType())) {
            // 原材料
            ProductionPlanMaterial planMaterial = getSingleProductionPlanMaterial(productionPlanId, salesDetail, bomMain, bomDetail, totalQuantity, parentBomInfo, routeOrderQuantityList);
            planMaterialList.add(planMaterial);
        } else {
            // 非原材料
            BomMain mainBom = bomMainService.selectBomMainByCode(bomDetail.getComponentCode());
            if (null == mainBom) {
                throw new ServiceException("物料编码:" + bomMain.getMaterialCode() + ", 下的子物料不存在：" + bomDetail.getComponentCode() + ", 请检查。");
            }
            if ("色方".equals(mainBom.getMaterialCategory())) {
                ProductionPlanMaterial planMaterial = getSingleProductionPlanMaterial(productionPlanId, salesDetail, bomMain, bomDetail, totalQuantity, parentBomInfo, routeOrderQuantityList);
                planMaterialList.add(planMaterial);
            }
            if (null != mainBom.getBomDetailList() && mainBom.getBomDetailList().size() > 0) {
                // 有物料清单
                for (BomDetail subBomDetail : mainBom.getBomDetailList()) {
                    if (subBomDetail.getComponentCode().equals(subBomDetail.getMaterialCode())) {
                        // 子物料与父物料相同， 直接加入， 防止循环
                        ProductionPlanMaterial planMaterial = getSingleProductionPlanMaterial(productionPlanId, salesDetail, bomMain, bomDetail, totalQuantity, parentBomInfo, routeOrderQuantityList);
                        planMaterialList.add(planMaterial);
                    } else {
                        String parentLevelMaterials = (parentBomInfo.equals("") ? parentBomInfo : (parentBomInfo + ">")) + mainBom.getMaterialCode();
                        // 计算工序的需求量
                        computeRouteQuantity(routeOrderQuantityList, subBomDetail, parentLevelMaterials, productOrderSeq);
                        // 计算物料的需求量
                        BigDecimal curQuantity = getMaterialQuantity(subBomDetail);
                        if (parentLevelMaterials.indexOf(subBomDetail.getComponentCode()) == -1) {
                            generateSubBomDetails(productionPlanId, salesDetail, mainBom, planMaterialList, subBomDetail, totalQuantity.multiply(curQuantity),
                                    parentLevelMaterials, routeOrderQuantityList, planProcessDetailList, productOrderSeq);
                        } else {
                            log.warn("物料清单存在循环引用， 请检查物料清单：" + parentLevelMaterials + "， " + subBomDetail.getComponentCode());
                        }
                    }
                }
            } else {
                // 没有物料清单， 添加主BOM
                ProductionPlanMaterial planMaterial = getSingleProductionPlanMaterial(productionPlanId, salesDetail, bomMain, bomDetail, totalQuantity, parentBomInfo, routeOrderQuantityList);
                planMaterialList.add(planMaterial);
            }

            //添加工序
            if (null != mainBom.getBomRouteList() && mainBom.getBomRouteList().size() > 0) {
                for (BomOperationRoute route : mainBom.getBomRouteList()) {
                    generateBomRoute(mainBom, productionPlanId, salesDetail, planProcessDetailList, route, routeOrderQuantityList, parentBomInfo, false);
                }
            }
        }
    }


    /**
     * 计算工序数量
     *
     * @param routeOrderQuantityList
     * @param subBomDetail
     * @param parentLevelMaterials
     */
    private void computeRouteQuantity(List<ProductionBomRouteQuantity> routeOrderQuantityList, BomDetail subBomDetail, String parentLevelMaterials, AtomicLong productOrderSeq) {
        BigDecimal curRouteQuantity = getRouteQuantity(subBomDetail);
        boolean isExistRouteQuantity = false;
        for (ProductionBomRouteQuantity bomRouteQuantity : routeOrderQuantityList) {
            if (bomRouteQuantity.getBomCode().equals(subBomDetail.getMaterialCode()) && (parentLevelMaterials.indexOf(bomRouteQuantity.getParentMaterialCode()) != -1)) {
                // 找到相同层级的父级， 做相乘
                curRouteQuantity = bomRouteQuantity.getOrderQuantity().multiply(curRouteQuantity);
            }
            // 判断是否已存在该工序物料
            if (bomRouteQuantity.getBomCode().equals(subBomDetail.getComponentCode()) && parentLevelMaterials.equals(bomRouteQuantity.getParentMaterialCode())) {
                // 如果已存在， 做相加
                bomRouteQuantity.setOrderQuantity(bomRouteQuantity.getOrderQuantity().add(curRouteQuantity));
                isExistRouteQuantity = true;
            }
        }
        if (!isExistRouteQuantity) {
            // 不存在， 创建ProductionBomRouteQuantity
            ProductionBomRouteQuantity bomRouteQuantity = new ProductionBomRouteQuantity();
            bomRouteQuantity.setBomCode(subBomDetail.getComponentCode());
            bomRouteQuantity.setOrderQuantity(curRouteQuantity);
            bomRouteQuantity.setParentMaterialCode(parentLevelMaterials);
            bomRouteQuantity.setProductOrder(productOrderSeq.getAndIncrement());
            bomRouteQuantity.setLevel(parentLevelMaterials.split(">").length);
            routeOrderQuantityList.add(bomRouteQuantity);
        }
    }

    private ProductionPlanMaterial getSingleProductionPlanMaterial(Long productionPlanId, SalesDetail salesDetail, BomMain bomMain,
                                                                   BomDetail bomDetail, BigDecimal totalQuantity, String parentBomInfo,
                                                                   List<ProductionBomRouteQuantity> routeOrderQuantityList) {
        ProductionPlanMaterial planMaterial = new ProductionPlanMaterial();
        Long productOrder = 1L;
        for (ProductionBomRouteQuantity routeQuantity : routeOrderQuantityList) {
            if ((routeQuantity.getBomCode().indexOf(bomMain.getMaterialCode()) != -1)) {
                productOrder = routeQuantity.getProductOrder();
                continue;
            }
        }

        BeanUtils.copyProperties(bomDetail, planMaterial, "id");
        planMaterial.setProductionPlanId(productionPlanId);
        planMaterial.setSalesDetailId(salesDetail.getId());
        planMaterial.setMaterialBomId(bomDetail.getMaterialId());
        planMaterial.setProductionOrderNo(productOrder + "");
        planMaterial.setParentMaterialCode(parentBomInfo);
        planMaterial.setMaterialId(bomDetail.getComponentId());
        planMaterial.setMaterialCode(bomDetail.getComponentCode());
        planMaterial.setMaterialName(bomDetail.getComponentName());
        planMaterial.setWorkCenter(bomDetail.getWorkCenter());
        planMaterial.setMaterialDescription(bomDetail.getComponentDescription() == null ? bomDetail.getComponentName() : bomDetail.getComponentDescription());
        planMaterial.setPurchaseUnit(bomMain.getPurchaseUnit());
        planMaterial.setRawMaterialCategory(bomDetail.getMaterialCategory());
        planMaterial.setPurchaseUnit(bomDetail.getProductionUnit());
//        if("PF01R0036".equals(planMaterial.getMaterialCode())) {
//            System.out.println(111);
//        }
        BigDecimal bigQuantity = new BigDecimal(salesDetail.getQuantity() == null ? 0 : salesDetail.getQuantity());
        // 物料的销售数 =  原材料的需求量 * 上层半成品的数量 * 下单数量
        planMaterial.setOrderRequirement(totalQuantity.multiply(bigQuantity).setScale(1, BigDecimal.ROUND_UP));

        UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialCode(bomDetail.getComponentCode(), bomDetail.getBasicUnit(), bomDetail.getProductionUnit());
        if (null == unitConversion) {
            BigDecimal commonUnit = getConvertUnit(bomDetail.getProductionUnit(), bomDetail.getBasicUnit());
            planMaterial.setProductionNumber(planMaterial.getOrderRequirement().divide(commonUnit, 1, RoundingMode.UP));
        } else {
            if ("1".equals(unitConversion.getConversionRate())) {
                BigDecimal basicQuantity = unitConversion.getBaseQuantity() == null ? new BigDecimal("1") : unitConversion.getBaseQuantity();
                planMaterial.setProductionNumber(planMaterial.getOrderRequirement().divide(basicQuantity, 1, RoundingMode.UP));
            } else {
                BigDecimal conversionRate = new BigDecimal(unitConversion.getConversionRate() == null ? "1" : unitConversion.getConversionRate());
                planMaterial.setProductionNumber(planMaterial.getOrderRequirement().multiply(conversionRate).setScale(1, RoundingMode.UP));
            }

        }
        return planMaterial;
    }

    private BigDecimal getSilkRouteUnit(BomOperationRoute route) {
        // 丝印彩印每板片数
        Long silkScreenPerSquareInch = route.getSilkScreenPerSquareInch();
        // 丝印彩印每码片数
        Long silkScreenPerPieceMaterial = route.getSilkScreenPerPieceMaterial();
        if (DecimalUtil.isNullOrZero(silkScreenPerSquareInch) && DecimalUtil.isNullOrZero(silkScreenPerPieceMaterial)) {
            throw new ServiceException("每码片数和每板片数不能都为空或0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
        }
        if ("板".equals(route.getPartsUnit())) {
            return new BigDecimal(silkScreenPerSquareInch == null ? silkScreenPerPieceMaterial : silkScreenPerSquareInch);
        } else {
            List<String> processNameList = Arrays.asList("串布", "剪布", "印网", "打印");
            if (processNameList.indexOf(route.getProcessName()) != -1) {
                return new BigDecimal(silkScreenPerSquareInch == null ? silkScreenPerPieceMaterial : silkScreenPerSquareInch);
            } else if (route.getProcessName().indexOf("过浆") != -1) {
                return new BigDecimal(silkScreenPerPieceMaterial == null ? silkScreenPerSquareInch : silkScreenPerPieceMaterial);
            }
        }

        return new BigDecimal(silkScreenPerPieceMaterial == null ? silkScreenPerSquareInch : silkScreenPerPieceMaterial);
    }

    private void generateBomRoute(BomMain bomMain, Long productionPlanId, SalesDetail salesDetail, List<ProductionPlanProcessDetail> planProcessDetailList,
                                  BomOperationRoute route, List<ProductionBomRouteQuantity> routeOrderQuantityList, String parentBomInfo, boolean firstLevel) {
        try {
            ProductionPlanProcessDetail planProcessDetail = new ProductionPlanProcessDetail();
            BeanUtils.copyProperties(route, planProcessDetail, "id");
            planProcessDetail.setProductionPlanId(productionPlanId);
            planProcessDetail.setSalesDetailId(salesDetail.getId());
            ProductionBomRouteQuantity routeQuantity = getBomRouteQuantity(route, routeOrderQuantityList, parentBomInfo);
            planProcessDetail.setProductionOrderNo(routeQuantity.getProductOrder() + "");
            planProcessDetail.setMaterialCode(route.getMaterialCode());
            planProcessDetail.setMaterialType(route.getMaterialType());
            planProcessDetail.setMaterialName(route.getMaterialName());
            planProcessDetail.setProductionWorkCenter(route.getWorkCenter());
            planProcessDetail.setLowerDepartment(route.getNextDepartment());
            planProcessDetail.setProductionSequence(route.getProcessCode());
            planProcessDetail.setToolingNumber(route.getMoldCode());
            planProcessDetail.setToolingName(route.getMoldName());
            MoldManagement moldManagement = moldManagementMapper.selectMoldManagementByMoldCode(route.getMoldCode());
            if (null != moldManagement) {
                planProcessDetail.setBranchFactory(moldManagement.getFactoryOfMold());
            } else {
                planProcessDetail.setBranchFactory(salesDetail.getFactory());
            }
            planProcessDetail.setBomProcessId(route.getId());
            planProcessDetail.setProcessCode(route.getProcessCode());
            planProcessDetail.setProcessName(route.getProcessName());
            planProcessDetail.setColorCode(route.getColorNumber());
            planProcessDetail.setColor(route.getColorFormula());
            planProcessDetail.setProductionUnit(route.getPartsUnit());

            Result computeResult = getComputeResult(salesDetail, route, firstLevel, routeQuantity, planProcessDetail);
            boolean isExist = false;
            // update: 2024.4.22讨论： 工序在生成计划时不用合并，因为展示的工序名称会不一样
            for (ProductionPlanProcessDetail processDetail : planProcessDetailList) {
                // 物料编码与工序名称相同的， 做合并处理
                if (processDetail.getMaterialCode().equals(planProcessDetail.getMaterialCode()) && null2empty(processDetail.getProcessName()).equals(null2empty(planProcessDetail.getProcessName()))) {
                    processDetail.setOrderProductionRequirement(null2One(processDetail.getOrderProductionRequirement()).add(computeResult.orderQuantity));
                    processDetail.setProductionPcNumber(processDetail.getProductionPcNumber().add(computeResult.pcQuantity));
                    processDetail.setProductionNumber(processDetail.getProductionNumber().add(computeResult.productQuantity));
                    processDetail.setDayProductionQuantity(computeResult.dayQuantity);
                    processDetail.setTakeTime(processDetail.getTakeTime().add(computeResult.takeTime));
                    isExist = true;
                    break;
                }
            }

            if (!isExist) {
                planProcessDetail.setOrderProductionRequirement(computeResult.orderQuantity);
                planProcessDetail.setProductionPcNumber(computeResult.pcQuantity);
                planProcessDetail.setProductionNumber(computeResult.productQuantity);
                planProcessDetail.setDayProductionQuantity(computeResult.dayQuantity);
                planProcessDetail.setTakeTime(computeResult.takeTime);
                planProcessDetailList.add(planProcessDetail);
            }
        } catch (Exception e) {
            log.error("生成工序出现异常, 物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName() + ", id: " + route.getId());
            log.error(e.getMessage(), e);
            throw e;
        }
    }


    @Override
    public Result getTaskAddedComputeResult(SalesDetail salesDetail, ProductionTaskRoute route, ProductionTaskDetail productionTaskDetail,
                                            ProductionPlanProcessDetail planProcessDetail) {
        BomOperationRoute bomRoute = new BomOperationRoute();
        BeanUtils.copyProperties(route, bomRoute);
        ProductionBomRouteQuantity bomRouteQuantity = new ProductionBomRouteQuantity();
        bomRouteQuantity.setOrderQuantity(BigDecimal.ZERO);
        bomRouteQuantity.setTaskAdded(true);
        bomRouteQuantity.setProductionTaskDetail(productionTaskDetail);
        return getComputeResult(salesDetail, bomRoute, false, bomRouteQuantity, planProcessDetail);
    }

    private Result getComputeResult(SalesDetail salesDetail, BomOperationRoute route, boolean firstLevel, ProductionBomRouteQuantity routeQuantity,
                                    ProductionPlanProcessDetail planProcessDetail) {
        BigDecimal productQuantity = new BigDecimal(0);
        BigDecimal dayQuantity = new BigDecimal(0);
        BigDecimal saleQuantity = new BigDecimal(salesDetail.getQuantity() == null ? 0 : salesDetail.getQuantity());
        BigDecimal takeTime = new BigDecimal(0);
        BigDecimal orderQuantity = routeQuantity.getOrderQuantity().multiply(saleQuantity);
        ProductionTaskDetail productionTaskDetail = routeQuantity.getProductionTaskDetail();
        if(routeQuantity.getTaskAdded()){
            orderQuantity = productionTaskDetail.getOrderProductionRequirement() == null ? new BigDecimal(0) : productionTaskDetail.getOrderProductionRequirement();
        }

        if ("效果部".equals(route.getWorkCenter())) {
            String processName = route.getProcessName() + "_" + route.getAssemPartsName() + "_" + route.getAssemOptSequence();
            planProcessDetail.setProcessName(processName);
        } else if ("组装部".equals(route.getWorkCenter())) {
            String processName = route.getProcessName() + "_" + route.getAssemOptSequence();
            planProcessDetail.setProcessName(processName);
        }

        if (firstLevel && routeQuantity.getParentMaterialCode() == null && routeQuantity.getOrderQuantity().equals(BigDecimal.ONE)) {
            // 一级工序， 物料用量 = 销售订单明细数量
            routeQuantity.setOrderQuantity(saleQuantity);
        }
        if ("成品".equals(route.getMaterialType())) {
            orderQuantity = new BigDecimal(route.getPerBranchNum()).multiply(saleQuantity).setScale(1, BigDecimal.ROUND_UP);
        }
        if ("效果部".equals(route.getWorkCenter()) || "组装部".equals(route.getWorkCenter())) {
            if (routeQuantity.getLevel() == null || routeQuantity.getLevel() < 2) {
                // 只有一个层级, 成品物料的订单需求数（只有一个层级）=销售订单明细数量*每枝用量
                orderQuantity = new BigDecimal(route.getPerBranchNum()).multiply(saleQuantity).setScale(1, BigDecimal.ROUND_UP);
            } else {
                //多个层级， 每枝用量*三级BOM清单物料基础用量/基础数量*二级BOM表基础用量/基础数量*销售订单
                orderQuantity = new BigDecimal(route.getPerBranchNum()).multiply(routeQuantity.getOrderQuantity()).multiply(saleQuantity)
                        .setScale(1, BigDecimal.ROUND_UP);
            }
        }

        // 生产PC数公式=订单需求数量*（1+工序明细损耗)
        if (route.getLoss() == null) {
            route.setLoss(new BigDecimal(0));
        }

        BigDecimal pcQuantity = orderQuantity.multiply(route.getLoss().add(new BigDecimal(1))).setScale(0, RoundingMode.UP);

        // 彩印、丝印部工序，单位为码、板的生产数=生产PC数/每码片数（是在工序信息， 丝印工序里面的每码片数），（出现小数点，往前加一），需时=生产PC数/每码片/(3600/每码时间）
        if ("彩印部".equals(route.getWorkCenter()) || "丝印部".equals(route.getWorkCenter())) {
            if ("码".equals(route.getPartsUnit()) || "板".equals(route.getPartsUnit())) {
                productQuantity = pcQuantity.divide(getSilkRouteUnit(route), 4, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
                if (null != route.getSilkScreenLargeOrderTime() && route.getSilkScreenLargeOrderTime().compareTo(BigDecimal.ZERO) != 0) {
                    takeTime = pcQuantity.divide(getSilkRouteUnit(route), 6, RoundingMode.HALF_UP)
                            .divide(new BigDecimal(3600), 6, RoundingMode.HALF_UP)
                            .divide(route.getSilkScreenLargeOrderTime(), 4, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP);
                }

            }
        }
        BigDecimal commonUnit = getConvertUnit(route.getPartsUnit(), "PC");
        if ("冲床部".equals(route.getWorkCenter()) || "染色部".equals(route.getWorkCenter()) || "定型部".equals(route.getWorkCenter())) {
            // 冲床部工序，单位为打的生产数=生产PC数/单位转换率
            productQuantity = pcQuantity.divide(commonUnit, 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
            if (DecimalUtil.isZero(route.getPunchDieBladeCount()) ) {
                throw new ServiceException("冲床每刀片数不能为0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
            }
            if (DecimalUtil.isZero(route.getPunchingPerCutTime()) ) {
                throw new ServiceException("冲床每刀时间不能为0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
            }
            // 需时=生产PC数/每码片/(3600/每码时间）
            takeTime = pcQuantity.divide(null2One(route.getPunchDieBladeCount()), 6, RoundingMode.HALF_UP)
                    .divide(new BigDecimal(3600), 6, RoundingMode.HALF_UP)
                    .divide(null2One(route.getPunchingPerCutTime()), 6, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP);
        }
        if ("啤机部".equals(route.getWorkCenter())) {
            if (DecimalUtil.isZero(route.getBlowoutPerBlowTime()) ) {
                throw new ServiceException("啤机每啤时间不能为0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
            }
            if (DecimalUtil.isZero(route.getBlowoutPerOutputCount()) ) {
                throw new ServiceException("啤机每啤出数不能为0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
            }
            // 啤机（单位：打）生产数=生产PC数/12（每打12PC)，保留1位小数点，往前加一
            if ("打".equals(route.getPartsUnit())) {
                productQuantity = pcQuantity.divide(commonUnit, 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
                BigDecimal dayQuantityCommonUnit = getFixedCommonUnit(route.getPartsUnit());
                dayQuantity = new BigDecimal(3600).divide(null2One(route.getBlowoutPerBlowTime()), 6, RoundingMode.HALF_UP)
                        .multiply(route.getBlowoutPerOutputCount()).multiply(new BigDecimal(9))
                        .divide(dayQuantityCommonUnit, 4, RoundingMode.HALF_UP).setScale(1, RoundingMode.HALF_UP);
                takeTime = pcQuantity.divide(null2One(route.getBlowoutPerOutputCount()), 6, RoundingMode.HALF_UP)
                        .divide(new BigDecimal(3600), 6, RoundingMode.HALF_UP)
                        .divide(null2One(route.getBlowoutPerBlowTime()), 4, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP);
            }

            // 啤机（单位：GKG）生产数=生产PC数*每啤毛重/出数/1000，保留1位小数点，往前加一，日产量=3600/时间（秒）*净塑胶*9（每天时间）/1000（KG），需时=生产PC数/每啤出数/(3600/每啤时间）
            if ("GKG".equals(route.getPartsUnit())) {
                productQuantity = pcQuantity.multiply(route.getBlowoutGrossWeight()).divide(route.getBlowoutPerOutputCount(), 6, RoundingMode.HALF_UP)
                        .divide(new BigDecimal(1000), 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
                BigDecimal dayQuantityCommonUnit = getFixedCommonUnit(route.getPartsUnit());
                dayQuantity = new BigDecimal(3600).divide(null2One(route.getBlowoutPerBlowTime()), 6, RoundingMode.HALF_UP)
                        .multiply(route.getBlowoutNetPlastic()).multiply(new BigDecimal(9)).divide(dayQuantityCommonUnit, 4, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
                takeTime = pcQuantity.divide(null2One(route.getBlowoutPerOutputCount()), 6, RoundingMode.HALF_UP)
                        .divide(new BigDecimal(3600), 6, RoundingMode.HALF_UP).divide(null2One(route.getBlowoutPerBlowTime()), 4, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP);
            }


        }
        // 射骨生产数=生产PC数/转换数量, 需时=生产PC数/每啤出数/(3600/每啤时间）
        if ("射骨部".equals(route.getWorkCenter())) {
            if (DecimalUtil.isZero(route.getBlowoutPerOutputCount()) ) {
                throw new ServiceException("啤机每啤出数不能为0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
            }
            if (DecimalUtil.isZero(route.getBlowoutPerBlowTime()) ) {
                throw new ServiceException("啤机每啤时间不能为0! 检查物料编码: " + route.getMaterialCode() + ", 工序名称: " + route.getProcessName());
            }
            if (commonUnit.equals(BigDecimal.ONE)) {
                commonUnit = getFixedCommonUnit(route.getPartsUnit());
            }
            productQuantity = pcQuantity.divide(commonUnit, 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
            takeTime = pcQuantity.divide(null2One(route.getBlowoutPerOutputCount()), 6, RoundingMode.HALF_UP)
                    .divide(new BigDecimal(3600), 6, RoundingMode.HALF_UP).divide(null2One(route.getBlowoutPerBlowTime()), 4, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP);
        }
        // 水口（单位打，啰）生产数=生产PC数/基础单位转换数量
        if ("水口部".equals(route.getWorkCenter())) {
            if ("打".equals(route.getPartsUnit()) || "啰".equals(route.getPartsUnit())) {
                BigDecimal fixedCommonUnit = getFixedCommonUnit(route.getPartsUnit());
                productQuantity = pcQuantity.divide(fixedCommonUnit, 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
            }
            if ("NKG".equals(route.getPartsUnit())) {
                BigDecimal fixedCommonUnit = getFixedCommonUnit(route.getPartsUnit());
                // 生产数=生产PC数*每啤净重/出数/1000，保留1位小数点
                productQuantity = pcQuantity.multiply(null2One(route.getWaterOutNetWeight())).divide(null2One(route.getWaterOutCount()), 6, RoundingMode.HALF_UP)
                        .divide(fixedCommonUnit, 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
            }
        }
        // 效果部、组装部生产数=生产PC数/生产PC数/单位打/12,单位啰/144
        if ("效果部".equals(route.getWorkCenter()) || "组装部".equals(route.getWorkCenter())) {
            BigDecimal fixedCommonUnit = getFixedCommonUnit(route.getPartsUnit());
            productQuantity = pcQuantity.divide(fixedCommonUnit, 2, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP);
        }

        planProcessDetail.setBlowoutPerOutputCount(route.getBlowoutPerOutputCount());
        planProcessDetail.setBlowoutPerBlowTime(route.getBlowoutPerBlowTime());
        Result computeResult = new Result(orderQuantity, pcQuantity, productQuantity, dayQuantity, takeTime);
        return computeResult;
    }

    public class Result {
        public final BigDecimal orderQuantity;
        public final BigDecimal pcQuantity;
        public final BigDecimal productQuantity;
        public final BigDecimal dayQuantity;
        public final BigDecimal takeTime;

        public Result(BigDecimal orderQuantity, BigDecimal pcQuantity, BigDecimal productQuantity, BigDecimal dayQuantity, BigDecimal takeTime) {
            this.orderQuantity = orderQuantity;
            this.pcQuantity = pcQuantity;
            this.productQuantity = productQuantity;
            this.dayQuantity = dayQuantity;
            this.takeTime = takeTime;
        }
    }

    /**
     * 获取固定单位转换关系
     *
     * @param unit
     * @return
     */
    private BigDecimal getFixedCommonUnit(String unit) {
        // GKG\NKG\KG除1000;打/12,啰/144
        if ("GKG".equalsIgnoreCase(unit) || "NKG".equalsIgnoreCase(unit) || "KG".equalsIgnoreCase(unit)) {
            return new BigDecimal(1000);
        } else if ("打".equalsIgnoreCase(unit)) {
            return new BigDecimal(12);
        } else if ("啰".equalsIgnoreCase(unit)) {
            return new BigDecimal(144);
        }

        return BigDecimal.ONE;
    }

    private String null2empty(String value) {
        if (value == null) {
            return "";
        }
        return value;
    }

    private BigDecimal null2One(BigDecimal value) {
        if (value != null) {
            return value;
        }
        return BigDecimal.ONE;
    }

    private BigDecimal null2One(Long value) {
        if (value != null) {
            return new BigDecimal(value);
        }
        return BigDecimal.ONE;
    }

    /**
     * 获取普通单位转换率
     *
     * @param unit
     * @return
     */
    public BigDecimal getConvertUnit(String unit, String dest) {
        if (null == unit || dest == null || unit.equals(dest)) {
            return new BigDecimal(1);
        }
        for (CommonUnitConversion unitConversion : commonUnitConversions) {
            if (unit.equals(unitConversion.getMainUnitDescription()) && dest.equals(unitConversion.getConversionUnitDescription())) {
                return unitConversion.getConversionRate();
            }
        }
        return new BigDecimal(1);
    }

    /**
     * 根据物料编码获取ProductionBomRouteQuantity
     *
     * @param route
     * @param routeOrderQuantityList
     * @return
     */
    private ProductionBomRouteQuantity getBomRouteQuantity(BomOperationRoute route, List<ProductionBomRouteQuantity> routeOrderQuantityList, String parentBomInfo) {
        // 根据route的物料编码， 从routeOrderQuantityList中获取对应的ProductionBomRouteQuantity
        for (ProductionBomRouteQuantity routeQuantity : routeOrderQuantityList) {
            if (route.getMaterialCode().equals(routeQuantity.getBomCode()) && routeQuantity.getParentMaterialCode().equals(parentBomInfo)) {
                return routeQuantity;
            }
        }
        log.warn("工序物料计算， 未找到对应的物料编码数量：" + route.getMaterialCode() + ", 默认设1.");
        ProductionBomRouteQuantity quantity = new ProductionBomRouteQuantity();
        quantity.setParentMaterialCode(null);
        quantity.setOrderQuantity(new BigDecimal(1));
        return quantity;
    }

    private BigDecimal toOne(BigDecimal bigDecimal) {
        if (null == bigDecimal) {
            return new BigDecimal(1);
        }
        return bigDecimal;
    }

    /**
     * 生产物料订单需求数的计算（不包含订单数量计算）
     * =BOM表组件数量（当前层级的物料清单下的基础用量）/BOM基础数量*（1+损耗）
     *
     * @param bomDetail
     * @return
     */
    private BigDecimal getMaterialQuantity(BomDetail bomDetail) {
        if (null == bomDetail.getComponentLoss()) {
            bomDetail.setComponentLoss(new BigDecimal(0));
        }
        BigDecimal totalQuantity = toOne(bomDetail.getBasicUseQuantity()).divide(toOne(bomDetail.getBasicQuantity()), 6, RoundingMode.HALF_UP).multiply(new BigDecimal(1).add(bomDetail.getComponentLoss()));
        return totalQuantity;
    }

    /**
     * 工序的订单需求数计算
     * 多级BOM订单需求数=三级BOM清单物料基础用量/基础数量*二级BOM表基础用量/基础数量*销售订单
     *
     * @param bomDetail
     * @return
     */
    private BigDecimal getRouteQuantity(BomDetail bomDetail) {
        if (null == bomDetail.getComponentLoss()) {
            bomDetail.setComponentLoss(new BigDecimal(0));
        }
        BigDecimal totalQuantity = toOne(bomDetail.getBasicUseQuantity()).divide(toOne(bomDetail.getBasicQuantity()), 2, RoundingMode.HALF_UP);
        totalQuantity = totalQuantity.multiply(DecimalUtil.null2Zero(bomDetail.getComponentLoss()).add(new BigDecimal(1)));
        return totalQuantity;
    }

    /**
     * 初始化生成包装信息
     *
     * @param productionPlanId
     * @param productionPlan
     * @param salesDetail
     * @param salesMain
     */
    private void generatePackageInfo(Long productionPlanId, ProductionPlanManagement productionPlan,
                                     SalesDetail salesDetail, SalesMain salesMain, AtomicLong productOrderSeq, String opt) {
        if ("package".equals(opt)) {
            // 成品包装不生成工序
            return;
        }
        // 包装BOM对应的工序与物料信息
        String sourceFrom = Constants.BIZ_CODE_SIZE_BOOK_PACKAGING + "_" + salesDetail.getBomId();
        BomMain packageBom = bomMainService.selectBomMainBySourceFrom(sourceFrom);
        SizeBook sizeBook = sizeBookMapper.selectSizeBookById(productionPlan.getSizeBookId());
        if (null != packageBom) {
            // 外箱数
            BigDecimal outQuantity = new BigDecimal(salesDetail.getCartonNumber() == null ? 1L : salesDetail.getCartonNumber());
            // 每箱内盒数
            BigDecimal perBoxQuantity = new BigDecimal(1);
            // 内盒枝数
            BigDecimal innerBoxBranchs = new BigDecimal(1);
            // 内盒数量
            BigDecimal innerBoxQuantity = new BigDecimal(1);
            // 外箱枝数
            BigDecimal outerBoxBranches = DecimalUtil.null2One(salesDetail.getOuterBoxBranches());
            if (null != sizeBook) {
                if (null != sizeBook.getBoxesPerInnerBox()) {
                    perBoxQuantity = new BigDecimal(sizeBook.getBoxesPerInnerBox());
                }
                if (null != sizeBook.getInnerBoxBranches()) {
                    innerBoxBranchs = new BigDecimal(sizeBook.getInnerBoxBranches());
                }
                if (null != sizeBook.getBoxesPerInnerBox()) {
                    innerBoxQuantity = new BigDecimal(sizeBook.getBoxesPerInnerBox());
                }
            }

            // 转换包装工序
            if (null != packageBom.getBomRouteList() && packageBom.getBomRouteList().size() > 0) {
                List<ProductionPlanPackagingRoute> planPackagingRouteList = new ArrayList<>();
                productionPlan.setProductionPlanPackagingRouteList(planPackagingRouteList);
                for (BomOperationRoute route : packageBom.getBomRouteList()) {
                    ProductionPlanPackagingRoute packagingRoute = new ProductionPlanPackagingRoute();
                    BeanUtils.copyProperties(route, packagingRoute, "id");
                    packagingRoute.setProductionPlanId(productionPlanId);
                    packagingRoute.setSalesDetailId(salesDetail.getId());
                    packagingRoute.setBomRouteId(route.getId());
                    packagingRoute.setBomRouteCode(route.getProcessCode());
                    packagingRoute.setBomRouteName(route.getProcessName());
                    packagingRoute.setProductionOrderNo(salesMain.getCustomerOrderNumber());
                    packagingRoute.setBranchFactory(productionPlan.getBranchFactory());
                    packagingRoute.setMaterialId(packageBom.getId());
                    packagingRoute.setMaterialType(route.getMaterialType());
                    packagingRoute.setMaterialName(route.getMaterialName());
                    packagingRoute.setBasicUnit(route.getUnit());
                    packagingRoute.setPackagingProcess(route.getProcessName());
                    packagingRoute.setProductionWorkCenter(route.getWorkCenter());
                    // 单位为盒的：生产PC数=订单数量/内盒枝数; 生产数=生产PC数
                    // 单位为打的：生产PC数=订单数；生产数=生产PC数/单位转换率
                    // 单位为袋的：生产PC数=订单数量/（内盒枝数/内盒数量）；生产数=生产PC数
                    // 单位为袋的变更：生产PC数=订单数量/内盒枝数*每盒用量；生产数=生产PC数
                    // 单位为箱的：订单数/尺码簿的外箱枝数
                    BigDecimal bigQuantity = new BigDecimal(salesDetail.getQuantity());
                    if ("盒".equals(route.getUnit())) {
                        packagingRoute.setProductionPcNumber(bigQuantity.divide(innerBoxBranchs, 2, RoundingMode.HALF_UP));
                        packagingRoute.setProductionNumber(packagingRoute.getProductionPcNumber().setScale(1, RoundingMode.UP));
                    } else if ("打".equals(route.getUnit())) {
                        BigDecimal commonUnit = getConvertUnit(route.getUnit(), "PC");
                        packagingRoute.setProductionPcNumber(bigQuantity);
                        packagingRoute.setProductionNumber(packagingRoute.getProductionPcNumber().divide(commonUnit, 4, RoundingMode.HALF_UP).setScale(1, RoundingMode.UP));
                    } else if ("袋".equals(route.getUnit())) {
                        // 生产PC数=订单数量/内盒枝数*每盒用量
                        packagingRoute.setProductionPcNumber(bigQuantity.divide(
                                innerBoxBranchs.multiply(DecimalUtil.null2One(route.getPackagingPerBoxUsage())).setScale(4, RoundingMode.HALF_UP),
                                 2, RoundingMode.HALF_UP));
                        packagingRoute.setProductionNumber(packagingRoute.getProductionPcNumber().setScale(1, RoundingMode.UP));
                    } else if ("箱".equals(route.getUnit())) {
                        packagingRoute.setProductionPcNumber(bigQuantity.divide(outerBoxBranches, 4, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP));
                        packagingRoute.setProductionNumber(packagingRoute.getProductionPcNumber().setScale(1, RoundingMode.UP));
                    } else if ("包".equals(route.getUnit())) {
                        // 新增： 单位为包的：生产PC数=订单数量/外箱枝数*每盒用量，生产数=生产PC数
                        packagingRoute.setProductionPcNumber(bigQuantity.divide(outerBoxBranches, 4, RoundingMode.HALF_UP)
                                .multiply(DecimalUtil.null2One(route.getPackagingPerBoxUsage())).setScale(2, RoundingMode.UP));
                        packagingRoute.setProductionNumber(packagingRoute.getProductionPcNumber().setScale(1, RoundingMode.UP));
                    }
                    packagingRoute.setOrderRequirement(salesDetail.getQuantity() == null ? new BigDecimal(0) : new BigDecimal(salesDetail.getQuantity()));
                    packagingRoute.setOriginalOrderQuantity(packagingRoute.getOrderRequirement());
                    planPackagingRouteList.add(packagingRoute);
                }
            }

            // 转换包装物料清单
            if (null != packageBom.getBomDetailList() && packageBom.getBomDetailList().size() > 0) {
                List<ProductionPlanPackagingMaterial> planPackagingMaterialList = new ArrayList<>();
                productionPlan.setProductionPlanPackagingMaterialList(planPackagingMaterialList);
                for (BomDetail bomDetail : packageBom.getBomDetailList()) {
                    ProductionPlanPackagingMaterial packagingMaterial = new ProductionPlanPackagingMaterial();
                    BeanUtils.copyProperties(bomDetail, packagingMaterial, "id");
                    packagingMaterial.setParentMaterialCode(bomDetail.getMaterialCode());
                    packagingMaterial.setMaterialCode(bomDetail.getComponentCode());
                    packagingMaterial.setWorkCenter(bomDetail.getWorkCenter());
                    packagingMaterial.setProductionOrderNo(salesMain.getCustomerOrderNumber());
                    packagingMaterial.setProductionPlanId(productionPlanId);
                    packagingMaterial.setSalesDetailId(salesDetail.getId());
                    packagingMaterial.setMaterialId(packageBom.getId());
                    if (null != bomDetail.getComponentName() && bomDetail.getComponentName().length() > 2) {
                        packagingMaterial.setSubMaterialCategory(bomDetail.getComponentName().substring(0, 2));
                    }
                    // 计算数量
                    computePackageMaterialQuantity(packagingMaterial, salesDetail, bomDetail, outQuantity, perBoxQuantity, sizeBook);
                    packagingMaterial.setMaterialDescription(bomDetail.getComponentDescription());
                    packagingMaterial.setPackagingMaterialId(bomDetail.getId());
                    planPackagingMaterialList.add(packagingMaterial);
                }
            }

        }
    }

    /**
     * 计算包装物料需求的数量
     *
     * @param packagingMaterial
     */
    private void computePackageMaterialQuantity(ProductionPlanPackagingMaterial packagingMaterial, SalesDetail salesDetail, BomDetail bomDetail, BigDecimal outQuantity,
                                                BigDecimal perBoxQuantity, SizeBook sizeBook) {
        if ("外箱".equals(packagingMaterial.getSubMaterialCategory())) {
            // 外箱数=订单数/外箱枝数
            BigDecimal bigQuantity = new BigDecimal(salesDetail.getQuantity());
            Long outerBoxBranches = sizeBook.getOuterBoxBranches() == null ? 0L : sizeBook.getOuterBoxBranches();
            packagingMaterial.setOrderRequirement(bigQuantity.divide(new BigDecimal(outerBoxBranches), 4, RoundingMode.HALF_UP).setScale(2, RoundingMode.UP));
        } else if ("天盒".equals(packagingMaterial.getSubMaterialCategory())) {
            // 天盒数=每箱内盒数*外箱数
            packagingMaterial.setOrderRequirement(outQuantity.multiply(perBoxQuantity));
        } else if ("地盒".equals(packagingMaterial.getSubMaterialCategory())) {
            // 地盒数=每箱内盒数*外箱数
            packagingMaterial.setOrderRequirement(outQuantity.multiply(perBoxQuantity));
        } else {
            // 附加包装材料的需求数=每内盒数量*每箱内盒数*外箱数
            packagingMaterial.setOrderRequirement(null2One(bomDetail.getComponentQuantity()).multiply(null2One(sizeBook.getBoxesPerInnerBox()).multiply(outQuantity)));
        }
    }

    /**
     * 查询生产任务管理列表
     *
     * @param productionPlanManagement 生产任务管理
     * @return 生产任务管理
     */
    @Override
    public List<ProductionPlanManagement> selectProductionPlanManagementList(ProductionPlanManagement productionPlanManagement) {
        return productionPlanManagementMapper.selectProductionPlanManagementList(productionPlanManagement);
    }

    /**
     * 修改生产任务管理
     *
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionPlanManagement(ProductionPlanManagement productionPlanManagement) {
        if (Constants.BILL_STATUS_SUBMIT.equals(productionPlanManagement.getFormStatus())) {
            // 提交, 生成生产订单号
            long productOrder = bomMainService.getSequenceByBizCode(Constants.BIZ_PRODUCT_ORDER);
            AtomicLong productOrderSeq = new AtomicLong(productOrder);
            Map<String, Long> productOrderMap = new HashMap<>();
            productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(productionPlanManagement.getId());
            insertProductionPlanProcessDetail(productionPlanManagement, productOrderMap, productOrderSeq);
            productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(productionPlanManagement.getId());
            insertProductionPlanMaterial(productionPlanManagement, productOrderMap, productOrderSeq);
            productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(productionPlanManagement.getId());
            insertProductionPlanPackagingRoute(productionPlanManagement, productOrderMap, productOrderSeq);
            productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(productionPlanManagement.getId());
            insertProductionPlanPackagingMaterial(productionPlanManagement, productOrderMap, productOrderSeq);
            bomMainService.updateSequenceByBizCode(Constants.BIZ_PRODUCT_ORDER, productOrderSeq.get());
        } else {
            // 保存
            insertProductionPlanManagement(productionPlanManagement);
        }
        productionPlanManagement.setModificationDate(DateUtils.getNowDate());
        productionPlanManagement.setModifier(productionPlanManagement.getModifier());
        return productionPlanManagementMapper.updateProductionPlanManagement(productionPlanManagement);

    }


    /**
     * 新增生产任务管理
     *
     * @param productionPlanManagement 生产任务管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionPlanManagement(ProductionPlanManagement productionPlanManagement) {
        // 新增生产任务管理
        AtomicLong productOrderSeq = null;
        Map<String, Long> productOrderMap = null;
        productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(productionPlanManagement.getId());
        insertProductionPlanProcessDetail(productionPlanManagement, productOrderMap, productOrderSeq);
        productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(productionPlanManagement.getId());
        insertProductionPlanMaterial(productionPlanManagement, productOrderMap, productOrderSeq);
        productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(productionPlanManagement.getId());
        insertProductionPlanPackagingRoute(productionPlanManagement, productOrderMap, productOrderSeq);
        productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(productionPlanManagement.getId());
        insertProductionPlanPackagingMaterial(productionPlanManagement, productOrderMap, productOrderSeq);
        return 1;
    }

    /**
     * 导出数据
     *
     * @param ids
     * @param layoutStyle
     * @return
     */
    @Override
    public Workbook generateExportWorkbook(Long[] ids, String layoutStyle) {
        if ("胶料用量汇总单".equals(layoutStyle)) {
            return generateExportWorkbookPlastic(ids, layoutStyle);
        } else if ("生产任务生产单-后工序".equals(layoutStyle)) {
            return generateExportWorkbookTaskPackage(ids, layoutStyle);
        } else if ("生产任务生产单-前工序".equals(layoutStyle)) {
            return generateExportWorkbookTaskOther(ids, layoutStyle);
        } else {
            throw new ServiceException("未识别的导出类型: " + layoutStyle);
        }
    }


    /**
     * 导出数据(生产任务生产单-后工序)
     *
     * @param ids
     * @param layoutStyle
     * @return
     */
    private Workbook generateExportWorkbookTaskPackage(Long[] ids, String layoutStyle) {
        Tuple3<Map, List, List> tuple3 = getGroupedProcessDetailList(ids, true);

        Map<String, List<ProductionPlanProcessDetail>> groupedByProcessDetailList = tuple3.getT1();
        List<ProductionPlanMaterial> planMaterialList = tuple3.getT2();
        List<ProductionPlanPackagingMaterial> productionPlanPackagingMaterialList = tuple3.getT3();


        Map<String, WorksheetParams> worksheetParamsMap = new HashMap<>();
        for (Map.Entry<String, List<ProductionPlanProcessDetail>> dataSet : groupedByProcessDetailList.entrySet()) {

            // 分组工序明细
            Map<String, List<ProductionPlanProcessDetail>> groupedProductDetailList = dataSet.getValue().stream()
                    .collect(Collectors.groupingBy(detail -> detail.getProductNo().substring(0, detail.getProductNo().length() - 4)));

            for (Map.Entry<String, List<ProductionPlanProcessDetail>> entrySet : groupedProductDetailList.entrySet()) {
                Map<String, String> staticSource = new HashMap<>();
                staticSource.put("productionWorkCenter", dataSet.getKey());
                staticSource.put("printDateTime", DateUtils.getDateTime());
                List<ProductionPlanProcessDetail> detailList = entrySet.getValue();
                List<Map<String, String>> dataList = new ArrayList<>();
                // 每盒用量
                String packagingPerBoxUsage = "";
                // 色号与生产枝数
                Set<String> colorAndQuantitySet = new HashSet<>();
                // 备注
                String remark = "";
                String salesNumber = "";
                String standardOrder = "";
                String productNo = "";
                List<ProductionPlanMaterial> filterMaterialList = new ArrayList<>();
                for (ProductionPlanProcessDetail detail : detailList) {
                    Map<String, String> rowMap = new HashMap<>();
                    salesNumber = detail.getSalesNumber();
                    standardOrder = detail.getStandardOrder();
                    productNo = detail.getProductNo();
                    rowMap.put("standardOrder", detail.getStandardOrder());
                    rowMap.put("productionOrderNo", detail.getProductionOrderNo());
                    rowMap.put("materialCode", detail.getMaterialCode());
                    rowMap.put("materialDescription", detail.getMaterialDescription());
                    rowMap.put("toolingNumber", detail.getToolingNumber());
                    rowMap.put("processName", detail.getProcessName());
                    rowMap.put("productionNumber", StringUtils.cvtStr(detail.getProductionNumber()));
                    rowMap.put("productionUnit", detail.getProductionUnit());
                    rowMap.put("productionPcNumber", StringUtils.cvtStr(detail.getProductionPcNumber()));
                    rowMap.put("orderProductionRequirement", StringUtils.cvtStr(detail.getOrderProductionRequirement()));
                    rowMap.put("lowerDepartment", detail.getLowerDepartment());
                    rowMap.put("factoryNo", detail.getProductNo());
                    rowMap.put("color", detail.getColor());
                    String factoryColor = "";
                    if (null != detail.getProductNo() && detail.getProductNo().length() > 4) {
                        factoryColor = detail.getProductNo().substring(detail.getProductNo().length() - 4);
                    }
                    rowMap.put("factoryColor", factoryColor);
                    colorAndQuantitySet.add(factoryColor + "色" + rowMap.get("productionPcNumber") + "PC");

                    BomOperationRoute operationRoute = bomOperationRouteMapper.selectBomOperationRouteById(detail.getBomProcessId());
                    cvtPerQuantity(rowMap, detail, operationRoute);
                    if (null != operationRoute) {
                        packagingPerBoxUsage = StringUtils.cvtStr(operationRoute.getPackagingPerBoxUsage());
                        remark = operationRoute.getRemark();
                    }
                    dataList.add(rowMap);
                    // 过滤符合条件的物料
                    for (ProductionPlanMaterial planMaterial : planMaterialList) {
                        if (detail.getProductionPlanId().equals(planMaterial.getProductionPlanId())) {
                            if (detail.getMaterialCode().equals(planMaterial.getParentMaterialCode())) {
                                if (filterMaterialList.indexOf(planMaterial) == -1) {
                                    filterMaterialList.add(planMaterial);
                                }
                            }
                        }
                    }
                    for (ProductionPlanPackagingMaterial productionPlanPackagingMaterial : productionPlanPackagingMaterialList) {
                        if (detail.getProductionPlanId().equals(productionPlanPackagingMaterial.getProductionPlanId())) {
                            if (detail.getMaterialCode().equals(productionPlanPackagingMaterial.getParentMaterialCode())) {
                                ProductionPlanMaterial planMaterial = new ProductionPlanMaterial();
                                BeanUtils.copyProperties(productionPlanPackagingMaterial, planMaterial);
                                if (filterMaterialList.indexOf(planMaterial) == -1) {
                                    filterMaterialList.add(planMaterial);
                                }
                            }
                        }
                    }

                }
                List<ProductionPlanMaterial> groupMaterialList = new ArrayList<>();
                for (ProductionPlanMaterial planMaterial : filterMaterialList) {
                    Iterator<ProductionPlanMaterial> groups = groupMaterialList.iterator();
                    boolean flag = false;
                    while (groups.hasNext()) {
                        ProductionPlanMaterial groupMaterial = groups.next();
                        if (groupMaterial.getMaterialCode().equals(planMaterial.getMaterialCode())) {
                            groupMaterial.setProductionNumber(DecimalUtil.null2Zero(groupMaterial.getProductionNumber()).add(DecimalUtil.null2Zero(planMaterial.getProductionNumber())));
                            groupMaterial.setOrderRequirement(DecimalUtil.null2Zero(groupMaterial.getOrderRequirement()).add(DecimalUtil.null2Zero(planMaterial.getOrderRequirement())));
                            flag = true;
                            break;
                        }
                    }
                    if (!flag) {
                        ProductionPlanMaterial gPlanMaterial = new ProductionPlanMaterial();
                        BeanUtils.copyProperties(planMaterial, gPlanMaterial);
                        groupMaterialList.add(planMaterial);
                    }
                }
                SalesAndPackaging salesAndPackaging = salesAndPackagingMapper.selectSalesAndPackagingBySalesNumber(salesNumber);
                if (null != salesAndPackaging) {
                    staticSource.put("boxesPerInnerBox", StringUtils.cvtStr(salesAndPackaging.getBoxesPerInnerBox()));
                    staticSource.put("sequenceNumber", salesAndPackaging.getSizeBookNumber());
                    staticSource.put("factoryNo", salesAndPackaging.getProductNumber());
                    BomMain bomMain = bomMainMapper.selectBomInfoByCodeNoDetail(productNo);
                    if (null != bomMain) {
                        staticSource.put("factoryName", bomMain.getMaterialName());
                    }
                }
                staticSource.put("standardOrder", standardOrder);
                String colorAndQuantity = StringUtils.join(colorAndQuantitySet, "/");
                staticSource.put("colorAndQuantity", colorAndQuantity.replaceAll("/$", ""));
                List<DynamicSource> dynamicSource = new ArrayList<>();
                dynamicSource.addAll(DynamicSource.createList("p", dataList));
                List<Map<String, String>> bomDetailDataList = new ArrayList<>();
                for (ProductionPlanMaterial planMaterial : groupMaterialList) {
                    if(dataSet.getKey().equals(planMaterial.getWorkCenter())) {
                        Map<String, String> rowMap = new HashMap<>();
                        rowMap.put("materialCode", planMaterial.getMaterialCode());
                        rowMap.put("materialDescription", planMaterial.getMaterialDescription());
                        rowMap.put("basicUnit", planMaterial.getBasicUnit());
                        rowMap.put("productionUnit", planMaterial.getProductionUnit());
                        rowMap.put("packagingPerBoxUsage", packagingPerBoxUsage);
                        rowMap.put("remark", remark);
                        rowMap.put("productionNumber", StringUtils.cvtStr(DecimalUtil.null2Zero(planMaterial.getProductionNumber()).setScale(2, RoundingMode.UP)));
                        rowMap.put("orderProductionRequirement", StringUtils.cvtStr(DecimalUtil.null2Zero(planMaterial.getOrderRequirement()).setScale(2, RoundingMode.UP)));
                        bomDetailDataList.add(rowMap);
                    }
                }
                if (bomDetailDataList.size() > 0) {
                    dynamicSource.addAll(DynamicSource.createList("m", bomDetailDataList));
                }
                WorksheetParams worksheetParams = new WorksheetParams();
                worksheetParams.setStaticSource(staticSource);
                worksheetParams.setLayoutStyle(layoutStyle);
                worksheetParams.setDynamicSourceList(dynamicSource);
                worksheetParams.setNewSheetName(dataSet.getKey() + "-" + entrySet.getKey());
                worksheetParams.setSheetName(dataSet.getKey());
                worksheetParamsMap.put(dataSet.getKey() + "-" + entrySet.getKey(), worksheetParams);
            }


        }

        Workbook workbook = getWorkbook(layoutStyle, worksheetParamsMap);

        return workbook;
    }


    /**
     * 导出数据(生产任务生产单-前工序)
     *
     * @param ids
     * @param layoutStyle
     * @return
     */
    private Workbook generateExportWorkbookTaskOther(Long[] ids, String layoutStyle) {

        Tuple3<Map, List, List> tuple3 = getGroupedProcessDetailList(ids, false);
        Map<String, List<ProductionPlanProcessDetail>> groupedByProcessDetailList = tuple3.getT1();
        List<ProductionPlanMaterial> planMaterialList = tuple3.getT2();


        Map<String, WorksheetParams> worksheetParamsMap = new HashMap<>();
        for (Map.Entry<String, List<ProductionPlanProcessDetail>> dataSet : groupedByProcessDetailList.entrySet()) {

            // 分组工序明细
            Map<String, List<ProductionPlanProcessDetail>> groupedProductDetailList = dataSet.getValue().stream()
                    .collect(Collectors.groupingBy(detail -> detail.getBranchFactory()));

            for (Map.Entry<String, List<ProductionPlanProcessDetail>> entrySet : groupedProductDetailList.entrySet()) {
                Map<String, String> staticSource = new HashMap<>();
                staticSource.put("productionWorkCenter", entrySet.getKey());
                staticSource.put("printDateTime", DateUtils.getDateTime());
                List<ProductionPlanProcessDetail> detailList = entrySet.getValue();
                List<Map<String, String>> dataList = new ArrayList<>();
                List<ProductionPlanMaterial> filterMaterialList = new ArrayList<>();
                for (ProductionPlanProcessDetail detail : detailList) {
                    Map<String, String> rowMap = new HashMap<>();
                    rowMap.put("standardOrder", detail.getStandardOrder());
                    rowMap.put("productionOrderNo", detail.getProductionOrderNo());
                    rowMap.put("materialCode", detail.getMaterialCode());
                    rowMap.put("materialDescription", detail.getMaterialDescription());
                    rowMap.put("toolingNumber", detail.getToolingNumber());
                    rowMap.put("processName", detail.getProcessName());
                    rowMap.put("productionNumber", StringUtils.cvtStr(detail.getProductionNumber()));
                    rowMap.put("productionUnit", detail.getProductionUnit());
                    rowMap.put("productionPcNumber", StringUtils.cvtStr(detail.getProductionPcNumber()));
                    rowMap.put("orderProductionRequirement", StringUtils.cvtStr(detail.getOrderProductionRequirement()));
                    rowMap.put("lowerDepartment", detail.getLowerDepartment());
                    rowMap.put("factoryNo", detail.getProductNo());
                    rowMap.put("color", detail.getColor());
                    String factoryColor = "";
                    if (null != detail.getMaterialCode() && detail.getMaterialCode().length() > 4) {
                        rowMap.put("factoryColor", detail.getMaterialCode().substring(detail.getMaterialCode().length() - 4));
                    }
                    rowMap.put("factoryColor", factoryColor);
                    rowMap.put("deliveryDateNumber", detail.getDeliveryDateNumber());
                    BomOperationRoute operationRoute = bomOperationRouteMapper.selectBomOperationRouteById(detail.getBomProcessId());
                    cvtPerQuantity(rowMap, detail, operationRoute);

                    dataList.add(rowMap);
                    // 过滤匹配的物料
                    for (ProductionPlanMaterial planMaterial : planMaterialList) {
                        if (detail.getProductionPlanId().equals(planMaterial.getProductionPlanId())) {
                            if (detail.getMaterialCode().equals(planMaterial.getParentMaterialCode())) {
                                if (filterMaterialList.indexOf(planMaterial) == -1) {
                                    filterMaterialList.add(planMaterial);
                                }
                            }
                        }
                    }

                }

                List<DynamicSource> dynamicSource = new ArrayList<>();
                dynamicSource.addAll(DynamicSource.createList("p", dataList));

                List<ProductionPlanMaterial> groupMaterialList = new ArrayList<>();
                for (ProductionPlanMaterial planMaterial : filterMaterialList) {
                    Iterator<ProductionPlanMaterial> groups = groupMaterialList.iterator();
                    boolean flag = false;
                    while (groups.hasNext()) {
                        ProductionPlanMaterial groupMaterial = groups.next();
                        if (groupMaterial.getMaterialCode().equals(planMaterial.getMaterialCode())) {
                            groupMaterial.setProductionNumber(DecimalUtil.null2Zero(groupMaterial.getProductionNumber()).add(DecimalUtil.null2Zero(planMaterial.getProductionNumber())));
                            groupMaterial.setOrderRequirement(DecimalUtil.null2Zero(groupMaterial.getOrderRequirement()).add(DecimalUtil.null2Zero(planMaterial.getOrderRequirement())));
                            flag = true;
                            break;
                        }
                    }
                    if (!flag) {
                        ProductionPlanMaterial gPlanMaterial = new ProductionPlanMaterial();
                        BeanUtils.copyProperties(planMaterial, gPlanMaterial);
                        groupMaterialList.add(gPlanMaterial);
                    }
                }

                List<Map<String, String>> bomDetailDataList = new ArrayList<>();
                for (ProductionPlanMaterial planMaterial : groupMaterialList) {
                    if(dataSet.getKey().equals(planMaterial.getWorkCenter())) {
                        Map<String, String> rowMap = new HashMap<>();
                        rowMap.put("materialCode", planMaterial.getMaterialCode());
                        rowMap.put("materialDescription", planMaterial.getMaterialDescription());
                        rowMap.put("basicUnit", planMaterial.getBasicUnit());
                        rowMap.put("productionUnit", planMaterial.getProductionUnit());
                        rowMap.put("productionNumber", StringUtils.cvtStr(DecimalUtil.null2Zero(planMaterial.getProductionNumber()).setScale(2, RoundingMode.UP)));
                        rowMap.put("orderProductionRequirement", StringUtils.cvtStr(DecimalUtil.null2Zero(planMaterial.getOrderRequirement()).setScale(2, RoundingMode.UP)));
                        bomDetailDataList.add(rowMap);
                    }
                }
                if (bomDetailDataList.size() > 0) {
                    dynamicSource.addAll(DynamicSource.createList("m", bomDetailDataList));
                }
                WorksheetParams worksheetParams = new WorksheetParams();
                worksheetParams.setStaticSource(staticSource);
                worksheetParams.setLayoutStyle(layoutStyle);
                worksheetParams.setDynamicSourceList(dynamicSource);
                String newSheet = entrySet.getKey() + "-" + dataSet.getKey();
                worksheetParams.setNewSheetName(newSheet);
                worksheetParams.setSheetName(dataSet.getKey());
                worksheetParamsMap.put(newSheet, worksheetParams);
            }


        }

        Workbook workbook = getWorkbook(layoutStyle, worksheetParamsMap);

        return workbook;
    }

    private static Workbook getWorkbook(String layoutStyle, Map<String, WorksheetParams> worksheetParamsMap) {
        Workbook workbook = null;
        InputStream ins = null;
        try {
            ins = TemplateConvert.class.getResourceAsStream("/excel/" + layoutStyle + ".xlsx");
            workbook = TemplateConvert.buildByTemplate4ProductionTask(ins, worksheetParamsMap, layoutStyle);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        } finally {
            IOUtils.closeQuietly(ins);
        }
        return workbook;
    }


    private Tuple3<Map, List, List> getGroupedProcessDetailList(Long[] ids, boolean isPackage) {
        List<ProductionPlanProcessDetail> processDetailList = new ArrayList<>();
        List<ProductionPlanPackagingRoute> planPackagingRouteList = new ArrayList<>();
        List<ProductionPlanMaterial> planMaterialList = new ArrayList<>();
        List<ProductionPlanPackagingMaterial> productionPlanPackagingMaterialList = new ArrayList<>();
        List<String> exceptPartment = Arrays.asList("效果部", "组装部", "包装部");
        for (Long id : ids) {
            ProductionPlanManagement productionPlanManagement = selectProductionPlanManagementById(id);
            if (null == productionPlanManagement) {
                throw new ServiceException("没有找到生产任务管理对象!");
            }
            List<ProductionPlanProcessDetail> productionPlanProcessDetailList = productionPlanManagement.getProductionPlanProcessDetailList();
            if (null == productionPlanProcessDetailList || productionPlanProcessDetailList.size() < 1) {
                throw new ServiceException("没有找到生产任务的工序明细!");
            }
            if (null == productionPlanManagement.getProductNo() || productionPlanManagement.getProductNo().length() < 4) {
                throw new ServiceException("产品货号不正确! 标准订单: " + productionPlanManagement.getStandardOrder());
            }
            if (null != productionPlanManagement.getProductionPlanMaterialList()) {
                planMaterialList.addAll(productionPlanManagement.getProductionPlanMaterialList());
            }
            if (null != productionPlanManagement.getProductionPlanPackagingMaterialList()) {
                productionPlanPackagingMaterialList.addAll(productionPlanManagement.getProductionPlanPackagingMaterialList());
            }

            for (ProductionPlanProcessDetail detail : productionPlanProcessDetailList) {
                if (isPackage) {
                    // 只取包装的明细
                    if (exceptPartment.indexOf(detail.getProductionWorkCenter()) != -1) {
                        detail.setStandardOrder(productionPlanManagement.getStandardOrder());
                        detail.setProductNo(productionPlanManagement.getProductNo());
                        detail.setSalesNumber(productionPlanManagement.getSalesNumber());
                        processDetailList.add(detail);
                    }

                } else {
                    if (exceptPartment.indexOf(detail.getProductionWorkCenter()) < 0) {
                        detail.setStandardOrder(productionPlanManagement.getStandardOrder());
                        detail.setProductNo(productionPlanManagement.getProductNo());
                        detail.setSalesNumber(productionPlanManagement.getSalesNumber());
                        processDetailList.add(detail);
                    }
                }
            }

            if (isPackage) {
                // 包装工序
                List<ProductionPlanPackagingRoute> packagingRouteList = productionPlanManagement.getProductionPlanPackagingRouteList();
                if (null != packagingRouteList && packagingRouteList.size() > 0) {
                    for (ProductionPlanPackagingRoute packagingRoute : packagingRouteList) {
                        packagingRoute.setSalesNumber(productionPlanManagement.getSalesNumber());
                        packagingRoute.setProductNo(productionPlanManagement.getProductNo());
                        packagingRoute.setStandardOrder(productionPlanManagement.getStandardOrder());
                        planPackagingRouteList.add(packagingRoute);
                    }
                }
            }
        }

        // 分组工序明细
        Map<String, List<ProductionPlanProcessDetail>> groupedByProcessDetailList = processDetailList.stream()
                .collect(Collectors.groupingBy(detail -> detail.getProductionWorkCenter()));
        if (isPackage) {
            // 分组包装工序明细(合并一起处理)
            Map<String, List<ProductionPlanPackagingRoute>> groupedByPackagingRouteList = planPackagingRouteList.stream()
                    .collect(Collectors.groupingBy(detail -> detail.getProductionWorkCenter()));
            for (Map.Entry<String, List<ProductionPlanPackagingRoute>> entrySet : groupedByPackagingRouteList.entrySet()) {
                List<ProductionPlanProcessDetail> processDetails = new ArrayList<>();
                for (ProductionPlanPackagingRoute route : entrySet.getValue()) {
                    ProductionPlanProcessDetail detail = new ProductionPlanProcessDetail();
                    BeanUtils.copyProperties(route, detail);
                    detail.setProcessName(route.getBomRouteName());
                    detail.setProductionUnit(route.getBasicUnit());
                    detail.setBomProcessId(route.getBomRouteId());
                    processDetails.add(detail);
                }
                groupedByProcessDetailList.put(entrySet.getKey(), processDetails);
            }
        }

        Tuple3 tuple3 = Tuples.of(groupedByProcessDetailList, planMaterialList, productionPlanPackagingMaterialList);

        return tuple3;
    }

    private void cvtPerQuantity(Map<String, String> rowMap, ProductionPlanProcessDetail detail, BomOperationRoute operationRoute) {
        if (null != operationRoute) {
            if ("丝印部".equals(detail.getProductionWorkCenter()) || "彩印部".equals(detail.getProductionWorkCenter())) {
                Long perPieceCount = operationRoute.getSilkScreenPerSquareInch() == null ? operationRoute.getSilkScreenPerPieceCount() : operationRoute.getSilkScreenPerSquareInch();
                rowMap.put("perPieceCount", StringUtils.cvtStr(perPieceCount));
            } else if ("定型部".equals(detail.getProductionWorkCenter())) {
                rowMap.put("shapingPerOrderTime", StringUtils.cvtStr(operationRoute.getShapingPerOrderTime()));
                rowMap.put("shapingPerHolePieceCount", StringUtils.cvtStr(operationRoute.getShapingPerHolePieceCount()));
                rowMap.put("shapingPerShapingPieceCount", StringUtils.cvtStr(operationRoute.getShapingPerShapingPieceCount()));
            } else if ("射骨部".equals(detail.getProductionWorkCenter())) {
                rowMap.put("boneGrossWeight", StringUtils.cvtStr(operationRoute.getBoneGrossWeight()));
                rowMap.put("boneNetWeight", StringUtils.cvtStr(operationRoute.getBoneNetWeight()));
                rowMap.put("bonePerOutputCount", StringUtils.cvtStr(operationRoute.getBonePerOutputCount()));
                rowMap.put("boneNetPlastic", StringUtils.cvtStr(operationRoute.getBoneNetPlastic()));
            } else if ("水口部".equals(detail.getProductionWorkCenter())) {
                rowMap.put("waterOutGrossWeight", StringUtils.cvtStr(operationRoute.getWaterOutGrossWeight()));
                rowMap.put("waterOutNetWeight", StringUtils.cvtStr(operationRoute.getWaterOutNetWeight()));
                rowMap.put("bonePerOutputCount", StringUtils.cvtStr(operationRoute.getBonePerOutputCount()));
                rowMap.put("boneNetPlastic", StringUtils.cvtStr(operationRoute.getBoneNetPlastic()));
            } else if ("冲床部".equals(detail.getProductionWorkCenter())) {
                rowMap.put("punchDiePiecesPerBatch", StringUtils.cvtStr(operationRoute.getPunchDiePiecesPerBatch()));
                rowMap.put("punchingPerMeterPieceCount", StringUtils.cvtStr(operationRoute.getPunchingPerMeterPieceCount()));
                rowMap.put("punchingPerCutTime", StringUtils.cvtStr(operationRoute.getPunchingPerCutTime()));
                rowMap.put("punchDieBladeCount", StringUtils.cvtStr(operationRoute.getPunchDieBladeCount()));
                if (null != operationRoute.getPunchingPerMeterPieceCount()) {
                    BigDecimal clothQuantity = BigDecimal.ONE.divide(DecimalUtil.null2One(new BigDecimal(operationRoute.getPunchingPerMeterPieceCount())), 4, RoundingMode.HALF_UP).multiply(new BigDecimal(144)).multiply(DecimalUtil.null2Zero(detail.getProductionNumber()));
                    rowMap.put("clothQuantity", StringUtils.cvtStr(clothQuantity.setScale(2, RoundingMode.UP)));
                } else {
                    rowMap.put("clothQuantity", "");
                }

            } else if ("啤机部".equals(detail.getProductionWorkCenter())) {
                rowMap.put("blowoutGrossWeight", StringUtils.cvtStr(operationRoute.getBlowoutGrossWeight()));
                rowMap.put("blowoutNetWeight", StringUtils.cvtStr(operationRoute.getBlowoutNetWeight()));
                rowMap.put("blowoutPerOutputCount", StringUtils.cvtStr(operationRoute.getBlowoutPerOutputCount()));
                rowMap.put("blowoutNetPlastic", StringUtils.cvtStr(operationRoute.getBlowoutNetPlastic()));
            }
        }
    }

    /**
     * 导出数据(胶料用量汇总单)
     *
     * @param ids
     * @param layoutStyle
     * @return
     */
    public Workbook generateExportWorkbookPlastic(Long[] ids, String layoutStyle) {

        String fileName = layoutStyle;
        Map<String, WorksheetParams> worksheetParamsMap = new HashMap<>();
        List<ProductionPlanProcessDetail> resultDataList = new ArrayList<>();
        for (Long id : ids) {
            ProductionPlanManagement productionPlanManagement = selectProductionPlanManagementById(id);
            if (null == productionPlanManagement) {
                throw new ServiceException("没有找到生产任务管理对象!");
            }
            List<ProductionPlanProcessDetail> productionPlanProcessDetailList = productionPlanManagement.getProductionPlanProcessDetailList();
            if (null == productionPlanProcessDetailList || productionPlanProcessDetailList.size() < 1) {
                throw new ServiceException("没有找到生产任务的工序明细!");
            }
            for (ProductionPlanProcessDetail detail : productionPlanProcessDetailList) {
                detail.setStandardOrder(productionPlanManagement.getStandardOrder());
                resultDataList.add(detail);
            }
        }

        Map<String, List<ProductionPlanProcessDetail>> groupedBySupplierCode = resultDataList.stream()
                .collect(Collectors.groupingBy(detail -> detail.getBranchFactory() + "-" + detail.getProductionWorkCenter()));
        for (Map.Entry<String, List<ProductionPlanProcessDetail>> entrySet : groupedBySupplierCode.entrySet()) {
            String groupKey = entrySet.getKey();
            List<ProductionPlanProcessDetail> processDetailList = entrySet.getValue();
            Map<String, String> staticSource = new HashMap<>();
            List<Map<String, String>> dataList = new ArrayList<>();

            String standardOrder = "";
            String workCenter = "";
            for (ProductionPlanProcessDetail detail : processDetailList) {
                Map<String, String> rowMap = new HashMap<>();
                standardOrder += detail.getStandardOrder() + ",";
                workCenter = detail.getProductionWorkCenter();
                rowMap.put("standardOrder", detail.getStandardOrder());
                rowMap.put("productionOrderNo", detail.getProductionOrderNo());
                rowMap.put("processName", detail.getProcessName());
                rowMap.put("toolingNumber", detail.getToolingNumber());
                rowMap.put("materialCode", detail.getMaterialCode());
                rowMap.put("materialDescription", detail.getMaterialDescription());
                rowMap.put("color", detail.getColor());
                rowMap.put("productionWorkCenter", detail.getProductionWorkCenter());
                String matchingDateRange = "-";
                if (null != detail.getMatchingDate()) {
                    matchingDateRange = DateUtils.parseDateToStr("yyyy年MM月dd日", detail.getMatchingDate()) + "-";
                }
                if (null != detail.getLatestMatchingDate()) {
                    matchingDateRange += DateUtils.parseDateToStr("yyyy年MM月dd日", detail.getLatestMatchingDate());
                }
                rowMap.put("matchingDateRange", matchingDateRange);
                rowMap.put("productionNumber", StringUtils.cvtStr(detail.getProductionPcNumber()));
                rowMap.put("productionUnit", detail.getProductionUnit());
                BomOperationRoute operationRoute = bomOperationRouteMapper.selectBomOperationRouteById(detail.getBomProcessId());
                if (null != operationRoute) {
                    BigDecimal plasticWeight = getPlasticWeight(detail.getProductionWorkCenter(), operationRoute, detail.getProductionUnit(), detail.getProductionPcNumber());
                    rowMap.put("plasticWeight", StringUtils.cvtStr(plasticWeight));
                }
                rowMap.put("orderRequirement", StringUtils.cvtStr(detail.getOrderProductionRequirement()));
                dataList.add(rowMap);
            }

            staticSource.put("standardOrder", standardOrder.replaceAll(",$", ""));
            staticSource.put("productionWorkCenter", workCenter);
            staticSource.put("year", DateUtils.getYear());

            WorksheetParams worksheetParams = new WorksheetParams();
            worksheetParams.setStaticSource(staticSource);
            worksheetParams.setLayoutStyle(layoutStyle);
            List<DynamicSource> dynamicSource = DynamicSource.createList("p", dataList);
            worksheetParams.setDynamicSourceList(dynamicSource);
            worksheetParams.setNewSheetName(groupKey);
            worksheetParamsMap.put(groupKey, worksheetParams);

        }

        Workbook workbook = null;
        InputStream ins = null;
        try {
            ins = TemplateConvert.class.getResourceAsStream("/excel/" + fileName + ".xlsx");
            workbook = TemplateConvert.buildByTemplateMulti(ins, worksheetParamsMap, layoutStyle);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        } finally {
            IOUtils.closeQuietly(ins);
        }


        return workbook;
    }

    private BigDecimal getPlasticWeight(String workCenter, BomOperationRoute operationRoute, String unit, BigDecimal productionNumber) {
        BigDecimal plasticWeight = BigDecimal.ZERO;
        BigDecimal outQuantity = BigDecimal.ZERO;
        BigDecimal cleanPlastic = BigDecimal.ZERO;
        boolean existWorkCenter = true;
        if ("啤机部".equals(workCenter)) {
            outQuantity = operationRoute.getBlowoutPerOutputCount();
            cleanPlastic = operationRoute.getBlowoutNetPlastic();

        } else if ("射骨部".equals(workCenter)) {
            outQuantity = operationRoute.getBonePerOutputCount();
            cleanPlastic = operationRoute.getBoneNetWeight();
        } else {
            existWorkCenter = false;
        }
        if (existWorkCenter) {
            if ("打".equals(unit)) {
                // 塑胶重量=净塑胶/1000/出数*12（打）*生产数
                plasticWeight = cleanPlastic.divide(new BigDecimal(1000), 4, RoundingMode.HALF_UP)
                        .divide(outQuantity, 4, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal(12)).multiply(productionNumber).setScale(2, RoundingMode.UP);
            } else if ("GKG".equals(unit)) {
                // 塑胶重量=净塑胶/1000/出数*PC数（生产数）
                plasticWeight = cleanPlastic.divide(new BigDecimal(1000), 4, RoundingMode.HALF_UP)
                        .divide(outQuantity, 4, RoundingMode.HALF_UP).multiply(productionNumber).setScale(2, RoundingMode.UP);
            } else if ("啰".equals(unit)) {
                // 塑胶重量=净塑胶/1000/出数*PC数（生产数）
                plasticWeight = cleanPlastic.divide(new BigDecimal(1000), 4, RoundingMode.HALF_UP)
                        .divide(outQuantity, 4, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal(144)).multiply(productionNumber).setScale(2, RoundingMode.UP);
            }
        }
        return plasticWeight;
    }

    /**
     * 生产任务计划完成
     * @param productionPlanManagementParam 生产任务管理
     * @return
     */
    @Transactional
    @Override
    public int completeProductionPlanManagement(ProductionPlanManagement productionPlanManagementParam) {
        log.info("执行生产计划完成任务，id: " + productionPlanManagementParam.getId());
        String lockKey = Constants.LOCK_INIT_PRODUCTION_PLAN+productionPlanManagementParam.getId()+":"+productionPlanManagementParam.getSalesDetailId();
        boolean isLocked = false;
        try {
            isLocked = redissonLock.lock(lockKey, 30);
            if (!isLocked) {
                throw new ServiceException("操作正在进行中，请稍后再试。");
            }

            if (!Constants.BILL_STATUS_APPROVED.equals(productionPlanManagementParam.getFormStatus())) {
                throw new ServiceException("未审批通过, 不能执行此操作!");
            }
            SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(productionPlanManagementParam.getSalesDetailId());
            if (null == salesDetail) {
                throw new ServiceException("没有找到生产明细信息, id:" + productionPlanManagementParam.getSalesDetailId());
            }
            ProductionTaskDetail checkProductionTaskDetail = new ProductionTaskDetail();
            checkProductionTaskDetail.setProductionPlanId(productionPlanManagementParam.getId());
            List<ProductionTaskDetail> checkTaskDetailList = productionTaskDetailMapper.selectProductionTaskDetailList(checkProductionTaskDetail);
            if (null != checkTaskDetailList && checkTaskDetailList.size() > 0) {
                throw new ServiceException("生产任务已经生成, 不能执行此操作!");
            }

            // 重新获取明细的ID
            ProductionPlanManagement productionPlanManagement = selectProductionPlanManagementById(productionPlanManagementParam.getId());
            productionPlanManagement.setCreator(productionPlanManagementParam.getCreator());
            productionPlanManagement.setCreationDate(DateUtils.getNowDate());
            productionPlanManagement.setModifier(productionPlanManagementParam.getModifier());
            productionPlanManagement.setModificationDate(DateUtils.getNowDate());
            productionPlanManagement.setOrderStatus(productionPlanManagementParam.getOrderStatus());
            // 根据物料工序生成生产任务明细记录
            List<ProductionPlanProcessDetail> planProcessDetailList = productionPlanManagement.getProductionPlanProcessDetailList();
            productionTaskDetailMapper.deleteProductionTaskDetailByProductionPlanId(productionPlanManagement.getId());
            if (null != planProcessDetailList && planProcessDetailList.size() > 0) {
                for (ProductionPlanProcessDetail planDetail : planProcessDetailList) {
                    generateProductionTaskDetailByProcessRoute(productionPlanManagement, planDetail, salesDetail);
                }
            }
            // 根据包装工序生成生产任务明细记录
            List<ProductionPlanPackagingRoute> productionPlanPackagingRouteList = productionPlanManagement.getProductionPlanPackagingRouteList();
            if (null != productionPlanPackagingRouteList && productionPlanPackagingRouteList.size() > 0) {
                for (ProductionPlanPackagingRoute packagingRoute : productionPlanPackagingRouteList) {
                    generateProductionTaskDetailByPakcageRoute(productionPlanManagement, packagingRoute, salesDetail);
                }
            }

            // 根据生产物料清单和包装物料清单生成采购任务对象
            purchaseTaskMapper.deletePurchaseTaskByProductionPlanId(productionPlanManagement.getId());
            List<ProductionPlanMaterial> planMaterialList = productionPlanManagement.getProductionPlanMaterialList();
            Date curDate = new Date();
            if (null != planMaterialList && planMaterialList.size() > 0) {
                for (ProductionPlanMaterial planMaterial : planMaterialList) {
                    PurchaseTask purchaseTask = new PurchaseTask();
                    BeanUtils.copyProperties(productionPlanManagement, purchaseTask, "id");
                    BeanUtils.copyProperties(planMaterial, purchaseTask, "id");
                    purchaseTask.setProductionPlanId(productionPlanManagement.getId());
                    purchaseTask.setProductionMaterialId(planMaterial.getId());
                    purchaseTask.setSalesDetailId(planMaterial.getSalesDetailId());
                    purchaseTask.setProductionOrder(planMaterial.getProductionOrderNo());
                    purchaseTask.setMaterialCategory(planMaterial.getRawMaterialCategory());
                    purchaseTask.setParentMaterialCode(planMaterial.getParentMaterialCode());
                    purchaseTask.setProductNumber(productionPlanManagement.getProductNo());
                    purchaseTask.setProductionDemandQuantity(planMaterial.getProductionNumber());
                    purchaseTask.setOriginalDemandQuantity(planMaterial.getOrderRequirement());
                    purchaseTask.setOriginalUnit(planMaterial.getBasicUnit());
                    purchaseTask.setPurchaseUnit(planMaterial.getPurchaseUnit());
                    purchaseTask.setApplicationDate(curDate);
                    purchaseTask.setForeignTradeName(productionPlanManagement.getForeignTrade());
                    purchaseTask.setCustomerName(salesDetail.getCustomerName());
                    purchaseTask.setCustomerNumber(salesDetail.getCustomerNumber());
                    purchaseTask.setWarehouseName(productionPlanManagement.getBranchFactory());
                    purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_INIT);
                    purchaseTask.setCreator(productionPlanManagement.getModifier());
                    purchaseTask.setCreationTime(curDate);
                    purchaseTask.setModifier(productionPlanManagement.getModifier());
                    purchaseTask.setModificationTime(curDate);
                    purchaseTask.setInnerOrder(productionPlanManagement.getInnerOrder());
                    purchaseTaskMapper.insertPurchaseTask(purchaseTask);
                }
            }
            List<ProductionPlanPackagingMaterial> planPackageMaterialList = productionPlanManagement.getProductionPlanPackagingMaterialList();
            if (null != planPackageMaterialList && planPackageMaterialList.size() > 0) {
                for (ProductionPlanPackagingMaterial planPackageMaterial : planPackageMaterialList) {
                    PurchaseTask purchaseTask = new PurchaseTask();
                    BeanUtils.copyProperties(productionPlanManagement, purchaseTask, "id");
                    BeanUtils.copyProperties(planPackageMaterial, purchaseTask, "id");
                    purchaseTask.setProductionPlanId(productionPlanManagement.getId());
                    purchaseTask.setProductionMaterialId(planPackageMaterial.getId());
                    purchaseTask.setSalesDetailId(planPackageMaterial.getSalesDetailId());
                    purchaseTask.setMaterialCategory(planPackageMaterial.getMaterialCategory());
                    purchaseTask.setProductNumber(productionPlanManagement.getProductNo());
                    purchaseTask.setProductionDemandQuantity(planPackageMaterial.getOrderRequirement());
                    purchaseTask.setOriginalDemandQuantity(planPackageMaterial.getOrderRequirement());
                    purchaseTask.setOriginalUnit(planPackageMaterial.getBasicUnit());
                    purchaseTask.setPurchaseUnit(planPackageMaterial.getBasicUnit());
                    purchaseTask.setApplicationDate(curDate);
                    purchaseTask.setForeignTradeName(productionPlanManagement.getForeignTrade());
                    purchaseTask.setCustomerName(salesDetail.getCustomerName());
                    purchaseTask.setCustomerNumber(salesDetail.getCustomerNumber());
                    purchaseTask.setWarehouseName(productionPlanManagement.getBranchFactory());
                    purchaseTask.setTaskStatus(Constants.PURCHASE_TASK_INIT);
                    purchaseTask.setCreator(productionPlanManagement.getModifier());
                    purchaseTask.setCreationTime(curDate);
                    purchaseTask.setModifier(productionPlanManagement.getModifier());
                    purchaseTask.setModificationTime(curDate);
                    purchaseTask.setInnerOrder(productionPlanManagement.getInnerOrder());
                    purchaseTaskMapper.insertPurchaseTask(purchaseTask);
                }
            }
            return productionPlanManagementMapper.updateProductionPlanManagement(productionPlanManagement);

        }finally {
            // 确保释放锁（无论是否发生异常）
            if (isLocked) {
                redissonLock.unlock(lockKey);
            }
        }

    }


    private void generateProductionTaskDetailByPakcageRoute(ProductionPlanManagement productionPlanManagement, ProductionPlanPackagingRoute packagingRoute, SalesDetail salesDetail) {
        BomMain mainBom = bomMainService.selectBomMainByIdNoRoute(packagingRoute.getMaterialId());
        ProductionTaskDetail taskDetail = new ProductionTaskDetail();
        BeanUtils.copyProperties(packagingRoute, taskDetail, "id");
        taskDetail.setProductionPlanId(productionPlanManagement.getId());
        taskDetail.setTaskStatus(Constants.TASK_STATUS_INIT);
        taskDetail.setSalesNumber(productionPlanManagement.getSalesNumber());
        taskDetail.setFactory(packagingRoute.getBranchFactory());
        if (null != mainBom) {
            taskDetail.setSingleDoubleColor(mainBom.getDoubleColor());
            taskDetail.setMaterialImagePath(mainBom.getMaterialImagePath());
        }
        taskDetail.setIronFixedShipDate(productionPlanManagement.getFirmDate());
        taskDetail.setStandardOrder(productionPlanManagement.getStandardOrder());
        if(!StringUtils.isEmpty(productionPlanManagement.getProductNo())) {
            BomMain productBom = bomMainService.selectBomMainByCodeNoDetails(productionPlanManagement.getProductNo());
            if(null != productBom) {
                taskDetail.setColor(productBom.getProductColorNumber());
                taskDetail.setColorNumber(productBom.getProductColorNumber());
            }
        }
        taskDetail.setProductCode(productionPlanManagement.getProductNo());
        taskDetail.setProductionOrder(packagingRoute.getProductionOrderNo());
        taskDetail.setProductionPlanPackagingProcessId(packagingRoute.getId());
        taskDetail.setWorkCenter(packagingRoute.getProductionWorkCenter());
        taskDetail.setProductionQuantity(packagingRoute.getProductionNumber() == null ? BigDecimal.ZERO : packagingRoute.getProductionNumber());
        taskDetail.setProducedQuantity(BigDecimal.ZERO);
        taskDetail.setRemainingQuantity(taskDetail.getProductionQuantity());
        taskDetail.setProductionPcQuantity(packagingRoute.getProductionPcNumber() == null ? 0L : packagingRoute.getProductionPcNumber().longValue());
        taskDetail.setOriginalOrderQuantity(packagingRoute.getOrderRequirement().longValue());
        taskDetail.setOriginalPcOrderQuantity(taskDetail.getProductionPcQuantity());
        taskDetail.setUnit(packagingRoute.getProductionUnit());
        taskDetail.setCurrency(productionPlanManagement.getCurrency());
        taskDetail.setProductionOrderProgress("0%");
        taskDetail.setOverdueWarning("");
        taskDetail.setDeliveryScheduleNumber("");
        taskDetail.setRequisitionNumber("");
        taskDetail.setDeviceNumber("");
        taskDetail.setMachineType("");
        taskDetail.setDailyProduction("0");
        taskDetail.setSingleDoubleColor("单色");
        taskDetail.setBomRouteId(packagingRoute.getBomRouteId());
        taskDetail.setBomRouteCode(packagingRoute.getBomRouteCode());
        taskDetail.setBomRouteName(packagingRoute.getBomRouteName());
        taskDetail.setExcessQuantity(0);
        taskDetail.setPour(new BigDecimal(0));
        taskDetail.setNumberHands(new BigDecimal(0));
        taskDetail.setNextDepartment("");
        taskDetail.setPrintDate(new Date());
        taskDetail.setMaterialRequisitionStatus("");
        taskDetail.setSchedulingDate(new Date());
        taskDetail.setInspectionDate(salesDetail.getInspectionDate());
        taskDetail.setDestination("");
        taskDetail.setForeignFirmName(productionPlanManagement.getForeignTrade());
        taskDetail.setMarkName(productionPlanManagement.getMarking());
        taskDetail.setSubOrderNumber("");
        taskDetail.setAct("");
        taskDetail.setTemporaryTask("否");
        taskDetail.setDocumentStatus(Constants.BILL_STATUS_INIT);
        taskDetail.setOrderProductionRequirement(packagingRoute.getOrderRequirement());
        taskDetail.setInnerOrder(productionPlanManagement.getInnerOrder());
        getBomProcessPrice(taskDetail);
        taskDetail.setModificationDate(DateUtils.getNowDate());
        taskDetail.setCreationDate(DateUtils.getNowDate());
        productionTaskDetailMapper.insertProductionTaskDetail(taskDetail);
    }

    @Override
    public void generateProductionTaskDetailByProcessRoute(ProductionPlanManagement productionPlanManagement, ProductionPlanProcessDetail planDetail, SalesDetail salesDetail) {
        BomMain mainBom = bomMainService.selectBomMainByIdNoRoute(planDetail.getMaterialId());
        ProductionTaskDetail taskDetail = new ProductionTaskDetail();
        BeanUtils.copyProperties(planDetail, taskDetail, "id");
        taskDetail.setProductionPlanId(productionPlanManagement.getId());
        taskDetail.setTaskStatus(Constants.TASK_STATUS_INIT);
        taskDetail.setFactory(planDetail.getBranchFactory());
        taskDetail.setSalesNumber(productionPlanManagement.getSalesNumber());

        if (null != mainBom) {
            taskDetail.setSingleDoubleColor(mainBom.getDoubleColor());
            taskDetail.setMaterialImagePath(mainBom.getMaterialImagePath());
        }
        taskDetail.setExcessQuantity(0);
        taskDetail.setIronFixedShipDate(productionPlanManagement.getFirmDate());
        taskDetail.setStandardOrder(productionPlanManagement.getStandardOrder());
        taskDetail.setProductCode(productionPlanManagement.getProductNo());
        taskDetail.setProductionOrder(planDetail.getProductionOrderNo());
        taskDetail.setProductionPlanProcessId(planDetail.getId());
        taskDetail.setWorkCenter(planDetail.getProductionWorkCenter());
        taskDetail.setProductionQuantity(planDetail.getProductionNumber() == null ? BigDecimal.ZERO : planDetail.getProductionNumber());
        taskDetail.setProducedQuantity(BigDecimal.ZERO);
        taskDetail.setRemainingQuantity(taskDetail.getProductionQuantity());
        taskDetail.setProductionPcQuantity(planDetail.getProductionPcNumber() == null ? 0L : planDetail.getProductionPcNumber().longValue());
        taskDetail.setOriginalOrderQuantity(planDetail.getOrderProductionRequirement() == null ? 0L : planDetail.getOrderProductionRequirement().longValue());
        taskDetail.setOriginalPcOrderQuantity(taskDetail.getProductionPcQuantity());
        taskDetail.setUnit(planDetail.getProductionUnit());
        taskDetail.setCurrency(productionPlanManagement.getCurrency());
        taskDetail.setProductionOrderProgress("0%");
        taskDetail.setOverdueWarning("");
        taskDetail.setDeliveryScheduleNumber(planDetail.getDeliveryDateNumber());
        taskDetail.setRequisitionNumber("");
        taskDetail.setDeviceNumber("");
        taskDetail.setMachineType("");
        taskDetail.setDailyProduction(planDetail.getDayProductionQuantity() == null ? "0" : planDetail.getDayProductionQuantity().toString());
        taskDetail.setSingleDoubleColor("单色");
        taskDetail.setBomRouteId(planDetail.getBomProcessId());
        taskDetail.setBomRouteCode(planDetail.getProcessCode());
        taskDetail.setBomRouteName(planDetail.getProcessName());
        taskDetail.setPour(new BigDecimal(0));
        taskDetail.setNumberHands(new BigDecimal(0));
        taskDetail.setNextDepartment(planDetail.getLowerDepartment());
        taskDetail.setPrintDate(new Date());
        taskDetail.setTakeTime(planDetail.getTakeTime());
        taskDetail.setMatchingRequestDate(planDetail.getMatchingDate());
        taskDetail.setMatchingLatestDate(planDetail.getLatestMatchingDate());
        taskDetail.setColorNumber(planDetail.getColor());
        taskDetail.setMaterialRequisitionStatus("");
        taskDetail.setSchedulingDate(new Date());
        taskDetail.setInspectionDate(salesDetail.getInspectionDate());
        taskDetail.setDestination("");
        MoldManagement moldManagement = moldManagementMapper.selectMoldManagementByMoldCode(planDetail.getToolingNumber());
        if (null != moldManagement) {
            taskDetail.setFactoryOfMold(moldManagement.getFactoryOfMold());
            taskDetail.setMoldLocation(moldManagement.getMoldLocation());
            taskDetail.setMoldType(moldManagement.getMoldType());
        }
        taskDetail.setBlowoutPerOutputCount(planDetail.getBlowoutPerOutputCount());
        taskDetail.setBlowoutPerBlowTime(planDetail.getBlowoutPerBlowTime());
        taskDetail.setForeignFirmName(productionPlanManagement.getForeignTrade());
        taskDetail.setMarkName(productionPlanManagement.getMarking());
        taskDetail.setRouteProcessCode(planDetail.getProductionSequence());
        taskDetail.setSubOrderNumber("");
        taskDetail.setAct("");
        taskDetail.setTemporaryTask("否");
        taskDetail.setDocumentStatus(Constants.BILL_STATUS_INIT);
        taskDetail.setInnerOrder(productionPlanManagement.getInnerOrder());
        getBomProcessPrice(taskDetail);
        taskDetail.setModificationDate(DateUtils.getNowDate());
        taskDetail.setCreationDate(DateUtils.getNowDate());
        productionTaskDetailMapper.insertProductionTaskDetail(taskDetail);
    }

    @Override
    public void getBomProcessPrice(ProductionTaskDetail productionTaskDetail) {
        BomProcessPriceMaintenance bomProcessPriceMaintenance = new BomProcessPriceMaintenance();
        bomProcessPriceMaintenance.setFactory(productionTaskDetail.getFactory());
        bomProcessPriceMaintenance.setWorkCenter(productionTaskDetail.getWorkCenter());
        bomProcessPriceMaintenance.setProcessId(productionTaskDetail.getBomRouteId());
        BomProcessPriceMaintenance processPriceMaintenance = bomProcessPriceMaintenanceMapper.selectByBomRouteId(bomProcessPriceMaintenance);
        if(null == processPriceMaintenance) {
            throw new ServiceException("未找到工序单价，请检查！分厂："+ productionTaskDetail.getFactory() + "; 工作中心：" + bomProcessPriceMaintenance.getWorkCenter()
                    + "; 物料编码：" + productionTaskDetail.getMaterialCode() +  "; 工序：" + productionTaskDetail.getBomRouteName());
        }
        productionTaskDetail.setUnitPrice(processPriceMaintenance.getUnitPrice());
    }

    /**
     * 更新表单状态
     *
     * @param productionPlanManagement 生产任务管理
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ProductionPlanManagement productionPlanManagement, String opt) {
        ProductionPlanManagement updateProductionPlanManagement = new ProductionPlanManagement();
        updateProductionPlanManagement.setId(productionPlanManagement.getId());
        updateProductionPlanManagement.setFormStatus(productionPlanManagement.getFormStatus());
        updateProductionPlanManagement.setUpdateBy(productionPlanManagement.getUpdateBy());
        updateProductionPlanManagement.setUpdateTime(productionPlanManagement.getUpdateTime());
        updateProductionPlanManagement.setApprover(productionPlanManagement.getApprover());
        updateProductionPlanManagement.setApprovalDate(productionPlanManagement.getApprovalDate());
        updateProductionPlanManagement.setOrderStatus(productionPlanManagement.getOrderStatus());
        return productionPlanManagementMapper.updateProductionPlanManagement(productionPlanManagement);
    }


    /**
     * 审批
     *
     * @param productionPlanManagement
     * @param opt
     * @return
     */
    @Override
    public int approve(ProductionPlanManagement productionPlanManagement, String opt) {
        if ("Y".equalsIgnoreCase(opt)) {
            productionPlanManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
        } else {
            productionPlanManagement.setFormStatus(Constants.BILL_STATUS_REJECTED);
        }
        return updateFormStatus(productionPlanManagement, opt);
    }


    /**
     * 批量删除生产任务管理
     *
     * @param ids 需要删除的生产任务管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionPlanManagementByIds(Long[] ids) {
        productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanIds(ids);
        return productionPlanManagementMapper.deleteProductionPlanManagementByIds(ids);
    }

    /**
     * 重置生产任务管理（包含采购任务、采购任务下单、生产报工明细数据）
     * @param ids
     * @param username
     * @return
     */
    @Transactional
    @Override
    public int resetAllProductionPlanManagementByIds(Long[] ids, String username) {
        int result = 0;
        for (Long id : ids) {
            log.warn("根据生产计划id:" + id + "， 重置全部生产任务开始！");
            PurchaseTaskOrder queryPurchaseTaskOrder = new PurchaseTaskOrder();
            queryPurchaseTaskOrder.setProductionPlanId(id);
            List<PurchaseTaskOrder> purchaseTaskOrderList = purchaseTaskOrderMapper.selectPurchaseTaskOrderList(queryPurchaseTaskOrder);
            for(PurchaseTaskOrder taskOrder : purchaseTaskOrderList) {
                result = purchaseOrdersMapper.deletePurchaseOrderDetailsByPurchaseTaskOrderId(taskOrder.getId());
                log.warn("重置采购订单明细, taskOrderId: " + taskOrder.getId() + ", result: " + result);
                result = purchaseOrdersMapper.deletePurchaseOrderByPurchaseTaskOrderId(taskOrder.getId());
                log.warn("重置采购订单主体, taskOrderId: " + taskOrder.getId() + ", result: " + result);
                result = purchaseTaskOrderMapper.deletePurchaseTaskOrderById(taskOrder.getId());
                log.warn("重置采购任务下单, taskOrderId: " + taskOrder.getId() + ", result: " + result);

            }

            result = purchaseTaskMapper.deletePurchaseTaskByProductionPlanId(id);
            log.warn("重置采购任务, productPlanId: " + id + ", result: " + result);

            ProductionTaskDetail queryTaskDetail = new ProductionTaskDetail();
            queryTaskDetail.setProductionPlanId(id);
            List<ProductionTaskDetail> taskDetailList = productionTaskDetailMapper.selectProductionTaskDetailList(queryTaskDetail);
            if(null != taskDetailList && taskDetailList.size() > 0) {
                Long[] productionTaskDetailIds = taskDetailList.stream().map(ProductionTaskDetail::getId).toArray(Long[]::new);
                result = productionReportworkMapper.deleteProductionReportworkDetailsByProductionTaskDetailIds(productionTaskDetailIds);
                log.warn("重置报工明细,  result: " + result);
                result = productionReportworkMapper.deleteProductionReportworkByProductionTaskDetailIds(productionTaskDetailIds);
                log.warn("重置报工主体信息,  result: " + result);
            }

//
//            ProductionPlanManagement planManagement = productionPlanManagementMapper.selectProductionPlanManagementById(id);
//            if (null != planManagement && planManagement.getProductionPlanProcessDetailList().size() > 0) {
//                for (ProductionPlanProcessDetail planProcessDetail : planManagement.getProductionPlanProcessDetailList()) {
//                    ProductionReportwork queryProductionReportwork = new ProductionReportwork();
//                    queryProductionReportwork.setProductionPlanProcessId(planProcessDetail.getId());
//                    List<ProductionReportwork> reportworksList = productionReportworkMapper.selectProductionReportworkList(queryProductionReportwork);
//                    if (null != reportworksList && reportworksList.size() > 0) {
//                        // 获取reportworksList的ID集合, 返回Long[]数组
//                        Long[] reportworkIds = reportworksList.stream().map(ProductionReportwork::getId).toArray(Long[]::new);
//                        result = productionReportworkMapper.deleteProductionReportworkDetailsByProductionReportworkIds(reportworkIds);
//                        log.warn("重置报工明细,  result: " + result);
//                        result = productionReportworkMapper.deleteProductionReportworkByIds(reportworkIds);
//                        log.warn("重置报工主体信息,  result: " + result);
//
//                    }
//                }
//            }

            int row = 0;
            row = productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(id);
            log.warn("重置生产计划工序明细信息: " + row);
            row = productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(id);
            log.warn("重置生产计划物料清单: " + row);
            row = productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(id);
            log.warn("重置生产计划包装工序: " + row);
            row = productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(id);
            log.warn("重置生产计划包装物料清单: " + row);
            // 删除生产任务明细记录
            row = productionTaskDetailMapper.deleteProductionTaskDetailByProductionPlanId(id);
            log.warn("重置生产任务明细记录: " + row);
            ProductionPlanManagement productionPlanManagement = productionPlanManagementMapper.selectProductionPlanManagementById(id);
            productionPlanManagement.setModifier(username);
            productionPlanManagement.setModificationDate(DateUtils.getNowDate());
            productionPlanManagement.setOrderStatus(Constants.PLAN_INIT);
            productionPlanManagement.setFormStatus(Constants.BILL_STATUS_INIT);
            productionPlanManagementMapper.updateProductionPlanManagement(productionPlanManagement);
            String approvalNumber = productionPlanManagement.getStandardOrder() + "-" + productionPlanManagement.getProductNo();
            row = approvalProcessInfoMapper.deleteApprovalProcessInfoByRecall(Constants.APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT, approvalNumber);
            log.warn("撤销审批流程， 审批主题：{}，审批单号：{}, 操作结果:{}", Constants.APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT, approvalNumber, row);
            log.warn("根据生产计划id:" + id + "， 重置全部生产任务完成！");
            result++;
        }
        return result;
    }

    /**
     * 重置生产任务管理
     *
     * @param ids
     * @return
     */
    @Transactional
    @Override
    public int resetProductionPlanManagementByIds(Long[] ids, String username) {
        int result = 0;
        for (Long id : ids) {
            PurchaseTask queryPurchaseTask = new PurchaseTask();
            queryPurchaseTask.setProductionPlanId(id);
            List<PurchaseTask> purchaseTaskList = purchaseTaskMapper.selectPurchaseTaskList(queryPurchaseTask);
            if (null != purchaseTaskList && purchaseTaskList.size() > 0) {
                for (PurchaseTask purchaseTask : purchaseTaskList) {
                    if (!purchaseTask.getTaskStatus().equals(Constants.PURCHASE_TASK_INIT)) {
                        throw new ServiceException("已经生成采购任务并下发, 不能重置. 生产任务ID: " + id + ", 采购任务ID: " + purchaseTask.getId());
                    }
                }
            }
            ProductionPlanManagement planManagement = productionPlanManagementMapper.selectProductionPlanManagementById(id);
            if (null != planManagement && planManagement.getProductionPlanProcessDetailList().size() > 0) {
                for (ProductionPlanProcessDetail planProcessDetail : planManagement.getProductionPlanProcessDetailList()) {
                    ProductionReportwork queryProductionReportwork = new ProductionReportwork();
                    queryProductionReportwork.setProductionPlanProcessId(planProcessDetail.getId());
                    List<ProductionReportwork> reportworksList = productionReportworkMapper.selectProductionReportworkList(queryProductionReportwork);
                    if (null != reportworksList && reportworksList.size() > 0) {
                        throw new ServiceException("已经生成生产报工信息, 不能重置. 生产计划工序ID:" + planProcessDetail.getId());
                    }
                }
            }

            int row = 0;
            log.warn("根据生产计划id:" + id + "， 重置生产任务开始！");
            row = productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(id);
            log.warn("重置生产计划工序明细信息: " + row);
            row = productionPlanMaterialMapper.deleteProductionPlanMaterialByProductionPlanId(id);
            log.warn("重置生产计划物料清单: " + row);
            row = productionPlanPackagingRouteMapper.deleteProductionPlanPackagingRouteByProductionPlanId(id);
            log.warn("重置生产计划包装工序: " + row);
            row = productionPlanPackagingMaterialMapper.deleteProductionPlanPackagingMaterialByProductionPlanId(id);
            log.warn("重置生产计划包装物料清单: " + row);
            // 删除生产任务明细记录
            row = productionTaskDetailMapper.deleteProductionTaskDetailByProductionPlanId(id);
            log.warn("重置生产任务明细记录: " + row);
            // 删除生成的采购任务对象
            row = purchaseTaskMapper.deletePurchaseTaskByProductionPlanId(id);
            log.warn("重置采购任务: " + row);
            ProductionPlanManagement productionPlanManagement = productionPlanManagementMapper.selectProductionPlanManagementById(id);
            productionPlanManagement.setModifier(username);
            productionPlanManagement.setModificationDate(DateUtils.getNowDate());
            productionPlanManagement.setOrderStatus(Constants.PLAN_INIT);
            productionPlanManagement.setFormStatus(Constants.BILL_STATUS_INIT);
            productionPlanManagementMapper.updateProductionPlanManagement(productionPlanManagement);
            String approvalNumber = productionPlanManagement.getStandardOrder() + "-" + productionPlanManagement.getProductNo();

            row = approvalProcessInfoMapper.deleteApprovalProcessInfoByRecall(Constants.APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT, approvalNumber);
            log.warn("撤销审批流程， 审批主题：{}，审批单号：{}, 操作结果:{}", Constants.APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT, approvalNumber, row);
            log.warn("根据生产计划id:" + id + "， 重置生产任务完成！");

            result++;
        }
        return result;
    }

    /**
     * 删除生产任务管理信息
     *
     * @param id 生产任务管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionPlanManagementById(Long id) {
        productionPlanManagementMapper.deleteProductionPlanProcessDetailByProductionPlanId(id);
        return productionPlanManagementMapper.deleteProductionPlanManagementById(id);
    }

    /**
     * 新增生产计划工序明细信息
     *
     * @param productionPlanManagement 生产任务管理对象
     */
    public void insertProductionPlanProcessDetail(ProductionPlanManagement productionPlanManagement, Map<String, Long> productOrderMap, AtomicLong productOrderSeq) {
        List<ProductionPlanProcessDetail> productionPlanProcessDetailList = productionPlanManagement.getProductionPlanProcessDetailList();
        Long id = productionPlanManagement.getId();
        if (StringUtils.isNotNull(productionPlanProcessDetailList)) {
            for (ProductionPlanProcessDetail productionPlanProcessDetail : productionPlanProcessDetailList) {
                productionPlanProcessDetail.setProductionPlanId(id);
                productionPlanProcessDetail.setSalesDetailId(productionPlanManagement.getSalesDetailId());
                productionPlanProcessDetail.setCreator(productionPlanManagement.getCreator());
                productionPlanProcessDetail.setCreationDate(productionPlanManagement.getCreationDate());
                if (null != productOrderMap) {
                    Long productOrder = productOrderMap.get(productionPlanProcessDetail.getMaterialCode());
                    if (null == productOrder) {
                        productOrder = productOrderSeq.incrementAndGet();
                        productOrderMap.put(productionPlanProcessDetail.getMaterialCode(), productOrder);
                    }
                    productionPlanProcessDetail.setProductionOrderNo(productOrder + "");
                }
                productionPlanManagementMapper.insertProductionPlanProcessDetail(productionPlanProcessDetail);
            }
        }
    }

    /**
     * 新增生产物料清单明细信息
     */
    public void insertProductionPlanMaterial(ProductionPlanManagement productionPlanManagement, Map<String, Long> productOrderMap, AtomicLong productOrderSeq) {
        List<ProductionPlanMaterial> productionPlanMaterialList = productionPlanManagement.getProductionPlanMaterialList();
        Long id = productionPlanManagement.getId();
        if (StringUtils.isNotNull(productionPlanMaterialList)) {
            for (ProductionPlanMaterial productionPlanMaterial : productionPlanMaterialList) {
                productionPlanMaterial.setProductionPlanId(id);
                productionPlanMaterial.setSalesDetailId(productionPlanManagement.getSalesDetailId());
                productionPlanMaterial.setCreator(productionPlanManagement.getCreator());
                productionPlanMaterial.setCreationDate(productionPlanManagement.getCreationDate());
                if (null != productOrderMap) {
                    Long productOrder = productOrderMap.get(productionPlanMaterial.getParentMaterialCode());
                    if (null == productOrder) {
                        productOrder = productOrderSeq.incrementAndGet();
                        productOrderMap.put(productionPlanMaterial.getParentMaterialCode(), productOrder);
                    }
                    productionPlanMaterial.setProductionOrderNo(productOrder + "");
                }
                productionPlanMaterialMapper.insertProductionPlanMaterial(productionPlanMaterial);
            }
        }
    }

    /**
     * 新增包装工序明细信息
     */
    public void insertProductionPlanPackagingRoute(ProductionPlanManagement productionPlanManagement, Map<String, Long> productOrderMap, AtomicLong productOrderSeq) {
        List<ProductionPlanPackagingRoute> productionPlanPackagingRouteList = productionPlanManagement.getProductionPlanPackagingRouteList();
        Long id = productionPlanManagement.getId();
        if (StringUtils.isNotNull(productionPlanPackagingRouteList)) {
            for (ProductionPlanPackagingRoute productionPlanPackagingRoute : productionPlanPackagingRouteList) {
                productionPlanPackagingRoute.setProductionPlanId(id);
                productionPlanPackagingRoute.setSalesDetailId(productionPlanManagement.getSalesDetailId());
                productionPlanPackagingRoute.setCreator(productionPlanManagement.getCreator());
                productionPlanPackagingRoute.setCreationDate(productionPlanManagement.getCreationDate());
                if (null != productOrderMap) {
                    Long productOrder = productOrderMap.get(productionPlanPackagingRoute.getMaterialCode());
                    if (null == productOrder) {
                        productOrder = productOrderSeq.incrementAndGet();
                        productOrderMap.put(productionPlanPackagingRoute.getMaterialCode(), productOrder);
                    }
                    productionPlanPackagingRoute.setProductionOrderNo(productOrder + "");
                }
                productionPlanPackagingRouteMapper.insertProductionPlanPackagingRoute(productionPlanPackagingRoute);
            }
        }
    }

    /**
     * 新增包装物料清单明细信息
     */
    public void insertProductionPlanPackagingMaterial(ProductionPlanManagement productionPlanManagement, Map<String, Long> productOrderMap, AtomicLong productOrderSeq) {
        List<ProductionPlanPackagingMaterial> productionPlanPackagingMaterialList = productionPlanManagement.getProductionPlanPackagingMaterialList();
        Long id = productionPlanManagement.getId();
        if (StringUtils.isNotNull(productionPlanPackagingMaterialList)) {
            for (ProductionPlanPackagingMaterial productionPlanPackagingMaterial : productionPlanPackagingMaterialList) {
                productionPlanPackagingMaterial.setProductionPlanId(id);
                productionPlanPackagingMaterial.setSalesDetailId(productionPlanManagement.getSalesDetailId());
                productionPlanPackagingMaterial.setCreator(productionPlanManagement.getCreator());
                productionPlanPackagingMaterial.setCreationDate(productionPlanManagement.getCreationDate());
                if (null != productOrderMap) {
                    Long productOrder = productOrderMap.get(productionPlanPackagingMaterial.getMaterialCode());
                    if (null == productOrder) {
                        productOrder = productOrderSeq.incrementAndGet();
                        productOrderMap.put(productionPlanPackagingMaterial.getMaterialCode(), productOrder);
                    }
                    productionPlanPackagingMaterial.setProductionOrderNo(productOrder + "");
                }

                productionPlanPackagingMaterialMapper.insertProductionPlanPackagingMaterial(productionPlanPackagingMaterial);
            }
        }
    }

}

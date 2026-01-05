package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IProductionPlanManagementService;
import com.ruoyi.stock.service.IProductionTaskAddedService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 生产任务新增记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-31
 */
@Service
public class ProductionTaskAddedServiceImpl implements IProductionTaskAddedService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskAddedServiceImpl.class);

    @Autowired
    private ProductionTaskAddedMapper productionTaskAddedMapper;

    @Autowired
    private BomOperationRouteMapper bomOperationRouteMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;

    @Autowired
    private ProductionTaskMaterialMapper productionTaskMaterialMapper;

    @Autowired
    private ProductionPlanMaterialMapper productionPlanMaterialMapper;

    @Autowired
    private ProductionTaskRouteMapper productionTaskRouteMapper;

    @Autowired
    private ProductionPlanManagementMapper productionPlanManagementMapper;

    @Autowired
    private CommonUnitConversionMapper commonUnitConversionMapper;

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    @Autowired
    private SalesDetailMapper salesDetailMapper;

    @Autowired
    private IProductionPlanManagementService productionPlanManagementService;

    /**
     *  查询生产任务新增记录
     * 
     * @param id 生产任务新增记录主键
     * @return 生产任务新增记录
     */
    @Override
    public ProductionTaskAdded selectProductionTaskAddedById(Long id)
    {
        return productionTaskAddedMapper.selectProductionTaskAddedById(id);
    }

    /**
     * 查询生产任务新增记录列表
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 生产任务新增记录
     */
    @Override
    public List<ProductionTaskAdded> selectProductionTaskAddedList(ProductionTaskAdded productionTaskAdded)
    {
        return productionTaskAddedMapper.selectProductionTaskAddedList(productionTaskAdded);
    }

    /**
     * 新增生产任务新增记录
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionTaskAdded(ProductionTaskAdded productionTaskAdded)
    {
        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionTaskAdded.getProductionTaskDetailId());
        if(null == productionTaskDetail) {
            log.error("新增生产任务失败，生产任务明细不存在");
            throw new ServiceException("新增生产任务失败，生产任务明细不存在");
        }
        ProductionPlanManagement productionPlan = productionPlanManagementMapper.selectProductionPlanManagementById(productionTaskDetail.getProductionPlanId());
        SalesDetail salesDetail = salesDetailMapper.selectSalesDetailById(productionPlan.getSalesDetailId());
        productionTaskAdded.setProductionPlanId(productionTaskDetail.getProductionPlanId());
        productionTaskAdded.setSalesMainId(salesDetail.getSalesMainId());
        productionTaskAdded.setSalesDetailId(salesDetail.getId());
        if(null!=productionTaskDetail.getProductionPlanProcessId()){
            productionTaskAdded.setProductionRouteId(productionTaskDetail.getProductionPlanProcessId());
            productionTaskAdded.setProductionRouteType(Constants.ROUTE_TYPE_PRO);
        }
        if(null != productionTaskDetail.getProductionPlanPackagingProcessId()){
            productionTaskAdded.setProductionRouteId(productionTaskDetail.getProductionPlanPackagingProcessId());
            productionTaskAdded.setProductionRouteType(Constants.ROUTE_TYPE_PACKAGE);
        }
        productionTaskAdded.setProductionPlanId(productionTaskDetail.getProductionPlanId());

        int rows = productionTaskAddedMapper.insertProductionTaskAdded(productionTaskAdded);
        // 新增的工序信息
        insertProductionTaskRoute(productionTaskAdded);
        // 新增的物料信息
        insertProductionTaskMaterial(productionTaskAdded);

        List<CommonUnitConversion> commonUnitConversions = commonUnitConversionMapper.selectCommonUnitConversionList(new CommonUnitConversion());
        // 生成生产计划任务的物料信息
        generateProductionPlanMaterials(productionTaskAdded, productionTaskDetail, salesDetail, commonUnitConversions);
        // 生成生产计划
        generateBomRoute(productionPlan, productionTaskAdded, productionTaskDetail, salesDetail, commonUnitConversions);

        if("否".equals(productionTaskAdded.getTemporaryTask())){
            //生成BOM的物料信息
            List<ProductionTaskMaterial> taskMaterialList = productionTaskAdded.getProductionTaskMaterialList();
            if(null !=  taskMaterialList && taskMaterialList.size() > 0 ){
                List<BomDetail> bomDetailList = new ArrayList<>();
                for(ProductionTaskMaterial taskMaterial : taskMaterialList) {
                    BomDetail bomDetail = new BomDetail();
                    BeanUtils.copyProperties(taskMaterial, bomDetail, "id");
                    bomDetail.setCreator(productionTaskAdded.getCreator());
                    bomDetail.setCreationTime(productionTaskAdded.getCreateTime());
                    bomDetail.setModifier(productionTaskAdded.getModifier());
                    bomDetail.setModificationTime(productionTaskAdded.getModificationDate());
                    bomDetailList.add(bomDetail);
                }
                bomMainMapper.batchBomDetail(bomDetailList);
            }

            // 生成BOM的工序信息
            List<ProductionTaskRoute> taskRouteList = productionTaskAdded.getProductionTaskRouteList();
            if(null != taskRouteList && taskRouteList.size() > 0) {
                List<BomOperationRoute> bomOperationRouteList = new ArrayList<>();
                for(ProductionTaskRoute taskRoute : taskRouteList) {
                    BomOperationRoute bomRoute = new BomOperationRoute();
                    BeanUtils.copyProperties(taskRoute, bomRoute, "id");
                    bomRoute.setCreator(productionTaskAdded.getCreator());
                    bomRoute.setCreationDate(productionTaskAdded.getCreationDate());
                    bomRoute.setModifier(productionTaskAdded.getModifier());
                    bomRoute.setModificationDate(productionTaskAdded.getModificationDate());
                    bomOperationRouteList.add(bomRoute);
                }
                bomOperationRouteMapper.batchBomOperationRouteDetail(bomOperationRouteList);
            }


        }

        return rows;
    }




    /**
     * 生成生产计划任务的物料信息
     * @param productionTaskAdded
     * @param productionTaskDetail
     * @param salesDetail
     */
    private void generateProductionPlanMaterials(ProductionTaskAdded productionTaskAdded, ProductionTaskDetail productionTaskDetail,
                                                 SalesDetail salesDetail, List<CommonUnitConversion> commonUnitConversions ) {
        List<ProductionTaskMaterial> taskMaterialList = productionTaskAdded.getProductionTaskMaterialList();
        if(null != taskMaterialList && taskMaterialList.size() > 0) {
            for(ProductionTaskMaterial taskMaterial : taskMaterialList){
                ProductionPlanMaterial planMaterial = new ProductionPlanMaterial();
                BeanUtils.copyProperties(taskMaterial, planMaterial, "id");
                planMaterial.setProductionPlanId(productionTaskDetail.getProductionPlanId());
                planMaterial.setSalesDetailId(salesDetail.getId());
                planMaterial.setMaterialBomId(taskMaterial.getMaterialId());
                planMaterial.setProductionOrderNo(salesDetail.getStandardOrder());
                planMaterial.setParentMaterialCode(null);
                BomMain bom = bomMainMapper.selectBomMainByCode(taskMaterial.getComponentCode());
                if(null != bom) {
                    planMaterial.setMaterialId(bom.getId());
                }
                planMaterial.setMaterialCode(taskMaterial.getComponentCode());
                planMaterial.setMaterialName(taskMaterial.getComponentName());
//                planMaterial.setMaterialDescription(taskMaterial.getEnglishDescription());
                planMaterial.setPurchaseUnit(taskMaterial.getProductionUnit());
                planMaterial.setRawMaterialCategory(taskMaterial.getMaterialCategory());
                planMaterial.setProductionOrderNo(productionTaskAdded.getProductionOrderNo());

                BigDecimal bigQuantity = new BigDecimal(salesDetail.getQuantity());
                if(null == taskMaterial.getComponentLoss()) {
                    taskMaterial.setComponentLoss(new BigDecimal(0));
                }
                BigDecimal totalQuantity = toOne(taskMaterial.getBasicUseQuantity()).divide(toOne(taskMaterial.getBasicQuantity()), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(1).add(taskMaterial.getComponentLoss()));
                // 物料的销售数 =  原材料的需求量 * 上层半成品的数量 * 下单数量
                planMaterial.setOrderRequirement(totalQuantity.multiply(bigQuantity));
                UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialCode(taskMaterial.getComponentCode(), taskMaterial.getBasicUnit(), taskMaterial.getProductionUnit());
                if(null == unitConversion) {
                    BigDecimal commonUnit = getConvertUnit(commonUnitConversions, taskMaterial.getBasicUnit(), taskMaterial.getProductionUnit());
                    planMaterial.setProductionNumber(planMaterial.getOrderRequirement().divide(commonUnit, 2, RoundingMode.UP));
                }else {
                    BigDecimal conversionRate = new BigDecimal(unitConversion.getConversionRate() == null ? "1": unitConversion.getConversionRate());
                    planMaterial.setProductionNumber(planMaterial.getOrderRequirement().divide(conversionRate, 2, RoundingMode.UP));
                }

                productionPlanMaterialMapper.insertProductionPlanMaterial(planMaterial);

            }
        }
    }

    private BigDecimal toOne(BigDecimal bigDecimal) {
        if(null == bigDecimal) {
            return new BigDecimal(1);
        }
        return bigDecimal;
    }


    public BigDecimal getConvertUnit(List<CommonUnitConversion> commonUnitConversions, String unit, String dest) {
        if(null == unit || dest == null) {
            log.warn("单位转换，单位为空, 请检查！");
            return new BigDecimal(1);
        }
        for(CommonUnitConversion unitConversion: commonUnitConversions) {
            if(unit.equals(unitConversion.getMainUnitDescription()) && dest.equals(unitConversion.getConversionUnitDescription())) {
                return unitConversion.getConversionRate();
            }
        }
        return new BigDecimal(1);
    }

    private BigDecimal getSilkRouteUnit(ProductionTaskRoute route) {
        // 丝印彩印每板片数
        Long silkScreenPerSquareInch = route.getSilkScreenPerSquareInch();
        // 丝印彩印每码片数
        Long silkScreenPerPieceMaterial = route.getSilkScreenPerPieceMaterial();
        if("板".equals(route.getPartsUnit())) {
            return new BigDecimal(silkScreenPerSquareInch == null ? silkScreenPerPieceMaterial: silkScreenPerSquareInch );
        }else {
            List<String> processNameList = Arrays.asList("串布", "剪布", "印网", "打印");
            if(processNameList.indexOf(route.getProcessName()) != -1) {
                return new BigDecimal(silkScreenPerSquareInch ==  null? silkScreenPerPieceMaterial: silkScreenPerSquareInch );
            }else if(route.getProcessName().indexOf("过浆") != -1) {
                return new BigDecimal(silkScreenPerPieceMaterial == null ? silkScreenPerSquareInch : silkScreenPerPieceMaterial);
            }
        }

        return new BigDecimal(silkScreenPerPieceMaterial == null ? silkScreenPerSquareInch : silkScreenPerPieceMaterial);
    }

    private void generateBomRoute(ProductionPlanManagement productionPlanManagement, ProductionTaskAdded productionTaskAdded, ProductionTaskDetail productionTaskDetail,
                                  SalesDetail salesDetail, List<CommonUnitConversion> commonUnitConversions) {
        ProductionTaskRoute taskRouteRecord = null;
        try {
            List<ProductionTaskRoute> productionTaskRouteList = productionTaskAdded.getProductionTaskRouteList();
            if (null != productionTaskRouteList && productionTaskRouteList.size() > 0) {
                for (ProductionTaskRoute taskRoute : productionTaskRouteList) {
                    taskRouteRecord = taskRoute;
                    ProductionPlanProcessDetail planProcessDetail = new ProductionPlanProcessDetail();
                    BeanUtils.copyProperties(taskRoute, planProcessDetail, "id");
                    planProcessDetail.setProductionPlanId(productionTaskAdded.getProductionPlanId());
                    planProcessDetail.setSalesDetailId(salesDetail.getId());
                    planProcessDetail.setProductionOrderNo(salesDetail.getStandardOrder());
                    planProcessDetail.setMaterialCode(taskRoute.getMaterialCode());
                    planProcessDetail.setMaterialType(taskRoute.getMaterialType());
                    planProcessDetail.setMaterialName(taskRoute.getMaterialName());
                    planProcessDetail.setProductionWorkCenter(taskRoute.getWorkCenter());
                    planProcessDetail.setLowerDepartment(taskRoute.getNextDepartment());
                    planProcessDetail.setProductionSequence(taskRoute.getProcessCode());
                    planProcessDetail.setToolingNumber(taskRoute.getMoldCode());
                    planProcessDetail.setToolingName(taskRoute.getMoldName());
                    planProcessDetail.setBranchFactory("K厂");
                    planProcessDetail.setBomProcessId(taskRoute.getId());
                    planProcessDetail.setProcessCode(taskRoute.getProcessCode());
                    planProcessDetail.setProcessName(taskRoute.getProcessName());
                    planProcessDetail.setColorCode(taskRoute.getColorNumber());
                    planProcessDetail.setColor(taskRoute.getColorFormula());
                    planProcessDetail.setProductionUnit(taskRoute.getPartsUnit());

                    ProductionPlanManagementServiceImpl.Result result = productionPlanManagementService.getTaskAddedComputeResult(salesDetail, taskRoute,
                            productionTaskDetail, planProcessDetail);

                    planProcessDetail.setBlowoutPerOutputCount(taskRoute.getBlowoutPerOutputCount());
                    planProcessDetail.setBlowoutPerBlowTime(taskRoute.getBlowoutPerBlowTime());
                    planProcessDetail.setOrderProductionRequirement(result.orderQuantity);
                    planProcessDetail.setProductionPcNumber(result.pcQuantity);
                    planProcessDetail.setProductionNumber(result.productQuantity);
                    planProcessDetail.setDayProductionQuantity(result.dayQuantity);
                    planProcessDetail.setTakeTime(result.takeTime);

                    productionPlanManagementMapper.insertProductionPlanProcessDetail(planProcessDetail);

                    // 生成生产任务明细
                    productionPlanManagementService.generateProductionTaskDetailByProcessRoute(productionPlanManagement, planProcessDetail, salesDetail);
                }
            }
        } catch(Exception e) {
            log.error("生成工序出现异常, 物料编码: " + taskRouteRecord.getMaterialCode()  +", 工序名称: " + taskRouteRecord.getProcessName() +", id: " + taskRouteRecord.getId());
            log.error(e.getMessage(), e);
            throw e;
        }

    }

    private BigDecimal null2One(BigDecimal value) {
        if(value != null) {
            return value;
        }
        return BigDecimal.ONE;
    }

    private BigDecimal null2One(Long value) {
        if(value != null) {
            return new BigDecimal(value);
        }
        return BigDecimal.ONE;
    }

    /**
     * 修改生产任务新增记录
     * 
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionTaskAdded(ProductionTaskAdded productionTaskAdded)
    {
        int rows =  productionTaskAddedMapper.updateProductionTaskAdded(productionTaskAdded);
        productionTaskAddedMapper.deleteProductionTaskMaterialByProductionTaskAddedId(productionTaskAdded.getId());
        productionTaskAddedMapper.deleteProductionTaskRouteByProductionTaskAddedId(productionTaskAdded.getId());
        insertProductionTaskRoute(productionTaskAdded);
        insertProductionTaskMaterial(productionTaskAdded);
        return rows;
    }
    /**
     * 更新表单状态
     * @param  productionTaskAdded 生产任务新增记录
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ProductionTaskAdded productionTaskAdded, String opt){
        ProductionTaskAdded updateProductionTaskAdded = new ProductionTaskAdded();
        updateProductionTaskAdded.setId(productionTaskAdded.getId());
        updateProductionTaskAdded.setDocumentStatus(productionTaskAdded.getDocumentStatus());
        updateProductionTaskAdded.setUpdateBy(productionTaskAdded.getUpdateBy());
        updateProductionTaskAdded.setUpdateTime(productionTaskAdded.getUpdateTime());
        updateProductionTaskAdded.setApprover(productionTaskAdded.getApprover());
        updateProductionTaskAdded.setApprovalDate(productionTaskAdded.getApprovalDate());
        return productionTaskAddedMapper.updateProductionTaskAdded(productionTaskAdded);
    }

    /**
     * 修改生产任务新增记录
     *
     * @param productionTaskAdded 生产任务新增记录
     * @return 结果
     */
    @Override
    public int updateProductionTaskAddedWithoutNullCheck(ProductionTaskAdded productionTaskAdded)
    {
        return productionTaskAddedMapper.updateProductionTaskAddedWithoutNullCheck(productionTaskAdded);
    }

    /**
     * 新增生产任务物料明细信息
     *
     * @param productionTaskAdded 生产任务明细对象
     */
    public void insertProductionTaskMaterial(ProductionTaskAdded productionTaskAdded)
    {
        List<ProductionTaskMaterial> productionProcessDetailList = productionTaskAdded.getProductionTaskMaterialList();
        Long id = productionTaskAdded.getId();
        if (StringUtils.isNotNull(productionProcessDetailList))
        {
            for (ProductionTaskMaterial productionTaskMaterial : productionProcessDetailList)
            {
                productionTaskMaterial.setProductionTaskAddedId(id);
                productionTaskMaterial.setProductionTaskDetailId(productionTaskAdded.getProductionTaskDetailId());
                productionTaskMaterial.setCreator(productionTaskAdded.getCreator());
                productionTaskMaterial.setCreationTime(productionTaskAdded.getCreateTime());
                productionTaskMaterialMapper.insertProductionTaskMaterial(productionTaskMaterial);
            }
        }
    }

    /**
     * 新增生产任务工序明细信息
     *
     * @param productionTaskAdded 生产任务明细对象
     */
    public void insertProductionTaskRoute(ProductionTaskAdded productionTaskAdded)
    {
        List<ProductionTaskRoute> productionTaskRouteList = productionTaskAdded.getProductionTaskRouteList();
        Long id = productionTaskAdded.getId();
         if (StringUtils.isNotNull(productionTaskRouteList))
        {
            for (ProductionTaskRoute productionTaskRoute : productionTaskRouteList)
            {
                productionTaskRoute.setProductionTaskAddedId(id);
                productionTaskRoute.setProductionTaskDetailId(productionTaskAdded.getProductionTaskDetailId());
                productionTaskRoute.setCreator(productionTaskAdded.getCreator());
                productionTaskRoute.setCreationDate(productionTaskAdded.getCreationDate());
                productionTaskRouteMapper.insertProductionTaskRoute(productionTaskRoute);
            }
        }
    }



    /**
     * 批量删除生产任务新增记录
     * 
     * @param ids 需要删除的生产任务新增记录主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskAddedByIds(Long[] ids)
    {
        return productionTaskAddedMapper.deleteProductionTaskAddedByIds(ids);
    }

    /**
     * 删除生产任务新增记录信息
     * 
     * @param id 生产任务新增记录主键
     * @return 结果
     */
    @Override
    public int deleteProductionTaskAddedById(Long id)
    {
        return productionTaskAddedMapper.deleteProductionTaskAddedById(id);
    }
}

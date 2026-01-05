package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.poi.DynamicSource;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IProductionTaskTransferService;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.service.IProductionTaskDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产任务明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-30
 */
@Service
public class ProductionTaskDetailServiceImpl implements IProductionTaskDetailService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskDetailServiceImpl.class);

    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;

    @Autowired
    private ProductionTaskMaterialMapper productionTaskMaterialMapper;

    @Autowired
    private ProductionTaskTransferMapper productionTaskTransferMapper;

    @Autowired
    private ProductionTaskRouteMapper productionTaskRouteMapper;

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    @Autowired
    private CommonUnitConversionMapper commonUnitConversionMapper;

    private List<CommonUnitConversion> commonUnitConversions;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private IProductionTaskTransferService productionTaskTransferService;

    @Autowired
    private ProductionReportworkMapper productionReportworkMapper;

    /**
     * 查询生产任务明细
     * 
     * @param id 生产任务明细主键
     * @return 生产任务明细
     */
    @Override
    public ProductionTaskDetail selectProductionTaskDetailById(Long id)
    {
        return productionTaskDetailMapper.selectProductionTaskDetailById(id);
    }

    /**
     * 根据生产任务明细获取转单数据
     * @param taskDetailId
     * @return
     */
    @Override
    public ProductionTaskTransfer getProductionTaskTransferByTaskDetail(Long taskDetailId) {
        ProductionTaskTransfer productionTaskTransfer = productionTaskTransferService.selectProductionTaskTransferByProductionTaskDetailId(taskDetailId);
        if(null != productionTaskTransfer) {
            return productionTaskTransfer;
        }
        ProductionTaskTransfer taskTransfer = new ProductionTaskTransfer();
        ProductionTaskDetail taskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(taskDetailId);
        BomMain bomMain = bomMainService.selectBomMainById(taskDetail.getMaterialId());
        commonUnitConversions = commonUnitConversionMapper.selectCommonUnitConversionList(new CommonUnitConversion());

        if(null != bomMain) {
            List<ProductionTaskTransferMaterial> transferMaterialList = new ArrayList<>();
            taskTransfer.setProductionTaskTransferMaterialList(transferMaterialList);
            List<ProductionTaskTransferRoute> transferRouteList = new ArrayList<>();
            taskTransfer.setProductionTaskTransferRouteList(transferRouteList);

            List<BomDetail> bomDetailList = bomMain.getBomDetailList();
            if(null != bomDetailList && bomDetailList.size() > 0) {
                for(BomDetail bomDetail : bomDetailList) {
                    if("原材料".equals(bomDetail.getMaterialType())){
                        // 原材料
                        transferMaterialList.add(generateTaskTransferMaterial(taskDetail, bomDetail));
                    }else {
                        // 非原材料
                        transferRouteList.add(generateTaskTransferRoute(taskDetail, bomDetail));
                    }
                }
            }
        }
        return taskTransfer;
    }

    /**
     * 生成转单的物料明细
     * @param taskDetail
     * @param bomDetail
     * @return
     */
    private ProductionTaskTransferMaterial generateTaskTransferMaterial(ProductionTaskDetail taskDetail, BomDetail bomDetail) {
        ProductionTaskTransferMaterial  transferMaterial = new ProductionTaskTransferMaterial();
        transferMaterial.setMaterialCode(bomDetail.getComponentCode());
        transferMaterial.setMaterialDescription(bomDetail.getComponentName());
        transferMaterial.setWorkCenter(taskDetail.getWorkCenter());
        transferMaterial.setFactory(taskDetail.getFactory());
        transferMaterial.setProductionOrder(taskDetail.getProductionOrder());
        transferMaterial.setProductionUnit(taskDetail.getUnit());
        BomMain parentBom = bomMainService.selectBomMainByCodeNoDetails(bomDetail.getComponentCode());
        transferMaterial.setInventoryQuantity(parentBom.getInventoryQuantity());
        bomDetail.setComponentLoss(bomDetail.getComponentLoss() == null ? new BigDecimal(0): bomDetail.getComponentLoss());
        // 单个的生产需求数
        BigDecimal perDemandQuantity = toOne(bomDetail.getBasicUseQuantity()).divide(toOne(bomDetail.getBasicQuantity()), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(1).add(bomDetail.getComponentLoss()));
        transferMaterial.setPerDemandQuantity(perDemandQuantity);
        // 生产需求数
//        taskDetail.setOrderProductionRequirement(DecimalUtil.null2Zero(taskDetail.getOrderProductionRequirement()));
//        BigDecimal productDemandQuantity = perDemandQuantity.multiply(taskDetail.getOrderProductionRequirement());
//        productDemandQuantity = divideConvertUnit(productDemandQuantity, bomDetail, transferMaterial, null);
//        transferMaterial.setProductionDemand(productDemandQuantity);
        divideConvertUnit(BigDecimal.ZERO, bomDetail, transferMaterial, null);
        transferMaterial.setProductionDemand(DecimalUtil.null2Zero(taskDetail.getProductionQuantity()));
        return transferMaterial;
    }


    /**
     * 生产转单的工序明细
     * @param taskDetail
     * @param bomDetail
     * @return
     */
    private ProductionTaskTransferRoute generateTaskTransferRoute(ProductionTaskDetail taskDetail, BomDetail bomDetail) {
        ProductionTaskTransferRoute  taskTransferRoute = new ProductionTaskTransferRoute();
        taskTransferRoute.setMaterialCode(bomDetail.getComponentCode());
        taskTransferRoute.setMaterialDescription(bomDetail.getComponentName());
        taskTransferRoute.setWorkCenter(taskDetail.getWorkCenter());
        taskTransferRoute.setFactory(taskDetail.getFactory());
        taskTransferRoute.setProductionOrder(taskDetail.getProductionOrder());
        taskTransferRoute.setProductionUnit(taskDetail.getUnit());
        BomMain parentBom = bomMainService.selectBomMainByCodeNoDetails(bomDetail.getComponentCode());
        if(null == parentBom) {
            throw new ServiceException("未找到组件物料, 组件编码: " + bomDetail.getComponentCode());
        }
        taskTransferRoute.setInventoryQuantity(parentBom.getInventoryQuantity());
        // 单个的生产需求数
        bomDetail.setComponentLoss(bomDetail.getComponentLoss() == null ? new BigDecimal(0): bomDetail.getComponentLoss());
        BigDecimal perDemandQuantity = toOne(bomDetail.getBasicUseQuantity()).divide(toOne(bomDetail.getBasicQuantity()), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(1).add(bomDetail.getComponentLoss()));
        taskTransferRoute.setPerDemandQuantity(perDemandQuantity);
        // 生产需求数 = 生产任务明细的生产数
//        taskDetail.setOrderProductionRequirement(taskDetail.getProductionQuantity() == null ? BigDecimal.ZERO: taskDetail.getProductionQuantity());
//        BigDecimal productDemandQuantity = perDemandQuantity.multiply(taskDetail.getOrderProductionRequirement());
//        productDemandQuantity = divideConvertUnit(productDemandQuantity, bomDetail, null, taskTransferRoute);
//        taskTransferRoute.setProductionDemandQuantity(productDemandQuantity);
        divideConvertUnit(BigDecimal.ZERO, bomDetail, null, taskTransferRoute);
        taskTransferRoute.setProductionDemandQuantity(DecimalUtil.null2Zero(taskDetail.getProductionQuantity()));
        return taskTransferRoute;
    }

    /**
     * 获取转换率
     * @param materialCode
     * @param unit
     * @param dest
     * @return
     */
    private BigDecimal getConvertUnit(String materialCode, String unit, String dest) {
        UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialCode(materialCode, unit, dest);
        if(null == unitConversion) {
            BigDecimal commonUnit = getConvertUnit(unit, dest);
            return commonUnit;
        }else {
            BigDecimal conversionRate = new BigDecimal(unitConversion.getConversionRate() == null ? "1": unitConversion.getConversionRate());
            return conversionRate;
        }
    }

    private static BigDecimal divideConvertUnit(BigDecimal computeValue, String materialCode) {
        if("y".equalsIgnoreCase(materialCode)) {
            computeValue = computeValue.divide(new BigDecimal(2));
            return new BigDecimal(1);
        }else {
            computeValue = computeValue.multiply(new BigDecimal(2));
            return new BigDecimal(2);
        }
    }

     /**
      * 按转换率换算
      *
      * @return
      */
    private BigDecimal divideConvertUnit(BigDecimal computeValue, BomDetail bomDetail, ProductionTaskTransferMaterial productionTaskTransferMaterial, ProductionTaskTransferRoute route) {
        UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialCode(bomDetail.getMaterialCode(), bomDetail.getBasicUnit(), bomDetail.getProductionUnit());
        BigDecimal convertUnit;
        if(null == unitConversion) {
            convertUnit = getConvertUnit(bomDetail.getBasicUnit(), bomDetail.getProductionUnit());
            computeValue = computeValue.divide(convertUnit, 2, RoundingMode.UP);
        }else {
            convertUnit = new BigDecimal(unitConversion.getConversionRate() == null ? "1": unitConversion.getConversionRate());
            computeValue = computeValue.divide(convertUnit, 2, RoundingMode.UP);
        }
        if(null != productionTaskTransferMaterial) {
            productionTaskTransferMaterial.setUnitConvertRate(convertUnit);
        }
        if(null != route) {
            route.setUnitConvertRate(convertUnit);
        }
        return computeValue;
    }

    /**
     * 获取普通单位转换率
     * @param unit
     * @return
     */
    private BigDecimal getConvertUnit(String unit, String dest) {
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


    private BigDecimal toOne(BigDecimal bigDecimal) {
        if(null == bigDecimal) {
            return new BigDecimal(1);
        }
        return bigDecimal;
    }
    /**
     * 保存附件信息
     * @param attachmentPath
     */
    @Override
    public int saveAttachmentPath(Long id, String attachmentPath) {

        return productionTaskDetailMapper.updateProductionTaskDetailAttachment(id, attachmentPath);
    }

    /**
     * 完成生成任务
     */
    @Override
    @Transactional
    public int completeProductionTaskDetail(Long[] ids) {
        int result = 0;
        for (Long id : ids) {
            result += productionTaskDetailMapper.completeProductionTaskDetail(id, Constants.TASK_STATUS_COMPLETE);
            productionReportworkMapper.completeProductionReportwork(id);
        }
        return result;
    }

    /**
     * 查询生产任务明细列表
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 生产任务明细
     */
    @Override
    public List<ProductionTaskDetail> selectProductionTaskDetailList(ProductionTaskDetail productionTaskDetail)
    {
        return productionTaskDetailMapper.selectProductionTaskDetailList(productionTaskDetail);
    }

    /**
     * 生成导出的表单
     *
     * @param ids
     * @param taskDetail
     * @return
     */
    @Override
    public Workbook generateExportWorkbook(Long[] ids, String layoutStyle, ProductionTaskDetail taskDetail) {

        List<ProductionTaskDetail>  productionTaskDetails = new ArrayList<ProductionTaskDetail>();
        if(ids == null || ids.length < 1) {
            productionTaskDetails = productionTaskDetailMapper.selectProductionTaskDetailList(taskDetail);
        }else {
            for(Long id : ids) {
                ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(id);
                if(null == productionTaskDetail) {
                    throw new ServiceException("未找到生产任务明细, ID: " + id);
                }
                if(layoutStyle.indexOf("啤机") != -1) {
                    if(null != productionTaskDetail.getBomRouteName() && productionTaskDetail.getBomRouteName().indexOf(layoutStyle) == -1 ){
                        throw new ServiceException("工序名称与所选的导出模板不一致, 工序名称: " + productionTaskDetail.getBomRouteName() + ", 导出模板: " + layoutStyle);
                    }
                }else {
                    if(null != productionTaskDetail.getWorkCenter() && productionTaskDetail.getWorkCenter().indexOf(layoutStyle) == -1 ){
                        throw new ServiceException("工作中心与所选的导出模板不一致, 工作中心: " + productionTaskDetail.getWorkCenter() + ", 导出模板: " + layoutStyle);
                    }
                }
                productionTaskDetails.add(productionTaskDetail);
            }
        }
        if(productionTaskDetails.size() < 0) {
            throw new ServiceException("未找到生产任务明细数据!");
        }

        String fileName = "生产任务明细_" + layoutStyle ;
        Map<String, String> staticSource = new HashMap<>();
        staticSource.put("standardOrder", productionTaskDetails.get(0).getStandardOrder());
        staticSource.put("date", DateUtils.getCnDate());
        staticSource.put("fileName", fileName);
        List<Map<String, String>> dataList = new ArrayList<>();
        for(ProductionTaskDetail detail: productionTaskDetails) {
            Map<String, String> rowMap = new HashMap<>();
            rowMap.put("standardOrder", detail.getStandardOrder());
            rowMap.put("productionOrder", detail.getProductionOrder());
            rowMap.put("toolingNumber", detail.getToolingNumber());
            rowMap.put("materialCode", detail.getMaterialCode());
            rowMap.put("materialDescription", detail.getMaterialDescription());
            rowMap.put("color", detail.getColor());
            rowMap.put("productionQuantity", StringUtils.cvtStr(detail.getProductionQuantity()));
            rowMap.put("unit", detail.getUnit());
            rowMap.put("productionPcQuantity", StringUtils.cvtStr(detail.getProductionPcQuantity()));
            rowMap.put("ironWire", detail.getIronWire());
            rowMap.put("workCenter", detail.getWorkCenter());
            rowMap.put("fileName", fileName);
            dataList.add(rowMap);
        }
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
     * 新增生产任务明细
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionTaskDetail(ProductionTaskDetail productionTaskDetail)
    {
        int rows = productionTaskDetailMapper.insertProductionTaskDetail(productionTaskDetail);
        insertProductionTaskMaterial(productionTaskDetail);
        insertProductionTaskRoute(productionTaskDetail);
        return rows;
    }

    /**
     * 修改生产任务明细
     * 
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionTaskDetail(ProductionTaskDetail productionTaskDetail)
    {
        productionTaskDetailMapper.deleteProductionProcessDetailByProductionTaskDetailId(productionTaskDetail.getId());
        insertProductionTaskMaterial(productionTaskDetail);
        insertProductionTaskRoute(productionTaskDetail);
        return productionTaskDetailMapper.updateProductionTaskDetail(productionTaskDetail);
    }


    /**
     * 修改生产任务明细
     *
     * @param productionTaskDetail 生产任务明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionTaskDetailWithoutNullCheck(ProductionTaskDetail productionTaskDetail)
    {
        productionTaskDetailMapper.deleteProductionProcessDetailByProductionTaskDetailId(productionTaskDetail.getId());
        insertProductionTaskMaterial(productionTaskDetail);
        insertProductionTaskRoute(productionTaskDetail);
        return productionTaskDetailMapper.updateProductionTaskDetailWithoutNullCheck(productionTaskDetail);
    }


    /**
     * 批量删除生产任务明细
     * 
     * @param ids 需要删除的生产任务明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionTaskDetailByIds(Long[] ids)
    {
        // 新增：检查是否存在关联的生产报工记录
        for (Long id : ids) {
            if (productionTaskDetailMapper.existsReportByTaskDetailId(id) > 0) {
                throw new ServiceException("生产任务明细ID：" + id + "存在关联的生产报工记录，不能删除！");
            }
        }

        productionTaskDetailMapper.deleteProductionProcessDetailByProductionTaskDetailIds(ids);
        log.warn("删除生产任务明细记录, IDS: " + Arrays.asList(ids));
        return productionTaskDetailMapper.deleteProductionTaskDetailByIds(ids);
    }

    /**
     * 删除生产任务明细信息
     * 
     * @param id 生产任务明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionTaskDetailById(Long id)
    {
        productionTaskDetailMapper.deleteProductionProcessDetailByProductionTaskDetailId(id);
        return productionTaskDetailMapper.deleteProductionTaskDetailById(id);
    }

    /**
     * 新增生产任务物料明细信息
     * 
     * @param productionTaskDetail 生产任务明细对象
     */
    public void insertProductionTaskMaterial(ProductionTaskDetail productionTaskDetail)
    {
        List<ProductionTaskMaterial> productionProcessDetailList = productionTaskDetail.getProductionTaskMaterialList();
        Long id = productionTaskDetail.getId();
        if (StringUtils.isNotNull(productionProcessDetailList))
        {
            for (ProductionTaskMaterial productionTaskMaterial : productionProcessDetailList)
            {
                productionTaskMaterial.setProductionTaskDetailId(id);
                productionTaskMaterialMapper.insertProductionTaskMaterial(productionTaskMaterial);
            }
        }
    }

    /**
     * 新增生产任务工序明细信息
     *
     * @param productionTaskDetail 生产任务明细对象
     */
    public void insertProductionTaskRoute(ProductionTaskDetail productionTaskDetail)
    {
        List<ProductionTaskRoute> productionTaskRouteList = productionTaskDetail.getProductionTaskRouteList();
        Long id = productionTaskDetail.getId();
        if (StringUtils.isNotNull(productionTaskRouteList))
        {
            for (ProductionTaskRoute productionTaskRoute : productionTaskRouteList)
            {
                productionTaskRoute.setProductionTaskDetailId(id);
                productionTaskRouteMapper.insertProductionTaskRoute(productionTaskRoute);
            }
        }
    }
}

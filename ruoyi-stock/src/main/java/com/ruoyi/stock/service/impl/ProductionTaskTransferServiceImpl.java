package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 生产任务转单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-07
 */
@Service
public class ProductionTaskTransferServiceImpl implements IProductionTaskTransferService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionTaskTransferServiceImpl.class);

    @Autowired
    private ProductionTaskTransferMapper productionTaskTransferMapper;

    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;

    @Autowired
    private ProductionTaskTransferRouteMapper productionTaskTransferRouteMapper;

    @Autowired
    private ProductionReportworkMapper productionReportworkMapper;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private CommonUnitConversionMapper commonUnitConversionMapper;

    @Autowired
    private IProductionPlanManagementService productionPlanManagementService;


    /**
     * 查询生产任务转单
     * 
     * @param id 生产任务转单主键
     * @return 生产任务转单
     */
    @Override
    public ProductionTaskTransfer selectProductionTaskTransferById(Long id)
    {
        ProductionTaskTransfer productionTaskTransfer = productionTaskTransferMapper.selectProductionTaskTransferById(id);
        if(null != productionTaskTransfer) {
            List<ProductionTaskTransferRoute> productionTaskTransferRouteList = productionTaskTransferRouteMapper.selectProductionTaskTransferRouteByProductionTaskTransferId(id);
            productionTaskTransfer.setProductionTaskTransferRouteList(productionTaskTransferRouteList);
        }
        return productionTaskTransfer;
    }

    /**
     * 根据生产任务明细ID查询获取生产任务转单
     * @param productionTaskDetailId
     * @return
     */
    @Override
    public ProductionTaskTransfer selectProductionTaskTransferByProductionTaskDetailId(Long productionTaskDetailId)
    {
        ProductionTaskTransfer productionTaskTransfer = productionTaskTransferMapper.selectProductionTaskTransferByProductionTaskDetailId(productionTaskDetailId);
        if(null != productionTaskTransfer) {
            List<ProductionTaskTransferRoute> productionTaskTransferRouteList = productionTaskTransferRouteMapper.selectProductionTaskTransferRouteByProductionTaskTransferId(productionTaskTransfer.getId());
            productionTaskTransfer.setProductionTaskTransferRouteList(productionTaskTransferRouteList);
        }
        return productionTaskTransfer;
    }

    /**
     * 查询生产任务转单列表
     * 
     * @param productionTaskTransfer 生产任务转单
     * @return 生产任务转单
     */
    @Override
    public List<ProductionTaskTransfer> selectProductionTaskTransferList(ProductionTaskTransfer productionTaskTransfer)
    {
        return productionTaskTransferMapper.selectProductionTaskTransferList(productionTaskTransfer);
    }

    /**
     * 新增生产任务转单
     * 
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionTaskTransfer(ProductionTaskTransfer productionTaskTransfer)
    {

        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionTaskTransfer.getProductionTaskDetailId());
        if(null == productionTaskDetail) {
            throw new ServiceException("未找到到生产任务明细, ID:" + productionTaskTransfer.getProductionTaskDetailId());
        }
        productionTaskTransfer.setProductionTaskDetailId(productionTaskDetail.getId());
        productionTaskTransfer.setProductionPlanId(productionTaskDetail.getProductionPlanId());
        productionTaskTransfer.setProductionOrder(productionTaskDetail.getProductionOrder());
        productionTaskTransfer.setMaterialId(productionTaskDetail.getMaterialId());
        productionTaskTransfer.setMaterialCode(productionTaskDetail.getMaterialCode());
        productionTaskTransfer.setMaterialType(productionTaskDetail.getMaterialType());
        productionTaskTransfer.setBomRouteId(productionTaskDetail.getBomRouteId());
        productionTaskTransfer.setBomRouteName(productionTaskDetail.getBomRouteName());
        productionTaskTransfer.setMaterialDescription(productionTaskDetail.getMaterialDescription());
        productionTaskTransfer.setProductNumber(productionTaskDetail.getProductCode());
        productionTaskTransfer.setMoldNumber(productionTaskDetail.getToolingNumber());
        productionTaskTransfer.setFactory(productionTaskDetail.getFactory());
        productionTaskTransfer.setWorkCenter(productionTaskDetail.getWorkCenter());

        if (Constants.BILL_STATUS_SUBMIT.equals(productionTaskTransfer.getDocumentStatus()) && StringUtils.isEmpty(productionTaskTransfer.getApprovalNumber())) {
            productionTaskTransfer.setApprovalNumber(assistService.getAndUpdateProductionTaskTransferNo());
        }

        int rows = productionTaskTransferMapper.insertProductionTaskTransfer(productionTaskTransfer);

        insertProductionTaskTransferMaterial(productionTaskTransfer, productionTaskDetail, true);
        insertProductionTaskTransferRoute(productionTaskTransfer, productionTaskDetail, true);

        return rows;
    }

    /**
     * 撤回删除生产任务明细
     * @param productionTaskTransfer
     * @param productionTaskDetail
     */
    private void recallProductionTaskDetail(ProductionTaskTransfer productionTaskTransfer, ProductionTaskDetail productionTaskDetail) {
        ProductionTaskDetail productionTaskDetailDB = productionTaskDetailMapper.selectProductionTaskDetailByProductionTaskTransferId(productionTaskTransfer.getId());
        if(null == productionTaskDetailDB){
            throw new ServiceException("反审错误， 未找到生产明细， 转单ID："+ productionTaskTransfer.getId());
        }

        ProductionReportwork productionReportwork = productionReportworkMapper.selectProductionReportworkByProductionTaskDetailId(productionTaskDetailDB.getId(), Constants.REPORTWORK_PRODUCTION);
        if(null != productionReportwork) {
            throw new ServiceException("存在报工数据，不能反审！");
        }

        // 修改转单后的生产数
        productionTaskDetail.setProductionQuantity(productionTaskDetail.getProductionQuantity().add(productionTaskDetailDB.getProductionQuantity()));
        // 转单后的生产PC数
        productionTaskDetail.setProductionPcQuantity(productionTaskDetail.getOriginalPcOrderQuantity() + productionTaskDetailDB.getProductionPcQuantity());
        // 转单后的剩余生产数 = 原生产数-已生产数-转单数 => 修改为： 生产数 - 已生产数
        productionTaskDetail.setRemainingQuantity(productionTaskDetail.getProductionQuantity().subtract(productionTaskDetail.getProducedQuantity()));
        productionTaskDetailMapper.updateProductionTaskDetail(productionTaskDetail);

        // 删除已生成的任务明细
        productionTaskDetailMapper.deleteProductionTaskDetailById(productionTaskDetailDB.getId());
    }

    /**
     * 生成生产任务明细
     * @param productionTaskTransfer
     * @param productionTaskDetail
     * @param isMatchMaterial
     * @param isMatchRoute
     */
    private void generateProductionTaskDetail(ProductionTaskTransfer productionTaskTransfer, ProductionTaskDetail productionTaskDetail, boolean isMatchMaterial, boolean isMatchRoute) {
        if(isMatchMaterial && isMatchRoute){
            // 全部转单
            productionTaskDetail.setFactory(productionTaskTransfer.getTransferFactory());
            productionTaskDetail.setWorkCenter(productionTaskTransfer.getTransferWorkCenter());
            productionTaskDetail.setProductionQuantity(BigDecimal.ZERO);
            productionTaskDetail.setProductionPcQuantity(0L);
            productionTaskDetailMapper.updateProductionTaskDetail(productionTaskDetail);
        }else {
            ProductionTaskDetail convertProductionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailByProductionTaskTransferId(productionTaskTransfer.getId());
            BigDecimal pcProductionRate = new BigDecimal(1);
            if(null != convertProductionTaskDetail) {
                // 部分转单(多次转单）
                // 更新转单信息
                convertProductionTaskDetail.setProductionQuantity(productionTaskTransfer.getTransferQuantity() == null ? BigDecimal.ZERO : productionTaskTransfer.getTransferQuantity());
                convertProductionTaskDetail.setProducedQuantity(BigDecimal.ZERO);
                convertProductionTaskDetail.setProductionOrderProgress("0%");
                convertProductionTaskDetail.setRemainingQuantity(convertProductionTaskDetail.getProductionQuantity());
                // 获取PC转换数
//                pcProductionRate = getPcQuantity(productionTaskDetail, commonUnitConversions, convertProductionTaskDetail);
//                convertProductionTaskDetail.setProductionPcQuantity(pcProductionRate.setScale(0, RoundingMode.UP).longValue());
                // 转单的生产PC数 = 转单生产数 / 原生产数 * 原生产PC数
                pcProductionRate = convertProductionTaskDetail.getProductionQuantity().divide(productionTaskDetail.getProductionQuantity(), 4, RoundingMode.UP);
                BigDecimal convertPcProductionQuantity  = pcProductionRate.multiply(new BigDecimal(productionTaskDetail.getProductionPcQuantity()));
                convertProductionTaskDetail.setProductionPcQuantity(convertPcProductionQuantity.setScale(0, RoundingMode.UP).longValue());

                convertProductionTaskDetail.setProductionTaskTransferId(productionTaskTransfer.getId());
                convertProductionTaskDetail.setModificationDate(new Date());
                convertProductionTaskDetail.setModifier(productionTaskTransfer.getCreator());
                productionTaskDetailMapper.updateProductionTaskDetail(convertProductionTaskDetail);
            }else {
                // 新增转单信息（首次转单）
                convertProductionTaskDetail = new ProductionTaskDetail();
                BeanUtils.copyProperties(productionTaskDetail, convertProductionTaskDetail, "id");
                convertProductionTaskDetail.setProductionQuantity(productionTaskTransfer.getTransferQuantity() == null ? BigDecimal.ZERO  : productionTaskTransfer.getTransferQuantity());
                convertProductionTaskDetail.setProducedQuantity(BigDecimal.ZERO );
                convertProductionTaskDetail.setProductionOrderProgress("0%");
                convertProductionTaskDetail.setRemainingQuantity(convertProductionTaskDetail.getProductionQuantity());
                convertProductionTaskDetail.setProductionTaskTransferId(productionTaskTransfer.getId());
                convertProductionTaskDetail.setFactory(productionTaskTransfer.getTransferFactory());
                convertProductionTaskDetail.setWorkCenter(productionTaskTransfer.getTransferWorkCenter());
                if(DecimalUtil.isNullOrZero(productionTaskTransfer.getTransferUnitPrice())) {
                    // 更新工序单价
                    productionPlanManagementService.getBomProcessPrice(convertProductionTaskDetail);
                }else {
                    convertProductionTaskDetail.setUnitPrice(productionTaskTransfer.getTransferUnitPrice());
                }

                // 获取PC转换数
//                pcProductionRate = getPcQuantity(productionTaskDetail, commonUnitConversions, convertProductionTaskDetail);
//                convertProductionTaskDetail.setProductionPcQuantity(pcProductionRate.setScale(0, RoundingMode.UP).longValue());

                // 转单的生产PC数 = 转单生产数 / 原生产数 * 原生产PC数
                pcProductionRate = convertProductionTaskDetail.getProductionQuantity().divide(productionTaskDetail.getProductionQuantity(), 4, RoundingMode.UP);
                BigDecimal convertPcProductionQuantity  = pcProductionRate.multiply(new BigDecimal(productionTaskDetail.getProductionPcQuantity()));
                convertProductionTaskDetail.setProductionPcQuantity(convertPcProductionQuantity.setScale(0, RoundingMode.UP).longValue());


                convertProductionTaskDetail.setCreationDate(new Date());
                convertProductionTaskDetail.setModificationDate(new Date());
                convertProductionTaskDetail.setCreator(productionTaskTransfer.getCreator());
                productionTaskDetailMapper.insertProductionTaskDetail(convertProductionTaskDetail);

                // 修改转单后的生产数
                productionTaskDetail.setProductionQuantity(productionTaskDetail.getProductionQuantity().subtract(convertProductionTaskDetail.getProductionQuantity()));
                if(productionTaskDetail.getProductionQuantity().compareTo(BigDecimal.ZERO) < 0) {
                    throw new ServiceException("转单数量：" + convertProductionTaskDetail.getProductionQuantity() + ", 超过生产数：" + productionTaskDetail.getProductionQuantity());
                }
                // 转单后的生产PC数
                productionTaskDetail.setProductionPcQuantity(productionTaskDetail.getProductionPcQuantity() - convertProductionTaskDetail.getProductionPcQuantity());
                // 转单后的剩余生产数 = 原生产数-已生产数-转单数 => 修改为： 生产数 - 已生产数
                productionTaskDetail.setRemainingQuantity(productionTaskDetail.getProductionQuantity().subtract(productionTaskDetail.getProducedQuantity()));
                productionTaskDetailMapper.updateProductionTaskDetail(productionTaskDetail);
            }

        }
    }

    /**
     * 获取PC转换数
     * @param productionTaskDetail
     * @param commonUnitConversions
     * @param convertProductionTaskDetail
     * @return
     */
    private BigDecimal getPcQuantity(ProductionTaskDetail productionTaskDetail, List<CommonUnitConversion> commonUnitConversions, ProductionTaskDetail convertProductionTaskDetail) {
        BigDecimal pcProductionRate;
        BomMain bom = bomMainService.selectBomMainByCodeNoDetails(productionTaskDetail.getMaterialCode());
        if(null == bom) {
            throw new ServiceException("未找到对应的物料编码: " + productionTaskDetail.getMaterialCode());
        }
        getFixedCommonUnit(bom.getProductionUnit());

        UnitConversion unitConversion = unitConversionMapper.selectUnitConversionByMaterialCode(bom.getMaterialCode(), bom.getBasicUnit(), bom.getProductionUnit());
        // 转单的生产PC数 = 转单生产数  * 单位转换数
        if(null == unitConversion) {
            BigDecimal commonUnit = getConvertUnit(commonUnitConversions, bom.getProductionUnit(), bom.getBasicUnit());
            if(null == commonUnit) {
                throw new ServiceException("未能找到基础单位转化数据: "+ bom.getProductionUnit() + "->" + bom.getBasicUnit());
            }
            pcProductionRate = convertProductionTaskDetail.getProductionQuantity().multiply(commonUnit);
        }else {
            BigDecimal conversionRate = new BigDecimal(unitConversion.getConversionRate() == null ? "1": unitConversion.getConversionRate());
            pcProductionRate = convertProductionTaskDetail.getProductionQuantity().multiply(conversionRate);
        }
        return pcProductionRate;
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

        return null;
    }


    /**
     * 获取普通单位转换的比率
     * @param commonUnitConversions
     * @param unit
     * @param dest
     * @return
     */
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


    /**
     * 修改生产任务转单
     * 
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionTaskTransfer(ProductionTaskTransfer productionTaskTransfer)
    {
        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionTaskTransfer.getProductionTaskDetailId());
        if(null == productionTaskDetail) {
            return 0;
        }
        if (Constants.BILL_STATUS_SUBMIT.equals(productionTaskTransfer.getDocumentStatus()) && StringUtils.isEmpty(productionTaskTransfer.getApprovalNumber())) {
            productionTaskTransfer.setApprovalNumber(assistService.getAndUpdateProductionTaskTransferNo());
        }
        productionTaskTransfer.setProductionTaskDetailId(productionTaskDetail.getId());
        productionTaskTransfer.setProductionPlanId(productionTaskDetail.getProductionPlanId());
        productionTaskTransfer.setProductionOrder(productionTaskDetail.getProductionOrder());
        productionTaskTransfer.setMaterialId(productionTaskDetail.getMaterialId());
        productionTaskTransfer.setMaterialCode(productionTaskDetail.getMaterialCode());
        productionTaskTransfer.setMaterialType(productionTaskDetail.getMaterialType());
        productionTaskTransfer.setBomRouteId(productionTaskDetail.getBomRouteId());
        productionTaskTransfer.setBomRouteName(productionTaskDetail.getBomRouteName());
        productionTaskTransfer.setMaterialDescription(productionTaskDetail.getMaterialDescription());
        productionTaskTransfer.setProductNumber(productionTaskDetail.getProductCode());
        productionTaskTransfer.setMoldNumber(productionTaskDetail.getToolingNumber());
        productionTaskTransfer.setFactory(productionTaskDetail.getFactory());
        productionTaskTransfer.setWorkCenter(productionTaskDetail.getWorkCenter());
        productionTaskTransferMapper.deleteProductionTaskTransferMaterialByProductionTaskTransferId(productionTaskTransfer.getId());
        insertProductionTaskTransferMaterial(productionTaskTransfer, productionTaskDetail, true);
        productionTaskTransferMapper.deleteProductionTaskTransferRouteByProductionTaskTransferId(productionTaskTransfer.getId());
        insertProductionTaskTransferRoute(productionTaskTransfer, productionTaskDetail, true);
        return productionTaskTransferMapper.updateProductionTaskTransfer(productionTaskTransfer);
    }

    /**
     * 更新表单状态
     * @param  productionTaskTransfer 生产任务转单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ProductionTaskTransfer productionTaskTransfer, String opt){
        ProductionTaskTransfer updateProductionTaskTransfer = new ProductionTaskTransfer();
        updateProductionTaskTransfer.setId(productionTaskTransfer.getId());
        updateProductionTaskTransfer.setDocumentStatus(productionTaskTransfer.getDocumentStatus());
        updateProductionTaskTransfer.setUpdateBy(productionTaskTransfer.getUpdateBy());
        updateProductionTaskTransfer.setUpdateTime(productionTaskTransfer.getUpdateTime());
        updateProductionTaskTransfer.setApprover(productionTaskTransfer.getApprover());
        updateProductionTaskTransfer.setApprovalDate(productionTaskTransfer.getApprovalDate());
        return productionTaskTransferMapper.updateProductionTaskTransfer(productionTaskTransfer);
    }

    @Transactional
    @Override
    public int approveProductionTaskTransfer(ProductionTaskTransfer productionTaskTransfer, String opt){
        ProductionTaskTransfer updateProductionTaskTransfer = new ProductionTaskTransfer();
        updateProductionTaskTransfer.setId(productionTaskTransfer.getId());
        updateProductionTaskTransfer.setDocumentStatus(productionTaskTransfer.getDocumentStatus());
        updateProductionTaskTransfer.setUpdateBy(productionTaskTransfer.getUpdateBy());
        updateProductionTaskTransfer.setUpdateTime(productionTaskTransfer.getUpdateTime());
        updateProductionTaskTransfer.setApprover(productionTaskTransfer.getApprover());
        updateProductionTaskTransfer.setApprovalDate(productionTaskTransfer.getApprovalDate());

        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionTaskTransfer.getProductionTaskDetailId());
        if(null == productionTaskDetail) {
            throw new ServiceException("未找到到生产任务明细, ID:" + productionTaskTransfer.getProductionTaskDetailId());
        }

        boolean isMatchMaterial = insertProductionTaskTransferMaterial(productionTaskTransfer, productionTaskDetail, false);
        boolean isMatchRoute =  insertProductionTaskTransferRoute(productionTaskTransfer, productionTaskDetail, false);
        if (Constants.BILL_STATUS_APPROVED.equals(productionTaskTransfer.getDocumentStatus())){
            // 审批通过
            generateProductionTaskDetail(productionTaskTransfer, productionTaskDetail, isMatchMaterial, isMatchRoute);
        }else if(Constants.BILL_STATUS_REJECTED.equals(productionTaskTransfer.getDocumentStatus())) {
            // 反审
            recallProductionTaskDetail(productionTaskTransfer, productionTaskDetail);
        }
        productionTaskTransferMapper.updateProductionTaskTransfer(updateProductionTaskTransfer);
        return 1;
    }


    /**
     * 修改生产任务转单
     *
     * @param productionTaskTransfer 生产任务转单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionTaskTransferWithoutNullCheck(ProductionTaskTransfer productionTaskTransfer)
    {
        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionTaskTransfer.getProductionTaskDetailId());
        if(null == productionTaskDetail) {
            throw new ServiceException("未找到到生产任务明细, ID:" + productionTaskTransfer.getProductionTaskDetailId());
        }
        if (Constants.BILL_STATUS_SUBMIT.equals(productionTaskTransfer.getDocumentStatus()) && StringUtils.isEmpty(productionTaskTransfer.getApprovalNumber())) {
            productionTaskTransfer.setApprovalNumber(assistService.getAndUpdateProductionTaskTransferNo());
        }
        productionTaskTransfer.setProductionTaskDetailId(productionTaskDetail.getId());
        productionTaskTransfer.setProductionPlanId(productionTaskDetail.getProductionPlanId());
        productionTaskTransfer.setProductionOrder(productionTaskDetail.getProductionOrder());
        productionTaskTransfer.setMaterialId(productionTaskDetail.getMaterialId());
        productionTaskTransfer.setMaterialCode(productionTaskDetail.getMaterialCode());
        productionTaskTransfer.setMaterialType(productionTaskDetail.getMaterialType());
        productionTaskTransfer.setBomRouteId(productionTaskDetail.getBomRouteId());
        productionTaskTransfer.setBomRouteName(productionTaskDetail.getBomRouteName());
        productionTaskTransfer.setMaterialDescription(productionTaskDetail.getMaterialDescription());
        productionTaskTransfer.setProductNumber(productionTaskDetail.getProductCode());
        productionTaskTransfer.setMoldNumber(productionTaskDetail.getToolingNumber());
        productionTaskTransfer.setFactory(productionTaskDetail.getFactory());
        productionTaskTransfer.setWorkCenter(productionTaskDetail.getWorkCenter());
        productionTaskTransferMapper.deleteProductionTaskTransferMaterialByProductionTaskTransferId(productionTaskTransfer.getId());
        insertProductionTaskTransferMaterial(productionTaskTransfer, productionTaskDetail, true);
        productionTaskTransferMapper.deleteProductionTaskTransferRouteByProductionTaskTransferId(productionTaskTransfer.getId());
        insertProductionTaskTransferRoute(productionTaskTransfer, productionTaskDetail, true);
        return productionTaskTransferMapper.updateProductionTaskTransferWithoutNullCheck(productionTaskTransfer);
    }


    /**
     * 批量删除生产任务转单
     * 
     * @param ids 需要删除的生产任务转单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionTaskTransferByIds(Long[] ids)
    {
        productionTaskTransferMapper.deleteProductionTaskTransferMaterialByProductionTaskTransferIds(ids);
        for(Long id : ids) {
            productionTaskTransferMapper.deleteProductionTaskTransferRouteByProductionTaskTransferId(id);
        }
        return productionTaskTransferMapper.deleteProductionTaskTransferByIds(ids);
    }

    /**
     * 删除生产任务转单信息
     * 
     * @param id 生产任务转单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionTaskTransferById(Long id)
    {
        productionTaskTransferMapper.deleteProductionTaskTransferMaterialByProductionTaskTransferId(id);
        return productionTaskTransferMapper.deleteProductionTaskTransferById(id);
    }

    /**
     * 新增转单物料明细信息
     * 
     * @param productionTaskTransfer 生产任务转单对象
     */
    public boolean insertProductionTaskTransferMaterial(ProductionTaskTransfer productionTaskTransfer,
                                                        ProductionTaskDetail productionTaskDetail, boolean needUpdate)
    {
        List<ProductionTaskTransferMaterial> productionTaskTransferMaterialList = productionTaskTransfer.getProductionTaskTransferMaterialList();
        Long id = productionTaskTransfer.getId();
        BigDecimal productionDemandQuantity = new BigDecimal(0);
        BigDecimal transferDemandQuantity = new BigDecimal(0);
        if (StringUtils.isNotNull(productionTaskTransferMaterialList))
        {
            List<ProductionTaskTransferMaterial> list = new ArrayList<ProductionTaskTransferMaterial>();
            for (ProductionTaskTransferMaterial productionTaskTransferMaterial : productionTaskTransferMaterialList)
            {
                productionTaskTransferMaterial.setProductionTaskTransferId(id);
                productionTaskTransferMaterial.setProductionTaskDetailId(productionTaskDetail.getId());
                productionTaskTransferMaterial.setProductNumber(productionTaskDetail.getProductCode());
                productionTaskTransferMaterial.setMaterialId(productionTaskDetail.getMaterialId());
                productionTaskTransferMaterial.setCreator(productionTaskTransfer.getCreator());
                productionTaskTransferMaterial.setCreationDate(productionTaskTransfer.getCreationDate());
                productionDemandQuantity = productionDemandQuantity.add(productionTaskTransferMaterial.getProductionDemand());
                transferDemandQuantity = transferDemandQuantity.add(productionTaskTransferMaterial.getTransferProductionDemand());
                list.add(productionTaskTransferMaterial);
            }
            if (list.size() > 0 && needUpdate)
            {
                productionTaskTransferMapper.batchProductionTaskTransferMaterial(list);
            }
        }

        return productionDemandQuantity.equals(transferDemandQuantity);
    }

    /**
     * 新增转单物料工序信息
     *
     * @param productionTaskTransfer 生产任务转单对象
     */
    @Transactional
    public boolean insertProductionTaskTransferRoute(ProductionTaskTransfer productionTaskTransfer,
                                                     ProductionTaskDetail productionTaskDetail,
                                                     boolean needUpdate)
    {
        List<ProductionTaskTransferRoute> productionTaskTransferRouteList = productionTaskTransfer.getProductionTaskTransferRouteList();
        Long id = productionTaskTransfer.getId();
        BigDecimal productionDemandQuantity = new BigDecimal(0);
        BigDecimal transferDemandQuantity = new BigDecimal(0);
        if (StringUtils.isNotNull(productionTaskTransferRouteList))
        {
            for (ProductionTaskTransferRoute productionTaskTransferRoute : productionTaskTransferRouteList)
            {
                productionTaskTransferRoute.setProductionTaskTransferId(id);
                productionTaskTransferRoute.setProductionTaskDetailId(productionTaskDetail.getId());
                productionTaskTransferRoute.setProductNumber(productionTaskDetail.getProductCode());
                productionTaskTransferRoute.setMoldCode(productionTaskDetail.getToolingNumber());
                productionTaskTransferRoute.setCreator(productionTaskTransfer.getCreator());
                productionTaskTransferRoute.setCreationDate(productionTaskTransfer.getCreationDate());
                productionDemandQuantity = productionDemandQuantity.add(productionTaskTransferRoute.getProductionDemandQuantity());
                transferDemandQuantity = transferDemandQuantity.add(productionTaskTransferRoute.getTransferDemandQuantity());
                if(needUpdate) {
                    productionTaskTransferRouteMapper.insertProductionTaskTransferRoute(productionTaskTransferRoute);
                }
            }
        }
        return productionDemandQuantity.equals(transferDemandQuantity);
    }

}

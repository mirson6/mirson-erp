package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.DynamicSource;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.OutsourcingProcessingOrdersMapper;
import com.ruoyi.stock.mapper.ProductionTaskDetailMapper;
import com.ruoyi.stock.mapper.ProductionTaskDetailOutsourcingMapper;
import com.ruoyi.stock.mapper.WarehouseOutboundMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IOutsourcingProcessingOrdersService;
import com.ruoyi.stock.service.IWarehouseOutboundService;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 委外加工单Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-14
 */
@Service
public class OutsourcingProcessingOrdersServiceImpl implements IOutsourcingProcessingOrdersService 
{
    private static final Logger log = LoggerFactory.getLogger(OutsourcingProcessingOrdersServiceImpl.class);

    @Autowired
    private OutsourcingProcessingOrdersMapper outsourcingProcessingOrdersMapper;

    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private ProductionTaskDetailOutsourcingMapper productionTaskDetailOutsourcingMapper;

    @Autowired
    private IWarehouseOutboundService warehouseOutboundService;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private WarehouseOutboundMapper warehouseOutboundMapper;

    /**
     * 查询委外加工单
     * 
     * @param id 委外加工单主键
     * @return 委外加工单
     */
    @Override
    public OutsourcingProcessingOrders selectOutsourcingProcessingOrdersById(Long id)
    {
        return outsourcingProcessingOrdersMapper.selectOutsourcingProcessingOrdersById(id);
    }

    /**
     * 查询委外加工单列表
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 委外加工单
     */
    @Override
    public List<OutsourcingProcessingOrders> selectOutsourcingProcessingOrdersList(OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        return outsourcingProcessingOrdersMapper.selectOutsourcingProcessingOrdersList(outsourcingProcessingOrders);
    }


    /**
     * 生成导出的表单
     *
     * @param ids
     * @param params
     * @return
     */
    @Override
    public Workbook generateExportWorkbook(Long[] ids, String layoutStyle, OutsourcingProcessingOrders params) {

        List<OutsourcingProcessingOrders>  outsourcingProcessingOrdersList = new ArrayList<OutsourcingProcessingOrders>();
        if(ids == null || ids.length < 1) {
            outsourcingProcessingOrdersList = outsourcingProcessingOrdersMapper.selectOutsourcingProcessingOrdersList(params);
        }else {
            for(Long id : ids) {
                OutsourcingProcessingOrders outsourcingProcessingOrders = outsourcingProcessingOrdersMapper.selectOutsourcingProcessingOrdersById(id);
                if(null == outsourcingProcessingOrders) {
                    throw new ServiceException("未找到委外加工单, ID: " + id);
                }
                outsourcingProcessingOrdersList.add(outsourcingProcessingOrders);

            }
        }

        if(outsourcingProcessingOrdersList.size() < 0) {
            throw new ServiceException("未找到委外加工单数据!");
        }

        String fileName = "委外加工单";
        String factory = "";
        List<Map<String, String>> dataList = new ArrayList<>();
        for(OutsourcingProcessingOrders processingOrders : outsourcingProcessingOrdersList) {
            if(StringUtils.isEmpty(factory)) {
                factory = processingOrders.getOutsourcedProcessingPoint();
            }
            List<OutsourcingProcessingOrdersDetails>  ordersDetailsList = processingOrders.getOutsourcingProcessingOrdersDetailsList();
            if(null != ordersDetailsList && ordersDetailsList.size() > 0) {
                for(OutsourcingProcessingOrdersDetails ordersDetails : ordersDetailsList) {
                    Map<String, String> rowMap = new HashMap<>();
                    rowMap.put("outsourcingOrderNumber", ordersDetails.getOutsourcingOrderNumber());
                    rowMap.put("materialCode", ordersDetails.getMaterialCode());
                    BomMain bomMain = bomMainService.selectBomMainByCode(ordersDetails.getMaterialCode());
                    if(null == bomMain) {
                        throw new ServiceException("未找到物料信息, 物料编码: " + bomMain.getMaterialCode());
                    }
                    rowMap.put("oldMoldNo", bomMain.getOldMoldNo());
                    rowMap.put("salesColor", bomMain.getSalesColor());
                    rowMap.put("currentIssueQuantity", StringUtils.cvtStr(ordersDetails.getCurrentIssueQuantity()));
                    rowMap.put("unit", ordersDetails.getUnit());
                    rowMap.put("remarks", ordersDetails.getRemarks());
                    rowMap.put("fileName", fileName);
                    dataList.add(rowMap);
                }
            }

        }

        Map<String, String> staticSource = new HashMap<>();
        staticSource.put("factory", factory);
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
     * 新增委外加工单
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertOutsourcingProcessingOrders(OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        outsourcingProcessingOrders.setProductionStatus(Constants.PRODCUTION_STATUS_NON_ISSUE);
        int rows = outsourcingProcessingOrdersMapper.insertOutsourcingProcessingOrders(outsourcingProcessingOrders);
        insertOutsourcingProcessingOrdersDetails(outsourcingProcessingOrders);
        return rows;
    }

    /**
     * 修改委外加工单
     * 
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOutsourcingProcessingOrders(OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        outsourcingProcessingOrdersMapper.deleteOutsourcingProcessingOrdersDetailsByOutsourcingProcessingOrdersId(outsourcingProcessingOrders.getId());
        insertOutsourcingProcessingOrdersDetails(outsourcingProcessingOrders);
        return outsourcingProcessingOrdersMapper.updateOutsourcingProcessingOrders(outsourcingProcessingOrders);
    }

    /**
     * 更新表单状态
     * @param  outsourcingProcessingOrders 委外加工单
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(OutsourcingProcessingOrders outsourcingProcessingOrders, String opt){
        OutsourcingProcessingOrders updateOutsourcingProcessingOrders = new OutsourcingProcessingOrders();
        updateOutsourcingProcessingOrders.setId(outsourcingProcessingOrders.getId());
        updateOutsourcingProcessingOrders.setFormStatus(outsourcingProcessingOrders.getFormStatus());
        updateOutsourcingProcessingOrders.setUpdateBy(outsourcingProcessingOrders.getUpdateBy());
        updateOutsourcingProcessingOrders.setUpdateTime(outsourcingProcessingOrders.getUpdateTime());
        updateOutsourcingProcessingOrders.setApprover(outsourcingProcessingOrders.getApprover());
        updateOutsourcingProcessingOrders.setApprovalDate(outsourcingProcessingOrders.getApprovalDate());
        return outsourcingProcessingOrdersMapper.updateOutsourcingProcessingOrders(updateOutsourcingProcessingOrders);
    }

    @Transactional
    @Override
    public int approve(OutsourcingProcessingOrders outsourcingProcessingOrders, String opt){
        OutsourcingProcessingOrders processingOrders = outsourcingProcessingOrdersMapper.selectOutsourcingProcessingOrdersById(outsourcingProcessingOrders.getId());
        if(null != processingOrders) {
            if(!"Y".equalsIgnoreCase(opt)) {
                // 反审
                if(Constants.PRODCUTION_STATUS_ISSUE.equals(processingOrders.getFormStatus())) {
                    // 已发料， 不允许反审
                    throw new ServiceException("该委外加工单已发料， 不允许反审。");
                }
            }
        }
        return updateFormStatus(outsourcingProcessingOrders, opt);
    }

    /**
     * 生产发料
     * @param outsourcingProcessingOrders
     */
    private List<ProductionTaskDetailOutsourcing> issueMaterialQuantity(OutsourcingProcessingOrders outsourcingProcessingOrders) {
//        ProductionTaskDetail taskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(outsourcingProcessingOrders.getProductionTaskDetailId());
        List<ProductionTaskDetailOutsourcing> productionTaskDetailOutsourcingsList = productionTaskDetailOutsourcingMapper.selectProductionTaskDetailOutsourcingListByProductionTaskDetailId(outsourcingProcessingOrders.getProductionTaskDetailId());
        if(null == productionTaskDetailOutsourcingsList || productionTaskDetailOutsourcingsList.size() < 1 ) {
            // 之前没有发料记录， 新增
            for (OutsourcingProcessingOrdersDetails outsourcingProcessingOrdersDetails : outsourcingProcessingOrders.getOutsourcingProcessingOrdersDetailsList()) {
                ProductionTaskDetailOutsourcing taskDetailOutsourcing = new ProductionTaskDetailOutsourcing();
                if(outsourcingProcessingOrdersDetails.getCurrentIssueQuantity().compareTo(outsourcingProcessingOrdersDetails.getRequiredQuantity()) > 0) {
                    // 本次出库数 + 已出库数 > 需求数
                    throw new ServiceException("本次出库数 > 需求数, 物料编码：" + outsourcingProcessingOrdersDetails.getMaterialCode());
                }
                BeanUtils.copyProperties(outsourcingProcessingOrdersDetails, taskDetailOutsourcing, "id");
                taskDetailOutsourcing.setProductionTaskDetailId(outsourcingProcessingOrders.getProductionTaskDetailId());
                // 已出库数等于本次出库数
                taskDetailOutsourcing.setIssuedQuantity(outsourcingProcessingOrdersDetails.getCurrentIssueQuantity());
                // 待出库数
                taskDetailOutsourcing.setPendingQuantity(taskDetailOutsourcing.getRequiredQuantity().subtract(taskDetailOutsourcing.getIssuedQuantity()));
                taskDetailOutsourcing.setPendingQuantity(taskDetailOutsourcing.getPendingQuantity().compareTo(new BigDecimal(0)) < 0 ? new BigDecimal(0) : taskDetailOutsourcing.getPendingQuantity());
                taskDetailOutsourcing.setModifier(outsourcingProcessingOrders.getModifier());
                taskDetailOutsourcing.setModificationTime(outsourcingProcessingOrders.getModificationTime());
                productionTaskDetailOutsourcingMapper.insertProductionTaskDetailOutsourcing(taskDetailOutsourcing);

                outsourcingProcessingOrdersDetails.setIssuedQuantity(outsourcingProcessingOrdersDetails.getIssuedQuantity().add(outsourcingProcessingOrdersDetails.getCurrentIssueQuantity()));
                outsourcingProcessingOrdersDetails.setCurrentIssueQuantity(outsourcingProcessingOrdersDetails.getRequiredQuantity().subtract(outsourcingProcessingOrdersDetails.getIssuedQuantity()));
                outsourcingProcessingOrdersDetails.setPendingQuantity(taskDetailOutsourcing.getPendingQuantity());
            }

        }else {
            // 存在记录
            for (ProductionTaskDetailOutsourcing taskDetailOutsourcing : productionTaskDetailOutsourcingsList) {
                OutsourcingProcessingOrdersDetails processingOrdersDetails = getOutsourcingProcessingOrdersDetailsByMaterialId(outsourcingProcessingOrders.getOutsourcingProcessingOrdersDetailsList(), taskDetailOutsourcing.getMaterialId());
                if(processingOrdersDetails.getCurrentIssueQuantity().add(taskDetailOutsourcing.getIssuedQuantity()).compareTo(taskDetailOutsourcing.getRequiredQuantity()) > 0) {
                    // 本次出库数 + 已出库数 > 需求数
                    throw new ServiceException("本次出库数 + 已出库数 > 需求数, 物料编码：" + taskDetailOutsourcing.getMaterialCode());
                }
                // 已出库数等于本次出库数
                taskDetailOutsourcing.setIssuedQuantity(taskDetailOutsourcing.getIssuedQuantity().add(processingOrdersDetails.getCurrentIssueQuantity()));
                // 待出库数
                taskDetailOutsourcing.setPendingQuantity(taskDetailOutsourcing.getRequiredQuantity().subtract(taskDetailOutsourcing.getIssuedQuantity()));
                taskDetailOutsourcing.setPendingQuantity(taskDetailOutsourcing.getPendingQuantity().compareTo(new BigDecimal(0)) < 0 ? new BigDecimal(0) : taskDetailOutsourcing.getPendingQuantity());
                taskDetailOutsourcing.setModifier(outsourcingProcessingOrders.getModifier());
                taskDetailOutsourcing.setModificationTime(outsourcingProcessingOrders.getModificationTime());
                productionTaskDetailOutsourcingMapper.updateProductionTaskDetailOutsourcing(taskDetailOutsourcing);

                processingOrdersDetails.setIssuedQuantity(taskDetailOutsourcing.getIssuedQuantity());
                processingOrdersDetails.setCurrentIssueQuantity(processingOrdersDetails.getRequiredQuantity().subtract(processingOrdersDetails.getIssuedQuantity()));
                processingOrdersDetails.setPendingQuantity(taskDetailOutsourcing.getPendingQuantity());
            }
        }

        return productionTaskDetailOutsourcingsList;
    }

    /**
     * 根据物料ID获取生产任务明细委外记录对象
     * @param outsourcingProcessingOrdersDetailsList
     * @param materialId
     * @return
     */
    private OutsourcingProcessingOrdersDetails getOutsourcingProcessingOrdersDetailsByMaterialId(List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList, Long materialId) {
        for(OutsourcingProcessingOrdersDetails outsourcingProcessingOrdersDetails: outsourcingProcessingOrdersDetailsList) {
            if(outsourcingProcessingOrdersDetails.getMaterialId().equals(materialId)) {
                return outsourcingProcessingOrdersDetails;
            }
        }
        return null;
    }

    /**
     * 生产发料
     *
     * @param userName
     * @return
     */
    @Override
    @Transactional
    public int productionIssue(OutsourcingProcessingOrders outsourcingProcessingOrders, String userName) {
        if(!Constants.BILL_STATUS_APPROVED.equals(outsourcingProcessingOrders.getFormStatus()) && !Constants.PRODCUTION_STATUS_ISSUE.equals(outsourcingProcessingOrders.getFormStatus())){
            throw new ServiceException("请先审批通过该委外加工单再进行发料。");
        }
        outsourcingProcessingOrders.setProductionStatus(Constants.PRODCUTION_STATUS_ISSUE);
        List<OutsourcingProcessingOrdersDetails> ordersDetailsList = outsourcingProcessingOrders.getOutsourcingProcessingOrdersDetailsList();
        Date curDate = new Date();
        if(null != ordersDetailsList && ordersDetailsList.size() > 0) {
            // 如果出库仓库相同， 进行分组
            Map<String, List<OutsourcingProcessingOrdersDetails>> map = ordersDetailsList.stream().filter(out -> out.getWarehouseForIssue()!=null)
                    .collect(Collectors.groupingBy(OutsourcingProcessingOrdersDetails::getWarehouseForIssue));
            if(map.size() < 1) {
                throw new ServiceException("生产发料失败，请检查出库仓库是否正确。");
            }
            // 遍历分组
            for (Map.Entry<String, List<OutsourcingProcessingOrdersDetails>> entry : map.entrySet()) {
                // 生产发料生成出库单
                WarehouseOutbound outbound = new WarehouseOutbound();
                BeanUtils.copyProperties(outsourcingProcessingOrders, outbound, "id", "outsourcingProcessingOrdersDetailsList");
                outbound.setOutboundNumber(assistService.getAndUpdateWarehouseOutBoundOrderNo());
                outbound.setWarehouseName(entry.getKey());
                outbound.setOutboundType("生产领料");
                outbound.setOutboundDate(curDate);
                outbound.setDocumentDate(curDate);
                outbound.setFormStatus(Constants.BILL_STATUS_SUBMIT);
                outbound.setOutsourcedOrderNumber(outsourcingProcessingOrders.getOutsourcingOrderNumber());
                outbound.setOutsourcingProcessingOrdersId(outsourcingProcessingOrders.getId());
                outbound.setStandardOrderNumber(outsourcingProcessingOrders.getStandardOrder());
                warehouseOutboundMapper.insertWarehouseOutbound(outbound);

                List<OutsourcingProcessingOrdersDetails> processingOrderDetails  = entry.getValue();
                if(null != processingOrderDetails && processingOrderDetails.size() > 0) {
                    List<WarehouseOutboundDetail> warehouseOutboundDetailList = new ArrayList<>();
                    outbound.setWarehouseOutboundDetailList(warehouseOutboundDetailList);
                    // 生成出库单明细数据
                    for (OutsourcingProcessingOrdersDetails processingOrdersDetails : processingOrderDetails) {
                        if(processingOrdersDetails.getCurrentIssueQuantity().add(processingOrdersDetails.getIssuedQuantity()).compareTo(processingOrdersDetails.getRequiredQuantity()) > 0) {
                            // 本次出库数 + 已出库数 > 需求数
                            throw new ServiceException("本次出库数 + 已出库数 > 需求数, 物料编码：" + processingOrdersDetails.getMaterialCode());
                        }
                        WarehouseOutboundDetail outboundDetail = new WarehouseOutboundDetail();
                        BeanUtils.copyProperties(processingOrdersDetails, outboundDetail, "id");
                        outboundDetail.setWarehouseOutboundId(outbound.getId());
                        outboundDetail.setInventoryQuantity(processingOrdersDetails.getInventoryQuantity());
                        outboundDetail.setOutboundQuantity(processingOrdersDetails.getCurrentIssueQuantity());
                        outboundDetail.setOutboundPerson(userName);
                        outboundDetail.setOutboundDate(curDate);
                        warehouseOutboundDetailList.add(outboundDetail);

                        // 更新委外加工明细的数量
                        processingOrdersDetails.setIssuedQuantity(processingOrdersDetails.getIssuedQuantity().add(processingOrdersDetails.getCurrentIssueQuantity()));
                        processingOrdersDetails.setCurrentIssueQuantity(processingOrdersDetails.getRequiredQuantity().subtract(processingOrdersDetails.getIssuedQuantity()));
                        processingOrdersDetails.setPendingQuantity(processingOrdersDetails.getCurrentIssueQuantity());
                        outsourcingProcessingOrdersMapper.updateOutsourcingProcessingOrdersDetailsQuantity(processingOrdersDetails);
                    }

                    warehouseOutboundMapper.batchWarehouseOutboundDetail(warehouseOutboundDetailList);

                }
            }

        }

        // 本次出库数返写
//        issueMaterialQuantity(outsourcingProcessingOrders);

        // 更新该生产订单关联的委外加工明细数量
//        outsourcingProcessingOrdersMapper.updateOutsourcingProcessingOrdersDetailsQuantity(outsourcingProcessingOrders.getProductionTaskDetailId());

        return outsourcingProcessingOrdersMapper.updateOutsourcingProcessingOrders(outsourcingProcessingOrders);
    }

    @Override
    public List<OutsourcingProcessingOrdersDetails> generateOutsourcingOrdersDetails(Long productionTaskDetailId) {
        ProductionTaskDetail taskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionTaskDetailId);
        List<ProductionTaskDetailOutsourcing> productionTaskDetailOutsourcingsList = productionTaskDetailOutsourcingMapper.selectProductionTaskDetailOutsourcingListByProductionTaskDetailId(productionTaskDetailId);

        BomMain bomMain = bomMainService.selectBomMainById(taskDetail.getMaterialId());
        if(null == bomMain) {
            throw new ServiceException("未找到物料编码: " + taskDetail.getMaterialCode());
        }
        List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList = new ArrayList<>();
        if(null != bomMain.getBomDetailList() && bomMain.getBomDetailList().size() > 0) {
            if(null == productionTaskDetailOutsourcingsList || productionTaskDetailOutsourcingsList.size() < 1) {
                // 之前没有记录
                for(BomDetail bomDetail: bomMain.getBomDetailList()){
                    generateProcessOrderDetails(taskDetail, outsourcingProcessingOrdersDetailsList, bomDetail, null, bomMain);
                }
            }else {
                // 之前存在记录
                for(BomDetail bomDetail: bomMain.getBomDetailList()){
                    generateProcessOrderDetails(taskDetail, outsourcingProcessingOrdersDetailsList, bomDetail, getProductionTaskDetailOutsourcingByMaterialId(productionTaskDetailOutsourcingsList, bomDetail.getComponentId()), bomMain);
                }
            }

        }
        return outsourcingProcessingOrdersDetailsList;
    }

    /**
     * 根据物料ID获取生产任务明细委外记录对象
     * @param productionTaskDetailOutsourcingsList
     * @param materialId
     * @return
     */
    private ProductionTaskDetailOutsourcing getProductionTaskDetailOutsourcingByMaterialId(List<ProductionTaskDetailOutsourcing> productionTaskDetailOutsourcingsList, Long materialId) {
        for(ProductionTaskDetailOutsourcing productionTaskDetailOutsourcing: productionTaskDetailOutsourcingsList) {
            if(productionTaskDetailOutsourcing.getMaterialId().equals(materialId)) {
                return productionTaskDetailOutsourcing;
            }
        }
        return null;
    }

    private void generateProcessOrderDetails(ProductionTaskDetail taskDetail, List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList,
                                             BomDetail bomDetail, ProductionTaskDetailOutsourcing detailOutsourcing, BomMain bomMain) {
        OutsourcingProcessingOrdersDetails ordersDetails = new OutsourcingProcessingOrdersDetails();
        ordersDetails.setProductionTaskDetailId(taskDetail.getId());
        ordersDetails.setStandardOrder(taskDetail.getStandardOrder());
        ordersDetails.setSalesItemNumber(taskDetail.getSalesNumber());
        ordersDetails.setMaterialId(bomMain.getId());
        ordersDetails.setMaterialType(bomMain.getMaterialType());
        ordersDetails.setMaterialCategory(bomMain.getMaterialCategory());
        ordersDetails.setMaterialCode(bomMain.getMaterialCode());
        ordersDetails.setMaterialDescription(bomMain.getMaterialDescription());
        ordersDetails.setComponentId(bomDetail.getComponentId());
        ordersDetails.setComponentType(bomDetail.getMaterialType());
        ordersDetails.setComponentCategory(bomDetail.getMaterialCategory());
        ordersDetails.setComponentCode(bomDetail.getComponentCode());
        ordersDetails.setComponentName(bomDetail.getComponentName());
        ordersDetails.setComponentDescription(bomDetail.getComponentDescription());
        ordersDetails.setUnit(taskDetail.getUnit());
        ordersDetails.setRequiredQuantity(taskDetail.getProductionQuantity());
        ordersDetails.setBasicUseQuantity(bomDetail.getBasicUseQuantity());
        ordersDetails.setBasicQuantity(bomDetail.getBasicQuantity());
        if(null != ordersDetails.getBasicUseQuantity() && null != ordersDetails.getBasicQuantity()) {
            if(bomDetail.getComponentLoss() == null ) {
                bomDetail.setComponentLoss(new BigDecimal(0));
            }
            BigDecimal perUsage = toOne(bomDetail.getBasicUseQuantity()).divide(toOne(bomDetail.getBasicQuantity()), 2, RoundingMode.HALF_UP).multiply(new BigDecimal(1).add(bomDetail.getComponentLoss()));
            ordersDetails.setUsage(perUsage);
        }else {
            ordersDetails.setUsage(new BigDecimal(1));
        }
        if(null != detailOutsourcing) {
            ordersDetails.setIssuedQuantity(detailOutsourcing.getIssuedQuantity());
        }else {
            ordersDetails.setIssuedQuantity(new BigDecimal(0));
        }
        BomMain detailMain = bomMainService.selectBomMainByIdNoRoute(bomDetail.getComponentId());
        if(null != detailMain) {
            // 查询库存数
            ordersDetails.setInventoryQuantity(detailMain.getInventoryQuantity());
        }
        ordersDetails.setCurrentIssueQuantity(new BigDecimal(0));
        ordersDetails.setCanBeFinishedQuantity(new BigDecimal(0));
        outsourcingProcessingOrdersDetailsList.add(ordersDetails);
    }

    private BigDecimal toOne(BigDecimal bigDecimal) {
        if(null == bigDecimal) {
            return new BigDecimal(1);
        }
        return bigDecimal;
    }

    /**
     * 修改委外加工单
     *
     * @param outsourcingProcessingOrders 委外加工单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateOutsourcingProcessingOrdersWithoutNullCheck(OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        outsourcingProcessingOrdersMapper.deleteOutsourcingProcessingOrdersDetailsByOutsourcingProcessingOrdersId(outsourcingProcessingOrders.getId());
        insertOutsourcingProcessingOrdersDetails(outsourcingProcessingOrders);
        return outsourcingProcessingOrdersMapper.updateOutsourcingProcessingOrdersWithoutNullCheck(outsourcingProcessingOrders);
    }

    @Transactional
    @Override
    public int submit(OutsourcingProcessingOrders outsourcingProcessingOrders, String opt, String username) {

        outsourcingProcessingOrders.setModifier(username);
        outsourcingProcessingOrders.setModificationTime(DateUtils.getNowDate());
        if(outsourcingProcessingOrders.getId() == null) {
            outsourcingProcessingOrders.setCreator(username);
            outsourcingProcessingOrders.setCreationTime(DateUtils.getNowDate());
            outsourcingProcessingOrders.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            // 生成委外订单号
            outsourcingProcessingOrders.setOutsourcingOrderNumber(assistService.getAndUpdateOutsourcingOrderNo(outsourcingProcessingOrders.getFactory()));
            return insertOutsourcingProcessingOrders(outsourcingProcessingOrders);
        }else {
            if("Y".equalsIgnoreCase(opt)) {
                outsourcingProcessingOrders.setFormStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                outsourcingProcessingOrders.setFormStatus(Constants.BILL_STATUS_INIT);
            }
            if(null == outsourcingProcessingOrders.getOutsourcingOrderNumber()) {
                // 生成委外订单号
                outsourcingProcessingOrders.setOutsourcingOrderNumber(assistService.getAndUpdateOutsourcingOrderNo(outsourcingProcessingOrders.getFactory()));
            }
            return updateOutsourcingProcessingOrdersWithoutNullCheck(outsourcingProcessingOrders);
        }
    }


    /**
     * 批量删除委外加工单
     * 
     * @param ids 需要删除的委外加工单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOutsourcingProcessingOrdersByIds(Long[] ids)
    {
        outsourcingProcessingOrdersMapper.deleteOutsourcingProcessingOrdersDetailsByOutsourcingProcessingOrdersIds(ids);
        return outsourcingProcessingOrdersMapper.deleteOutsourcingProcessingOrdersByIds(ids);
    }

    /**
     * 删除委外加工单信息
     * 
     * @param id 委外加工单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteOutsourcingProcessingOrdersById(Long id)
    {
        outsourcingProcessingOrdersMapper.deleteOutsourcingProcessingOrdersDetailsByOutsourcingProcessingOrdersId(id);
        return outsourcingProcessingOrdersMapper.deleteOutsourcingProcessingOrdersById(id);
    }

    /**
     * 新增委外加工明细信息
     * 
     * @param outsourcingProcessingOrders 委外加工单对象
     */
    public void insertOutsourcingProcessingOrdersDetails(OutsourcingProcessingOrders outsourcingProcessingOrders)
    {
        List<OutsourcingProcessingOrdersDetails> outsourcingProcessingOrdersDetailsList = outsourcingProcessingOrders.getOutsourcingProcessingOrdersDetailsList();
        Long id = outsourcingProcessingOrders.getId();
        if (StringUtils.isNotNull(outsourcingProcessingOrdersDetailsList))
        {
            List<OutsourcingProcessingOrdersDetails> list = new ArrayList<OutsourcingProcessingOrdersDetails>();
            for (OutsourcingProcessingOrdersDetails outsourcingProcessingOrdersDetails : outsourcingProcessingOrdersDetailsList)
            {
                outsourcingProcessingOrdersDetails.setOutsourcingProcessingOrdersId(id);
                outsourcingProcessingOrdersDetails.setOutsourcingOrderNumber(outsourcingProcessingOrders.getOutsourcingOrderNumber());
                list.add(outsourcingProcessingOrdersDetails);
            }
            if (list.size() > 0)
            {
                outsourcingProcessingOrdersMapper.batchOutsourcingProcessingOrdersDetails(list);
            }
        }
    }
}

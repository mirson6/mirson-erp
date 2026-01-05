package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.stock.domain.ImportProductionReportworkDetails;
import com.ruoyi.stock.domain.ProductionReportwork;
import com.ruoyi.stock.domain.ProductionReportworkDetails;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import com.ruoyi.stock.mapper.ProductionReportworkDetailsMapper;
import com.ruoyi.stock.mapper.ProductionReportworkMapper;
import com.ruoyi.stock.mapper.ProductionTaskDetailMapper;
import com.ruoyi.stock.service.IProductionReportworkDetailsService;
import com.ruoyi.stock.service.IProductionReportworkService;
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
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 生产报工明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-12
 */
@Service
public class ProductionReportworkDetailsServiceImpl implements IProductionReportworkDetailsService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionReportworkDetailsServiceImpl.class);

    @Autowired
    private ProductionReportworkDetailsMapper productionReportworkDetailsMapper;

    @Autowired
    private ProductionReportworkMapper productionReportworkMapper;

    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;

    @Autowired
    private IProductionReportworkService productionReportworkService;


    /**
     * 查询生产报工明细
     * 
     * @param id 生产报工明细主键
     * @return 生产报工明细
     */
    @Override
    public ProductionReportworkDetails selectProductionReportworkDetailsById(Long id)
    {
        return productionReportworkDetailsMapper.selectProductionReportworkDetailsById(id);
    }

    /**
     * 查询生产报工明细列表
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 生产报工明细
     */
    @Override
    public List<ProductionReportworkDetails> selectProductionReportworkDetailsList(ProductionReportworkDetails productionReportworkDetails)
    {
        return productionReportworkDetailsMapper.selectProductionReportworkDetailsList(productionReportworkDetails);
    }

    /**
     * 新增生产报工明细
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    @Override
    public int insertProductionReportworkDetails(ProductionReportworkDetails productionReportworkDetails)
    {
        return productionReportworkDetailsMapper.insertProductionReportworkDetails(productionReportworkDetails);
    }

    /**
     * 批量导入生产报工明细
     *
     * @param importProductionReportworkDetailsList 生产报工明细列表
     * @return 结果
     */
    @Transactional
    @Override
    public int importProductionReportworkDetails(List<ImportProductionReportworkDetails> importProductionReportworkDetailsList, String user){
        int rows = 0;
        if(null != importProductionReportworkDetailsList && importProductionReportworkDetailsList.size() > 0) {
            // 汇总整理相同报工主体的数据
            Map<String, List<ProductionReportworkDetails>> collectProductionReportworkDetails = importProductionReportworkDetailsList.stream().map(importProductionReportworkDetails -> {
                ProductionReportworkDetails productionReportworkDetails = new ProductionReportworkDetails();
                BeanUtils.copyBeanProp(productionReportworkDetails,importProductionReportworkDetails);
                productionReportworkDetails.setCreator(user);
                productionReportworkDetails.setCreationDate(DateUtils.getNowDate());
                productionReportworkDetails.setModifier(user);
                productionReportworkDetails.setModificationDate(DateUtils.getNowDate());
                productionReportworkDetails.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);

                String bizCode = productionReportworkDetails.getProductionOrder() + "_" + productionReportworkDetails.getMaterialCode() + "_" + productionReportworkDetails.getProcessName();
                productionReportworkDetails.setBizCode(bizCode);
                return productionReportworkDetails;
            }).collect(Collectors.groupingBy(ProductionReportworkDetails::getBizCode));

            // 遍历collectProductionReportworkDetails
            for (Map.Entry<String, List<ProductionReportworkDetails>> entry : collectProductionReportworkDetails.entrySet()) {
                List<ProductionReportworkDetails> productionReportworkDetailsList = entry.getValue();
                // 查询生产任务明细
                ProductionTaskDetail taskDetail = productionTaskDetailMapper.selectProductionTaskDetailByReportwork(productionReportworkDetailsList.get(0).getProductionOrder(),
                        productionReportworkDetailsList.get(0).getMaterialCode(), productionReportworkDetailsList.get(0).getProcessName());
                if(null != taskDetail) {
                    ProductionReportwork productionReportwork = productionReportworkMapper.selectProductionReportworkByProductionTaskDetailId(taskDetail.getId(), Constants.REPORTWORK_PRODUCTION);
                    BigDecimal totalProductionQuantity = new BigDecimal(0);
                    if(null == productionReportwork) {
                        productionReportwork = new ProductionReportwork();
                        productionReportwork.setProductionTaskDetailId(taskDetail.getId());
                        productionReportwork.setReportworkType(Constants.REPORTWORK_PRODUCTION);
                    }else {
                        // 加上原有的已生产数
                        for(ProductionReportworkDetails productionReportworkDetails : productionReportwork.getProductionReportworkDetailsList()){
                            totalProductionQuantity = totalProductionQuantity.add(productionReportworkDetails.getProducedQuantityPerWorker());
                        }
                    }
                    BeanUtils.copyProperties(taskDetail, productionReportwork, "id", "productionQuantity", "remainingQuantity", "producedQuantity","documentStatus");
                    productionReportwork.setProductionTaskDetailId(taskDetail.getId());
                    productionReportwork.setProductionPlanProcessId(taskDetail.getProductionPlanProcessId());
                    productionReportwork.setProductionDemandQuantity(taskDetail.getProductionQuantity());
                    productionReportwork.setDocumentStatus(Constants.BILL_STATUS_SUBMIT);
                    productionReportwork.setReportingPerson(productionReportworkDetailsList.get(0).getReportingPerson());
                    productionReportwork.setReportingTime(productionReportworkDetailsList.get(0).getReportingTime());
                    productionReportwork.setCreator(user);
                    productionReportwork.setCreationDate(new Date());

                    for(ProductionReportworkDetails productionReportworkDetails : productionReportworkDetailsList) {
                        totalProductionQuantity = totalProductionQuantity.add(productionReportworkDetails.getProducedQuantityPerWorker());
                    }
                    if(totalProductionQuantity.compareTo(taskDetail.getRemainingQuantity()) > 0 ) {
                        throw new ServiceException("导入失败！报工数量(" + totalProductionQuantity.longValue() + ")大于未生产数(" + taskDetail.getRemainingQuantity() + ")！明细: " + entry.getKey());
                    }

                    productionReportwork.setProducedQuantity(totalProductionQuantity);
                    productionReportwork.setUnproducedQuantity(DecimalUtil.null2Zero(productionReportwork.getProductionDemandQuantity()).subtract(DecimalUtil.null2Zero(productionReportwork.getProducedQuantity())));
                    // 插入报工主表数据
                    if(null == productionReportwork.getId()) {
                        productionReportworkMapper.insertProductionReportwork(productionReportwork);
                    }else {
                        productionReportworkMapper.updateProductionReportwork(productionReportwork);
                    }
                    rows++;
                    // 插入报工明细数据
                    for(ProductionReportworkDetails productionReportworkDetails : productionReportworkDetailsList) {
                        productionReportworkDetails.setProductionReportworkId(productionReportwork.getId());
                        productionReportworkDetails.setProductionTaskDetailId(taskDetail.getId());
                        productionReportworkDetails.setMaterialId(taskDetail.getMaterialId());
                        productionReportworkDetails.setMaterialType(taskDetail.getMaterialType());
                        productionReportworkDetails.setMaterialDescription(taskDetail.getMaterialDescription());
                        productionReportworkDetails.setFactory(taskDetail.getFactory());
                        productionReportworkDetails.setWorkCenter(taskDetail.getWorkCenter());
                        productionReportworkDetailsMapper.insertProductionReportworkDetails(productionReportworkDetails);
                    }
                }else {
                    throw new ServiceException("导入失败！未找到生产任务明细：" + entry.getKey());
                }

            }

        }
        return rows;
    }

    /**
     * 修改生产报工明细
     * 
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    @Override
    public int updateProductionReportworkDetails(ProductionReportworkDetails productionReportworkDetails)
    {
        return productionReportworkDetailsMapper.updateProductionReportworkDetails(productionReportworkDetails);
    }

    /**
     * 更新表单状态
     * @param  productionReportworkDetails 生产报工明细
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ProductionReportworkDetails productionReportworkDetails, String opt){
        ProductionReportworkDetails updateProductionReportworkDetails = new ProductionReportworkDetails();
        updateProductionReportworkDetails.setId(productionReportworkDetails.getId());
        updateProductionReportworkDetails.setDocumentStatus(productionReportworkDetails.getDocumentStatus());
        updateProductionReportworkDetails.setUpdateBy(productionReportworkDetails.getUpdateBy());
        updateProductionReportworkDetails.setUpdateTime(productionReportworkDetails.getUpdateTime());
        updateProductionReportworkDetails.setApprover(productionReportworkDetails.getApprover());
        updateProductionReportworkDetails.setApprovalDate(productionReportworkDetails.getApprovalDate());
        return productionReportworkDetailsMapper.updateProductionReportworkDetails(updateProductionReportworkDetails);
    }

    /**
     * 审批报工数据
     * @param reportWorkDetailsIds
     * @param opt
     * @return
     */
    @Transactional
    @Override
    public int approve(Long[] reportWorkDetailsIds, String opt, String user){
        Date curDate = new Date();
        int row = 0;
        for(Long reportWorkDetailsId : reportWorkDetailsIds) {
            ProductionReportworkDetails reportworkDetails = productionReportworkDetailsMapper.selectProductionReportworkDetailsById(reportWorkDetailsId);
            // 已报数量
            BigDecimal perWorkerQuantity = reportworkDetails.getProducedQuantityPerWorker();
            ProductionReportwork reportwork = productionReportworkMapper.selectProductionReportworkById(reportworkDetails.getProductionReportworkId());
            ProductionTaskDetail taskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(reportwork.getProductionTaskDetailId());
            if("Y".equalsIgnoreCase(opt)) {
                if(!Constants.BILL_STATUS_APPROVED.equals(reportworkDetails.getDocumentStatus())){
                    BigDecimal totalReportQuantity = new BigDecimal(0);
                    for(ProductionReportworkDetails reportworkDetail : reportwork.getProductionReportworkDetailsList()) {
                        totalReportQuantity = totalReportQuantity.add(reportworkDetail.getProducedQuantityPerWorker());
                    }
                    if(totalReportQuantity.longValue() > reportwork.getProductionDemandQuantity().longValue()) {
                        throw new ServiceException("审批失败！总生产数量(" + totalReportQuantity.longValue() + ")大于生产需求数(" + reportwork.getProductionDemandQuantity().longValue() + ")！生产订单: " + reportwork.getProductionOrder());
                    }
                    // 审批通过
                    reportwork.setProducedQuantity(reportwork.getProducedQuantity().add(perWorkerQuantity));
                    reportwork.setUnproducedQuantity(reportwork.getUnproducedQuantity().subtract(perWorkerQuantity));
                    productionReportworkMapper.updateProductionReportwork(reportwork);

                    if(null != taskDetail) {
                        taskDetail.setProducedQuantity(taskDetail.getProducedQuantity().add(perWorkerQuantity));
                        taskDetail.setRemainingQuantity(taskDetail.getRemainingQuantity().subtract(perWorkerQuantity));
                        BigDecimal producedPercent = taskDetail.getProducedQuantity().multiply(new BigDecimal(100))
                                .divide(taskDetail.getProductionQuantity().equals(BigDecimal.ZERO) ? BigDecimal.ONE:taskDetail.getProductionQuantity(), 6, RoundingMode.HALF_UP).setScale(4, RoundingMode.HALF_UP);
                        taskDetail.setProductionOrderProgress(producedPercent.toPlainString() + "%");
                        productionTaskDetailMapper.updateProductionTaskDetail(taskDetail);
                    }
                }
            }else {
                if(!Constants.BILL_STATUS_REJECTED.equals(reportworkDetails.getDocumentStatus())) {
                    // 反审
                    reportwork.setProducedQuantity(reportwork.getProducedQuantity().subtract(perWorkerQuantity));
                    reportwork.setUnproducedQuantity(reportwork.getUnproducedQuantity().add(perWorkerQuantity));
                    productionReportworkMapper.updateProductionReportwork(reportwork);
                    if (null != taskDetail) {
                        taskDetail.setProducedQuantity(taskDetail.getProducedQuantity().subtract(perWorkerQuantity));
                        BigDecimal producedPercent = taskDetail.getProducedQuantity().multiply(new BigDecimal(100))
                                .divide(taskDetail.getProductionQuantity().equals(BigDecimal.ZERO) ? BigDecimal.ONE:taskDetail.getProductionQuantity(), 6, RoundingMode.HALF_UP).setScale(4, RoundingMode.HALF_UP);

                        taskDetail.setProductionOrderProgress(producedPercent.toPlainString() + "%");
                        taskDetail.setRemainingQuantity(taskDetail.getRemainingQuantity().add(perWorkerQuantity));
                        productionTaskDetailMapper.updateProductionTaskDetail(taskDetail);
                    }
                }
            }

            reportworkDetails.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
            reportworkDetails.setUpdateBy(user);
            reportworkDetails.setUpdateTime(curDate);
            reportworkDetails.setApprover(user);
            reportworkDetails.setApprovalDate(curDate);
            productionReportworkDetailsMapper.updateProductionReportworkDetails(reportworkDetails);
            row ++;
        }

        return row;
    }

    /**
     * 修改生产报工明细
     *
     * @param productionReportworkDetails 生产报工明细
     * @return 结果
     */
    @Override
    public int updateProductionReportworkDetailsWithoutNullCheck(ProductionReportworkDetails productionReportworkDetails)
    {
        return productionReportworkDetailsMapper.updateProductionReportworkDetailsWithoutNullCheck(productionReportworkDetails);
    }


    /**
     * 批量删除生产报工明细
     * 
     * @param ids 需要删除的生产报工明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionReportworkDetailsByIds(Long[] ids)
    {
        for(Long id : ids) {
            ProductionReportworkDetails reportworkDetails = productionReportworkDetailsMapper.selectProductionReportworkDetailsById(id);
            if(null != reportworkDetails) {
                ProductionReportwork reportwork = productionReportworkMapper.selectProductionReportworkById(reportworkDetails.getProductionReportworkId());
                if(null != reportwork) {
                    // 回退已报工时
                    BigDecimal perWorkerQuantity = reportworkDetails.getProducedQuantityPerWorker();
                    if(Constants.BILL_STATUS_APPROVED.equals(reportwork.getDocumentStatus())) {
                        // 减少已生产数
                        reportwork.setProducedQuantity(reportwork.getProducedQuantity().subtract(perWorkerQuantity));
                        // 增加未生产数
                        reportwork.setUnproducedQuantity(reportwork.getUnproducedQuantity().add(perWorkerQuantity));
                        if(reportwork.getProductionReportworkDetailsList().size() == 1) {
                            // 删除主表信息
                            productionReportworkMapper.deleteProductionReportworkById(reportwork.getId());
                        }else {
                            // 更新生产数
                            productionReportworkMapper.updateProductionReportwork(reportwork);
                        }

                        // 更新生产明细信息
                        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(reportwork.getProductionTaskDetailId());
                        if(null != productionTaskDetail) {
                            productionTaskDetail.setProducedQuantity(DecimalUtil.null2Zero(productionTaskDetail.getProducedQuantity()).subtract(perWorkerQuantity));
                            productionTaskDetail.setProducedQuantity(productionTaskDetail.getProducedQuantity().compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : productionTaskDetail.getProducedQuantity());
                            productionTaskDetail.setRemainingQuantity(DecimalUtil.null2Zero(productionTaskDetail.getRemainingQuantity()).add(perWorkerQuantity));
                            BigDecimal producedPercent = productionTaskDetail.getProducedQuantity().multiply(new BigDecimal(100))
                                    .divide(productionTaskDetail.getProductionQuantity().equals(BigDecimal.ZERO) ? BigDecimal.ONE:productionTaskDetail.getProductionQuantity(), 6, RoundingMode.HALF_UP).setScale(4, RoundingMode.HALF_UP);

                            productionTaskDetail.setProductionOrderProgress(producedPercent.toPlainString() + "%");
                            productionTaskDetailMapper.updateProductionTaskDetail(productionTaskDetail);
                        }
                    }else {
                        // 更新数量
                        if(Constants.BILL_STATUS_SUBMIT.equals(reportwork.getDocumentStatus())) {
                            List<ProductionReportworkDetails> reportworkDetailsList = reportwork.getProductionReportworkDetailsList();
                            List<ProductionReportworkDetails> updateDetailsList = new ArrayList<>();
                            for(ProductionReportworkDetails reportworkDetail : reportworkDetailsList) {
                                if(!reportworkDetail.getId().equals(id)) {
                                    updateDetailsList.add(reportworkDetail);
                                }
                            }
                            reportwork.setProductionReportworkDetailsList(updateDetailsList);
                            productionReportworkService.updateProductionReportworkQuantity(reportwork, "Y");
                        }
                    }
                }
            }
        }
        return productionReportworkDetailsMapper.deleteProductionReportworkDetailsByIds(ids);
    }

    /**
     * 删除生产报工明细信息
     * 
     * @param id 生产报工明细主键
     * @return 结果
     */
    @Override
    public int deleteProductionReportworkDetailsById(Long id)
    {
        return productionReportworkDetailsMapper.deleteProductionReportworkDetailsById(id);
    }
}

package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.BomProcessPriceMaintenance;
import com.ruoyi.stock.domain.ProductionTaskDetail;
import com.ruoyi.stock.mapper.BomProcessPriceMaintenanceMapper;
import com.ruoyi.stock.mapper.ProductionTaskDetailMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.domain.ProductionReportworkDetails;
import com.ruoyi.stock.mapper.ProductionReportworkMapper;
import com.ruoyi.stock.domain.ProductionReportwork;
import com.ruoyi.stock.service.IProductionReportworkService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 生产报工Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-08
 */
@Service
public class ProductionReportworkServiceImpl implements IProductionReportworkService 
{
    private static final Logger log = LoggerFactory.getLogger(ProductionReportworkServiceImpl.class);

    @Autowired
    private ProductionReportworkMapper productionReportworkMapper;

    @Autowired
    private ProductionTaskDetailMapper productionTaskDetailMapper;

    @Autowired
    private BomProcessPriceMaintenanceMapper bomProcessPriceMaintenanceMapper;

    /**
     * 查询生产报工
     * 
     * @param id 生产报工主键
     * @return 生产报工
     */
    @Override
    public ProductionReportwork selectProductionReportworkById(Long id)
    {
        return productionReportworkMapper.selectProductionReportworkById(id);
    }

    /**
     * 获取报工数据
     *
     * @param productionTaskDetailId
     * @param reportworkType
     * @return
     */
    @Override
    public ProductionReportwork getAddProductionReportwork(Long productionTaskDetailId, String reportworkType)
    {
        ProductionReportwork reportwork = productionReportworkMapper.selectProductionReportworkByProductionTaskDetailId(productionTaskDetailId, reportworkType);
        return reportwork;
    }

    /**
     * 查询生产报工列表
     * 
     * @param productionReportwork 生产报工
     * @return 生产报工
     */
    @Override
    public List<ProductionReportwork> selectProductionReportworkList(ProductionReportwork productionReportwork)
    {
        return productionReportworkMapper.selectProductionReportworkList(productionReportwork);
    }

    /**
     * 新增生产报工
     * 
     * @param productionReportwork 生产报工
     * @return 结果
     */
    @Transactional
    @Override
    public int insertProductionReportwork(ProductionReportwork productionReportwork)
    {
        productionReportwork.setReportingPerson(productionReportwork.getCreator());
        productionReportwork.setReportingTime(productionReportwork.getCreationDate());
        int rows = productionReportworkMapper.insertProductionReportwork(productionReportwork);
        // 更新数量
        updateProductionReportworkQuantity(productionReportwork, "Y");

        insertProductionReportworkDetails(productionReportwork, "pc");

        return rows;
    }

    /**
     * 计算生产数
     * @param productionReportwork
     */
    private BigDecimal computeProductionQuantity(ProductionReportwork productionReportwork, String opt) {
        List<ProductionReportworkDetails> reportworkDetailsList = productionReportwork.getProductionReportworkDetailsList();
        // 生产报工总数
        BigDecimal totalReportQuantity = new BigDecimal(0);
        if(null != reportworkDetailsList && reportworkDetailsList.size() > 0) {
            for(ProductionReportworkDetails reportworkDetail : reportworkDetailsList) {
                totalReportQuantity = totalReportQuantity.add(reportworkDetail.getProducedQuantityPerWorker());
            }
            if(totalReportQuantity.compareTo(productionReportwork.getProductionDemandQuantity()) > 0) {
                throw new ServiceException("报工总数量：" + totalReportQuantity.longValue() + " 不能大于生产需求数量: " + productionReportwork.getProductionDemandQuantity().longValue());
            }
//            if("Y".equalsIgnoreCase(opt)) {
//                // 审批通过
//                // 增加已生产数
//                productionReportwork.setProducedQuantity(productionReportwork.getProducedQuantity().add(totalReportQuantity));
//                // 减少未生产数
//                productionReportwork.setUnproducedQuantity(productionReportwork.getUnproducedQuantity().subtract(totalReportQuantity));
//                productionReportwork.setUnproducedQuantity(productionReportwork.getUnproducedQuantity().compareTo(new BigDecimal(0)) < 0 ? new BigDecimal(0) : productionReportwork.getUnproducedQuantity());
//            }else {
//                // 反审
//                // 减少已生产数
//                productionReportwork.setProducedQuantity(productionReportwork.getProducedQuantity().subtract(totalReportQuantity));
//                productionReportwork.setProducedQuantity(productionReportwork.getProducedQuantity().compareTo(new BigDecimal(0))< 0 ? new BigDecimal(0) : productionReportwork.getProducedQuantity());
//                // 增加未生产数
//                productionReportwork.setUnproducedQuantity(productionReportwork.getUnproducedQuantity().add(totalReportQuantity));
//
//            }
        }
        productionReportwork.setProducedQuantity(totalReportQuantity);
        productionReportwork.setUnproducedQuantity(productionReportwork.getProductionDemandQuantity().subtract(totalReportQuantity));
        return totalReportQuantity;
    }

    /**
     * 修改生产报工
     * 
     * @param productionReportwork 生产报工
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionReportwork(ProductionReportwork productionReportwork)
    {
        productionReportworkMapper.deleteProductionReportworkDetailsByProductionReportworkId(productionReportwork.getId());
        insertProductionReportworkDetails(productionReportwork, "pc");
        productionReportwork.setReportingPerson(productionReportwork.getCreator());
        productionReportwork.setReportingTime(productionReportwork.getCreateTime());
        return productionReportworkMapper.updateProductionReportwork(productionReportwork);
    }

    /**
     * 更新表单状态
     * @param  productionReportwork 生产报工
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ProductionReportwork productionReportwork, String opt){
        ProductionReportwork updateProductionReportwork = new ProductionReportwork();
        updateProductionReportwork.setId(productionReportwork.getId());
        updateProductionReportwork.setDocumentStatus(productionReportwork.getDocumentStatus());
        updateProductionReportwork.setUpdateBy(productionReportwork.getUpdateBy());
        updateProductionReportwork.setUpdateTime(productionReportwork.getUpdateTime());
        updateProductionReportwork.setApprover(productionReportwork.getApprover());
        updateProductionReportwork.setApprovalDate(productionReportwork.getApprovalDate());
        return productionReportworkMapper.updateProductionReportwork(productionReportwork);
    }

    /**
     * 审批报工数据
     * @param productionReportwork
     * @param opt
     * @return
     */
    @Transactional
    @Override
    public int approve(ProductionReportwork productionReportwork, String opt){

        ProductionReportwork updateProductionReportwork = new ProductionReportwork();
        updateProductionReportwork.setId(productionReportwork.getId());
        updateProductionReportwork.setDocumentStatus(productionReportwork.getDocumentStatus());
        updateProductionReportwork.setUpdateBy(productionReportwork.getUpdateBy());
        updateProductionReportwork.setUpdateTime(productionReportwork.getUpdateTime());
        updateProductionReportwork.setApprover(productionReportwork.getApprover());
        updateProductionReportwork.setApprovalDate(productionReportwork.getApprovalDate());
        int row = productionReportworkMapper.updateProductionReportwork(updateProductionReportwork);

        // 生产报工总数
        BigDecimal totalReportQuantity = new BigDecimal(0);
        List<ProductionReportworkDetails> reportworkDetailsList = productionReportwork.getProductionReportworkDetailsList();
        if(null != reportworkDetailsList && reportworkDetailsList.size() > 0) {
            for (ProductionReportworkDetails reportworkDetail : reportworkDetailsList) {
                totalReportQuantity = totalReportQuantity.add(reportworkDetail.getProducedQuantityPerWorker());
            }
        }

        if("Y".equalsIgnoreCase(opt)) {
            // 审批通过
            if (totalReportQuantity.compareTo(productionReportwork.getProductionDemandQuantity()) == 0) {
                // 生产数等于需求数， 更新生成任务明细的状态为完成
                productionTaskDetailMapper.completeProductionTaskDetail(productionReportwork.getProductionTaskDetailId(), Constants.TASK_STATUS_COMPLETE);
            }
        }else {
            // 反审
            productionTaskDetailMapper.completeProductionTaskDetail(productionReportwork.getProductionTaskDetailId(), Constants.TASK_STATUS_RECEIPT);
        }

        return row;
    }


    @Override
    public Double getBomProcessPrice(ProductionTaskDetail productionTaskDetail) {
        BomProcessPriceMaintenance bomProcessPriceMaintenance = new BomProcessPriceMaintenance();
        bomProcessPriceMaintenance.setFactory(productionTaskDetail.getFactory());
        bomProcessPriceMaintenance.setWorkCenter(productionTaskDetail.getWorkCenter());
        bomProcessPriceMaintenance.setProcessId(productionTaskDetail.getBomRouteId());
        BomProcessPriceMaintenance processPriceMaintenance = bomProcessPriceMaintenanceMapper.selectByBomRouteId(bomProcessPriceMaintenance);
        if(null != processPriceMaintenance && null != processPriceMaintenance.getUnitPrice()) {
            return processPriceMaintenance.getUnitPrice().doubleValue();
        }
        return 0D;
    }


    /**
     * 更新生产报工数量
     * @param productionReportwork
     * @param opt
     * @return
     */
    @Override
    public int updateProductionReportworkQuantity(ProductionReportwork productionReportwork, String opt){

        // 更新报工主表的生产数信息
        BigDecimal totalReportQuantity = computeProductionQuantity(productionReportwork, opt);


        // 更新生产任务的生产数信息
        ProductionTaskDetail productionTaskDetail = productionTaskDetailMapper.selectProductionTaskDetailById(productionReportwork.getProductionTaskDetailId());
//        BigDecimal oldTotalReportQuantity = productionTaskDetail.getProducedReportQuantity() == null ? BigDecimal.ZERO : productionTaskDetail.getProducedReportQuantity();
//        productionTaskDetail.setProducedQuantity(DecimalUtil.null2Zero(productionTaskDetail.getProducedQuantity()).subtract(oldTotalReportQuantity).add(totalReportQuantity));
        productionTaskDetail.setProducedQuantity(totalReportQuantity);
        productionTaskDetail.setProducedReportQuantity(totalReportQuantity);
        productionTaskDetail.setRemainingQuantity(productionTaskDetail.getProductionQuantity().subtract(productionTaskDetail.getProducedQuantity()));

        //        if("Y".equalsIgnoreCase(opt)) {
//            // 审批通过
//            productionTaskDetail.setProducedQuantity(productionTaskDetail.getProducedQuantity() + totalReportQuantity.longValue());
//            productionTaskDetail.setRemainingQuantity(productionTaskDetail.getRemainingQuantity() - totalReportQuantity.longValue());
//            productionTaskDetail.setRemainingQuantity(productionTaskDetail.getRemainingQuantity() <0  ? 0L : productionTaskDetail.getRemainingQuantity());
//        }else {
//            // 反审
//            productionTaskDetail.setProducedQuantity(productionTaskDetail.getProducedQuantity() - totalReportQuantity.longValue());
//            productionTaskDetail.setRemainingQuantity(productionTaskDetail.getRemainingQuantity() + totalReportQuantity.longValue());
//            productionTaskDetail.setProducedQuantity(productionTaskDetail.getProducedQuantity() < 0 ? 0L : productionTaskDetail.getProducedQuantity());
//        }

        ProductionReportwork updateProductionReportwork = new ProductionReportwork();
        updateProductionReportwork.setId(productionReportwork.getId());
        updateProductionReportwork.setUpdateBy(productionReportwork.getUpdateBy());
        updateProductionReportwork.setUpdateTime(productionReportwork.getUpdateTime());
        updateProductionReportwork.setProducedQuantity(productionTaskDetail.getProducedQuantity());
        updateProductionReportwork.setUnproducedQuantity(productionTaskDetail.getRemainingQuantity());
        int row = productionReportworkMapper.updateProductionReportwork(updateProductionReportwork);

        BigDecimal producedPercent = productionTaskDetail.getProducedQuantity().multiply(new BigDecimal(100))
                .divide(productionTaskDetail.getProductionQuantity().equals(BigDecimal.ZERO) ? BigDecimal.ONE:productionTaskDetail.getProductionQuantity(), 6, RoundingMode.HALF_UP).setScale(4, RoundingMode.HALF_UP);


        productionTaskDetail.setProductionOrderProgress(producedPercent.toPlainString() + "%");
        productionTaskDetailMapper.updateProductionTaskDetail(productionTaskDetail);

        List<ProductionReportworkDetails> detailList = productionReportwork.getProductionReportworkDetailsList();
        if(null != detailList && detailList.size() > 0) {
            for(ProductionReportworkDetails details : detailList) {
                details.setProducedQuantity(productionTaskDetail.getProducedQuantity());
                details.setUnproducedQuantity(productionTaskDetail.getRemainingQuantity());
            }
        }

        return row;
    }

    /**
     * 修改生产报工
     *
     * @param productionReportwork 生产报工
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionReportworkWithoutNullCheck(ProductionReportwork productionReportwork)
    {
        productionReportwork.setReportingPerson(productionReportwork.getModifier());
        productionReportwork.setReportingTime(productionReportwork.getModificationDate());
        productionReportworkMapper.deleteProductionReportworkDetailsByProductionReportworkId(productionReportwork.getId());
        // 更新数量
        updateProductionReportworkQuantity(productionReportwork, "Y");

        insertProductionReportworkDetails(productionReportwork, "pc");
        int row = productionReportworkMapper.updateProductionReportworkWithoutNullCheck(productionReportwork);
        return row;
    }

    /**
     * 修改生产报工(移动端)
     *
     * @param productionReportwork 生产报工
     * @return 结果
     */
    @Transactional
    @Override
    public int updateProductionReportworkByMobile(ProductionReportwork productionReportwork)
    {
        productionReportwork.setReportingPerson(productionReportwork.getModifier());
        productionReportwork.setReportingTime(productionReportwork.getModificationDate());
        productionReportworkMapper.deleteProductionReportworkDetailsByProductionReportworkId(productionReportwork.getId());
        // 更新数量
        updateProductionReportworkQuantity(productionReportwork, "Y");

        insertProductionReportworkDetails(productionReportwork, "mobile");
        int row = productionReportworkMapper.updateProductionReportworkWithoutNullCheck(productionReportwork);
        return row;
    }

    /**
     * 批量删除生产报工
     * 
     * @param ids 需要删除的生产报工主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionReportworkByIds(Long[] ids)
    {
        productionReportworkMapper.deleteProductionReportworkDetailsByProductionReportworkIds(ids);
        return productionReportworkMapper.deleteProductionReportworkByIds(ids);
    }

    /**
     * 删除生产报工信息
     * 
     * @param id 生产报工主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteProductionReportworkById(Long id)
    {
        productionReportworkMapper.deleteProductionReportworkDetailsByProductionReportworkId(id);
        return productionReportworkMapper.deleteProductionReportworkById(id);
    }

    /**
     * 新增生产报工明细信息
     * 
     * @param productionReportwork 生产报工对象
     */
    public void insertProductionReportworkDetails(ProductionReportwork productionReportwork, String type)
    {
        List<ProductionReportworkDetails> productionReportworkDetailsList = productionReportwork.getProductionReportworkDetailsList();
        Long id = productionReportwork.getId();
        if (StringUtils.isNotNull(productionReportworkDetailsList))
        {
            Date curDate = new Date();
            List<ProductionReportworkDetails> list = new ArrayList<ProductionReportworkDetails>();
            for (ProductionReportworkDetails productionReportworkDetails : productionReportworkDetailsList)
            {
                if(StringUtils.isEmpty(productionReportworkDetails.getReportingPerson())) {
                    productionReportworkDetails.setReportingPerson(productionReportwork.getModifier());
                }
                if(null == productionReportworkDetails.getId() && "mobile".equals(type)) {
                    // 手机端， 非第一次报工
                    if(productionReportworkDetails.getProducedQuantityPerWorker() == null || productionReportworkDetails.getProducedQuantityPerWorker().equals(BigDecimal.ZERO) ) {
                        continue;
                    }
                    // 新增的数据
                    BeanUtils.copyProperties(productionReportwork, productionReportworkDetails, "id");
                    // 未生产数
//                    productionReportworkDetails.setUnproducedQuantity(productionReportwork.getRemainingQuantity());
                    // 印网次数
                    productionReportworkDetails.setPrintingScreenCount(productionReportwork.getSilkScreenCount() == null ? 0 : new Long(productionReportwork.getSilkScreenCount() ));
                    // 色号
                    productionReportworkDetails.setColorNumber(productionReportwork.getColor());
                    productionReportworkDetails.setModificationDate(curDate);
                    productionReportworkDetails.setModifier(productionReportwork.getModifier());
                    productionReportworkDetails.setCreator(productionReportwork.getModifier());
                    productionReportworkDetails.setCreationDate(curDate);

                }
                // 报工工资=工人生产数*单价
                productionReportworkDetails.setWorkWage(DecimalUtil.null2Zero(productionReportworkDetails.getProducedQuantityPerWorker())
                        .multiply(DecimalUtil.null2Zero(productionReportwork.getUnitPrice())));

                productionReportworkDetails.setProductionReportworkId(id);
                productionReportworkDetails.setDocumentStatus(productionReportwork.getDocumentStatus());
                productionReportworkDetails.setInnerOrder(productionReportwork.getInnerOrder());
                list.add(productionReportworkDetails);
            }
            if (list.size() > 0)
            {
                productionReportworkMapper.batchProductionReportworkDetails(list);
            }
        }
    }
}

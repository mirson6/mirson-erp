package com.ruoyi.stock.service.impl;

import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.DynamicSource;
import com.ruoyi.common.utils.poi.TemplateConvert;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.domain.vo.QuotationDetailVO;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IQuotationService;
import org.apache.poi.ss.usermodel.Workbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 报价单Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-21
 */
@Service
public class QuotationServiceImpl implements IQuotationService 
{
    private static final Logger log = LoggerFactory.getLogger(QuotationServiceImpl.class);

    @Autowired
    private QuotationMapper quotationMapper;

    @Autowired
    private QuotationDetailsMapper quotationDetailsMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private SizeBookMapper sizeBookMapper;

    @Autowired
    private SupplierInfoMapper supplierInfoMapper;

    @Autowired
    private CustomerMapper customerMapper;


    /**
     * 查询报价单
     * 
     * @param id 报价单主键
     * @return 报价单
     */
    @Override
    public Quotation selectQuotationById(Long id)
    {
        return quotationMapper.selectQuotationById(id);
    }

    /**
     * 查询报价单列表
     * 
     * @param quotation 报价单
     * @return 报价单
     */
    @Override
    public List<Quotation> selectQuotationList(Quotation quotation)
    {
        return quotationMapper.selectQuotationList(quotation);
    }

    /**
     * 查询报价单明细列表
     *
     * @param quotation 报价单
     * @return 报价单
     */
    @Override
    public List<QuotationDetailVO> selectQuotationDetailList(Quotation quotation)
    {
        return quotationMapper.selectQuotationDetailList(quotation);
    }


    /**
     * 生成导出的表单
     * @param quotation
     * @return
     */
    @Override
    public Workbook generateExportWorkbook(Quotation quotation) {

        Quotation quotationDB = quotationMapper.selectQuotationById(quotation.getId());
        if(null == quotationDB) {
            throw new ServiceException("未找到报价单, ID: " + quotation.getId());
        }
        String fileName = "报价单模板";
        Map<String, String> staticSource = new HashMap<>();
        staticSource.put("customerName", quotationDB.getCustomerName());
        staticSource.put("date", DateUtils.getDate());
        staticSource.put("fileName", fileName);
        List<QuotationDetails>  quotationDetailsList = quotationDB.getQuotationDetailsList();
        if(null == quotationDetailsList  ||  quotationDetailsList.size() < 1) {
            throw new ServiceException("报价单没有明细数据, ID: " + quotation.getId());
        }
        List<Map<String, String>> dataList = new ArrayList<>();
        for(QuotationDetails detail: quotationDetailsList) {
            Map<String, String> rowMap = new HashMap<>();
            rowMap.put("productNumber", detail.getProductNumber());
            rowMap.put("materialDescription", detail.getMaterialDescription());
            rowMap.put("productColorNumber", detail.getProductColorNumber());
            rowMap.put("materialImage", detail.getMaterialImagePath());
            rowMap.put("fileName", fileName);
            rowMap.put("orderUnitPrice", StringUtils.cvtStr(detail.getOrderUnitPrice()));
            rowMap.put("innerBoxQuantity", StringUtils.cvtStr(detail.getInnerBoxQuantity()));
            rowMap.put("outerBoxQuantity", StringUtils.cvtStr(detail.getOuterBoxQuantity()));
            rowMap.put("baseUnit", detail.getBaseUnit());
            rowMap.put("innerBoxLength", StringUtils.cvtStr(detail.getInnerBoxLength()));
            rowMap.put("innerBoxWidth", StringUtils.cvtStr(detail.getInnerBoxWidth()));
            rowMap.put("innerBoxHeight", StringUtils.cvtStr(detail.getInnerBoxHeight()));
            rowMap.put("outerBoxLength", StringUtils.cvtStr(detail.getOuterBoxLength()));
            rowMap.put("outerBoxWidth", StringUtils.cvtStr(detail.getOuterBoxWidth()));
            rowMap.put("outerBoxHeight", StringUtils.cvtStr(detail.getOuterBoxHeight()));
            rowMap.put("cubicFoot", StringUtils.cvtStr(detail.getCubicFoot()));
            rowMap.put("moqCases", StringUtils.cvtStr(detail.getMoqCases()));
            rowMap.put("moqQuantity", StringUtils.cvtStr(detail.getMoqQuantity()));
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
     * 新增报价单
     * 
     * @param quotation 报价单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertQuotation(Quotation quotation)
    {
        int rows = quotationMapper.insertQuotation(quotation);
        insertQuotationDetails(quotation);
        return rows;
    }

    /**
     * 新增报价单(移动端)
     *
     * @param quotation 报价单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertQuotationMobile(Quotation quotation)
    {
        int rows = 0;
        Customer customer = customerMapper.selectCustomerByName(quotation.getCustomerName());
        if(null != customer) {
            quotation.setCustomerId(customer.getId());
            quotation.setDestinationCountry(customer.getDestinationCountry());
            quotation.setTradeTerms(customer.getTradeTerms());
            if(null != quotation.getQuotationDetailsList() && quotation.getQuotationDetailsList().size() > 0) {
                for(QuotationDetails details : quotation.getQuotationDetailsList()) {
                    details.setMinimumOrderQuantity(customer.getMinimumOrderQuantity());
                }
            }
        }
        rows = quotationMapper.insertQuotation(quotation);
        insertQuotationDetailsMobile(quotation);
        return rows;
    }


    /**
     * 修改报价单
     * 
     * @param quotation 报价单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateQuotation(Quotation quotation)
    {
        quotationMapper.deleteQuotationDetailsByQuotationId(quotation.getId());
        insertQuotationDetails(quotation);
        return quotationMapper.updateQuotation(quotation);
    }

    /**
     * 批量删除报价单
     * 
     * @param ids 需要删除的报价单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteQuotationByIds(Long[] ids)
    {
        quotationMapper.deleteQuotationDetailsByQuotationIds(ids);
        return quotationMapper.deleteQuotationByIds(ids);
    }

    /**
     * 删除报价单信息
     * 
     * @param id 报价单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteQuotationById(Long id)
    {
        quotationMapper.deleteQuotationDetailsByQuotationId(id);
        return quotationMapper.deleteQuotationById(id);
    }

    /**
     * 修改报价单
     *
     * @param quotation 报价单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateQuotationWithoutNullCheck(Quotation quotation)
    {
        quotationMapper.deleteQuotationDetailsByQuotationId(quotation.getId());
        insertQuotationDetails(quotation);
        return quotationMapper.updateQuotationWithoutNullCheck(quotation);
    }

    /**
     * 修改报价单(移动端)
     *
     * @param quotation 报价单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateQuotationMobile(Quotation quotation)
    {
        quotationMapper.deleteQuotationDetailsByQuotationId(quotation.getId());

        insertQuotationDetailsMobile(quotation);
        Quotation updateQuotation = new Quotation();
        // 移动端只更新金额信息
        updateQuotation.setId(quotation.getId());
        updateQuotation.setTotalAmountOrdered(quotation.getTotalAmountOrdered());
        updateQuotation.setTotalQuantityOrdered(quotation.getTotalQuantityOrdered());
        return quotationMapper.updateQuotation(updateQuotation);
    }


    /**
     * 新增报价单明细信息
     * 
     * @param quotation 报价单对象
     */
    public void insertQuotationDetails(Quotation quotation)
    {
        List<QuotationDetails> quotationDetailsList = quotation.getQuotationDetailsList();
        Long id = quotation.getId();
        if (StringUtils.isNotNull(quotationDetailsList))
        {
            List<QuotationDetails> list = new ArrayList<QuotationDetails>();
            for (QuotationDetails quotationDetails : quotationDetailsList)
            {
                quotationDetails.setQuotationId(id);
                quotationDetails.setFormStatus(quotation.getFormStatus());
                quotationDetails.setModifier(quotation.getModifier());
                quotationDetails.setModificationTime(quotation.getModificationTime());
                list.add(quotationDetails);
            }
            if (list.size() > 0)
            {
                quotationMapper.batchQuotationDetails(list);
            }
        }
    }

    /**
     * 新增报价单明细信息(移动端)
     *
     * @param quotation 报价单对象
     */
    private void insertQuotationDetailsMobile(Quotation quotation)
    {
        List<QuotationDetails> quotationDetailsList = quotation.getQuotationDetailsList();
        Long id = quotation.getId();
        if (StringUtils.isNotNull(quotationDetailsList))
        {
            List<QuotationDetails> list = new ArrayList<QuotationDetails>();
            for (QuotationDetails quotationDetails : quotationDetailsList)
            {
                quotationDetails.setQuotationId(id);
                quotationDetails.setModifier(quotation.getModifier());
                quotationDetails.setModificationTime(quotation.getModificationTime());
                list.add(quotationDetails);

                if(quotationDetails.getId() != null) {
                    // 已存在的, 只更新金额信息
//                    QuotationDetails updateQuotationDetails = new QuotationDetails();
//                    updateQuotationDetails.setId(quotationDetails.getId());
//                    updateQuotationDetails.setOrderQuantity(quotationDetails.getOrderQuantity());
//                    updateQuotationDetails.setOrderAmount(quotationDetails.getOrderAmount());
//                    quotationDetails.setModifier(quotation.getModifier());
//                    quotationDetails.setModificationTime(quotation.getModificationTime());
//                    quotationDetailsMapper.updateQuotationDetails(updateQuotationDetails);
                    quotationDetailsMapper.insertQuotationDetails(quotationDetails);
                }else {
                    // 不存在的, 做新增
                    BomMain queryBomMain = new BomMain();
                    queryBomMain.setMaterialCode(quotationDetails.getProductNumber());
                    BomMain bomMain = null;
                    List<BomMain> bomMainList = bomMainService.selectSalesBomMainList(queryBomMain);
                    if(null != bomMainList && bomMainList.size() > 0) {
                        bomMain = bomMainList.get(0);
                    }
                    if(null !=bomMain) {
                        BeanUtils.copyProperties(bomMain, quotationDetails,  "id");
                        if(StringUtils.isEmpty(quotationDetails.getMaterialDescription())){
                            quotationDetails.setMaterialDescription(bomMain.getMaterialName());
                        }
                        quotationDetails.setUnit(bomMain.getBasicUnit());
                        quotationDetails.setBaseUnit(bomMain.getProductionUnit());
                        quotationDetails.setOldMaterialNumber(bomMain.getOldMaterialCode());

                        // 尺码蒲
                        SizeBook sizeBook = sizeBookMapper.selectSizeBookById(bomMain.getSizeBookId());
                        if(null != sizeBook) {
                            quotationDetails.setInnerBoxLength(sizeBook.getInnerBoxLength());
                            quotationDetails.setInnerBoxWidth(sizeBook.getInnerBoxWidth());
                            quotationDetails.setInnerBoxHeight(sizeBook.getInnerBoxHeight());
                            quotationDetails.setOuterBoxHeight(sizeBook.getOuterBoxHeight());
                            quotationDetails.setOuterBoxWidth(sizeBook.getOuterBoxWidth());
                            quotationDetails.setOuterBoxHeight(sizeBook.getOuterBoxHeight());
                            quotationDetails.setCubicFoot(sizeBook.getCubicFeet());
                        }
                    }
                    quotationDetailsMapper.insertQuotationDetails(quotationDetails);
                }
            }
        }
    }
}

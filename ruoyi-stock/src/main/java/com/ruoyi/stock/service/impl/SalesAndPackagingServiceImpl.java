package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.ISalesAndPackagingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

/**
 * 销售货号及包装Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
@Service
public class SalesAndPackagingServiceImpl implements ISalesAndPackagingService 
{
    private static final Logger log = LoggerFactory.getLogger(SalesAndPackagingServiceImpl.class);

    @Autowired
    private SalesAndPackagingMapper salesAndPackagingMapper;

    @Autowired
    private SizeBookMapper sizeBookMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private SalesPackagingMaterialMapper salesPackagingMaterialMapper;

    @Autowired
    private SalesPackagingProductRelationMapper salesPackagingProductRelationMapper;

    @Autowired
    private IAssistService assistService;


    /**
     * 根据销售货号查询SalesPackagingProductRelation
     * @param salesNumberList
     */
    public List<SalesAndPackaging> selectSalesPackagingProductRelationBySalesNumber(List<String> salesNumberList){
        if(null != salesNumberList && salesNumberList.size() > 0) {
            return salesAndPackagingMapper.selectSalesPackagingProductRelationBySalesNumber(salesNumberList);
        }
        return new ArrayList<SalesAndPackaging>();
    }

    /**
     * 根据销售货号查询SalesPackagingProduct
     * @param salesNumber
     * @return
     */
    @Override
    public SalesAndPackaging selectSalesPackagingProductBySalesNumber(String salesNumber) {
        List<SalesAndPackaging> salesAndPackagingList = salesAndPackagingMapper.selectSalesPackagingProductRelationBySalesNumber(Arrays.asList(salesNumber));
        if(null != salesAndPackagingList && salesAndPackagingList.size() > 0) {
            return salesAndPackagingList.get(0);
        }
        return null;
    }

    /**
     * 查询销售货号及包装
     * 
     * @param id 销售货号及包装主键
     * @return 销售货号及包装
     */
    @Override
    public SalesAndPackaging selectSalesAndPackagingById(Integer id)
    {
        return salesAndPackagingMapper.selectSalesAndPackagingById(id);
    }

    /**
     * 查询销售货号与包装的缓存
     * @return
     */
    public Map<String, SalesAndPackaging> selectSalesAndPackagingMap() {
        List<SalesAndPackaging> salesAndPackagingList = salesAndPackagingMapper.selectSalesAndPackagingIds();
        Map<String, SalesAndPackaging> results = new HashMap<>();
        if(null != salesAndPackagingList && salesAndPackagingList.size() > 0) {
            for(SalesAndPackaging salesAndPackaging : salesAndPackagingList) {
                results.put(salesAndPackaging.getSalesNumber(), salesAndPackaging);
            }
        }
        return results;
    }

    /**
     * 查询销售货号包装信息缓存
     * @return
     */
    public Map<String, SalesPackagingMaterial> selectSalesPackagingMaterialMap() {
        List<SalesPackagingMaterial> salesAndPackagingList = salesPackagingMaterialMapper.selectSalesPackagingMaterialList(new   SalesPackagingMaterial());
        Map<String, SalesPackagingMaterial> results = new HashMap<>();
        if(null != salesAndPackagingList && salesAndPackagingList.size() > 0) {
            for(SalesPackagingMaterial packagingMaterial : salesAndPackagingList) {
                results.put(packagingMaterial.getSalesPackagingId() + packagingMaterial.getPackagingCode() + packagingMaterial.getBoxCode(), packagingMaterial);
            }
        }
        return results;
    }


    /**
     * 数据导入
     * @param sheetName
     * @param file
     * @return
     */
    @Transactional
    @Override
    public String importData(String sheetName, MultipartFile file) {
        int rows = 0;
        try {
            Date curDate = new Date();
            String userName = "system";
            if("销售货号包装信息".equals(sheetName) ) {
                ExcelUtil<SalesPackagingMaterial> util = new ExcelUtil<SalesPackagingMaterial>(SalesPackagingMaterial.class);
                List<SalesPackagingMaterial> packagingMaterialList = util.importExcel(sheetName, file.getInputStream(), 0);
                if(null != packagingMaterialList && packagingMaterialList.size() > 0) {
                    Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
                    Map<String, SalesPackagingMaterial> packagingMaterialMap = selectSalesPackagingMaterialMap();
                    Map<String, SalesAndPackaging> salesAndPackagingMap = selectSalesAndPackagingMap();
                    for(SalesPackagingMaterial packagingMaterial : packagingMaterialList) {
                        packagingMaterial.setBoxCode(packagingMaterial.getMaterialCode());
                        BomMain bomMain = bomMainMap.get(packagingMaterial.getMaterialCode());
                        if(null == bomMain) {
                            throw new ServiceException("未找到物料编码："  + packagingMaterial.getMaterialCode());
                        }
                        packagingMaterial.setPackagingMaterialId(bomMain.getId());
                        SalesAndPackaging salesAndPackaging = salesAndPackagingMap.get(packagingMaterial.getPackagingCode());
                        if(null == salesAndPackaging) {
                            throw new ServiceException("未找到销售货号编码："  + packagingMaterial.getPackagingCode());
                        }
                        packagingMaterial.setSalesPackagingId(salesAndPackaging.getId());
                        String packagingCode = packagingMaterial.getPackagingCode();
                        if(null != packagingCode && packagingCode.indexOf("-") != -1) {
                            String[] arrs = packagingCode.split("-");
                            packagingCode = arrs[0] + "-" + arrs[1];
                        }
                        if(packagingMaterial.getName().indexOf("内箱") != -1) {
                            log.warn("内箱数据过滤不导入：" + packagingMaterial.getPackagingCode());
                            continue;
                        }
                        if(packagingMaterial.getName().indexOf("天盒") != -1) {
                            log.warn("天盒数据过滤不导入：" + packagingMaterial.getPackagingCode());
                            continue;
                        }
                        String key = packagingMaterial.getSalesPackagingId() + packagingCode + packagingMaterial.getBoxCode();
                        if(packagingMaterialMap.get(key)!= null){
                            log.warn("销售货号的包装物料信息已经存在：" + key);
                        }else {
                            packagingMaterial.setPackagingCode(packagingCode);
                            packagingMaterial.setCreator(userName);
                            packagingMaterial.setCreationDate(curDate);
                            packagingMaterial.setModifier(userName);
                            packagingMaterial.setModificationDate(curDate);
                            salesPackagingMaterialMapper.insertSalesPackagingMaterial(packagingMaterial);
                            if(StringUtils.isEmpty(bomMain.getSourceFrom())) {
                                log.warn("修复物料与尺码簿的关联： " + packagingMaterial.getSizeBookId() + ", 物料编码：" + bomMain.getMaterialCode());
                                bomMainMapper.repairSourceFromById(Constants.BIZ_CODE_SIZE_BOOK + packagingMaterial.getSizeBookId(), bomMain.getId());
                            }
                            rows++;
                        }
                    }
                }
            }else {
                Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
                ExcelUtil<ImportSalesAndPackaing> util = new ExcelUtil<ImportSalesAndPackaing>(ImportSalesAndPackaing.class);
                List<ImportSalesAndPackaing> salesAndPackagingList = util.importExcel(sheetName, file.getInputStream(), 0);

                if(null != salesAndPackagingList && salesAndPackagingList.size() > 0) {
                    for(ImportSalesAndPackaing salesAndPackaging : salesAndPackagingList) {
                        SalesPackagingProductRelation salesProduct = new SalesPackagingProductRelation();
                        BeanUtils.copyProperties(salesAndPackaging, salesProduct, "id");
                        BomMain bomMain = bomMainMap.get(salesProduct.getMaterialCode());
                        if(null == bomMain) {
                            throw new ServiceException("未找到物料编码: " + salesProduct.getMaterialCode());
                        }
                        SizeBook sizeBook = sizeBookMapper.selectSizeBookById(salesAndPackaging.getSizeBookId());
                        if(null == sizeBook) {
                            throw new ServiceException("未找到尺码簿, ID: " + salesAndPackaging.getSizeBookId());
                        }
                        salesAndPackaging.setCreator(userName);
                        salesAndPackaging.setCreationDate(curDate);
                        salesAndPackaging.setModifier(userName);
                        salesAndPackaging.setModificationDate(curDate);
                        salesAndPackaging.setApprovalDate(curDate);
                        salesAndPackaging.setApprover(userName);
                        salesAndPackaging.setInnerBoxBranches(sizeBook.getInnerBoxBranches());
                        salesAndPackaging.setBoxesPerInnerBox(sizeBook.getBoxesPerInnerBox());
                        salesAndPackaging.setOuterBoxBranches(sizeBook.getOuterBoxBranches());
                        salesAndPackaging.setBasicQuantity(DecimalUtil.long2Decimal(sizeBook.getOuterBoxBranches()));
                        salesAndPackaging.setCubicFeet(sizeBook.getCubicFeet());

                        salesAndPackaging.setFormStatus(Constants.BILL_STATUS_APPROVED);
                        salesAndPackagingMapper.insertSalesAndPackaging(salesAndPackaging);

                        BomMain simpleSaleBomMain = bomMainMap.get(salesAndPackaging.getSalesNumber());
                        if(null == simpleSaleBomMain) {
                            throw new ServiceException("未找到销售货号: " + salesAndPackaging.getSalesNumber());
                        }

                        salesProduct.setSalesPackagingId(salesAndPackaging.getId());
                        salesProduct.setMaterialMainId(bomMain.getId());
                        salesProduct.setMaterialName(bomMain.getMaterialName());
                        salesProduct.setBasicUnit(bomMain.getBasicUnit());
                        salesProduct.setProductionUnit(bomMain.getProductionUnit());
                        salesProduct.setProductColorNumber(bomMain.getProductColorNumber());
                        salesProduct.setSalesColor(bomMain.getSalesColor());
                        salesProduct.setMaterialImagePath(bomMain.getMaterialImagePath());
                        salesProduct.setCreator(userName);
                        salesProduct.setCreationDate(curDate);
                        salesProduct.setModifier(userName);
                        salesProduct.setModificationDate(curDate);

                        salesPackagingProductRelationMapper.insertSalesPackagingProductRelation(salesProduct);

                        // 包装物料
//                    List<BomMain> bomMainList = bomMainMapper.selectBomMainBySalesProductCode(salesAndPackaging.getSalesNumber());
//                    if(null != bomMainList && bomMainList.size() > 0) {
//                        List<SalesPackagingMaterial> salesPackagingMaterialList = new ArrayList<>();
//                        for(BomMain bomMainPackage: bomMainList) {
//                            SalesPackagingMaterial salesPackagingMaterial = fixSalesPackagingMaterial(bomMainPackage, sizeBook);
//                            salesPackagingMaterial.setOldProductNo(salesAndPackaging.getOldProductNo());
//                            salesPackagingMaterialList.add(salesPackagingMaterial);
//                        }
//                        salesAndPackaging.setSalesPackagingMaterialRelationList(salesPackagingMaterialList);
//                        insertSalesPackagingMaterial(salesAndPackaging);
//                    }
                        List<SalesPackagingMaterial> salesPackagingMaterialList = selectPackagingMaterialListBySizeBookId(salesAndPackaging.getSizeBookId());
                        if(null != salesPackagingMaterialList && salesPackagingMaterialList.size() > 0) {
                            salesAndPackaging.setSalesPackagingMaterialRelationList(salesPackagingMaterialList);
                            insertSalesPackagingMaterial(salesAndPackaging);
                        }

                        // 更新销售货号的物料的关联关系
                        BomMain salesBomMain = bomMainMap.get(salesProduct.getSalesNumber());
                        if(null == salesBomMain) {
                            throw new ServiceException("未找到销售货号的物料信息: " + salesProduct.getSalesNumber());
                        }
                        // 修复BOM物料关联关系
                        String sourceFrom = Constants.BIZ_CODE_SIZE_BOOK_PACKAGING + "_" + salesAndPackaging.getId();
                        bomMainMapper.repairSourceFromById(sourceFrom, salesBomMain.getId());
                        rows ++;
                    }
                }
            }



        }catch (ServiceException e) {
            throw e;
        }catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("出现异常:" + e.getMessage());
        }
        return "共导入:" + rows + "数据";
    }

    /**
     * 查询销售货号包装物料
     *
     * @param id 尺码簿主键
     * @return 包装物料
     */
    @Override
    public List<SalesPackagingMaterial> selectPackagingMaterialListBySizeBookId(Long id) {
        BomMain paramBomMain = new BomMain();
        paramBomMain.setSourceFrom(Constants.BIZ_CODE_SIZE_BOOK + id);
        List<BomMain> bomMainList = bomMainMapper.selectBomMainList(paramBomMain);
        SizeBook sizeBook = sizeBookMapper.selectSizeBookById(id);
        List<SalesPackagingMaterial> salesPackagingMaterialList = new ArrayList<>();
        if(null != bomMainList && bomMainList.size() > 0) {
            for(BomMain bomMain : bomMainList){
                if("外箱".equals(bomMain.getSubMaterialCategory()) || "地盒".equals(bomMain.getSubMaterialCategory()) ){
                    salesPackagingMaterialList.add(fixSalesPackagingMaterial(bomMain, sizeBook));
                }
            }
        }
        return salesPackagingMaterialList;
    }

    private SalesPackagingMaterial fixSalesPackagingMaterial(BomMain bomMain, SizeBook sizeBook) {
        SalesPackagingMaterial material = new SalesPackagingMaterial();
        material.setBoxCode(bomMain.getMaterialCode());
        material.setBasicQuantity(bomMain.getBaseQuantity());
        material.setPackagingMaterialId(bomMain.getId());
        material.setName(bomMain.getMaterialName());
        material.setNameCode("外箱".equals(bomMain.getSubMaterialCategory()) ? "A" : "B");
        material.setBoxColor(bomMain.getSalesColor());
        material.setSpecification("外箱".equals(bomMain.getSubMaterialCategory()) ? sizeBook.getOuterBoxPaperQuality() : sizeBook.getInnerBoxPaperQualityGround());
        material.setAccessoryQuantity("外箱".equals(bomMain.getSubMaterialCategory()) ? 1L : sizeBook.getBoxesPerInnerBox());
        material.setLength("外箱".equals(bomMain.getSubMaterialCategory()) ? sizeBook.getOuterBoxLength() : sizeBook.getInnerBoxLength());
        material.setWidth("外箱".equals(bomMain.getSubMaterialCategory()) ? sizeBook.getOuterBoxWidth() : sizeBook.getInnerBoxWidth());
        material.setHeight("外箱".equals(bomMain.getSubMaterialCategory()) ? sizeBook.getOuterBoxHeight() : sizeBook.getInnerBoxHeight());
        material.setGrossWeightP(sizeBook.getGrossWeightKg() == null ? sizeBook.getGrossWeightP(): sizeBook.getGrossWeightKg());
        material.setNetWeightP(sizeBook.getNetWeightKg() == null? sizeBook.getNetWeightP() : sizeBook.getNetWeightKg());
        material.setLengthUnit(sizeBook.getLengthUnit());
        material.setRemark(bomMain.getRemark());
        return material;

    }


    /**
     * 根据客户信息获取销售序号
     * @param customer
     * @return
     */
    @Override
    public String getSalesNumberByCustomer(String customer){
        long seq = bomMainService.getSequenceByBizCode(customer);
        // 如果seq没有四位， 则补0
        String seqStr = String.format("%04d", seq);
        return customer + "-" + seqStr;
    }

    private String getAddSalesNumberByCustomer(String customer){
        long seq = bomMainService.getSequenceByBizCode(customer);
        // 如果seq没有四位， 则补0
        String seqStr = String.format("%04d", seq+1);
        return seqStr;
    }

    /**
     * 根据产品货号获取销售序号
     * @param productNumber
     * @return
     */
    @Override
    public String getSalesNumberByProductNumber(String productNumber){
        int count = salesAndPackagingMapper.getSalesNumberByProductNumber(productNumber);
        if(count == 0) {
            // 从1开始
            return "1";
        }
        // 根据count的值， 转换成1-Z的值
        return convert(count);
    }

    private String getAddSalesNumberByProductNumber(String productNumber){
        int count = salesAndPackagingMapper.getSalesNumberByProductNumber(productNumber);
        // 根据count的值， 转换成1-Z的值
        return convert(count+1);
    }

    // 根据count的值， 做转换， 如果小于10不做转换， 如果超过10， 转换成A-Z的值， 比如10转换成A, 36转换成Z
    private static String convert(int count){
        if(count < 10){
            return String.valueOf(count);
        }else if(count<36){
            return String.valueOf((char)(count + 55));
        }else {
            log.warn("count超过范围， 无法转换成A-Z的值, count: "+ count) ;
            return String.valueOf(count);
        }
    }

    /**
     * 查询销售货号及包装列表
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 销售货号及包装
     */
    @Override
    public List<SalesAndPackaging> selectSalesAndPackagingList(SalesAndPackaging salesAndPackaging)
    {
        List<SalesAndPackaging>  salesAndPackagingList = salesAndPackagingMapper.selectSalesAndPackagingList(salesAndPackaging);
        if(null == salesAndPackagingList || salesAndPackagingList.size() < 1) {
            return salesAndPackagingList;
        }
        List<Long> salesAndPackagingIds = new ArrayList<>();
        for(SalesAndPackaging packaging : salesAndPackagingList) {
            salesAndPackagingIds.add(packaging.getId());
        }
        List<SalesPackagingProductRelation> salesPackagingProductRelationList = salesPackagingProductRelationMapper.selectSalesPackagingProductRelationBySalesPackagingIds(salesAndPackagingIds.toArray(new Long[salesAndPackagingIds.size()]));
        if(null != salesPackagingProductRelationList && salesPackagingProductRelationList.size() > 0 ) {
            for(SalesPackagingProductRelation relation : salesPackagingProductRelationList) {
                for(SalesAndPackaging packaging : salesAndPackagingList) {
                    if(relation.getSalesPackagingId().equals(packaging.getId())) {
                        packaging.setProductColorNumber(relation.getProductColorNumber());
                        packaging.setOldProductNo(relation.getOldProductNo());
                        packaging.setMaterialName(relation.getMaterialName());
                        packaging.setMaterialCode(relation.getMaterialCode());
                    }
                }
            }
        }
        return salesAndPackagingList;
    }

    /**
     * 新增销售货号及包装
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 结果
     */
    @Transactional
    @Override
    public int insertSalesAndPackaging(SalesAndPackaging salesAndPackaging)
    {
        if(Constants.BILL_STATUS_SUBMIT.equals(salesAndPackaging.getFormStatus())) {
            if(StringUtils.isEmpty(salesAndPackaging.getSalesNumber())) {
                assistService.getAndUpdateSalesAndPackageNo(salesAndPackaging);
            }
        }
        int rows = salesAndPackagingMapper.insertSalesAndPackaging(salesAndPackaging);
        insertSalesPackagingProductRelation(salesAndPackaging);
        insertSalesPackagingMaterial(salesAndPackaging);
        return rows;
    }

    /**
     * 审批销售货号及包装
     * @param salesAndPackaging
     * @param opt
     * @return
     */
    @Transactional
    @Override
    public int approveSalesAndPackaging(SalesAndPackaging salesAndPackaging, String opt) {
        // 更新审批状态
        int rows = salesAndPackagingMapper.updateSalesAndPackaging(salesAndPackaging);
        return rows;
    }

    /**
     * 更新表单状态
     * @param salesAndPackaging
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(SalesAndPackaging salesAndPackaging, String opt){
        SalesAndPackaging updateSalesAndPackaging = new SalesAndPackaging();
        updateSalesAndPackaging.setId(salesAndPackaging.getId());
        updateSalesAndPackaging.setFormStatus(salesAndPackaging.getFormStatus());
        if("Y".equalsIgnoreCase(opt)) {
            if(StringUtils.isEmpty(salesAndPackaging.getSalesNumber())) {
                assistService.getAndUpdateSalesAndPackageNo(salesAndPackaging);
            }
        }
        return salesAndPackagingMapper.updateSalesAndPackaging(salesAndPackaging);
    }


    /**
     * 生成销售货号与包装的BOM
     * @param id
     * @return
     */
    @Transactional
    @Override
    public int generateSalesAndPackagingBom(Integer id) {
        // 获取销售货号及包装信息
        SalesAndPackaging salesAndPackagingDB = salesAndPackagingMapper.selectSalesAndPackagingById(id);
        // 生成BOM表物料管理信息
        return bomMainService.generateBomMainBySalesPackage(salesAndPackagingDB);
    }

    /**
     * 修改销售货号及包装
     *
     * @param salesAndPackaging 销售货号及包装
     * @param opt
     * @return 结果
     */
    @Transactional
    @Override
    public int updateSalesAndPackaging(SalesAndPackaging salesAndPackaging, String opt)
    {
        if("Y".equalsIgnoreCase(opt)) {
            if(StringUtils.isEmpty(salesAndPackaging.getSalesNumber())) {
                assistService.getAndUpdateSalesAndPackageNo(salesAndPackaging);
            }
        }
        // 更新销售货号关联产品信息
        salesAndPackagingMapper.deleteSalesPackagingProductRelationBySalesPackagingId(salesAndPackaging.getId());
        insertSalesPackagingProductRelation(salesAndPackaging);

        // 更新销售货号关联物料信息
        salesPackagingMaterialMapper.deleteSalesPackagingMaterialBySalesPackagingId(salesAndPackaging.getId());
        insertSalesPackagingMaterial(salesAndPackaging);


        return salesAndPackagingMapper.updateSalesAndPackagingWithoutNullCheck(salesAndPackaging);


    }

    /**
     * 批量删除销售货号及包装
     * 
     * @param ids 需要删除的销售货号及包装主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSalesAndPackagingByIds(Long[] ids)
    {
        salesAndPackagingMapper.deleteSalesPackagingProductRelationBySalesPackagingIds(ids);
        return salesAndPackagingMapper.deleteSalesAndPackagingByIds(ids);
    }

    /**
     * 删除销售货号及包装信息
     * 
     * @param id 销售货号及包装主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSalesAndPackagingById(Long id)
    {
        salesAndPackagingMapper.deleteSalesPackagingProductRelationBySalesPackagingId(id);
        return salesAndPackagingMapper.deleteSalesAndPackagingById(id);
    }


    /**
     * 新增销售货号关联产品信息
     * 
     * @param salesAndPackaging 销售货号及包装对象
     */
    public void insertSalesPackagingProductRelation(SalesAndPackaging salesAndPackaging)
    {
        List<SalesPackagingProductRelation> salesPackagingProductRelationList = salesAndPackaging.getSalesPackagingProductRelationList();
        Long id = salesAndPackaging.getId();
        if (StringUtils.isNotNull(salesPackagingProductRelationList))
        {
            List<SalesPackagingProductRelation> list = new ArrayList<SalesPackagingProductRelation>();
            for (SalesPackagingProductRelation salesPackagingProductRelation : salesPackagingProductRelationList)
            {
                salesPackagingProductRelation.setSalesPackagingId(id);
                salesPackagingProductRelation.setModificationDate(salesAndPackaging.getModificationDate());
                salesPackagingProductRelation.setModifier(salesAndPackaging.getModifier());
                salesPackagingProductRelation.setCreationDate(salesAndPackaging.getCreationDate());
                salesPackagingProductRelation.setCreator(salesAndPackaging.getCreator());
                list.add(salesPackagingProductRelation);
            }
            if (list.size() > 0)
            {
                salesAndPackagingMapper.batchSalesPackagingProductRelation(list);
            }
        }
    }

    /**
     * 新增销售货号关联物料信息
     *
     * @param salesAndPackaging 销售货号及包装对象
     */
    public void insertSalesPackagingMaterial(SalesAndPackaging salesAndPackaging)
    {
        List<SalesPackagingMaterial> salesPackagingMaterialList = salesAndPackaging.getSalesPackagingMaterialRelationList();
        Long id = salesAndPackaging.getId();
        if (StringUtils.isNotNull(salesPackagingMaterialList))
        {
            List<SalesPackagingMaterial> list = new ArrayList<SalesPackagingMaterial>();
            // 包装编码处理
            String salesNumber  = salesAndPackaging.getSalesNumber();
            if(null != salesNumber && salesNumber.indexOf("-") != -1) {
                String[] arrs = salesNumber.split("-");
                salesNumber = arrs[0] + "-" + arrs[1];
            }
            for (SalesPackagingMaterial salesPackagingMaterial : salesPackagingMaterialList)
            {
                if(!StringUtils.isEmpty(salesAndPackaging.getOldProductNo())) {
                    salesPackagingMaterial.setOldProductNo(salesAndPackaging.getOldProductNo());
                }
                salesPackagingMaterial.setSalesPackagingId(id);
                salesPackagingMaterial.setPackagingCode(salesNumber);
                salesPackagingMaterial.setModificationDate(salesAndPackaging.getModificationDate());
                salesPackagingMaterial.setModifier(salesAndPackaging.getModifier());
                salesPackagingMaterial.setCreationDate(salesAndPackaging.getCreationDate());
                salesPackagingMaterial.setCreator(salesAndPackaging.getCreator());
                list.add(salesPackagingMaterial);
            }
            if (list.size() > 0)
            {
                salesPackagingMaterialMapper.batchInsertSalesPackagingMaterial(list);
            }
        }
    }
}

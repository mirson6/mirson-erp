package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.ISizeBookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

/**
 * 尺码簿Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-26
 */
@Service
public class SizeBookServiceImpl implements ISizeBookService 
{

    private static final Logger log = LoggerFactory.getLogger(SizeBookServiceImpl.class);

    @Autowired
    private SizeBookMapper sizeBookMapper;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private SalesAndPackagingMapper salesAndPackagingMapper;

    @Autowired
    private BomOperationRouteMapper bomOperationRouteMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private IAssistService assistService;

    @Autowired
    private SizeBookRouteMapper sizeBookRouteMapper;


    /**
     * 查询尺码簿
     * 
     * @param id 尺码簿主键
     * @return 尺码簿
     */
    @Override
    public SizeBook selectSizeBookById(Long id)
    {
        SizeBook sizeBook = sizeBookMapper.selectSizeBookById(id);
        if(null != sizeBook) {
            SizeBookRoute sizeBookRoute = new SizeBookRoute();
            sizeBookRoute.setSizeBookId(sizeBook.getId());
            List<SizeBookRoute> bomRouteList = sizeBookRouteMapper.selectSizeBookRouteList(sizeBookRoute);
            sizeBook.setBomRouteList(bomRouteList);
        }

        return sizeBook;
    }

    /**
     * 查询尺码簿列表
     * 
     * @param sizeBook 尺码簿
     * @return 尺码簿
     */
    @Override
    public List<SizeBook> selectSizeBookList(SizeBook sizeBook)
    {
        return sizeBookMapper.selectSizeBookList(sizeBook);
    }

    /**
     * 匹配产品货号
     * @param productNo
     * @param bomMainMap
     * @return
     */
    private List<BomMain> getMatchBomMap(String productNo, Map<String, BomMain> bomMainMap) {
        List<BomMain> resultList = new ArrayList<>();
        for(Map.Entry<String, BomMain> entry : bomMainMap.entrySet()) {
            if(entry.getValue().getMaterialCode().indexOf(productNo) != -1) {
                resultList.add(entry.getValue());
                return resultList;
            }
        }
        return resultList;
    }


    /**
     * 获取尺码簿缓存信息
     * @return
     */
    public Map<Long, SizeBook> selectSizeBookMap() {
        List<SizeBook> sizeBookList = sizeBookMapper.selectSizeBookList(new SizeBook());
        Map<Long, SizeBook> results = new HashMap<>();
        if(null != sizeBookList && sizeBookList.size() > 0) {
            for(SizeBook sizeBook : sizeBookList) {
                results.put(sizeBook.getId(), sizeBook);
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
            if("尺码簿".equals(sheetName) || "尺码簿物料主档".equals(sheetName)) {
                Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
                ExcelUtil<SizeBook> util = new ExcelUtil<SizeBook>(SizeBook.class);
                List<SizeBook> sizeBookList = util.importExcel(sheetName, file.getInputStream(), 0);
                Map<String, Long> seqMap = new HashMap<>();
                if (null != sizeBookList && sizeBookList.size() > 0) {
                    for (SizeBook sizeBook : sizeBookList) {
                        // 匹配物料
                        List<BomMain> bomMainList = getMatchBomMap(sizeBook.getProductNo(), bomMainMap);
                        if (null == bomMainList || bomMainList.size() < 1) {
                            throw new ServiceException("未能找到产品货号: " + sizeBook.getProductNo());
                        }
                        String bizCode = Constants.BIZ_CODE_SIZE_BOOK + sizeBook.getCustomerCode()+"_" + sizeBook.getProductNo();
                        Long seq = seqMap.get(bizCode);
                        if(null == seq) {
                            seqMap.put(bizCode, 1L);
                        }else {
                            seqMap.put(bizCode, seq+1);
                        }
                        sizeBook.setCreator(userName);
                        sizeBook.setCreationDate(curDate);
                        sizeBook.setModifier(userName);
                        sizeBook.setModificationDate(curDate);
                        sizeBook.setMaterialMasterId(bomMainList.get(0).getId());
                        sizeBook.setFormStatus(Constants.BILL_STATUS_APPROVED);
                        sizeBookMapper.insertSizeBook(sizeBook);
//                        bomMainService.insertBomMainBySizeBook(sizeBook, true);
                        rows++;
                    }
                    for(Map.Entry<String, Long> entry : seqMap.entrySet()) {
                        bomMainMapper.insertSequenceByBizCode(entry.getKey());
                        bomMainService.updateSequenceByBizCode(entry.getKey(), entry.getValue() + 1 );
                    }

                }
            }else if("尺码簿包装信息产品".equals(sheetName) || "尺码簿包装信息".equals(sheetName)) {
                Map<Long, SizeBook> sizeBookMap = selectSizeBookMap();
                Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
                ExcelUtil<PackagingMaterial> util = new ExcelUtil<PackagingMaterial>(PackagingMaterial.class);
                List<PackagingMaterial> packagingMaterialList = util.importExcel(sheetName, file.getInputStream(), 0);
                if(null != packagingMaterialList && packagingMaterialList.size() > 0) {
                    for(PackagingMaterial packagingMaterial : packagingMaterialList) {
                        SizeBook sizeBook = sizeBookMap.get(packagingMaterial.getSizeBookId());
                        if(null == sizeBook) {
                            throw new ServiceException("未找到尺码簿, id: " + packagingMaterial.getSizeBookId());
                        }
                        packagingMaterial.setCreator(userName);
                        packagingMaterial.setCreationDate(curDate);
                        packagingMaterial.setModifier(userName);
                        packagingMaterial.setModificationDate(curDate);
                        BomMain bomMain = bomMainMap.get(packagingMaterial.getMaterialCode());
                        if(null != bomMain) {
                            // 修复BOM物料关联关系
                            bomMainMapper.repairSourceFromById(Constants.BIZ_CODE_SIZE_BOOK + packagingMaterial.getSizeBookId(), bomMain.getId());
                        }
                        sizeBookMapper.insertPackagingMaterial(packagingMaterial);
                        rows++;
                    }
                }
            }else if("销售货号包装信息".equals(sheetName)) {
                Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
                Map<Long, SizeBook> sizeBookMap = selectSizeBookMap();
                ExcelUtil<PackagingMaterial> util = new ExcelUtil<PackagingMaterial>(PackagingMaterial.class);
                List<PackagingMaterial> packagingMaterialList = util.importExcel(sheetName, file.getInputStream(), 0);
                if(null != packagingMaterialList && packagingMaterialList.size() > 0) {
                    Map<String, Set<Long>> repeatMap = new HashMap<>();
                    for (PackagingMaterial packagingMaterial : packagingMaterialList) {
                        BomMain bomMain = bomMainMap.get(packagingMaterial.getMaterialCode());
                        if(null == bomMain) {
                            throw new ServiceException("未能找到物料编码: " + packagingMaterial.getMaterialCode());
                        }
                        SizeBook sizeBook = sizeBookMap.get(packagingMaterial.getSizeBookId());
                        if(null == sizeBook) {
//                            throw new ServiceException("未能找到尺码簿, 产品货号: " + packagingMaterial.getProductNo() + ", 顺序号: " + packagingMaterial.getSizeSequenceNumber());
                            throw new ServiceException("未能找到尺码簿, ID: " + sizeBook.getId());
                        }
                        Set<Long> sizeBookIds = repeatMap.get(bomMain.getMaterialCode());
                        if(null== sizeBookIds) {
                            // 修复BOM物料关联关系
                            bomMainMapper.repairSourceFromById(Constants.BIZ_CODE_SIZE_BOOK + sizeBook.getId(), bomMain.getId());
                            sizeBookIds = new HashSet<>();
                            sizeBookIds.add(packagingMaterial.getSizeBookId());
                            repeatMap.put(bomMain.getMaterialCode(), sizeBookIds);
                        }else {
                            if(sizeBookIds.contains(packagingMaterial.getSizeBookId())) {
                                // 存在， 不修复
                            }else {
                                // 添加新的，
                                throw new ServiceException("物料编码： " + packagingMaterial.getMaterialCode() + "关联了不同的尺码, 尺码ID: " + sizeBook.getId());
//                                sizeBookIds.add(packagingMaterial.getSizeBookId());
//                                repeatMap.put(bomMain.getMaterialCode(), sizeBookIds);
//                                bomMainMapper.repairSourceFromById(Constants.BIZ_CODE_SIZE_BOOK + sizeBook.getId(), bomMain.getId());
                                // 说明存在相同的组件物料编码, TODO 需修改生成新的物料编码， 最后位累加1
//                                BomMain newBom = bomMainService.selectBomMainByIdNoRoute(bomMain.getId());
//                                newBom.setId(null);
//                                newBom.setSourceFrom(Constants.BIZ_CODE_SIZE_BOOK + packagingMaterial.getSizeBookId());
//                                bomMainService.insertBomMain(newBom);
                            }

                        }

                        rows++;
                    }
                }

            }else if("尺码簿工序".equals(sheetName)){
                Map<Long, SizeBook> sizeBookMap = selectSizeBookMap();
                ExcelUtil<ImportSizeBookRoute> util = new ExcelUtil<ImportSizeBookRoute>(ImportSizeBookRoute.class);
                List<ImportSizeBookRoute> sizeBookRouteList = util.importExcel(sheetName, file.getInputStream(), 0);
                if(null != sizeBookRouteList && sizeBookRouteList.size() > 0) {
                    for(ImportSizeBookRoute bookRoute : sizeBookRouteList) {

                        SizeBook sizeBook = sizeBookMap.get(bookRoute.getSizeBookId());
                        if(null == sizeBook) {
                            throw new ServiceException("未找到尺码簿, id: " + bookRoute.getSizeBookId());
                        }
                        bookRoute.setCustomerCode(sizeBook.getCustomerCode());
                        bookRoute.setProductNo(sizeBook.getProductNo());
                        bookRoute.setCreator(userName);
                        bookRoute.setCreationDate(curDate);
                        bookRoute.setModifier(userName);
                        bookRoute.setModificationDate(curDate);
                        // 更新模具信息
                        bookRoute.updateMoldInfo();
                        sizeBookRouteMapper.insertSizeBookRoute(bookRoute);
                        rows++;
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
     * 新增尺码簿
     * 
     * @param sizeBook 尺码簿
     * @return 结果
     */
    @Transactional
    @Override
    public int insertSizeBook(SizeBook sizeBook)
    {
        // 保存
        if (Constants.BILL_STATUS_SUBMIT.equals(sizeBook.getFormStatus()) && StringUtils.isEmpty(sizeBook.getSequenceNumber())) {
            sizeBook.setSequenceNumber(assistService.getAndUpdateSizeBookSeq(sizeBook));
        }
        int rows = sizeBookMapper.insertSizeBook(sizeBook);
        insertPackagingMaterial(sizeBook);
        insertSizeBookRoute(sizeBook);
        return rows;
    }



    /**
     * 修改尺码簿
     * 
     * @param sizeBook 尺码簿
     * @return 结果
     */
    @Transactional
    @Override
    public int updateSizeBook(SizeBook sizeBook, String opt)
    {
        sizeBookMapper.deletePackagingMaterialBySizeBookId(sizeBook.getId());
        insertPackagingMaterial(sizeBook);

        if (Constants.BILL_STATUS_SUBMIT.equals(sizeBook.getFormStatus()) ) {
            if(StringUtils.isEmpty(sizeBook.getSequenceNumber())) {
                sizeBook.setSequenceNumber(assistService.getAndUpdateSizeBookSeq(sizeBook));
            }else {
                // 新增重复校验逻辑
                int existCount = sizeBookMapper.checkSequenceNumberExist(
                        sizeBook.getCustomerCode(),
                        sizeBook.getProductNo(),
                        sizeBook.getSequenceNumber(),
                        sizeBook.getId() // 排除当前记录自身
                );
                if(existCount > 0){
                    throw new ServiceException("顺序号已存在，客户编码-产品货号-顺序号组合必须唯一");
                }
            }
            if(null != sizeBook.getId()) {
                String sourceFrom = Constants.BIZ_CODE_SIZE_BOOK + sizeBook.getId();
                updateBomMainSizeBookInfo(sizeBook, sourceFrom);

                SalesAndPackaging packagingParams = new SalesAndPackaging();
                packagingParams.setSizeBookId(sizeBook.getId());
                List<SalesAndPackaging> salesAndPackagingList = salesAndPackagingMapper.selectSalesAndPackagingList(packagingParams);
                if(null != salesAndPackagingList && salesAndPackagingList.size() > 0) {
                    for(SalesAndPackaging salesAndPackaging : salesAndPackagingList) {
                        String salesSourceFrom = Constants.BIZ_CODE_SIZE_BOOK_PACKAGING + salesAndPackaging.getId();
                        updateBomMainSizeBookInfo(sizeBook, salesSourceFrom);
                    }
                }
            }

        }
        // 新增对 sizeBookRouteList 的处理
        sizeBookMapper.deleteSizeBookRouteBySizeBookId(sizeBook.getId());
        insertSizeBookRoute(sizeBook);
        return sizeBookMapper.updateSizeBookWithoutNullCheck(sizeBook);
    }

    private void updateBomMainSizeBookInfo(SizeBook sizeBook, String sourceFrom) {
        BomMain paramBomMain = new BomMain();
        paramBomMain.setSourceFrom(sourceFrom);
        List<BomMain> bomMainList = bomMainMapper.selectBomMainList(paramBomMain);
        if(null != bomMainList && bomMainList.size() > 0) {
            for (BomMain bomMain : bomMainList) {
                bomMain.setOuterBoxBranches(sizeBook.getOuterBoxBranches());
                bomMain.setInnerBoxBranches(sizeBook.getInnerBoxBranches());
                bomMain.setBoxesPerInnerBox(sizeBook.getBoxesPerInnerBox());
                bomMain.setInnerBoxHeight(sizeBook.getInnerBoxHeight());
                bomMain.setInnerBoxLength(sizeBook.getInnerBoxLength());
                bomMain.setInnerBoxWidth(sizeBook.getInnerBoxWidth());
                bomMain.setInnerBoxHeight(sizeBook.getInnerBoxHeight());
                bomMain.setInnerBoxLength(sizeBook.getInnerBoxLength());
                bomMain.setInnerBoxWidth(sizeBook.getInnerBoxWidth());
                bomMain.setOuterBoxWidth(sizeBook.getOuterBoxWidth());
                bomMain.setOuterBoxHeight(sizeBook.getOuterBoxHeight());
                bomMain.setOuterBoxLength(sizeBook.getOuterBoxLength());

                BomOperationRoute routeParams = new BomOperationRoute();
                routeParams.setMaterialId(bomMain.getId());
                List<BomOperationRoute> bomOperationRouteList = bomOperationRouteMapper.selectBomOperationRouteList(routeParams);
                if(null != bomOperationRouteList && bomOperationRouteList.size() > 0) {
                    for(BomOperationRoute operationRoute : bomOperationRouteList) {
                        operationRoute.setOuterBoxBranches(sizeBook.getOuterBoxBranches());
                        operationRoute.setInnerBoxBranches(sizeBook.getInnerBoxBranches());
                        bomOperationRouteMapper.updateBomOperationRoute(operationRoute);
                    }
                }
                bomMainMapper.updateBomMain(bomMain);
            }
        }
    }

    /**
     * 审批尺码簿
     *
     * @param sizeBook 尺码簿
     * @return 结果
     */
    @Transactional
    @Override
    public int approveSizeBook(SizeBook sizeBook)
    {
        // 生成物料信息
        if(Constants.BILL_STATUS_APPROVED.equals(sizeBook.getFormStatus())) {
            bomMainService.insertBomMainBySizeBook(sizeBook, false);
        }
        // 更新尺码簿的审批状态
        SizeBook updateSizeBook = new SizeBook();
        updateSizeBook.setId(sizeBook.getId());
        updateSizeBook.setFormStatus(sizeBook.getFormStatus());
        return sizeBookMapper.updateSizeBook(updateSizeBook);
    }



    /**
     * 批量删除尺码簿
     * 
     * @param ids 需要删除的尺码簿主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSizeBookByIds(Long[] ids)
    {
        sizeBookMapper.deletePackagingMaterialBySizeBookIds(ids);
        return sizeBookMapper.deleteSizeBookByIds(ids);
    }

    /**
     * 删除尺码簿信息
     * 
     * @param id 尺码簿主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSizeBookById(Long id)
    {
        sizeBookMapper.deletePackagingMaterialBySizeBookId(id);
        return sizeBookMapper.deleteSizeBookById(id);
    }

    /**
     * 新增包装材料信息
     * 
     * @param sizeBook 尺码簿对象
     */
    public void insertPackagingMaterial(SizeBook sizeBook)
    {
        List<PackagingMaterial> packagingMaterialList = sizeBook.getPackagingMaterialList();
        Long id = sizeBook.getId();
        if (StringUtils.isNotNull(packagingMaterialList))
        {
            List<PackagingMaterial> list = new ArrayList<PackagingMaterial>();
            for (PackagingMaterial packagingMaterial : packagingMaterialList)
            {
                packagingMaterial.setSizeBookId(id);
                packagingMaterial.setSizeSequenceNumber(sizeBook.getSequenceNumber());
                list.add(packagingMaterial);
            }
            if (list.size() > 0)
            {
                sizeBookMapper.batchPackagingMaterial(list);
            }
        }
    }

    /**
     * 新增尺码簿路由信息
     * 
     * @param sizeBook 尺码簿对象
     */
    public void insertSizeBookRoute(SizeBook sizeBook)
    {
        List<SizeBookRoute> sizeBookRouteList = sizeBook.getBomRouteList();
        Long id = sizeBook.getId();
        if (StringUtils.isNotNull(sizeBookRouteList))
        {
            List<SizeBookRoute> list = new ArrayList<SizeBookRoute>();
            for (SizeBookRoute sizeBookRoute : sizeBookRouteList)
            {
                sizeBookRoute.setModifier(sizeBook.getModifier());
                sizeBookRoute.setModificationDate(sizeBook.getModificationDate());
                sizeBookRoute.setProductNo(sizeBook.getProductNo());
                sizeBookRoute.setCustomerCode(sizeBook.getCustomerCode());
                sizeBookRoute.setSequenceNumber(sizeBook.getSequenceNumber());
                sizeBookRoute.setSizeBookId(id);
                list.add(sizeBookRoute);
            }
            if (list.size() > 0)
            {
                sizeBookRouteMapper.batchSizeBookRoute(list);
            }
        }
    }
}

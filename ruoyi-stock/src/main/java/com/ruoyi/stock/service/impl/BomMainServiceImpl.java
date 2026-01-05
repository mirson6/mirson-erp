package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IBomMainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.*;

/**
 * BOM表物料管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-10
 */
@Service
public class BomMainServiceImpl implements IBomMainService
{
    private static final Logger log = LoggerFactory.getLogger(BomMainServiceImpl.class);

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private BomDetailMapper bomDetailMapper;

    @Autowired
    private SizeBookMapper sizeBookMapper;

    @Autowired
    private BomOperationRouteMapper bomOperationRouteMapper;

    @Autowired
    private SalesPackagingProductRelationMapper salesPackagingProductRelationMapper;

    @Autowired
    private SalesAndPackagingMapper salesAndPackagingMapper;

    @Autowired
    private SalesPackagingMaterialMapper salesPackagingMaterialMapper;

    @Autowired
    private MoldManagementMapper moldManagementMapper;

    @Autowired
    private SizeBookRouteMapper sizeBookRouteMapper;

    /**
     * 查询BOM表物料管理
     * 
     * @param id BOM表物料管理主键
     * @return BOM表物料管理
     */
    @Override
    public BomMain selectBomMainById(Long id)
    {

        BomMain bomMain = bomMainMapper.selectBomMainById(id);
        if(null != bomMain) {
            BomOperationRoute bomOperationRoute = new BomOperationRoute();
            bomOperationRoute.setMaterialId(bomMain.getId());
            List<BomOperationRoute> bomRouteList = bomOperationRouteMapper.selectBomOperationRouteList(bomOperationRoute);
            bomMain.setBomRouteList(bomRouteList);
        }
        return bomMain;
    }

    /**
     * 根据物料ID获取BOM详情
     * @param id
     * @return
     */
    @Override
    public BomMain selectBomMainByIdNoRoute(Long id)
    {

        BomMain bomMain = bomMainMapper.selectBomMainById(id);
        return bomMain;
    }



    /**
     * 根据物料编码查询BOM表物料
     * @param materialCode
     * @return
     */
    @Override
    public BomMain selectBomMainByCode(String materialCode)
    {

        BomMain bomMain = bomMainMapper.selectBomMainByCode(materialCode);
        if(null != bomMain) {
            BomOperationRoute bomOperationRoute = new BomOperationRoute();
            bomOperationRoute.setMaterialId(bomMain.getId());
            List<BomOperationRoute> bomRouteList = bomOperationRouteMapper.selectBomOperationRouteList(bomOperationRoute);
            bomMain.setBomRouteList(bomRouteList);
        }
        return bomMain;
    }

    /**
     * 根据物料编码获取物料信息
     * @param materialCode
     * @return
     */
    @Override
    public BomMain selectBomMainByCodeNoDetails(String materialCode)
    {
        BomMain bomMain = null;
        if(null != materialCode) {
            bomMain = bomMainMapper.selectBomMainByCode(materialCode);

        }
        return bomMain;
    }


    /**
     * 根据来源查找获取物料
     * @param sourceFrom
     * @return
     */
    @Override
    public BomMain selectBomMainBySourceFrom(String sourceFrom)
    {

        BomMain bomMain = bomMainMapper.selectBomMainBySourceFrom(sourceFrom);
        if(null != bomMain) {
            BomOperationRoute bomOperationRoute = new BomOperationRoute();
            bomOperationRoute.setMaterialId(bomMain.getId());
            List<BomOperationRoute> bomRouteList = bomOperationRouteMapper.selectBomOperationRouteList(bomOperationRoute);
            bomMain.setBomRouteList(bomRouteList);
        }
        return bomMain;
    }

    /**
     * 查询BOM表物料管理列表
     * 
     * @param bomMain BOM表物料管理
     * @return BOM表物料管理
     */
    @Override
    public List<BomMain> selectBomMainList(BomMain bomMain)
    {
        return bomMainMapper.selectBomMainList(bomMain);
    }

    /**
     * 查询库存BOM表物料管理列表
     * @param bomMain
     * @return
     */
    @Override
    public List<BomMain> selectWarehouseBomMainList(BomMain bomMain)
    {
        return bomMainMapper.selectWarehouseBomMainList(bomMain);
    }

    /**
     * 查询销售货号与物料关系
     *
     * @param bomMain BOM表物料管理
     * @return BOM表物料管理
     */
    @Override
    public List<BomMain> selectSalesBomMainList(BomMain bomMain)
    {
        return bomMainMapper.selectSalesBomMainList(bomMain);
    }

    /**
     * 根据物料编码获取物料信息， 只获取BomMain的主体信息
     * @param materialCodes
     * @return
     */
    @Override
    public List<BomMain> selectBomInfoByCodes(List<String> materialCodes) {
        return bomMainMapper.selectBomInfoByCodes(materialCodes);
    }

    /**
     * 新增BOM表物料管理
     * 
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBomMain(BomMain bomMain)
    {
        int rows = 0;
        try {
            rows = bomMainMapper.insertBomMain(bomMain);
        }catch (Exception e) {
            if ( e instanceof DuplicateKeyException) {
                throw new ServiceException("物料编码已存在");
            }else {
                throw new ServiceException("出现异常:" + e.getMessage());
            }

        }
        insertBomDetail(bomMain);
        insertBomOperationRouteDetail(bomMain);
        return rows;
    }

    @Override
    public Map<String, BomMain> selectBomMainMap() {
        List<BomMain> bomMainMapList = bomMainMapper.selectBomMainIds();
        Map<String, BomMain> results = new HashMap<>();
        if(null != bomMainMapList && bomMainMapList.size() > 0) {
            for(BomMain bomMain : bomMainMapList) {
                results.put(bomMain.getMaterialCode(), bomMain);
            }
        }
        return results;
    }

    /**
     * 获取物料ID
     * @param materialCode
     * @param bomMainMap
     * @return
     */
    private Long getMaterialId(String materialCode, Map<String, BomMain> bomMainMap) {
        BomMain bomMain = bomMainMap.get(materialCode);
        if(null != bomMain) {
            return bomMain.getId();
        }
        return null;
    }

    @Transactional
    @Override
    public String importBomMainList(String sheetName, MultipartFile file, Boolean updateSupport) {
        int rows = 0;
        try {
            Map<String, BomMain> bomMainMap = selectBomMainMap();
            Date curDate = new Date();
            String userName = "system";
            if ("包装BOM物料清单 (导入以这份为准)".equals(sheetName) || "包装BOM物料清单".equals(sheetName)  || "BOM物料清单".equals(sheetName) || "BOM浸染丝印色方".equals(sheetName)) {
                ExcelUtil<BomDetail> util = new ExcelUtil<BomDetail>(BomDetail.class);
                List<BomDetail> bomDetailList = util.importExcel(sheetName, file.getInputStream(), 0);
                if(null != bomDetailList && bomDetailList.size() > 0) {
                    for(BomDetail bomDetail : bomDetailList) {
                        BomMain bomMain = bomMainMap.get(bomDetail.getMaterialCode());
                        if(null == bomMain) {
                            throw new ServiceException("未找到物料编码：" + bomDetail.getMaterialCode());
                        }
                        BomMain componentMain = bomMainMap.get(bomDetail.getComponentCode());
                        if(null == componentMain) {
                            throw new ServiceException("未找到组件编码：" + bomDetail.getComponentCode());
                        }
                        bomDetail.setMaterialId(bomMain.getId());
                        bomDetail.setBomTableType(componentMain.getBomTableType());
                        bomDetail.setComponentId(componentMain.getId());
                        bomDetail.setBasicUnit(componentMain.getBasicUnit());
                        bomDetail.setComponentDescription(componentMain.getMaterialDescription());
                        bomDetail.setBillStatus(Constants.BILL_STATUS_APPROVED);
                        bomDetail.setCreator(userName);
                        bomDetail.setCreationTime(curDate);
                        bomDetail.setModifier(userName);
                        bomDetail.setModificationTime(curDate);
                        // 修复BOM物料关联关系
                        if(null != bomDetail.getSizeBookId()) {
                            bomMainMapper.repairSourceFromById(Constants.BIZ_CODE_SIZE_BOOK + bomDetail.getSizeBookId(), componentMain.getId());
                        }
                        if(updateSupport) {
                            int updateEffect = bomDetailMapper.updateBomDetailByCode(bomDetail);
                            if(updateEffect < 1) {
                                if("包装BOM物料清单 (导入以这份为准)".equals(sheetName)) {
                                    bomDetailMapper.insertBomDetail(bomDetail);
                                    rows++;
                                }
//                                throw new ServiceException("更新物料明细失败, 物料编码: " + bomDetail.getMaterialCode()+", 组件编码: " + bomDetail.getComponentCode());
                            }else {
                                rows++;
                            }

                        }else {
                            bomDetailMapper.insertBomDetail(bomDetail);
                            rows++;
                        }


                    }
                }

            } else if("工序明细".equals(sheetName)) {
                ExcelUtil<ImportBomOperationRoute> util = new ExcelUtil<ImportBomOperationRoute>(ImportBomOperationRoute.class);
                List<ImportBomOperationRoute> bomRouteList = util.importExcel(sheetName, file.getInputStream(), 0);
                for(ImportBomOperationRoute bomOperationRoute: bomRouteList) {
                    BomMain bomMain = bomMainMap.get(bomOperationRoute.getMaterialCode());
                    if(null == bomMain) {
                        throw new ServiceException("未找到物料编码: " + bomOperationRoute.getMaterialCode() + ", 物料名称: " + bomOperationRoute.getMaterialName());
                    }
                    bomOperationRoute.setMaterialId(bomMain.getId());
                    bomOperationRoute.setMaterialType(bomMain.getMaterialType());
                    bomOperationRoute.setCreator(userName);
                    bomOperationRoute.setCreationDate(curDate);
                    bomOperationRoute.setModifier(userName);
                    bomOperationRoute.setModificationDate(curDate);
                    // 更新模具信息
                    bomOperationRoute.updateMoldInfo();
                    bomOperationRouteMapper.insertBomOperationRoute(bomOperationRoute);
                    rows++;
                }

            } else {
                ExcelUtil<BomMain> util = new ExcelUtil<BomMain>(BomMain.class);
                List<BomMain> bomMainList = util.importExcel(sheetName, file.getInputStream(), 0);

                for (BomMain bomMain : bomMainList) {
                    bomMain.setId(null);
                    if ("包装BOM-半成品物料主档".equals(sheetName) || "包装BOM-半成品物料主档".equals(sheetName)) {
                        bomMain.setUseStatus("是");
                    }
                    bomMain.setApprover(userName);
                    bomMain.setApprovalDate(curDate);
                    bomMain.setBillStatus(Constants.BILL_STATUS_APPROVED);
                    bomMain.setCreator(userName);
                    bomMain.setCreationTime(curDate);
                    bomMain.setModifier(userName);
                    bomMain.setModificationTime(curDate);
                    // 修复BOM物料关联关系
                    if(null != bomMain.getSizeBookId()) {
                        bomMain.setSourceFrom(Constants.BIZ_CODE_SIZE_BOOK + bomMain.getSizeBookId());
                    }

                    if(updateSupport) {
                        // 覆盖更新
                        int updateEffect = bomMainMapper.updateBomMainByCode(bomMain);
                        if(updateEffect < 1) {
                            throw new ServiceException("更新物料主档失败, 物料编码: " + bomMain.getMaterialCode());
                        }
                        rows ++ ;
                    }else {
                        // 新增
                        Long materialId = getMaterialId(bomMain.getMaterialCode(), bomMainMap);
                        if(null != materialId) {
//                        log.error("重复物料编码: " + bomMain.getMaterialCode());
                            throw new ServiceException("重复的物料编码: " + bomMain.getMaterialCode());

                        }
                        else {
                            bomMainMapper.insertBomMain(bomMain);
                            rows++;
                        }

                    }

//                    bomMainMapper.insertBomMain(bomMain);
//                    rows++;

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
     * 根据业务编码获取业务序号
     * @param bizCode
     * @return
     */
    @Override
    public Long getSequenceByBizCode(String bizCode)
    {
        // 通过bizCode增加synchronized同步锁
        synchronized (bizCode.intern())
        {
            Long result = bomMainMapper.getSequenceByBizCode(bizCode);
            if(result == null){
                // 新增
                bomMainMapper.insertSequenceByBizCode(bizCode);
                result = 0L;
            }

            return result;
        }
    }

    /**
     * 更新业务序号
     * @param bizCode
     * @param seqNum
     * @return
     */
    @Override
    public int updateSequenceByBizCode(String bizCode, long seqNum)
    {
        return bomMainMapper.updateSequenceByBizCode(bizCode, seqNum);
    }


    /**
     * 传递一个int类型数字， 返回4位的字符串
     * @param seq
     * @return
     */
    private String getSequence(long seq)
    {
        String str = String.valueOf(seq);
        int len = str.length();
        if(len > 4) {
            return str.substring(0, 4);
        }
        for (int i = 0; i < 4 - len; i++)
        {
            str = "0" + str;
        }
        return str;
    }

    /**
     * 将BigDecimal的null值转换成0
     * @param value
     * @return
     */
    private BigDecimal null2Zero(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }


    /**
     * 根据样品生成物料
     * @param sampleInfo
     * @return
     */
    @Transactional
    @Override
    public int generateBomMainBySample(SampleInfo sampleInfo) {
        // 删除原有生成数据
        String sourceFrom = Constants.BIZ_CODE_SMAPLE_INFO + "_" + sampleInfo.getId();
        BomMain bomMainFlag = new BomMain();
        bomMainFlag.setSourceFrom(sourceFrom);
        List<BomMain> bomMainListDB = bomMainMapper.selectBomMainList(bomMainFlag);
        if(null != bomMainListDB && bomMainListDB.size() > 0) {
            BomMain bomMain = bomMainListDB.get(0);
            SizeBook sizeBookFlag = new SizeBook();
            sizeBookFlag.setProductNo(bomMain.getMaterialCode());
            List<SizeBook> sizeBookList = sizeBookMapper.selectSizeBookList(sizeBookFlag);
            if(null != sizeBookList && sizeBookList.size() > 0) {
               log.warn("样品ID：" + sampleInfo.getId() + "已经关联尺码簿，产品货号：" + sampleInfo.getProductNo());
               return 0;
            }
            bomOperationRouteMapper.deleteBomOperationRouteByBomId(bomMain.getId());
            bomMainMapper.deleteBomDetailByMaterialId(bomMain.getId());
            bomMainMapper.deleteBomMainById(bomMain.getId());
        }

        BomMain bomMainDB = bomMainMapper.selectBomMainByCode(sampleInfo.getProductNo());
        if(null != bomMainDB) {
            throw new ServiceException("BOM物料已存在，物料编码：" + sampleInfo.getProductNo());
        }
        BomMain bomMain = new BomMain();
        bomMain.setMaterialCode(sampleInfo.getProductNo());
        bomMain.setMaterialName(sampleInfo.getMaterialDescription());
        bomMain.setMaterialDescription(sampleInfo.getMaterialDescription());
        bomMain.setMaterialImagePath(sampleInfo.getProductImagePath());
        bomMain.setEnglishDescription(sampleInfo.getEnglishDescription());
        bomMain.setMaterialType("成品");
        bomMain.setBomTableType("成品BOM");
        bomMain.setMaterialType(sampleInfo.getMaterialCategory());
        bomMain.setSubMaterialCategory(sampleInfo.getMaterialSubcategory());
        bomMain.setFactoryName(sampleInfo.getBranchFactory());
        bomMain.setSalesColor(sampleInfo.getProductColorNumber());
        bomMain.setLength(sampleInfo.getLength());
        bomMain.setWidth(sampleInfo.getWidth());
        bomMain.setHeight(sampleInfo.getHeight());
        bomMain.setLengthUnit(sampleInfo.getLengthUnit());
        bomMain.setBasicUnit(sampleInfo.getBasicUnit());
        bomMain.setProductionUnit(sampleInfo.getProductionUnit());
        bomMain.setWeightUnit(sampleInfo.getWeightUnit());
        bomMain.setRemark(sampleInfo.getRemark());
        bomMain.setMaterialActionMode("对单生产");
        bomMain.setUseStatus("是");
        bomMain.setSourceFrom(sourceFrom);
        bomMainMapper.insertBomMain(bomMain);
        return 1;
    }

    /**
     * 根据销售货号生成物料
     * @param salesAndPackaging
     * @return
     */
    @Override
    @Transactional
    public int generateBomMainBySalesPackage(SalesAndPackaging salesAndPackaging) {
        //先删除bomMain的明细信息， 再删除bomMain
        String sourceFrom = Constants.BIZ_CODE_SIZE_BOOK_PACKAGING + "_" + salesAndPackaging.getId();
        BomMain bomMainFlag = new BomMain();
        Date curDate = new Date();
        bomMainFlag.setSourceFrom(sourceFrom);
        List<BomMain> bomMainListDB = bomMainMapper.selectBomMainList(bomMainFlag);
        if(null != bomMainListDB && bomMainListDB.size() > 0) {
            BomMain bomMain = bomMainListDB.get(0);
            bomOperationRouteMapper.deleteBomOperationRouteByBomId(bomMain.getId());
            bomMainMapper.deleteBomDetailByMaterialId(bomMain.getId());
            bomMainMapper.deleteBomMainById(bomMain.getId());
        }

        BomMain bomMain = new BomMain();
        BomMain paramBomMain = new BomMain();
        List<BomMain> bomMainList = null;
        if(!StringUtils.isEmpty(salesAndPackaging.getMaterialCode())) {
            paramBomMain.setMaterialCode(salesAndPackaging.getMaterialCode());
            bomMainList = bomMainMapper.selectBomMainList(paramBomMain);
            if (null != bomMainList && bomMainList.size() > 0) {
                BomMain productBomMain = bomMainList.get(0);
                BeanUtils.copyProperties(productBomMain, bomMain, "id");
            }
        }
        // 物料编码排除“-1”颜色（去除， 可能会重复）
//        bomMain.setMaterialCode(salesAndPackaging.getSalesNumber().substring(0, salesAndPackaging.getSalesNumber().length() -2));
        bomMain.setMaterialCode(salesAndPackaging.getSalesNumber());
        bomMain.setMaterialName(salesAndPackaging.getProductNumber());
        if(null != salesAndPackaging.getProductNumber() && salesAndPackaging.getProductNumber().length()> 14) {
            bomMain.setMaterialName(salesAndPackaging.getProductNumber().substring(0, 14));
        }
        bomMain.setMaterialDescription(bomMain.getMaterialName());
        bomMain.setMaterialType("半成品");
        bomMain.setBomTableType("包装BOM");
        bomMain.setMaterialCategory("包装BOM");
        bomMain.setMaterialActionMode("对单生产");
        bomMain.setSourceFrom(sourceFrom);

        SizeBook sizeBook = sizeBookMapper.selectSizeBookById(salesAndPackaging.getSizeBookId());
        if(null == sizeBook) {
            throw new ServiceException("未找到尺码簿的信息，尺码簿ID：" + salesAndPackaging.getSizeBookId());
        }
        bomMain.setOuterBoxBranches(sizeBook.getOuterBoxBranches());
        bomMain.setOuterBoxHeight(sizeBook.getOuterBoxHeight());
        bomMain.setOuterBoxLength(sizeBook.getOuterBoxLength());
        bomMain.setOuterBoxWidth(sizeBook.getOuterBoxWidth());
        bomMain.setBoxesPerInnerBox(sizeBook.getBoxesPerInnerBox());

        bomMain.setInnerBoxBranches(sizeBook.getInnerBoxBranches());
        bomMain.setInnerBoxHeight(sizeBook.getInnerBoxHeight());
        bomMain.setInnerBoxWidth(sizeBook.getInnerBoxWidth());
        bomMain.setInnerBoxLength(sizeBook.getInnerBoxLength());

        bomMain.setLengthUnit(sizeBook.getLengthUnit());
        bomMain.setSizeSequence(sizeBook.getSequenceNumber());
        bomMainMapper.insertBomMain(bomMain);

        List<BomDetail> bomDetailList = new ArrayList<>();
        paramBomMain = new BomMain();
        paramBomMain.setSourceFrom(Constants.BIZ_CODE_SIZE_BOOK + salesAndPackaging.getSizeBookId());
        bomMainList = bomMainMapper.selectBomMainList(paramBomMain);
        // 提取bomMainList的ID作为set集合
        Set<String> bomDetailSet = new HashSet<>();
        for(BomMain bomDetail : bomMainList) {
            bomDetailSet.add(bomDetail.getMaterialCode());
        }
        // 尺码簿关联的包装材料也需生成
        List<PackagingMaterial> packagingMaterialList = sizeBook.getPackagingMaterialList();
        if(null != packagingMaterialList && packagingMaterialList.size() > 0) {
            List<String> materialCodes = new ArrayList<>();
            for(PackagingMaterial packagingMaterial : packagingMaterialList) {
                if(!bomDetailSet.contains(packagingMaterial.getMaterialCode())) {
                    materialCodes.add(packagingMaterial.getMaterialCode());
                }
            }
            List<BomMain> packageBomMainList = bomMainMapper.selectBomInfoByCodes(materialCodes);
            if(null != packageBomMainList && packageBomMainList.size() > 0) {
                for(BomMain bom : packageBomMainList) {
                    convertBomDetail(bomDetailList, bomMain, bom, sizeBook);
                }
            }
        }

        if(null != bomMainList && bomMainList.size() > 0) {
            for(BomMain bom : bomMainList) {
                convertBomDetail(bomDetailList, bomMain, bom, sizeBook);
            }
            // 根据尺码簿的附加包装物料生成BOM明细
            bomMainMapper.batchBomDetail(bomDetailList);
        }else {
            log.warn("尺码簿ID：" + salesAndPackaging.getSizeBookId() + "没有生成物料，不能生成销售货号包装的物料，销售货号：" + salesAndPackaging.getSalesNumber());
            return 0;
        }

        // 生成包装工序
        SizeBookRoute sizeBookRoute = new SizeBookRoute();
        sizeBookRoute.setSizeBookId(sizeBook.getId());
        List<SizeBookRoute> bomRouteList = sizeBookRouteMapper.selectSizeBookRouteList(sizeBookRoute);
        if(null != bomRouteList && bomRouteList.size() > 0){
            List<BomOperationRoute>  routeList = new ArrayList<>();
            for(SizeBookRoute bomRoute : bomRouteList) {
                BomOperationRoute saveBomRoute = new BomOperationRoute();
                BeanUtils.copyProperties(bomRoute, saveBomRoute, "id");
                saveBomRoute.setMaterialId(bomMain.getId());
                saveBomRoute.setMaterialCode(bomMain.getMaterialCode());
                saveBomRoute.setMaterialName(bomMain.getMaterialName());
                saveBomRoute.setMaterialDescription(bomMain.getMaterialDescription());
                saveBomRoute.setMaterialProcessCode(bomMain.getMaterialCode());
                saveBomRoute.setMaterialType(bomMain.getMaterialType());
                saveBomRoute.setCreator(bomMain.getCreator());
                saveBomRoute.setCreationDate(curDate);
                saveBomRoute.setModifier(bomMain.getModifier());
                saveBomRoute.setModificationDate(curDate);
                routeList.add(saveBomRoute);
            }
            bomOperationRouteMapper.batchBomOperationRouteDetail(routeList);
        }
        return 1;
    }

    private void convertBomDetail(List<BomDetail> bomDetailList, BomMain bomMain, BomMain bom, SizeBook sizeBook) {
        BomDetail bomDetail = new BomDetail();
        bomDetail.setComponentCode(bom.getMaterialCode());
        bomDetail.setComponentName(bom.getMaterialName());
        bomDetail.setMaterialId(bomMain.getId());
        bomDetail.setMaterialCode(bomMain.getMaterialCode());
        bomDetail.setMaterialType(bom.getMaterialType());
        bomDetail.setMaterialCategory(bom.getMaterialCategory());
        bomDetail.setBomTableType(bom.getBomTableType());
        bomDetail.setBasicUnit("PC");
        bomDetail.setProductionUnit("PC");
        bomDetail.setBasicQuantity(new BigDecimal(1));
        if("外箱".equals(bom.getSubMaterialCategory())) {
            bomDetail.setComponentQuantity(new BigDecimal(1));
            bomDetail.setBasicUseQuantity(new BigDecimal(1));
        }else if("地盒".equals(bom.getSubMaterialCategory())){
            bomDetail.setComponentQuantity(new BigDecimal(sizeBook.getBoxesPerInnerBox()));
            bomDetail.setBasicUseQuantity(new BigDecimal(sizeBook.getBoxesPerInnerBox()));
        }else if( "天盒".equals(bom.getSubMaterialCategory())) {
            bomDetail.setComponentQuantity(new BigDecimal(sizeBook.getBoxesPerInnerBox()));
            bomDetail.setBasicUseQuantity(new BigDecimal(sizeBook.getBoxesPerInnerBox()));
        }else {
            if(bom.getConversionQuantity() == null || bom.getConversionQuantity().compareTo(BigDecimal.ZERO) == 0) {
                bomDetail.setComponentQuantity(BigDecimal.ONE);
                bomDetail.setBasicUseQuantity(BigDecimal.ONE);
            }else {
                // 每内盒数量 * 每箱内盒数
                bomDetail.setComponentQuantity(bom.getConversionQuantity());
                bomDetail.setBasicUseQuantity(new BigDecimal(sizeBook.getBoxesPerInnerBox() * bom.getConversionQuantity().longValue()));
            }
        }
        bomDetail.setComponentUnit("PC");
        bomDetail.setModificationTime(new Date());
        bomDetailList.add(bomDetail);
    }

    /**
     * 根据尺码簿生成物料
     * @param sizeBook
     * @return
     */
    public BomMain generateBomMainBySizeBook(SizeBook sizeBook, long seq, int flag, String type, PackagingMaterial packagingMaterial) {
        BomMain bomMain = new BomMain();
        String materialCode = sizeBook.getCustomerCode() + (char) (flag + 64) + "-" + getSequence(seq);
        bomMain.setMaterialCode(materialCode);
        bomMain.setSizeSequence(sizeBook.getSequenceNumber());
        if("out".equalsIgnoreCase(type)){
            // 外箱
            String materialDescA = "外箱_"+sizeBook.getOuterBoxPaperQuality() + "_" + null2Zero(sizeBook.getOuterBoxLength()) + "*" + null2Zero(sizeBook.getOuterBoxWidth()) + "*" + null2Zero(sizeBook.getOuterBoxHeight());
            bomMain.setMaterialName(materialDescA);
            bomMain.setMaterialDescription(materialDescA);
            bomMain.setSubMaterialCategory("外箱");
            bomMain.setLength(sizeBook.getOuterBoxLength());
            bomMain.setWidth(sizeBook.getOuterBoxWidth());
            bomMain.setHeight(sizeBook.getOuterBoxHeight());
        }else if("in".equalsIgnoreCase(type)) {
            // 地盒
            String materialDescB = "地盒_"+sizeBook.getInnerBoxPaperQualityGround() + "_" + null2Zero(sizeBook.getInnerBoxLength()) + "*" + null2Zero(sizeBook.getInnerBoxWidth()) + "*" + null2Zero(sizeBook.getInnerBoxHeight());
            bomMain.setMaterialName(materialDescB);
            bomMain.setMaterialDescription(materialDescB);
            bomMain.setSubMaterialCategory("地盒");
            bomMain.setLength(sizeBook.getInnerBoxLength());
            bomMain.setWidth(sizeBook.getInnerBoxWidth());
            bomMain.setHeight(sizeBook.getInnerBoxHeight());
        }else if("top".equalsIgnoreCase(type)) {
            // 天盒
            String materialDescC = "天盒_"+sizeBook.getInnerBoxPaperQualityGround() + "_" + null2Zero(sizeBook.getInnerBoxLength()) + "*" + null2Zero(sizeBook.getInnerBoxWidth()) + "*" + null2Zero(sizeBook.getInnerBoxHeight());
            bomMain.setMaterialName(materialDescC);
            bomMain.setMaterialDescription(materialDescC);
            bomMain.setSubMaterialCategory("天盒");
            bomMain.setLength(sizeBook.getInnerBoxLength());
            bomMain.setWidth(sizeBook.getInnerBoxWidth());
            bomMain.setHeight(sizeBook.getInnerBoxHeight());
        }else if("other".equalsIgnoreCase(type)){
            // 其他
            String packCategory = packagingMaterial.getPackagingCategory();
            String packSubCategory = packagingMaterial.getPackagingSubcategory();
            String materialDescD = (StringUtils.isEmpty(packSubCategory)?packCategory:packSubCategory) + "_"+sizeBook.getInnerBoxPaperQualityGround() + "_" + null2Zero(packagingMaterial.getLength()) + "*" + null2Zero(packagingMaterial.getWidth()) + "*" + null2Zero(packagingMaterial.getHeight());
            if(null == packCategory || packCategory.equals("胶袋")) {
                materialDescD = (StringUtils.isEmpty(packSubCategory)?packCategory:packSubCategory) + "_"+sizeBook.getInnerBoxPaperQualityGround() + "_" + null2Zero(packagingMaterial.getWidth()) + "*" + null2Zero(packagingMaterial.getLength()) + "*" + null2Zero(packagingMaterial.getHeight());
            }
            bomMain.setMaterialName(materialDescD);
            bomMain.setMaterialDescription(materialDescD);
            bomMain.setSubMaterialCategory("其他");
            bomMain.setLength(sizeBook.getInnerBoxLength());
            bomMain.setWidth(sizeBook.getInnerBoxWidth());
            bomMain.setHeight(sizeBook.getInnerBoxHeight());
            bomMain.setConversionQuantity(new BigDecimal(packagingMaterial.getQuantityPerInnerBox()));
        }
        bomMain.setBillStatus(Constants.BILL_STATUS_INIT);
        bomMain.setMaterialType("包装材料");
        bomMain.setBomTableType("包装BOM");
        bomMain.setMaterialCategory("纸箱(箱盒)");
        bomMain.setFactoryName("K厂");
        bomMain.setConversionRate("1");
        bomMain.setConversionUnit("PC");
        bomMain.setPurchaseUnit("PC");
        bomMain.setMaterialActionMode("对单生产");
        bomMain.setBaseQuantity(new BigDecimal(1));
        bomMain.setUseStatus("是");
        bomMain.setOuterBoxBranches(sizeBook.getOuterBoxBranches());
        bomMain.setInnerBoxBranches(sizeBook.getInnerBoxBranches());

        bomMain.setSourceFrom(Constants.BIZ_CODE_SIZE_BOOK + sizeBook.getId());
        bomMain.setBillStatus(Constants.BILL_STATUS_APPROVED);
        bomMain.setCreator(sizeBook.getCreator());
        bomMain.setCreationTime(sizeBook.getCreateTime());
        bomMain.setUpdateBy(sizeBook.getUpdateBy());
        bomMain.setUpdateTime(sizeBook.getUpdateTime());
        return bomMain;
    }

    /**
     * 根据尺码簿生成BOM表数据
     *
     * @param sizeBook
     * @param isImport
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBomMainBySizeBook(SizeBook sizeBook, boolean isImport)
    {
        int flag = 0;
        String sizeBookFlag  = Constants.BIZ_CODE_SIZE_BOOK  + sizeBook.getId();
        BomMain bomMainFlag = new BomMain();
        bomMainFlag.setSourceFrom(sizeBookFlag);
        List<BomMain> bomMainList = bomMainMapper.selectBomMainList(bomMainFlag);
        // 检查尺码簿的物料是否已经关联销售货号的产品
        SalesAndPackaging salesAndPackaging = new SalesAndPackaging();
        salesAndPackaging.setSizeBookId(sizeBook.getId());
        if(!isImport) {
            List<SalesAndPackaging> salesAndPackagingList = salesAndPackagingMapper.selectSalesAndPackagingList(salesAndPackaging);
            if(null != salesAndPackagingList && salesAndPackagingList.size()> 0){
                String message = "尺码簿已经与销售货号包装关联，不能重复生成. 尺码簿ID：" + sizeBook.getId() + ", 销售货号：" + salesAndPackagingList.get(0).getSalesNumber();
                log.warn(message);
                throw new ServiceException(message);
            }
        }
        // 删除原有的物料信息
        if(null != bomMainList && bomMainList.size() > 0 ){
            for(BomMain delBom: bomMainList) {
                bomOperationRouteMapper.deleteBomOperationRouteByBomId(delBom.getId());
                bomMainMapper.deleteBomDetailByMaterialId(delBom.getId());
                bomMainMapper.deleteBomMainById(delBom.getId());
            }
        }
        log.info("删除原有的物料信息，sizeBookFlag:" + sizeBookFlag + ", 删除数量：" + bomMainList.size());
        // 生成物料信息
        long seq = getSequenceByBizCode(Constants.BIZ_CODE_SIZE_BOOK_MATERIAL + sizeBook.getCustomerCode());
        BomMain bomMain = generateBomMainBySizeBook(sizeBook, seq, ++flag,"out", null);
        bomMainMapper.insertBomMain(bomMain);
        if(null != sizeBook.getInnerBoxPaperQualityGround() && !sizeBook.getInnerBoxPaperQualityGround().equals("")) {
            // 地盒
            BomMain bom = generateBomMainBySizeBook(sizeBook, seq, ++flag,"in", null);
            bomMainMapper.insertBomMain(bom);
        }
        if(null != sizeBook.getInnerBoxPaperQualityTop() && !sizeBook.getInnerBoxPaperQualityTop().equals("")){
            // 天盒
            BomMain bom =generateBomMainBySizeBook(sizeBook, seq, ++flag,"top", null);
            bomMainMapper.insertBomMain(bom);
        }

        // 根据尺码簿的附加包装物料生成BOM明细(手动录入维护, 暂不生成)
//        List<PackagingMaterial> packagingMaterialList = sizeBook.getPackagingMaterialList();
//        if(null != packagingMaterialList && packagingMaterialList.size() > 0) {
//            for(PackagingMaterial packagingMaterial : packagingMaterialList) {
//                BomMain bom = generateBomMainBySizeBook(sizeBook, seq, ++flag,"other", packagingMaterial);
//                bomMainMapper.insertBomMain(bom);
//            }
//        }
        // 更新序号
        bomMainMapper.updateSequenceByBizCode(Constants.BIZ_CODE_SIZE_BOOK_MATERIAL + sizeBook.getCustomerCode(), ++seq);
        return flag;
    }



    /**
     * 修改BOM表物料管理 ( 复制BOM明细 )
     *
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    @Transactional
    @Override
    public int copyBomMain(BomMain bomMain, Integer bomSelectFlag,
                           String[] materialCodes, Long[] detailIds)
    {
        int result = 0;
        // 找到所有物料信息
        List<BomMain> bomMainList = bomMainMapper.selectBomInfoByCodes(Arrays.asList(materialCodes));
        if(null == bomMainList || bomMainList.size() < 1) {
            throw new ServiceException("未找到物料信息!");
        }
        if(bomSelectFlag.equals(1)) {
            // 物料
            List<BomDetail> bomDetailList = bomMain.getBomDetailList();
            for(BomDetail bomDetail : bomDetailList) {
                boolean existDetail = false;
                for(Long detailId : detailIds) {
                    if(detailId.equals(bomDetail.getId())) {
                       existDetail = true;
                       break;
                    }
                }

                if(existDetail) {
                    for (String matrialCode : materialCodes) {
                        boolean existBom = false;
                        for (BomMain bom : bomMainList) {
                            if (bom.getMaterialCode().equals(matrialCode)) {
                                addBomDetail(bomDetail, bom);
                                result++;
                                existBom = true;
                                break;
                            }
                        }
                        if(!existBom) {
                            throw new ServiceException("未找到物料信息! 物料编码: " + matrialCode);
                        }

                    }
                }
            }
        }else if(bomSelectFlag.equals(2)) {
            // 工序
            List<BomOperationRoute> bomRouteList = bomMain.getBomRouteList();
            for(BomOperationRoute route: bomRouteList) {
                boolean existDetail = false;
                for(Long detailId : detailIds) {
                    if(detailId.equals(route.getId())) {
                        existDetail = true;
                        break;
                    }
                }
                if(existDetail) {
                    for (String matrialCode : materialCodes) {
                        boolean existBom = false;
                        for (BomMain bom : bomMainList) {
                            if (bom.getMaterialCode().equals(matrialCode)) {
                                addBomOperationRoute(route, bom);
                                result++;
                                existBom = true;
                                break;
                            }
                        }
                        if(!existBom) {
                            throw new ServiceException("未找到物料信息! 物料编码: " + matrialCode);
                        }

                    }
                }
            }
        }

        return result;
    }

    /**
     * 增加物料明细
     * @param bomDetail
     * @param bomMain
     */
    private void addBomDetail(BomDetail bomDetail, BomMain bomMain) {
        bomDetail.setMaterialCode(bomMain.getMaterialCode());
        bomDetail.setMaterialId(bomMain.getId());
        bomDetail.setInventoryQuantity(bomMain.getInventoryQuantity());
        bomDetail.setBillStatus(bomMain.getBillStatus());
        bomDetailMapper.insertBomDetail(bomDetail);
    }

    /**
     * 增加物料工序
     * @param bomOperationRoute
     * @param bomMain
     */
    private void addBomOperationRoute(BomOperationRoute bomOperationRoute, BomMain bomMain) {
        bomOperationRoute.setMaterialId(bomMain.getId());
        bomOperationRoute.setMaterialName(bomMain.getMaterialName());
        bomOperationRoute.setMaterialDescription(bomMain.getMaterialDescription());
        bomOperationRoute.setMaterialCode(bomMain.getMaterialCode());
        bomOperationRoute.setMaterialType(bomMain.getMaterialType());
        bomOperationRoute.setCreator(bomMain.getCreator());
        bomOperationRoute.setCreationDate(bomMain.getCreationTime());
        bomOperationRoute.setModifier(bomMain.getModifier());
        bomOperationRoute.setModificationDate(bomMain.getModificationTime());
        bomOperationRouteMapper.insertBomOperationRoute(bomOperationRoute);
    }


    /**
     * 修改BOM表物料管理
     * 
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBomMain(BomMain bomMain)
    {
        bomOperationRouteMapper.deleteBomOperationRouteByBomId(bomMain.getId());
        bomMainMapper.deleteBomDetailByMaterialId(bomMain.getId());
        insertBomDetail(bomMain);
        insertBomOperationRouteDetail(bomMain);
        if(Constants.BILL_STATUS_SUBMIT.equals(bomMain.getBillStatus())) {
            // 更新物料明细
            BomDetail queryDetail = new BomDetail();
            queryDetail.setComponentId(bomMain.getId());
            List<BomDetail> bomDetailList = bomDetailMapper.selectBomDetailList(queryDetail);
            if(null != bomDetailList && bomDetailList.size() > 0 ) {
                for(BomDetail detail : bomDetailList) {
                    detail.setComponentName(bomMain.getMaterialName());
                    detail.setProductColorNumber(StringUtils.isEmpty(bomMain.getProductColorNumber()) ? bomMain.getSalesColor() : bomMain.getProductColorNumber());
                    detail.setBasicUnit(bomMain.getBasicUnit());
                    detail.setProductionUnit(bomMain.getProductionUnit());
                    detail.setMaterialCategory(bomMain.getMaterialCategory());
                    detail.setWeightUnit(bomMain.getWeightUnit());
                    bomDetailMapper.updateBomDetail(detail);
                }
            }
            // 更新尺码簿的包装材料明细, 更新字段：物料名称、物料类别、物料子类别、数量单位（对应物料主档的基本单位）
            updatePackagingMaterialByBomMain(bomMain);
            // 更新销售货号的包装物料
            updateSalesPackagingMaterialByBomMain(bomMain);
            // 更新销售包装产品关系字段
            updateSalesPackagingProductRelationByBomMain(bomMain);

        }
        return bomMainMapper.updateBomMain(bomMain);
    }

    // 更新销售货号的包装材料信息
    private void updateSalesPackagingMaterialByBomMain(BomMain bomMain) {
        int result = salesPackagingMaterialMapper.updatePackagingMaterialByBomMain(
                bomMain.getMaterialName(),
                bomMain.getSalesColor(),
                bomMain.getBaseQuantity(),
                bomMain.getMaterialCode()
        );
        log.info("更新销售货号包装材料信息: " + result + ", bom id: " + bomMain.getId());
    }

    // 更新销售包装产品关系字段（SalesPackagingProductRelation）
    private void updateSalesPackagingProductRelationByBomMain(BomMain bomMain) {
        int result = salesAndPackagingMapper.updateRelationFields(
                bomMain.getMaterialName(),
                bomMain.getProductionUnit(),
                bomMain.getBasicUnit(),
                bomMain.getSalesColor(),
                bomMain.getProductColorNumber(),
                bomMain.getMaterialCode()
        );

        log.info("更新销售货号包装产品信息: " + result + ", bom id: " + bomMain.getId());
    }

    /**
     * 更新尺码簿的包装材料明细信息
     * @param bomMain
     */
    private void updatePackagingMaterialByBomMain(BomMain bomMain) {
        // 通过物料来源获取关联的尺码簿ID（假设sourceFrom包含sizeBookId）
        String sourceFrom = bomMain.getSourceFrom();
        // 调用sizeBookMapper的更新方法
        int result = sizeBookMapper.updatePackagingMaterialFields(
                bomMain.getMaterialCode(),
                bomMain.getMaterialName(),
                bomMain.getMaterialCategory(),
                bomMain.getSubMaterialCategory(),
                bomMain.getBasicUnit()
        );
        log.info("更新尺码簿的包装材料信息: " + result + ", bom id: " + bomMain.getId());
    }

    /**
     * 批量删除BOM表物料管理
     * 
     * @param ids 需要删除的BOM表物料管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBomMainByIds(Long[] ids)
    {
        bomMainMapper.deleteBomDetailByMaterialIds(ids);
        bomOperationRouteMapper.deleteBomOperationRouteByBomIds(ids);
        return bomMainMapper.deleteBomMainByIds(ids);
    }

    /**
     * 删除BOM表物料管理信息
     * 
     * @param id BOM表物料管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBomMainById(Long id)
    {
        bomMainMapper.deleteBomDetailByMaterialId(id);
        bomOperationRouteMapper.deleteBomOperationRouteByBomId(id);
        return bomMainMapper.deleteBomMainById(id);
    }

    /**
     * 新增BOM工序路线信息
     *
     * @param bomMain BOM表物料管理对象
     */
    public void insertBomOperationRouteDetail(BomMain bomMain)
    {

        List<BomOperationRoute> bomOperationRouteList = bomMain.getBomRouteList();
        Long id = bomMain.getId();
        if (StringUtils.isNotNull(bomOperationRouteList))
        {
            List<BomOperationRoute> list = new ArrayList<>();
            for (BomOperationRoute bomOperationRoute : bomOperationRouteList)
            {
                bomOperationRoute.setMaterialId(id);
                bomOperationRoute.setMaterialDescription(bomMain.getMaterialDescription());
                bomOperationRoute.setMaterialCode(bomMain.getMaterialCode());
                bomOperationRoute.setMaterialType(bomMain.getMaterialType());
                bomOperationRoute.setCreator(bomMain.getCreator());
                bomOperationRoute.setCreationDate(bomMain.getCreationTime());
                bomOperationRoute.setModifier(bomMain.getModifier());
                bomOperationRoute.setModificationDate(bomMain.getModificationTime());
                list.add(bomOperationRoute);
            }
            if (list.size() > 0)
            {
                bomOperationRouteMapper.batchBomOperationRouteDetail(list);
            }
        }
    }

    /**
     * 新增BOM明细信息
     * 
     * @param bomMain BOM表物料管理对象
     */
    public void insertBomDetail(BomMain bomMain)
    {
        List<BomDetail> bomDetailList = bomMain.getBomDetailList();
        Long id = bomMain.getId();
        if (StringUtils.isNotNull(bomDetailList))
        {
            List<BomDetail> list = new ArrayList<BomDetail>();
            for (BomDetail bomDetail : bomDetailList)
            {
                bomDetail.setMaterialId(id);
                bomDetail.setMaterialCode(bomMain.getMaterialCode());
                bomDetail.setInventoryQuantity(bomMain.getInventoryQuantity());
                bomDetail.setBillStatus(bomMain.getBillStatus());
                bomDetail.setCreator(bomDetail.getCreator());
                bomDetail.setCreationTime(bomDetail.getCreationTime());
                bomDetail.setModifier(bomDetail.getModifier());
                bomDetail.setModificationTime(bomDetail.getModificationTime());

                list.add(bomDetail);
            }
            if (list.size() > 0)
            {
                try {
                    bomMainMapper.batchBomDetail(list);
                }catch (Exception e) {
                    if (e.getMessage().contains("Duplicate entry")) {
                        throw new ServiceException("存在重复的组件编码!");
                    } else {
                        throw e;
                    }
                }
            }
        }
    }


}

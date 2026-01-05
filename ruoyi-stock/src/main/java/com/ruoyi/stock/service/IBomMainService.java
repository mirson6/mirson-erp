package com.ruoyi.stock.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.stock.domain.BomMain;
import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.SampleInfo;
import com.ruoyi.stock.domain.SizeBook;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * BOM表物料管理Service接口
 * 
 * @author ruoyi
 * @date 2023-12-10
 */
public interface IBomMainService 
{
    /**
     * 查询BOM表物料管理
     * 
     * @param id BOM表物料管理主键
     * @return BOM表物料管理
     */
    public BomMain selectBomMainById(Long id);

    BomMain selectBomMainByIdNoRoute(Long id);

    BomMain selectBomMainByCode(String materialCode);

    BomMain selectBomMainByCodeNoDetails(String materialCode);

    BomMain selectBomMainBySourceFrom(String sourceFrom);

    /**
     * 查询BOM表物料管理列表
     * 
     * @param bomMain BOM表物料管理
     * @return BOM表物料管理集合
     */
    public List<BomMain> selectBomMainList(BomMain bomMain);

    List<BomMain> selectWarehouseBomMainList(BomMain bomMain);

    List<BomMain> selectSalesBomMainList(BomMain bomMain);

    List<BomMain> selectBomInfoByCodes(List<String> materialCodes);

    /**
     * 新增BOM表物料管理
     * 
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    public int insertBomMain(BomMain bomMain);

    Map<String, BomMain> selectBomMainMap();

    @Transactional
    String importBomMainList(String sheetName, MultipartFile file, Boolean updateSupport);

    /**
     * 根据业务编码获取业务序号
     * @param bizCode
     * @return
     */
    Long getSequenceByBizCode(String bizCode);

    int updateSequenceByBizCode(String bizCode, long seqNum);

    int generateBomMainBySample(SampleInfo sampleInfo);

    int generateBomMainBySalesPackage(SalesAndPackaging salesAndPackaging);

    @Transactional
    int insertBomMainBySizeBook(SizeBook sizeBook, boolean isImport);

    @Transactional
    int copyBomMain(BomMain bomMain, Integer bomSelectFlag,
                    String[] materialCodes, Long[] detailIds);

    /**
     * 修改BOM表物料管理
     * 
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    public int updateBomMain(BomMain bomMain);

    /**
     * 批量删除BOM表物料管理
     * 
     * @param ids 需要删除的BOM表物料管理主键集合
     * @return 结果
     */
    public int deleteBomMainByIds(Long[] ids);

    /**
     * 删除BOM表物料管理信息
     * 
     * @param id BOM表物料管理主键
     * @return 结果
     */
    public int deleteBomMainById(Long id);
}

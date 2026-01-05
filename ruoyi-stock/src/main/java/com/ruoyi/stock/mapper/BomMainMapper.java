package com.ruoyi.stock.mapper;

import com.ruoyi.stock.domain.BomDetail;
import com.ruoyi.stock.domain.BomMain;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * BOM表物料管理Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-10
 */
public interface BomMainMapper 
{
    /**
     * 查询BOM表物料管理
     * 
     * @param id BOM表物料管理主键
     * @return BOM表物料管理
     */
    public BomMain selectBomMainById(Long id);

    public List<BomMain> selectBomMainIds();

    /**
     * 根据物料编码查询BOM表物料管理
     * @param materialCode
     * @return
     */
    public BomMain selectBomMainByCode(String materialCode);


    public List<BomMain> selectBomMainBySalesProductCode(String productNumber);


    /**
     * 根据来源查询BOM表物料
     * @param sourceFrom
     * @return
     */
    public BomMain selectBomMainBySourceFrom(String sourceFrom);

    /**
     * 获取业务编号
     * @param bizCode
     * @return
     */
    public Long getSequenceByBizCode(String bizCode);

    /**
     * 更新
     * @param bizCode
     * @return
     */
    public int updateSequenceByBizCode(@Param("bizCode") String bizCode, @Param("seqNum") long seqNum);
    /**
     * 新增
     * @param bizCode
     */
    public void insertSequenceByBizCode(String bizCode);


    /**
     * 查询BOM表物料管理列表
     * 
     * @param bomMain BOM表物料管理
     * @return BOM表物料管理集合
     */
    public List<BomMain> selectBomMainList(BomMain bomMain);

    /**
     * 查询BOM表物料管理列表
     * @param bomMain
     * @return
     */
    public List<BomMain> selectWarehouseBomMainList(BomMain bomMain);



    /**
     * 查询销售BOM表物料管理列表
     * @param bomMain
     * @return
     */
    public List<BomMain> selectSalesBomMainList(BomMain bomMain);

    /**
     * 删除具有特定sourceFrom的BOM表物料管理
     *
     * @param sourceFrom BOM表物料管理的sourceFrom
     * @return 结果
     */
    public int deleteBomMainBySourceFrom(String sourceFrom);

    /**
     * 修复sourceFrom关联
     * @param ids
     * @return
     */
    public int repairSourceFromByIds(@Param("sourceFrom") String sourceFrom, @Param("ids") List<Long> ids);

    public int repairSourceFromById(@Param("sourceFrom") String sourceFrom, @Param("id") Long ids);

    /**
     * 新增BOM表物料管理
     * 
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    public int insertBomMain(BomMain bomMain);

    /**
     * 修改BOM表物料管理
     * 
     * @param bomMain BOM表物料管理
     * @return 结果
     */
    public int updateBomMain(BomMain bomMain);

    public int updateBomMainByCode(BomMain bomMain);


    /**
     * 更新库存数量
     * @param id
     * @param inventoryQuantity
     * @param optType
     * @return
     */
    public int updateBomMainInventoryQuantity(@Param("id") Long id, @Param("inventoryQuantity") BigDecimal inventoryQuantity, @Param("optType") String optType);

    /**
     * 删除BOM表物料管理
     * 
     * @param id BOM表物料管理主键
     * @return 结果
     */
    public int deleteBomMainById(Long id);

    /**
     * 根据来源批量删除
     * @param sourceFromList
     * @return
     */
    public int deleteBomMainBySourceFromList(List<String> sourceFromList);

    /**
     * 批量删除BOM表物料管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBomMainByIds(Long[] ids);

    /**
     * 批量删除BOM明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBomDetailByMaterialIds(Long[] ids);
    
    /**
     * 批量新增BOM明细
     * 
     * @param bomDetailList BOM明细列表
     * @return 结果
     */
    public int batchBomDetail(List<BomDetail> bomDetailList);

    /**
     * 通过BOM表物料管理主键删除BOM明细信息
     * 
     * @param id BOM表物料管理ID
     * @return 结果
     */
    public int deleteBomDetailByMaterialId(Long id);

    /**
     * 根据物料编码获取物料信息
     * @param materialCodes
     * @return
     */
    public List<BomMain> selectBomInfoByCodes(List<String> materialCodes);


    /**
     * 根据物料编码获取物料信息 (不包含明细)
     * @param materialCode
     * @return
     */
    public BomMain selectBomInfoByCodeNoDetail(String materialCode);



}


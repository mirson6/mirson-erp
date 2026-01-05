package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.BomDetail;

/**
 * BOM明细Mapper接口
 *
 * @author ruoyi
 * @date 2024-07-21
 */
public interface BomDetailMapper
{
    /**
     * 查询BOM明细
     *
     * @param id BOM明细主键
     * @return BOM明细
     */
    public BomDetail selectBomDetailById(Long id);

    /**
     * 查询BOM明细列表
     *
     * @param bomDetail BOM明细
     * @return BOM明细集合
     */
    public List<BomDetail> selectBomDetailList(BomDetail bomDetail);


    /**
     * 根据物料编码获取所有物料明细
     * @param materialCodes
     * @return
     */
    public List<BomDetail> selectBomDetailByMaterialCodes(List<String> materialCodes);



    /**
     * 新增BOM明细
     *
     * @param bomDetail BOM明细
     * @return 结果
     */
    public int insertBomDetail(BomDetail bomDetail);

    /**
     * 修改BOM明细
     *
     * @param bomDetail BOM明细
     * @return 结果
     */
    public int updateBomDetail(BomDetail bomDetail);


    public int updateBomDetailByCode(BomDetail bomDetail);

    /**
     * 修改BOM明细
     *
     * @param bomDetail BOM明细
     * @return 结果
     */
    public int updateBomDetailWithoutNullCheck(BomDetail bomDetail);


    /**
     * 删除BOM明细
     *
     * @param id BOM明细主键
     * @return 结果
     */
    public int deleteBomDetailById(Long id);

    /**
     * 批量删除BOM明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBomDetailByIds(Long[] ids);
}

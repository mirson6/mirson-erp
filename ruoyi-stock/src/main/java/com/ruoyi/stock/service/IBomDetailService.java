package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.BomDetail;

/**
 * BOM明细Service接口
 * 
 * @author ruoyi
 * @date 2024-01-03
 */
public interface IBomDetailService 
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

    /**
     * 批量删除BOM明细
     * 
     * @param ids 需要删除的BOM明细主键集合
     * @return 结果
     */
    public int deleteBomDetailByIds(Long[] ids);

    /**
     * 删除BOM明细信息
     * 
     * @param id BOM明细主键
     * @return 结果
     */
    public int deleteBomDetailById(Long id);
}

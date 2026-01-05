package com.ruoyi.stock.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.stock.domain.BomOperationRoute;

/**
 * BOM工序路线Service接口
 * 
 * @author ruoyi
 * @date 2024-01-09
 */
public interface IBomOperationRouteService 
{
    /**
     * 查询BOM工序路线
     * 
     * @param id BOM工序路线主键
     * @return BOM工序路线
     */
    public BomOperationRoute selectBomOperationRouteById(Long id);

    /**
     * 查询BOM工序路线列表
     * 
     * @param bomOperationRoute BOM工序路线
     * @return BOM工序路线集合
     */
    public List<BomOperationRoute> selectBomOperationRouteList(BomOperationRoute bomOperationRoute);

    Map<String, BomOperationRoute> selectBomOperationRouteMap();

    /**
     * 新增BOM工序路线
     * 
     * @param bomOperationRoute BOM工序路线
     * @return 结果
     */
    public int insertBomOperationRoute(BomOperationRoute bomOperationRoute);

    /**
     * 修改BOM工序路线
     * 
     * @param bomOperationRoute BOM工序路线
     * @return 结果
     */
    public int updateBomOperationRoute(BomOperationRoute bomOperationRoute);

    /**
     * 批量删除BOM工序路线
     * 
     * @param ids 需要删除的BOM工序路线主键集合
     * @return 结果
     */
    public int deleteBomOperationRouteByIds(Long[] ids);

    /**
     * 删除BOM工序路线信息
     * 
     * @param id BOM工序路线主键
     * @return 结果
     */
    public int deleteBomOperationRouteById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.BomOperationRoute;

/**
 * BOM工序路线Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-09
 */
public interface BomOperationRouteMapper 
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
     * 删除BOM工序路线
     * 
     * @param id BOM工序路线主键
     * @return 结果
     */
    public int deleteBomOperationRouteById(Long id);

    /**
     * 根据物料ID删除工序路线
     * @param bomId
     * @return
     */
    public int deleteBomOperationRouteByBomId(Long bomId);


    /**
     * 根据BOMID批量删除工序路线
     * @param ids
     * @return
     */
    public int deleteBomOperationRouteByBomIds(Long[] ids);


    /**
     * 批量删除BOM工序路线
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBomOperationRouteByIds(Long[] ids);


    /***
     *  批量保存BOM工序
     * @param bomOperationRoute
     */
    public void batchBomOperationRouteDetail(List<BomOperationRoute> bomOperationRoute);



}

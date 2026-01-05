package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SizeBookRoute;

/**
 * 尺码簿的工序路线Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-06
 */
public interface SizeBookRouteMapper 
{
    /**
     * 查询尺码簿的工序路线
     * 
     * @param id 尺码簿的工序路线主键
     * @return 尺码簿的工序路线
     */
    public SizeBookRoute selectSizeBookRouteById(Long id);

    /**
     * 查询尺码簿的工序路线列表
     * 
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 尺码簿的工序路线集合
     */
    public List<SizeBookRoute> selectSizeBookRouteList(SizeBookRoute sizeBookRoute);

    /**
     * 新增尺码簿的工序路线
     * 
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 结果
     */
    public int insertSizeBookRoute(SizeBookRoute sizeBookRoute);

    /**
     * 修改尺码簿的工序路线
     * 
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 结果
     */
    public int updateSizeBookRoute(SizeBookRoute sizeBookRoute);


    /**
     * 修改尺码簿的工序路线
     *
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 结果
     */
    public int updateSizeBookRouteWithoutNullCheck(SizeBookRoute sizeBookRoute);


    /**
     * 删除尺码簿的工序路线
     * 
     * @param id 尺码簿的工序路线主键
     * @return 结果
     */
    public int deleteSizeBookRouteById(Long id);

    /**
     * 批量删除尺码簿的工序路线
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSizeBookRouteByIds(Long[] ids);

    /**
     * 批量新增尺码簿路由信息
     *
     * @param sizeBookRouteList 尺码簿路由列表
     * @return 结果
     */
    int batchSizeBookRoute(List<SizeBookRoute> sizeBookRouteList);
}

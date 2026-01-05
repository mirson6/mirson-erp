package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.SizeBookRouteMapper;
import com.ruoyi.stock.domain.SizeBookRoute;
import com.ruoyi.stock.service.ISizeBookRouteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 尺码簿的工序路线Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-06
 */
@Service
public class SizeBookRouteServiceImpl implements ISizeBookRouteService 
{
    private static final Logger log = LoggerFactory.getLogger(SizeBookRouteServiceImpl.class);

    @Autowired
    private SizeBookRouteMapper sizeBookRouteMapper;

    /**
     * 查询尺码簿的工序路线
     * 
     * @param id 尺码簿的工序路线主键
     * @return 尺码簿的工序路线
     */
    @Override
    public SizeBookRoute selectSizeBookRouteById(Long id)
    {
        return sizeBookRouteMapper.selectSizeBookRouteById(id);
    }

    /**
     * 查询尺码簿的工序路线列表
     * 
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 尺码簿的工序路线
     */
    @Override
    public List<SizeBookRoute> selectSizeBookRouteList(SizeBookRoute sizeBookRoute)
    {
        return sizeBookRouteMapper.selectSizeBookRouteList(sizeBookRoute);
    }

    /**
     * 新增尺码簿的工序路线
     * 
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 结果
     */
    @Override
    public int insertSizeBookRoute(SizeBookRoute sizeBookRoute)
    {
        return sizeBookRouteMapper.insertSizeBookRoute(sizeBookRoute);
    }

    /**
     * 修改尺码簿的工序路线
     * 
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 结果
     */
    @Override
    public int updateSizeBookRoute(SizeBookRoute sizeBookRoute)
    {
        return sizeBookRouteMapper.updateSizeBookRoute(sizeBookRoute);
    }

    /**
     * 更新表单状态
     * @param  sizeBookRoute 尺码簿的工序路线
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(SizeBookRoute sizeBookRoute, String opt){
        SizeBookRoute updateSizeBookRoute = new SizeBookRoute();
        updateSizeBookRoute.setId(sizeBookRoute.getId());
        updateSizeBookRoute.setUpdateBy(sizeBookRoute.getUpdateBy());
        updateSizeBookRoute.setUpdateTime(sizeBookRoute.getUpdateTime());
        updateSizeBookRoute.setApprover(sizeBookRoute.getApprover());
        return sizeBookRouteMapper.updateSizeBookRoute(updateSizeBookRoute);
    }

    /**
     * 修改尺码簿的工序路线
     *
     * @param sizeBookRoute 尺码簿的工序路线
     * @return 结果
     */
    @Override
    public int updateSizeBookRouteWithoutNullCheck(SizeBookRoute sizeBookRoute)
    {
        return sizeBookRouteMapper.updateSizeBookRouteWithoutNullCheck(sizeBookRoute);
    }


    /**
     * 批量删除尺码簿的工序路线
     * 
     * @param ids 需要删除的尺码簿的工序路线主键
     * @return 结果
     */
    @Override
    public int deleteSizeBookRouteByIds(Long[] ids)
    {
        return sizeBookRouteMapper.deleteSizeBookRouteByIds(ids);
    }

    /**
     * 删除尺码簿的工序路线信息
     * 
     * @param id 尺码簿的工序路线主键
     * @return 结果
     */
    @Override
    public int deleteSizeBookRouteById(Long id)
    {
        return sizeBookRouteMapper.deleteSizeBookRouteById(id);
    }
}

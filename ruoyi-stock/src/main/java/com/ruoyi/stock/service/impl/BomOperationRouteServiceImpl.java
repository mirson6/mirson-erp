package com.ruoyi.stock.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.exception.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.BomOperationRouteMapper;
import com.ruoyi.stock.domain.BomOperationRoute;
import com.ruoyi.stock.service.IBomOperationRouteService;

/**
 * BOM工序路线Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-09
 */
@Service
public class BomOperationRouteServiceImpl implements IBomOperationRouteService 
{
    @Autowired
    private BomOperationRouteMapper bomOperationRouteMapper;

    /**
     * 查询BOM工序路线
     * 
     * @param id BOM工序路线主键
     * @return BOM工序路线
     */
    @Override
    public BomOperationRoute selectBomOperationRouteById(Long id)
    {
        return bomOperationRouteMapper.selectBomOperationRouteById(id);
    }

    /**
     * 查询BOM工序路线列表
     * 
     * @param bomOperationRoute BOM工序路线
     * @return BOM工序路线
     */
    @Override
    public List<BomOperationRoute> selectBomOperationRouteList(BomOperationRoute bomOperationRoute)
    {
        return bomOperationRouteMapper.selectBomOperationRouteList(bomOperationRoute);
    }


    @Override
    public Map<String, BomOperationRoute> selectBomOperationRouteMap() {
        List<BomOperationRoute> bomOperationRoutes = bomOperationRouteMapper.selectBomOperationRouteList(new BomOperationRoute());
        Map<String, BomOperationRoute> results = new HashMap<>();
        if(null != bomOperationRoutes && bomOperationRoutes.size() > 0) {
            for(BomOperationRoute bomRoute : bomOperationRoutes) {
                results.put(bomRoute.getMaterialCode() + bomRoute.getProcessName()+ bomRoute.getProcessCode(), bomRoute);
            }
        }
        return results;
    }


    public Map<String, BomOperationRoute> selectSecondBomOperationRouteMap() {
        List<BomOperationRoute> bomOperationRoutes = bomOperationRouteMapper.selectBomOperationRouteList(new BomOperationRoute());
        Map<String, BomOperationRoute> results = new HashMap<>();
        if(null != bomOperationRoutes && bomOperationRoutes.size() > 0) {
            for(BomOperationRoute bomRoute : bomOperationRoutes) {
                results.put(bomRoute.getMaterialCode() + bomRoute.getProcessName()+ bomRoute.getAssemOptSequence(), bomRoute);
            }
        }
        return results;
    }


    /**
     * 新增BOM工序路线
     * 
     * @param bomOperationRoute BOM工序路线
     * @return 结果
     */
    @Override
    public int insertBomOperationRoute(BomOperationRoute bomOperationRoute)
    {
        return bomOperationRouteMapper.insertBomOperationRoute(bomOperationRoute);
    }

    /**
     * 修改BOM工序路线
     * 
     * @param bomOperationRoute BOM工序路线
     * @return 结果
     */
    @Override
    public int updateBomOperationRoute(BomOperationRoute bomOperationRoute)
    {
        return bomOperationRouteMapper.updateBomOperationRoute(bomOperationRoute);
    }

    /**
     * 批量删除BOM工序路线
     * 
     * @param ids 需要删除的BOM工序路线主键
     * @return 结果
     */
    @Override
    public int deleteBomOperationRouteByIds(Long[] ids)
    {
        return bomOperationRouteMapper.deleteBomOperationRouteByIds(ids);
    }

    /**
     * 删除BOM工序路线信息
     * 
     * @param id BOM工序路线主键
     * @return 结果
     */
    @Override
    public int deleteBomOperationRouteById(Long id)
    {
        return bomOperationRouteMapper.deleteBomOperationRouteById(id);
    }
}

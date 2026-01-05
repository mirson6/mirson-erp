package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.BomDetailMapper;
import com.ruoyi.stock.domain.BomDetail;
import com.ruoyi.stock.service.IBomDetailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * BOM明细Service业务层处理
 *
 * @author ruoyi
 * @date 2024-07-21
 */
@Service
public class BomDetailServiceImpl implements IBomDetailService
{
    private static final Logger log = LoggerFactory.getLogger(BomDetailServiceImpl.class);

    @Autowired
    private BomDetailMapper bomDetailMapper;

    /**
     * 查询BOM明细
     *
     * @param id BOM明细主键
     * @return BOM明细
     */
    @Override
    public BomDetail selectBomDetailById(Long id)
    {
        return bomDetailMapper.selectBomDetailById(id);
    }

    /**
     * 查询BOM明细列表
     *
     * @param bomDetail BOM明细
     * @return BOM明细
     */
    @Override
    public List<BomDetail> selectBomDetailList(BomDetail bomDetail)
    {
        return bomDetailMapper.selectBomDetailList(bomDetail);
    }

    /**
     * 新增BOM明细
     *
     * @param bomDetail BOM明细
     * @return 结果
     */
    @Override
    public int insertBomDetail(BomDetail bomDetail)
    {
        return bomDetailMapper.insertBomDetail(bomDetail);
    }

    /**
     * 修改BOM明细
     *
     * @param bomDetail BOM明细
     * @return 结果
     */
    @Override
    public int updateBomDetail(BomDetail bomDetail)
    {
        return bomDetailMapper.updateBomDetail(bomDetail);
    }

    /**
     * 批量删除BOM明细
     *
     * @param ids 需要删除的BOM明细主键
     * @return 结果
     */
    @Override
    public int deleteBomDetailByIds(Long[] ids)
    {
        return bomDetailMapper.deleteBomDetailByIds(ids);
    }

    /**
     * 删除BOM明细信息
     *
     * @param id BOM明细主键
     * @return 结果
     */
    @Override
    public int deleteBomDetailById(Long id)
    {
        return bomDetailMapper.deleteBomDetailById(id);
    }
}

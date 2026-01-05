package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.SalesPackagingProductRelationMapper;
import com.ruoyi.stock.domain.SalesPackagingProductRelation;
import com.ruoyi.stock.service.ISalesPackagingProductRelationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 销售货号关联产品Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-25
 */
@Service
public class SalesPackagingProductRelationServiceImpl implements ISalesPackagingProductRelationService 
{
    private static final Logger log = LoggerFactory.getLogger(SalesPackagingProductRelationServiceImpl.class);

    @Autowired
    private SalesPackagingProductRelationMapper salesPackagingProductRelationMapper;

    /**
     * 查询销售货号关联产品
     * 
     * @param id 销售货号关联产品主键
     * @return 销售货号关联产品
     */
    @Override
    public SalesPackagingProductRelation selectSalesPackagingProductRelationById(Long id)
    {
        return salesPackagingProductRelationMapper.selectSalesPackagingProductRelationById(id);
    }

    /**
     * 查询销售货号关联产品列表
     * 
     * @param salesPackagingProductRelation 销售货号关联产品
     * @return 销售货号关联产品
     */
    @Override
    public List<SalesPackagingProductRelation> selectSalesPackagingProductRelationList(SalesPackagingProductRelation salesPackagingProductRelation)
    {
        return salesPackagingProductRelationMapper.selectSalesPackagingProductRelationList(salesPackagingProductRelation);
    }

    /**
     * 新增销售货号关联产品
     * 
     * @param salesPackagingProductRelation 销售货号关联产品
     * @return 结果
     */
    @Override
    public int insertSalesPackagingProductRelation(SalesPackagingProductRelation salesPackagingProductRelation)
    {
        return salesPackagingProductRelationMapper.insertSalesPackagingProductRelation(salesPackagingProductRelation);
    }

    /**
     * 修改销售货号关联产品
     * 
     * @param salesPackagingProductRelation 销售货号关联产品
     * @return 结果
     */
    @Override
    public int updateSalesPackagingProductRelation(SalesPackagingProductRelation salesPackagingProductRelation)
    {
        return salesPackagingProductRelationMapper.updateSalesPackagingProductRelation(salesPackagingProductRelation);
    }

    /**
     * 批量删除销售货号关联产品
     * 
     * @param ids 需要删除的销售货号关联产品主键
     * @return 结果
     */
    @Override
    public int deleteSalesPackagingProductRelationByIds(Long[] ids)
    {
        return salesPackagingProductRelationMapper.deleteSalesPackagingProductRelationByIds(ids);
    }

    /**
     * 删除销售货号关联产品信息
     * 
     * @param id 销售货号关联产品主键
     * @return 结果
     */
    @Override
    public int deleteSalesPackagingProductRelationById(Long id)
    {
        return salesPackagingProductRelationMapper.deleteSalesPackagingProductRelationById(id);
    }
}

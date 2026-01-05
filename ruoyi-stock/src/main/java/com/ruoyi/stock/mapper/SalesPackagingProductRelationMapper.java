package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SalesPackagingProductRelation;

/**
 * 销售货号关联产品Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-25
 */
public interface SalesPackagingProductRelationMapper 
{
    /**
     * 查询销售货号关联产品
     * 
     * @param id 销售货号关联产品主键
     * @return 销售货号关联产品
     */
    public SalesPackagingProductRelation selectSalesPackagingProductRelationById(Long id);

    /**
     * 查询销售货号关联产品列表
     * 
     * @param salesPackagingProductRelation 销售货号关联产品
     * @return 销售货号关联产品集合
     */
    public List<SalesPackagingProductRelation> selectSalesPackagingProductRelationList(SalesPackagingProductRelation salesPackagingProductRelation);

    /**
     * 新增销售货号关联产品
     * 
     * @param salesPackagingProductRelation 销售货号关联产品
     * @return 结果
     */
    public int insertSalesPackagingProductRelation(SalesPackagingProductRelation salesPackagingProductRelation);

    /**
     * 修改销售货号关联产品
     * 
     * @param salesPackagingProductRelation 销售货号关联产品
     * @return 结果
     */
    public int updateSalesPackagingProductRelation(SalesPackagingProductRelation salesPackagingProductRelation);

    /**
     * 删除销售货号关联产品
     * 
     * @param id 销售货号关联产品主键
     * @return 结果
     */
    public int deleteSalesPackagingProductRelationById(Long id);

    /**
     * 批量删除销售货号关联产品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesPackagingProductRelationByIds(Long[] ids);


    /**
     * 根据销售货号与包装ID获取
     * @param ids
     * @return
     */
    List<SalesPackagingProductRelation> selectSalesPackagingProductRelationBySalesPackagingIds(Long[] ids);
}

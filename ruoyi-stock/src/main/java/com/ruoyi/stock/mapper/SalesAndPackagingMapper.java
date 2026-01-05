package com.ruoyi.stock.mapper;

import java.util.List;

import com.ruoyi.stock.domain.BomMain;
import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.SalesPackagingProductRelation;
import org.apache.ibatis.annotations.Param;

/**
 * 销售货号及包装Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
public interface SalesAndPackagingMapper 
{
    /**
     * 查询销售货号及包装
     * 
     * @param id 销售货号及包装主键
     * @return 销售货号及包装
     */
    public SalesAndPackaging selectSalesAndPackagingById(Integer id);


    public SalesAndPackaging selectSalesAndPackagingByMaterialCode(String materialCode);


    public SalesAndPackaging selectSalesAndPackagingBySalesNumber(String salesNumber);


    public List<SalesAndPackaging> selectSalesAndPackagingIds();


    /**
     * 查询销售货号及包装列表
     *
     * @param salesNumberList 销售货号及包装
     * @return 销售货号及包装集合
     */
    public List<SalesAndPackaging> selectSalesPackagingProductRelationBySalesNumber(List<String> salesNumberList);

    /**
     * 查询销售货号及包装列表
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 销售货号及包装集合
     */
    public List<SalesAndPackaging> selectSalesAndPackagingList(SalesAndPackaging salesAndPackaging);

    /**
     * 新增销售货号及包装
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 结果
     */
    public int insertSalesAndPackaging(SalesAndPackaging salesAndPackaging);

    /**
     * 修改销售货号及包装
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 结果
     */
    public int updateSalesAndPackaging(SalesAndPackaging salesAndPackaging);

    /**
     * 修改销售货号及包装
     *
     * @param salesAndPackaging 销售货号及包装
     * @return 结果
     */
    public int updateSalesAndPackagingWithoutNullCheck(SalesAndPackaging salesAndPackaging);

    /**
     * 删除销售货号及包装
     * 
     * @param id 销售货号及包装主键
     * @return 结果
     */
    public int deleteSalesAndPackagingById(Long id);

    /**
     * 批量删除销售货号及包装
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesAndPackagingByIds(Long[] ids);

    /**
     * 批量删除销售货号关联产品
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesPackagingProductRelationBySalesPackagingIds(Long[] ids);
    
    /**
     * 批量新增销售货号关联产品
     * 
     * @param salesPackagingProductRelationList 销售货号关联产品列表
     * @return 结果
     */
    public int batchSalesPackagingProductRelation(List<SalesPackagingProductRelation> salesPackagingProductRelationList);
    

    /**
     * 通过销售货号及包装主键删除销售货号关联产品信息
     * 
     * @param id 销售货号及包装ID
     * @return 结果
     */
    public int deleteSalesPackagingProductRelationBySalesPackagingId(Long id);

    /**
     * 通过销售货号及包装主键查询销售货号关联产品信息
     * @param productNumber
     * @return
     */
    public int getSalesNumberByProductNumber(String productNumber);


    /**
     * 通过销售货号及包装主键修改销售货号关联产品信息
     * @param materialName
     * @param productionUnit
     * @param basicUnit
     * @param salesColor
     * @param productColorNumber
     * @return
     */
    public int updateRelationFields(
            @Param("materialName") String materialName,
            @Param("productionUnit") String productionUnit,
            @Param("basicUnit") String basicUnit,
            @Param("salesColor") String salesColor,
            @Param("productColorNumber") String productColorNumber,
            @Param("materialCode") String materialCode
    );

}

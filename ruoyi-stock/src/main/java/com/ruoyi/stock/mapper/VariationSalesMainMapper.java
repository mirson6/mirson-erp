package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.VariationSalesMain;
import com.ruoyi.stock.domain.VariationSalesDetail;

/**
 * 销售合同修改Mapper接口
 * 
 * @author ruoyi
 * @date 2024-02-14
 */
public interface VariationSalesMainMapper 
{
    /**
     * 查询销售合同修改
     * 
     * @param id 销售合同修改主键
     * @return 销售合同修改
     */
    public VariationSalesMain selectVariationSalesMainById(Long id);

    /**
     * 根据销售合同ID查询销售合同修改
     * @param salesMainId
     * @return
     */
    public VariationSalesMain selectVariationSalesBySalesMainId(Long salesMainId);

    /**
     * 查询销售合同修改列表
     * 
     * @param variationSalesMain 销售合同修改
     * @return 销售合同修改集合
     */
    public List<VariationSalesMain> selectVariationSalesMainList(VariationSalesMain variationSalesMain);

    /**
     * 新增销售合同修改
     * 
     * @param variationSalesMain 销售合同修改
     * @return 结果
     */
    public int insertVariationSalesMain(VariationSalesMain variationSalesMain);

    /**
     * 修改销售合同修改
     * 
     * @param variationSalesMain 销售合同修改
     * @return 结果
     */
    public int updateVariationSalesMain(VariationSalesMain variationSalesMain);


    /**
     * 修改销售合同修改
     *
     * @param variationSalesMain 销售合同修改
     * @return 结果
     */
    public int updateVariationSalesMainWithoutNullCheck(VariationSalesMain variationSalesMain);


    /**
     * 删除销售合同修改
     * 
     * @param id 销售合同修改主键
     * @return 结果
     */
    public int deleteVariationSalesMainById(Long id);

    /**
     * 批量删除销售合同修改
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVariationSalesMainByIds(Long[] ids);

    /**
     * 批量删除变更后销售明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVariationSalesDetailByVariationSalesMainIds(Long[] ids);
    
    /**
     * 批量新增变更后销售明细
     * 
     * @param variationSalesDetailList 变更后销售明细列表
     * @return 结果
     */
    public int batchVariationSalesDetail(List<VariationSalesDetail> variationSalesDetailList);
    

    /**
     * 通过销售合同修改主键删除变更后销售明细信息
     * 
     * @param id 销售合同修改ID
     * @return 结果
     */
    public int deleteVariationSalesDetailByVariationSalesMainId(Long id);
}

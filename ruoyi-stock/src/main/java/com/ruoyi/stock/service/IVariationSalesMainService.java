package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.VariationSalesMain;

/**
 * 销售合同修改Service接口
 * 
 * @author ruoyi
 * @date 2024-02-14
 */
public interface IVariationSalesMainService 
{
    /**
     * 查询销售合同修改
     * 
     * @param id 销售合同修改主键
     * @return 销售合同修改
     */
    public VariationSalesMain selectVariationSalesMainById(Long id);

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
     * 批量删除销售合同修改
     * 
     * @param ids 需要删除的销售合同修改主键集合
     * @return 结果
     */
    public int deleteVariationSalesMainByIds(Long[] ids);

    /**
     * 删除销售合同修改信息
     * 
     * @param id 销售合同修改主键
     * @return 结果
     */
    public int deleteVariationSalesMainById(Long id);
}

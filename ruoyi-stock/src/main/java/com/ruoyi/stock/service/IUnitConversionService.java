package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.UnitConversion;

/**
 * 单位转换基础Service接口
 * 
 * @author ruoyi
 * @date 2024-03-08
 */
public interface IUnitConversionService 
{
    /**
     * 查询单位转换基础
     * 
     * @param id 单位转换基础主键
     * @return 单位转换基础
     */
    public UnitConversion selectUnitConversionById(Long id);

    /**
     * 根据物料ID查询单位转换基础信息
     * @param materialId
     * @return
     */
    public UnitConversion selectUnitConversionByMaterialId(Long materialId);

    /**
     * 查询单位转换基础列表
     * 
     * @param unitConversion 单位转换基础
     * @return 单位转换基础集合
     */
    public List<UnitConversion> selectUnitConversionList(UnitConversion unitConversion);

    /**
     * 新增单位转换基础
     * 
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    public int insertUnitConversion(UnitConversion unitConversion);

    /**
     * 修改单位转换基础
     * 
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    public int updateUnitConversion(UnitConversion unitConversion);

    /**
     * 更新表单状态
     * @param  unitConversion 单位转换基础
     * @param opt
     * @return
     */
    public int updateFormStatus(UnitConversion unitConversion, String opt);

    /**
     * 修改单位转换基础
     *
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    public int updateUnitConversionWithoutNullCheck(UnitConversion unitConversion);

    /**
     * 批量删除单位转换基础
     * 
     * @param ids 需要删除的单位转换基础主键集合
     * @return 结果
     */
    public int deleteUnitConversionByIds(Long[] ids);

    /**
     * 删除单位转换基础信息
     * 
     * @param id 单位转换基础主键
     * @return 结果
     */
    public int deleteUnitConversionById(Long id);
}

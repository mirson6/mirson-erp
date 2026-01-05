package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.UnitConversion;
import org.apache.ibatis.annotations.Param;

/**
 * 单位转换基础Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-08
 */
public interface UnitConversionMapper 
{
    /**
     * 查询单位转换基础
     * 
     * @param id 单位转换基础主键
     * @return 单位转换基础
     */
    public UnitConversion selectUnitConversionById(Long id);

    /**
     * 根据物料获取单位转换基础信息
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
     * 检查是否存在重复的物料编码、基本单位和转换单位组合
     *
     * @param materialCode 物料编码
     * @param basicUnit 基本单位
     * @param conversionUnit 转换单位
     * @return 存在返回1，不存在返回0
     */
    int existsByMaterialCodeAndBaseUnitAndConversionUnit(@Param("materialCode") String materialCode,
                                                         @Param("basicUnit")String basicUnit,
                                                         @Param("conversionUnit")String conversionUnit, @Param("id")Long id);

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
     * 修改单位转换基础
     *
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    public int updateUnitConversionWithoutNullCheck(UnitConversion unitConversion);

    /**
     * 查找物料的单位转换基础信息
     */
    public UnitConversion selectUnitConversionByMaterialCode(@Param("materialCode")String materialCode,
                                                             @Param("basicUnit")String basicUnit, @Param("conversionUnit")String conversionUnit);


    /**
     * 删除单位转换基础
     * 
     * @param id 单位转换基础主键
     * @return 结果
     */
    public int deleteUnitConversionById(Long id);

    /**
     * 批量删除单位转换基础
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUnitConversionByIds(Long[] ids);
}

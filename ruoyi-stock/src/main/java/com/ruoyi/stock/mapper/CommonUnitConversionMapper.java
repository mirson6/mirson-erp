package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.CommonUnitConversion;

/**
 * 常用单位转换Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-22
 */
public interface CommonUnitConversionMapper 
{
    /**
     * 查询常用单位转换
     * 
     * @param id 常用单位转换主键
     * @return 常用单位转换
     */
    public CommonUnitConversion selectCommonUnitConversionById(Long id);

    /**
     * 查询常用单位转换列表
     * 
     * @param commonUnitConversion 常用单位转换
     * @return 常用单位转换集合
     */
    public List<CommonUnitConversion> selectCommonUnitConversionList(CommonUnitConversion commonUnitConversion);

    /**
     * 新增常用单位转换
     * 
     * @param commonUnitConversion 常用单位转换
     * @return 结果
     */
    public int insertCommonUnitConversion(CommonUnitConversion commonUnitConversion);

    /**
     * 修改常用单位转换
     * 
     * @param commonUnitConversion 常用单位转换
     * @return 结果
     */
    public int updateCommonUnitConversion(CommonUnitConversion commonUnitConversion);


    /**
     * 修改常用单位转换
     *
     * @param commonUnitConversion 常用单位转换
     * @return 结果
     */
    public int updateCommonUnitConversionWithoutNullCheck(CommonUnitConversion commonUnitConversion);


    /**
     * 删除常用单位转换
     * 
     * @param id 常用单位转换主键
     * @return 结果
     */
    public int deleteCommonUnitConversionById(Long id);

    /**
     * 批量删除常用单位转换
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCommonUnitConversionByIds(Long[] ids);
}

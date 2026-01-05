package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.CommonUnitConversionMapper;
import com.ruoyi.stock.domain.CommonUnitConversion;
import com.ruoyi.stock.service.ICommonUnitConversionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 常用单位转换Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-22
 */
@Service
public class CommonUnitConversionServiceImpl implements ICommonUnitConversionService 
{
    private static final Logger log = LoggerFactory.getLogger(CommonUnitConversionServiceImpl.class);

    @Autowired
    private CommonUnitConversionMapper commonUnitConversionMapper;

    /**
     * 查询常用单位转换
     * 
     * @param id 常用单位转换主键
     * @return 常用单位转换
     */
    @Override
    public CommonUnitConversion selectCommonUnitConversionById(Long id)
    {
        return commonUnitConversionMapper.selectCommonUnitConversionById(id);
    }

    /**
     * 查询常用单位转换列表
     * 
     * @param commonUnitConversion 常用单位转换
     * @return 常用单位转换
     */
    @Override
    public List<CommonUnitConversion> selectCommonUnitConversionList(CommonUnitConversion commonUnitConversion)
    {
        return commonUnitConversionMapper.selectCommonUnitConversionList(commonUnitConversion);
    }

    /**
     * 新增常用单位转换
     * 
     * @param commonUnitConversion 常用单位转换
     * @return 结果
     */
    @Override
    public int insertCommonUnitConversion(CommonUnitConversion commonUnitConversion)
    {
        return commonUnitConversionMapper.insertCommonUnitConversion(commonUnitConversion);
    }

    /**
     * 修改常用单位转换
     * 
     * @param commonUnitConversion 常用单位转换
     * @return 结果
     */
    @Override
    public int updateCommonUnitConversion(CommonUnitConversion commonUnitConversion)
    {
        return commonUnitConversionMapper.updateCommonUnitConversion(commonUnitConversion);
    }

    /**
     * 更新表单状态
     * @param  commonUnitConversion 常用单位转换
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(CommonUnitConversion commonUnitConversion, String opt){
        CommonUnitConversion updateCommonUnitConversion = new CommonUnitConversion();
        updateCommonUnitConversion.setId(commonUnitConversion.getId());
        updateCommonUnitConversion.setFormStatus(commonUnitConversion.getFormStatus());
        updateCommonUnitConversion.setUpdateBy(commonUnitConversion.getUpdateBy());
        updateCommonUnitConversion.setUpdateTime(commonUnitConversion.getUpdateTime());
        updateCommonUnitConversion.setApprover(commonUnitConversion.getApprover());
        updateCommonUnitConversion.setApprovalDate(commonUnitConversion.getApprovalDate());
        return commonUnitConversionMapper.updateCommonUnitConversion(commonUnitConversion);
    }

    /**
     * 修改常用单位转换
     *
     * @param commonUnitConversion 常用单位转换
     * @return 结果
     */
    @Override
    public int updateCommonUnitConversionWithoutNullCheck(CommonUnitConversion commonUnitConversion)
    {
        return commonUnitConversionMapper.updateCommonUnitConversionWithoutNullCheck(commonUnitConversion);
    }


    /**
     * 批量删除常用单位转换
     * 
     * @param ids 需要删除的常用单位转换主键
     * @return 结果
     */
    @Override
    public int deleteCommonUnitConversionByIds(Long[] ids)
    {
        return commonUnitConversionMapper.deleteCommonUnitConversionByIds(ids);
    }

    /**
     * 删除常用单位转换信息
     * 
     * @param id 常用单位转换主键
     * @return 结果
     */
    @Override
    public int deleteCommonUnitConversionById(Long id)
    {
        return commonUnitConversionMapper.deleteCommonUnitConversionById(id);
    }
}

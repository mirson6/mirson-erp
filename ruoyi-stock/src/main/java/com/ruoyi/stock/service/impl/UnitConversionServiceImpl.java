package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.UnitConversionMapper;
import com.ruoyi.stock.domain.UnitConversion;
import com.ruoyi.stock.service.IUnitConversionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 单位转换基础Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-08
 */
@Service
public class UnitConversionServiceImpl implements IUnitConversionService 
{
    private static final Logger log = LoggerFactory.getLogger(UnitConversionServiceImpl.class);

    @Autowired
    private UnitConversionMapper unitConversionMapper;

    /**
     * 查询单位转换基础
     * 
     * @param id 单位转换基础主键
     * @return 单位转换基础
     */
    @Override
    public UnitConversion selectUnitConversionById(Long id)
    {
        return unitConversionMapper.selectUnitConversionById(id);
    }

    /**
     * 根据物料ID获取单位转换基础信息
     * @param materialId
     * @return
     */
    @Override
    public UnitConversion selectUnitConversionByMaterialId(Long materialId)
    {
        return unitConversionMapper.selectUnitConversionByMaterialId(materialId);
    }

    /**
     * 查询单位转换基础列表
     * 
     * @param unitConversion 单位转换基础
     * @return 单位转换基础
     */
    @Override
    public List<UnitConversion> selectUnitConversionList(UnitConversion unitConversion)
    {
        return unitConversionMapper.selectUnitConversionList(unitConversion);
    }

    /**
     * 新增单位转换基础
     * 
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    @Override
    public int insertUnitConversion(UnitConversion unitConversion)
    {
        checkRepeat(unitConversion);
        return unitConversionMapper.insertUnitConversion(unitConversion);
    }

    /**
     * 保存的重复性数据校验
     * @param unitConversion
     */
    private void checkRepeat(UnitConversion unitConversion) {
        // 校验是否存在重复数据
        int result = unitConversionMapper.existsByMaterialCodeAndBaseUnitAndConversionUnit(
                unitConversion.getMaterialCode(),
                unitConversion.getBasicUnit(),
                unitConversion.getConversionUnit(),
                unitConversion.getId());
        if(result > 0 ){
            throw new RuntimeException("物料编码、基本单位和转换单位不能重复！");
        }
    }

    /**
     * 修改单位转换基础
     * 
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    @Override
    public int updateUnitConversion(UnitConversion unitConversion)
    {
        return unitConversionMapper.updateUnitConversion(unitConversion);
    }

    /**
     * 更新表单状态
     * @param  unitConversion 单位转换基础
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(UnitConversion unitConversion, String opt){
        UnitConversion updateUnitConversion = new UnitConversion();
        updateUnitConversion.setId(unitConversion.getId());
        updateUnitConversion.setFormStatus(unitConversion.getFormStatus());
        updateUnitConversion.setUpdateBy(unitConversion.getUpdateBy());
        updateUnitConversion.setUpdateTime(unitConversion.getUpdateTime());
        updateUnitConversion.setApprover(unitConversion.getApprover());
        updateUnitConversion.setApprovalDate(unitConversion.getApprovalDate());
        return unitConversionMapper.updateUnitConversion(unitConversion);
    }

    /**
     * 修改单位转换基础
     *
     * @param unitConversion 单位转换基础
     * @return 结果
     */
    @Override
    public int updateUnitConversionWithoutNullCheck(UnitConversion unitConversion)
    {
        checkRepeat(unitConversion);
        return unitConversionMapper.updateUnitConversionWithoutNullCheck(unitConversion);
    }


    /**
     * 批量删除单位转换基础
     * 
     * @param ids 需要删除的单位转换基础主键
     * @return 结果
     */
    @Override
    public int deleteUnitConversionByIds(Long[] ids)
    {
        return unitConversionMapper.deleteUnitConversionByIds(ids);
    }

    /**
     * 删除单位转换基础信息
     * 
     * @param id 单位转换基础主键
     * @return 结果
     */
    @Override
    public int deleteUnitConversionById(Long id)
    {
        return unitConversionMapper.deleteUnitConversionById(id);
    }
}

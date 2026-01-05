package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.MaterialDefectConfigurationMapper;
import com.ruoyi.stock.domain.MaterialDefectConfiguration;
import com.ruoyi.stock.service.IMaterialDefectConfigurationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 物料类别不良配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
@Service
public class MaterialDefectConfigurationServiceImpl implements IMaterialDefectConfigurationService 
{
    private static final Logger log = LoggerFactory.getLogger(MaterialDefectConfigurationServiceImpl.class);

    @Autowired
    private MaterialDefectConfigurationMapper materialDefectConfigurationMapper;

    /**
     * 查询物料类别不良配置
     * 
     * @param id 物料类别不良配置主键
     * @return 物料类别不良配置
     */
    @Override
    public MaterialDefectConfiguration selectMaterialDefectConfigurationById(Long id)
    {
        return materialDefectConfigurationMapper.selectMaterialDefectConfigurationById(id);
    }

    /**
     * 查询物料类别不良配置列表
     * 
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 物料类别不良配置
     */
    @Override
    public List<MaterialDefectConfiguration> selectMaterialDefectConfigurationList(MaterialDefectConfiguration materialDefectConfiguration)
    {
        return materialDefectConfigurationMapper.selectMaterialDefectConfigurationList(materialDefectConfiguration);
    }

    /**
     * 新增物料类别不良配置
     * 
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    @Override
    public int insertMaterialDefectConfiguration(MaterialDefectConfiguration materialDefectConfiguration)
    {
        return materialDefectConfigurationMapper.insertMaterialDefectConfiguration(materialDefectConfiguration);
    }

    /**
     * 修改物料类别不良配置
     * 
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    @Override
    public int updateMaterialDefectConfiguration(MaterialDefectConfiguration materialDefectConfiguration)
    {
        return materialDefectConfigurationMapper.updateMaterialDefectConfiguration(materialDefectConfiguration);
    }

    /**
     * 更新表单状态
     * @param  materialDefectConfiguration 物料类别不良配置
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(MaterialDefectConfiguration materialDefectConfiguration, String opt){
        MaterialDefectConfiguration updateMaterialDefectConfiguration = new MaterialDefectConfiguration();
        updateMaterialDefectConfiguration.setId(materialDefectConfiguration.getId());
        updateMaterialDefectConfiguration.setFormStatus(materialDefectConfiguration.getFormStatus());
        updateMaterialDefectConfiguration.setUpdateBy(materialDefectConfiguration.getUpdateBy());
        updateMaterialDefectConfiguration.setUpdateTime(materialDefectConfiguration.getUpdateTime());
//        updateMaterialDefectConfiguration.setApprover(materialDefectConfiguration.getApprover());
//        updateMaterialDefectConfiguration.setApprovalDate(materialDefectConfiguration.getApprovalDate());
        return materialDefectConfigurationMapper.updateMaterialDefectConfiguration(updateMaterialDefectConfiguration);
    }

    /**
     * 修改物料类别不良配置
     *
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    @Override
    public int updateMaterialDefectConfigurationWithoutNullCheck(MaterialDefectConfiguration materialDefectConfiguration)
    {
        return materialDefectConfigurationMapper.updateMaterialDefectConfigurationWithoutNullCheck(materialDefectConfiguration);
    }


    /**
     * 批量删除物料类别不良配置
     * 
     * @param ids 需要删除的物料类别不良配置主键
     * @return 结果
     */
    @Override
    public int deleteMaterialDefectConfigurationByIds(Long[] ids)
    {
        return materialDefectConfigurationMapper.deleteMaterialDefectConfigurationByIds(ids);
    }

    /**
     * 删除物料类别不良配置信息
     * 
     * @param id 物料类别不良配置主键
     * @return 结果
     */
    @Override
    public int deleteMaterialDefectConfigurationById(Long id)
    {
        return materialDefectConfigurationMapper.deleteMaterialDefectConfigurationById(id);
    }
}

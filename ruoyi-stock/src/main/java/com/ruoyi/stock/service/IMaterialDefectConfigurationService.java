package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.MaterialDefectConfiguration;

/**
 * 物料类别不良配置Service接口
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
public interface IMaterialDefectConfigurationService 
{
    /**
     * 查询物料类别不良配置
     * 
     * @param id 物料类别不良配置主键
     * @return 物料类别不良配置
     */
    public MaterialDefectConfiguration selectMaterialDefectConfigurationById(Long id);

    /**
     * 查询物料类别不良配置列表
     * 
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 物料类别不良配置集合
     */
    public List<MaterialDefectConfiguration> selectMaterialDefectConfigurationList(MaterialDefectConfiguration materialDefectConfiguration);

    /**
     * 新增物料类别不良配置
     * 
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    public int insertMaterialDefectConfiguration(MaterialDefectConfiguration materialDefectConfiguration);

    /**
     * 修改物料类别不良配置
     * 
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    public int updateMaterialDefectConfiguration(MaterialDefectConfiguration materialDefectConfiguration);

    /**
     * 更新表单状态
     * @param  materialDefectConfiguration 物料类别不良配置
     * @param opt
     * @return
     */
    public int updateFormStatus(MaterialDefectConfiguration materialDefectConfiguration, String opt);

    /**
     * 修改物料类别不良配置
     *
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    public int updateMaterialDefectConfigurationWithoutNullCheck(MaterialDefectConfiguration materialDefectConfiguration);

    /**
     * 批量删除物料类别不良配置
     * 
     * @param ids 需要删除的物料类别不良配置主键集合
     * @return 结果
     */
    public int deleteMaterialDefectConfigurationByIds(Long[] ids);

    /**
     * 删除物料类别不良配置信息
     * 
     * @param id 物料类别不良配置主键
     * @return 结果
     */
    public int deleteMaterialDefectConfigurationById(Long id);
}

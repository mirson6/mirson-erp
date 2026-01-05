package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.MaterialDefectConfiguration;

/**
 * 物料类别不良配置Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
public interface MaterialDefectConfigurationMapper 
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
     * 修改物料类别不良配置
     *
     * @param materialDefectConfiguration 物料类别不良配置
     * @return 结果
     */
    public int updateMaterialDefectConfigurationWithoutNullCheck(MaterialDefectConfiguration materialDefectConfiguration);


    /**
     * 删除物料类别不良配置
     * 
     * @param id 物料类别不良配置主键
     * @return 结果
     */
    public int deleteMaterialDefectConfigurationById(Long id);

    /**
     * 批量删除物料类别不良配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMaterialDefectConfigurationByIds(Long[] ids);
}

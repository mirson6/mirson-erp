package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseConfiguration;

/**
 * 仓库配置Service接口
 * 
 * @author ruoyi
 * @date 2024-04-28
 */
public interface IWarehouseConfigurationService 
{
    /**
     * 查询仓库配置
     * 
     * @param id 仓库配置主键
     * @return 仓库配置
     */
    public WarehouseConfiguration selectWarehouseConfigurationById(Long id);

    /**
     * 查询仓库配置列表
     * 
     * @param warehouseConfiguration 仓库配置
     * @return 仓库配置集合
     */
    public List<WarehouseConfiguration> selectWarehouseConfigurationList(WarehouseConfiguration warehouseConfiguration);

    /**
     * 新增仓库配置
     * 
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    public int insertWarehouseConfiguration(WarehouseConfiguration warehouseConfiguration);

    /**
     * 修改仓库配置
     * 
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    public int updateWarehouseConfiguration(WarehouseConfiguration warehouseConfiguration);

    /**
     * 更新表单状态
     * @param  warehouseConfiguration 仓库配置
     * @param opt
     * @return
     */
    public int updateFormStatus(WarehouseConfiguration warehouseConfiguration, String opt);

    /**
     * 修改仓库配置
     *
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    public int updateWarehouseConfigurationWithoutNullCheck(WarehouseConfiguration warehouseConfiguration);

    /**
     * 批量删除仓库配置
     * 
     * @param ids 需要删除的仓库配置主键集合
     * @return 结果
     */
    public int deleteWarehouseConfigurationByIds(Long[] ids);

    /**
     * 删除仓库配置信息
     * 
     * @param id 仓库配置主键
     * @return 结果
     */
    public int deleteWarehouseConfigurationById(Long id);
}

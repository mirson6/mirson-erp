package com.ruoyi.stock.service.impl;

import java.util.List;

import com.ruoyi.common.exception.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.WarehouseConfigurationMapper;
import com.ruoyi.stock.domain.WarehouseConfiguration;
import com.ruoyi.stock.service.IWarehouseConfigurationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 仓库配置Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-28
 */
@Service
public class WarehouseConfigurationServiceImpl implements IWarehouseConfigurationService 
{
    private static final Logger log = LoggerFactory.getLogger(WarehouseConfigurationServiceImpl.class);

    @Autowired
    private WarehouseConfigurationMapper warehouseConfigurationMapper;

    /**
     * 查询仓库配置
     * 
     * @param id 仓库配置主键
     * @return 仓库配置
     */
    @Override
    public WarehouseConfiguration selectWarehouseConfigurationById(Long id)
    {
        return warehouseConfigurationMapper.selectWarehouseConfigurationById(id);
    }

    /**
     * 查询仓库配置列表
     * 
     * @param warehouseConfiguration 仓库配置
     * @return 仓库配置
     */
    @Override
    public List<WarehouseConfiguration> selectWarehouseConfigurationList(WarehouseConfiguration warehouseConfiguration)
    {
        return warehouseConfigurationMapper.selectWarehouseConfigurationList(warehouseConfiguration);
    }

    /**
     * 新增仓库配置
     * 
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    @Override
    public int insertWarehouseConfiguration(WarehouseConfiguration warehouseConfiguration)
    {
        WarehouseConfiguration dbWarehouseConfiguration = warehouseConfigurationMapper.selectWarehouseConfigurationByCode(warehouseConfiguration.getWarehouseCode());
        if(null != dbWarehouseConfiguration) {
            throw new ServiceException("仓库代码已存在:" + warehouseConfiguration.getWarehouseCode());
        }
        return warehouseConfigurationMapper.insertWarehouseConfiguration(warehouseConfiguration);
    }

    /**
     * 修改仓库配置
     * 
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    @Override
    public int updateWarehouseConfiguration(WarehouseConfiguration warehouseConfiguration)
    {
        return warehouseConfigurationMapper.updateWarehouseConfiguration(warehouseConfiguration);
    }

    /**
     * 更新表单状态
     * @param  warehouseConfiguration 仓库配置
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(WarehouseConfiguration warehouseConfiguration, String opt){
        WarehouseConfiguration updateWarehouseConfiguration = new WarehouseConfiguration();
        updateWarehouseConfiguration.setId(warehouseConfiguration.getId());
        updateWarehouseConfiguration.setFormStatus(warehouseConfiguration.getFormStatus());
        updateWarehouseConfiguration.setUpdateBy(warehouseConfiguration.getUpdateBy());
        updateWarehouseConfiguration.setUpdateTime(warehouseConfiguration.getUpdateTime());
        updateWarehouseConfiguration.setApprover(warehouseConfiguration.getApprover());
        updateWarehouseConfiguration.setApprovalDate(warehouseConfiguration.getApprovalDate());
        return warehouseConfigurationMapper.updateWarehouseConfiguration(updateWarehouseConfiguration);
    }

    /**
     * 修改仓库配置
     *
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    @Override
    public int updateWarehouseConfigurationWithoutNullCheck(WarehouseConfiguration warehouseConfiguration)
    {
        return warehouseConfigurationMapper.updateWarehouseConfigurationWithoutNullCheck(warehouseConfiguration);
    }


    /**
     * 批量删除仓库配置
     * 
     * @param ids 需要删除的仓库配置主键
     * @return 结果
     */
    @Override
    public int deleteWarehouseConfigurationByIds(Long[] ids)
    {
        return warehouseConfigurationMapper.deleteWarehouseConfigurationByIds(ids);
    }

    /**
     * 删除仓库配置信息
     * 
     * @param id 仓库配置主键
     * @return 结果
     */
    @Override
    public int deleteWarehouseConfigurationById(Long id)
    {
        return warehouseConfigurationMapper.deleteWarehouseConfigurationById(id);
    }
}

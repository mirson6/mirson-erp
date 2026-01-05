package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseConfiguration;
import org.apache.ibatis.annotations.Param;

/**
 * 仓库配置Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-28
 */
public interface WarehouseConfigurationMapper 
{
    /**
     * 查询仓库配置
     * 
     * @param id 仓库配置主键
     * @return 仓库配置
     */
    public WarehouseConfiguration selectWarehouseConfigurationById(Long id);

    /**
     * 根据代码获取仓库配置信息
     * @param code
     * @return
     */
    public WarehouseConfiguration selectWarehouseConfigurationByCode(String code);

    /**
     * 根据仓库名称和工厂查找仓库配置
     * @param warehouseName
     * @param factory
     * @return
     */
    public WarehouseConfiguration selectWarehouseConfigurationByNameAndFactory(@Param("warehouseName") String warehouseName, @Param("factory")  String factory);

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
     * 修改仓库配置
     *
     * @param warehouseConfiguration 仓库配置
     * @return 结果
     */
    public int updateWarehouseConfigurationWithoutNullCheck(WarehouseConfiguration warehouseConfiguration);


    /**
     * 删除仓库配置
     * 
     * @param id 仓库配置主键
     * @return 结果
     */
    public int deleteWarehouseConfigurationById(Long id);

    /**
     * 批量删除仓库配置
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseConfigurationByIds(Long[] ids);
}

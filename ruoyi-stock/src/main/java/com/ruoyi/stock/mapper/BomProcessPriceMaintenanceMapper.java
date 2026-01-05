package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.BomProcessPriceMaintenance;

/**
 * 工序单价维护Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
public interface BomProcessPriceMaintenanceMapper 
{
    /**
     * 查询工序单价维护
     * 
     * @param id 工序单价维护主键
     * @return 工序单价维护
     */
    public BomProcessPriceMaintenance selectBomProcessPriceMaintenanceById(Long id);

    /**
     * 查询工序单价维护列表
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 工序单价维护集合
     */
    public List<BomProcessPriceMaintenance> selectBomProcessPriceMaintenanceList(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    /**
     * 新增工序单价维护
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    public int insertBomProcessPriceMaintenance(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    /**
     * 修改工序单价维护
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    public int updateBomProcessPriceMaintenance(BomProcessPriceMaintenance bomProcessPriceMaintenance);


    /**
     * 修改工序单价维护
     *
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    public int updateBomProcessPriceMaintenanceWithoutNullCheck(BomProcessPriceMaintenance bomProcessPriceMaintenance);


    /**
     * 删除工序单价维护
     * 
     * @param id 工序单价维护主键
     * @return 结果
     */
    public int deleteBomProcessPriceMaintenanceById(Long id);

    /**
     * 批量删除工序单价维护
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBomProcessPriceMaintenanceByIds(Long[] ids);

    /**
     * 根据物料编码、分厂、工作中心、工序名称查询工序单价
     * 
     * @param bomProcessPriceMaintenance 查询条件对象
     * @return 工序单价维护记录
     */
    public BomProcessPriceMaintenance selectByMaterialAndConditions(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    /**
     * 根据分厂、工作中心、工序ID查询工序单价
     *
     * @param bomProcessPriceMaintenance 查询条件对象
     * @return 工序单价维护记录
     */
    public BomProcessPriceMaintenance selectByBomRouteId(BomProcessPriceMaintenance bomProcessPriceMaintenance);

}


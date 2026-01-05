package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseOutbound;
import com.ruoyi.stock.domain.WarehouseOutboundDetail;

/**
 * 出库Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
public interface WarehouseOutboundMapper 
{
    /**
     * 查询出库
     * 
     * @param id 出库主键
     * @return 出库
     */
    public WarehouseOutbound selectWarehouseOutboundById(Long id);

    /**
     * 查询出库列表
     * 
     * @param warehouseOutbound 出库
     * @return 出库集合
     */
    public List<WarehouseOutbound> selectWarehouseOutboundList(WarehouseOutbound warehouseOutbound);

    /**
     * 新增出库
     * 
     * @param warehouseOutbound 出库
     * @return 结果
     */
    public int insertWarehouseOutbound(WarehouseOutbound warehouseOutbound);

    /**
     * 修改出库
     * 
     * @param warehouseOutbound 出库
     * @return 结果
     */
    public int updateWarehouseOutbound(WarehouseOutbound warehouseOutbound);


    /**
     * 修改出库
     *
     * @param warehouseOutbound 出库
     * @return 结果
     */
    public int updateWarehouseOutboundWithoutNullCheck(WarehouseOutbound warehouseOutbound);


    /**
     * 删除出库
     * 
     * @param id 出库主键
     * @return 结果
     */
    public int deleteWarehouseOutboundById(Long id);

    /**
     * 批量删除出库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseOutboundByIds(Long[] ids);

    /**
     * 批量删除出库明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseOutboundDetailByWarehouseOutboundIds(Long[] ids);
    
    /**
     * 批量新增出库明细
     * 
     * @param warehouseOutboundDetailList 出库明细列表
     * @return 结果
     */
    public int batchWarehouseOutboundDetail(List<WarehouseOutboundDetail> warehouseOutboundDetailList);
    

    /**
     * 通过出库主键删除出库明细信息
     * 
     * @param id 出库ID
     * @return 结果
     */
    public int deleteWarehouseOutboundDetailByWarehouseOutboundId(Long id);
}

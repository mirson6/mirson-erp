package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseTransferOrder;
import com.ruoyi.stock.domain.WarehouseTransferOrderDetails;

/**
 * 调拨单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-06-09
 */
public interface WarehouseTransferOrderMapper 
{
    /**
     * 查询调拨单
     * 
     * @param id 调拨单主键
     * @return 调拨单
     */
    public WarehouseTransferOrder selectWarehouseTransferOrderById(Long id);

    /**
     * 查询调拨单列表
     * 
     * @param warehouseTransferOrder 调拨单
     * @return 调拨单集合
     */
    public List<WarehouseTransferOrder> selectWarehouseTransferOrderList(WarehouseTransferOrder warehouseTransferOrder);

    /**
     * 新增调拨单
     * 
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    public int insertWarehouseTransferOrder(WarehouseTransferOrder warehouseTransferOrder);

    /**
     * 修改调拨单
     * 
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    public int updateWarehouseTransferOrder(WarehouseTransferOrder warehouseTransferOrder);


    /**
     * 修改调拨单
     *
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    public int updateWarehouseTransferOrderWithoutNullCheck(WarehouseTransferOrder warehouseTransferOrder);


    /**
     * 删除调拨单
     * 
     * @param id 调拨单主键
     * @return 结果
     */
    public int deleteWarehouseTransferOrderById(Long id);

    /**
     * 批量删除调拨单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseTransferOrderByIds(Long[] ids);

    /**
     * 批量删除调拨单明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseTransferOrderDetailsByWarehouseTransferOrderIds(Long[] ids);
    
    /**
     * 批量新增调拨单明细
     * 
     * @param warehouseTransferOrderDetailsList 调拨单明细列表
     * @return 结果
     */
    public int batchWarehouseTransferOrderDetails(List<WarehouseTransferOrderDetails> warehouseTransferOrderDetailsList);
    

    /**
     * 通过调拨单主键删除调拨单明细信息
     * 
     * @param id 调拨单ID
     * @return 结果
     */
    public int deleteWarehouseTransferOrderDetailsByWarehouseTransferOrderId(Long id);

    /**
     * 修改调拨单明细
     *
     * @param warehouseTransferOrderDetails 调拨单明细
     * @return 结果
     */
    public int updateWarehouseTransferOrderDetails(WarehouseTransferOrderDetails warehouseTransferOrderDetails);


}

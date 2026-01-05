package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseTransferOrder;

/**
 * 调拨单Service接口
 * 
 * @author ruoyi
 * @date 2024-06-09
 */
public interface IWarehouseTransferOrderService 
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
     * 更新表单状态
     * @param  warehouseTransferOrder 调拨单
     * @param opt
     * @return
     */
    public int updateFormStatus(WarehouseTransferOrder warehouseTransferOrder, String opt);

    int approve(WarehouseTransferOrder warehouseTransferOrder, String opt);

    /**
     * 修改调拨单
     *
     * @param warehouseTransferOrder 调拨单
     * @return 结果
     */
    public int updateWarehouseTransferOrderWithoutNullCheck(WarehouseTransferOrder warehouseTransferOrder);

    /**
     * 批量删除调拨单
     * 
     * @param ids 需要删除的调拨单主键集合
     * @return 结果
     */
    public int deleteWarehouseTransferOrderByIds(Long[] ids);

    /**
     * 删除调拨单信息
     * 
     * @param id 调拨单主键
     * @return 结果
     */
    public int deleteWarehouseTransferOrderById(Long id);
}

package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseOutbound;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出库Service接口
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
public interface IWarehouseOutboundService 
{
    /**
     * 查询出库
     * 
     * @param id 出库主键
     * @return 出库
     */
    public WarehouseOutbound selectWarehouseOutboundById(Long id);

    WarehouseOutbound selectWarehouseOutboundById(Long id, String source);

    WarehouseOutbound fillWarehouseInfos(WarehouseOutbound warehouseOutbound);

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
     * 更新表单状态
     * @param  warehouseOutbound 出库
     * @param opt
     * @return
     */
    public int updateFormStatus(WarehouseOutbound warehouseOutbound, String opt);

    @Transactional
    int approve(WarehouseOutbound warehouseOutbound, String opt);

    /**
     * 修改出库
     *
     * @param warehouseOutbound 出库
     * @return 结果
     */
    public int updateWarehouseOutboundWithoutNullCheck(WarehouseOutbound warehouseOutbound);

    /**
     * 批量删除出库
     * 
     * @param ids 需要删除的出库主键集合
     * @return 结果
     */
    public int deleteWarehouseOutboundByIds(Long[] ids);

    /**
     * 删除出库信息
     * 
     * @param id 出库主键
     * @return 结果
     */
    public int deleteWarehouseOutboundById(Long id);
}

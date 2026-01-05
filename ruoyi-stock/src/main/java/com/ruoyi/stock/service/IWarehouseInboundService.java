package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseInbound;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库Service接口
 * 
 * @author ruoyi
 * @date 2024-04-18
 */
public interface IWarehouseInboundService 
{
    /**
     * 查询入库
     *
     * @param id     入库主键
     * @param source
     * @return 入库
     */
    public WarehouseInbound selectWarehouseInboundById(Long id, String source);

    /**
     * 查询入库列表
     * 
     * @param warehouseInbound 入库
     * @return 入库集合
     */
    public List<WarehouseInbound> selectWarehouseInboundList(WarehouseInbound warehouseInbound);

    /**
     * 新增入库
     * 
     * @param warehouseInbound 入库
     * @return 结果
     */
    public int insertWarehouseInbound(WarehouseInbound warehouseInbound);

    /**
     * 修改入库
     * 
     * @param warehouseInbound 入库
     * @return 结果
     */
    public int updateWarehouseInbound(WarehouseInbound warehouseInbound);

    /**
     * 更新表单状态
     * @param  warehouseInbound 入库
     * @param opt
     * @return
     */
    public int updateFormStatus(WarehouseInbound warehouseInbound, String opt);

    int approve(WarehouseInbound warehouseInbound, String opt);

    /**
     * 修改入库
     *
     * @param warehouseInbound 入库
     * @return 结果
     */
    public int updateWarehouseInboundWithoutNullCheck(WarehouseInbound warehouseInbound);

    @Transactional
    int updateByMobile(WarehouseInbound warehouseInbound);

    @Transactional
    Long submit(WarehouseInbound warehouseInbound, String opt, String username);

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的入库主键集合
     * @return 结果
     */
    public int deleteWarehouseInboundByIds(Long[] ids);

    /**
     * 删除入库信息
     * 
     * @param id 入库主键
     * @return 结果
     */
    public int deleteWarehouseInboundById(Long id);
}

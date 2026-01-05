package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.WarehouseInbound;
import com.ruoyi.stock.domain.WarehouseInboundDetail;

/**
 * 入库Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-18
 */
public interface WarehouseInboundMapper 
{
    /**
     * 查询入库
     * 
     * @param id 入库主键
     * @return 入库
     */
    public WarehouseInbound selectWarehouseInboundById(Long id);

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
     * 修改入库
     *
     * @param warehouseInbound 入库
     * @return 结果
     */
    public int updateWarehouseInboundWithoutNullCheck(WarehouseInbound warehouseInbound);


    /**
     * 删除入库
     * 
     * @param id 入库主键
     * @return 结果
     */
    public int deleteWarehouseInboundById(Long id);

    /**
     * 批量删除入库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseInboundByIds(Long[] ids);

    /**
     * 批量删除入库明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWarehouseInboundDetailByWarehouseInboundIds(Long[] ids);
    
    /**
     * 批量新增入库明细
     * 
     * @param warehouseInboundDetailList 入库明细列表
     * @return 结果
     */
    public int batchWarehouseInboundDetail(List<WarehouseInboundDetail> warehouseInboundDetailList);


    /**
     * 新增入库明细
     * @param warehouseInboundDetail
     * @return
     */
    public int insertWarehouseInboundDetail(WarehouseInboundDetail warehouseInboundDetail);

    /**
     * 更新入库明细
     * @param warehouseInboundDetail
     * @return
     */
    public int updateWarehouseInboundDetail(WarehouseInboundDetail warehouseInboundDetail);

    /**
     * 通过入库主键删除入库明细信息
     * 
     * @param id 入库ID
     * @return 结果
     */
    public int deleteWarehouseInboundDetailByWarehouseInboundId(Long id);
}

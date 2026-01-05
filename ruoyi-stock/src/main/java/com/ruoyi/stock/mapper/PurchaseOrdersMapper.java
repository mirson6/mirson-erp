package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.PurchaseOrders;
import com.ruoyi.stock.domain.PurchaseOrderDetails;
import org.apache.ibatis.annotations.Param;

/**
 * 采购订单Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-20
 */
public interface PurchaseOrdersMapper 
{
    /**
     * 查询采购订单
     * 
     * @param id 采购订单主键
     * @return 采购订单
     */
    public PurchaseOrders selectPurchaseOrdersById(Long id);


    /**
     * 查询满足月结条件的采购订单
     * @param startMonthDate
     * @param endMonthDate
     * @return
     */
    public List<PurchaseOrders> selectPurchaseOrdersListByMonth(@Param("startMonthDate") String startMonthDate,
                                                                @Param("endMonthDate")String endMonthDate);


    /**
     * 查询采购订单列表
     * 
     * @param purchaseOrders 采购订单
     * @return 采购订单集合
     */
    public List<PurchaseOrders> selectPurchaseOrdersList(PurchaseOrders purchaseOrders);

    /**
     * 根据物料编码查询采购订单明细
     * @param materialCode
     * @return
     */
    public List<PurchaseOrderDetails> selectPurchaseOrderDetailsListByMaterialCode(String materialCode);


    /**
     * 根据ID查找采购订单明细
     * @param id
     * @return
     */
    public PurchaseOrderDetails selectPurchaseOrderDetailsById(Long id);

    /**
     * 根据采购订单ID查找采购订单明细
     * @param id
     * @return
     */
    public List<PurchaseOrderDetails> selectPurchaseOrderDetailsByPurchaseId(Long id);

    /**
     * 根据采购任务单和物料获取采购订单明细
     * @param materialId
     * @param purchaseTaskOerderId
     * @return
     */
    public List<PurchaseOrderDetails> selectPurchaseOrderDetailsListByPurchaseTaskOrder(@Param("materialId")Long materialId, @Param("purchaseTaskOerderId") Long purchaseTaskOerderId);

    /**
     * 新增采购订单
     * 
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    public int insertPurchaseOrders(PurchaseOrders purchaseOrders);

    /**
     * 修改采购订单
     * 
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    public int updatePurchaseOrders(PurchaseOrders purchaseOrders);


    /**
     * 修改采购订单
     *
     * @param purchaseOrders 采购订单
     * @return 结果
     */
    public int updatePurchaseOrdersWithoutNullCheck(PurchaseOrders purchaseOrders);


    /**
     * 删除采购订单
     * 
     * @param id 采购订单主键
     * @return 结果
     */
    public int deletePurchaseOrdersById(Long id);

    /**
     * 批量删除采购订单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchaseOrdersByIds(Long[] ids);

    /**
     * 批量删除采购订单明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePurchaseOrderDetailsByPurchaseOrdersIds(Long[] ids);
    
    /**
     * 批量新增采购订单明细
     * 
     * @param purchaseOrderDetailsList 采购订单明细列表
     * @return 结果
     */
    public int batchPurchaseOrderDetails(List<PurchaseOrderDetails> purchaseOrderDetailsList);
    

    /**
     * 通过采购订单主键删除采购订单明细信息
     * 
     * @param id 采购订单ID
     * @return 结果
     */
    public int deletePurchaseOrderDetailsByPurchaseOrdersId(Long id);

    /**
     * 修改采购订单明细
     *
     * @param purchaseOrderDetails 采购订单明细
     * @return 结果
     */
    public int updatePurchaseOrderDetails(PurchaseOrderDetails purchaseOrderDetails);


    /**
     * 根据采购任务ID删除采购明细
     * @param purchaseTaskOerderId
     * @return
     */
    public int deletePurchaseOrderDetailsByPurchaseTaskOrderId(Long purchaseTaskOerderId);

    /**
     * 根据采购任务ID删除采购信息
     * @param purchaseTaskOerderId
     * @return
     */
    public int deletePurchaseOrderByPurchaseTaskOrderId(Long purchaseTaskOerderId);

}



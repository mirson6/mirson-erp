package com.ruoyi.stock.mapper;

import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.vo.SalesDetailVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 销售订单明细查询Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-22
 */
public interface SalesDetailMapper 
{
    /**
     * 查询销售订单明细查询
     * 
     * @param id 销售订单明细查询主键
     * @return 销售订单明细查询
     */
    public SalesDetail selectSalesDetailById(Long id);

    /**
     * 查询销售订单明细查询列表
     * 
     * @param salesDetailVO 销售订单明细查询
     * @return 销售订单明细查询集合
     */
    public List<SalesDetailVO> selectSalesDetailList(SalesDetailVO salesDetailVO);

    /**
     * 历史下单明细查询
     * @param salesDetailVO
     * @return
     */
    public List<SalesDetailVO> selectSampleHistoryList(SalesDetailVO salesDetailVO);

    /**
     * 新增销售订单明细查询
     * 
     * @param salesDetail 销售订单明细查询
     * @return 结果
     */
    public int insertSalesDetail(SalesDetail salesDetail);

    /**
     * 修改销售订单明细查询
     * 
     * @param salesDetail 销售订单明细查询
     * @return 结果
     */
    public int updateSalesDetail(SalesDetail salesDetail);

    /**
     * 删除销售订单明细查询
     * 
     * @param id 销售订单明细查询主键
     * @return 结果
     */
    public int deleteSalesDetailById(Long id);

    /**
     * 批量删除销售订单明细查询
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesDetailByIds(Long[] ids);

    /**
     * 判断标准订单是否在其他销售单中存在
     * @param standardOrder
     * @param salesMainId
     * @return
     */
    int existsStandardOrderElsewhere(@Param("standardOrder") String standardOrder, @Param("salesMainId") Long salesMainId);

    /**
     * 判断标准订单是否在其他销售单中存在
     * @param standardOrders
     * @param salesMainId
     * @return
     */
    int existsStandardOrdersElsewhere(
            @Param("standardOrders") List<String> standardOrders,
            @Param("salesMainId") Long salesMainId);

}

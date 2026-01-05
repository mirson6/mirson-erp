package com.ruoyi.stock.service;

import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.vo.SalesDetailVO;

import java.util.List;

/**
 * 销售订单明细查询Service接口
 * 
 * @author ruoyi
 * @date 2023-12-22
 */
public interface ISalesDetailService 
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
     * 批量删除销售订单明细查询
     * 
     * @param ids 需要删除的销售订单明细查询主键集合
     * @return 结果
     */
    public int deleteSalesDetailByIds(Long[] ids);

    /**
     * 删除销售订单明细查询信息
     * 
     * @param id 销售订单明细查询主键
     * @return 结果
     */
    public int deleteSalesDetailById(Long id);

    /**
     * 查询历史下单明细列表
     *
     * @param salesDetailVO 销售订单明细查询
     * @return 销售订单明细查询
     */
    public List<SalesDetailVO> selectSampleHistoryList(SalesDetailVO salesDetailVO);

}

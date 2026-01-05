package com.ruoyi.stock.service.impl;

import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.vo.SalesDetailVO;
import com.ruoyi.stock.mapper.SalesDetailMapper;
import com.ruoyi.stock.service.ISalesDetailService;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 销售订单明细查询Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-22
 */
@Service
public class SalesDetailServiceImpl implements ISalesDetailService 
{
    @Autowired
    private SalesDetailMapper salesDetailMapper;

    /**
     * 查询销售订单明细查询
     * 
     * @param id 销售订单明细查询主键
     * @return 销售订单明细查询
     */
    @Override
    public SalesDetail selectSalesDetailById(Long id)
    {
        return salesDetailMapper.selectSalesDetailById(id);
    }

    /**
     * 查询销售订单明细查询列表
     * 
     * @param salesDetailVO 销售订单明细查询
     * @return 销售订单明细查询
     */
    @Override
    public List<SalesDetailVO> selectSalesDetailList(SalesDetailVO salesDetailVO)
    {
        if(null != salesDetailVO.getStandardOrder() && salesDetailVO.getStandardOrder().indexOf(",")!= -1 ) {
            String[] standardOrderArr = salesDetailVO.getStandardOrder().split(",");
            List list = new ArrayList();
            for(String standardOrder : standardOrderArr) {
                if(!StringUtils.isEmpty(standardOrder)) {
                    list.add(standardOrder.trim());
                }
            }
            salesDetailVO.setMultiStandardOrder(list);
        }

        //salesDetailVO.setMultiStandardOrder(salesDetailMapper.selectMultiStandardOrder(salesDetailVO.getStandardOrderNumber()));
        return salesDetailMapper.selectSalesDetailList(salesDetailVO);
    }

    /**
     * 查询历史下单明细列表
     *
     * @param salesDetailVO 销售订单明细查询
     * @return 销售订单明细查询
     */
    @Override
    public List<SalesDetailVO> selectSampleHistoryList(SalesDetailVO salesDetailVO)
    {
        return salesDetailMapper.selectSampleHistoryList(salesDetailVO);
    }


    /**
     * 新增销售订单明细查询
     * 
     * @param salesDetail 销售订单明细查询
     * @return 结果
     */
    @Override
    public int insertSalesDetail(SalesDetail salesDetail)
    {
        return salesDetailMapper.insertSalesDetail(salesDetail);
    }

    /**
     * 修改销售订单明细查询
     * 
     * @param salesDetail 销售订单明细查询
     * @return 结果
     */
    @Override
    public int updateSalesDetail(SalesDetail salesDetail)
    {
        return salesDetailMapper.updateSalesDetail(salesDetail);
    }

    /**
     * 批量删除销售订单明细查询
     * 
     * @param ids 需要删除的销售订单明细查询主键
     * @return 结果
     */
    @Override
    public int deleteSalesDetailByIds(Long[] ids)
    {
        return salesDetailMapper.deleteSalesDetailByIds(ids);
    }

    /**
     * 删除销售订单明细查询信息
     * 
     * @param id 销售订单明细查询主键
     * @return 结果
     */
    @Override
    public int deleteSalesDetailById(Long id)
    {
        return salesDetailMapper.deleteSalesDetailById(id);
    }



}

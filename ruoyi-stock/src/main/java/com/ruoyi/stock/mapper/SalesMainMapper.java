package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SalesMain;
import com.ruoyi.stock.domain.SalesDetail;
import org.apache.ibatis.annotations.Param;

/**
 * 销售合同管理Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
public interface SalesMainMapper 
{

    /**
     * 根据销售合同获取所有销售明细
     * @param id
     * @return
     */
    List<SalesDetail> selectSalesDetailBySalesMainId(Long id);

    /**
     * 查询销售合同管理
     * 
     * @param id 销售合同管理主键
     * @return 销售合同管理
     */
    public SalesMain selectSalesMainById(Long id);

    /**
     * 查询销售合同管理列表
     * 
     * @param salesMain 销售合同管理
     * @return 销售合同管理集合
     */
    public List<SalesMain> selectSalesMainList(SalesMain salesMain);

    /**
     * 新增销售合同管理
     * 
     * @param salesMain 销售合同管理
     * @return 结果
     */
    public int insertSalesMain(SalesMain salesMain);

    /**
     * 修改销售合同管理
     * 
     * @param salesMain 销售合同管理
     * @return 结果
     */
    public int updateSalesMain(SalesMain salesMain);

    /**
     * 修改销售合同管理不做非空检查
     *
     * @param salesMain 销售合同管理
     * @return 结果
     */
    public int updateSalesMainWithoutNullCheck(SalesMain salesMain);

    /**
     * 根据合同编号查询销售合同管理
     *
     * @param contractNumber 合同编号
     * @return 结果
     */
    int existsContractNumber(@Param("contractNumber") String contractNumber, @Param("id") Long id);

    /**
     * 删除销售合同管理
     * 
     * @param id 销售合同管理主键
     * @return 结果
     */
    public int deleteSalesMainById(Long id);

    /**
     * 批量删除销售合同管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesMainByIds(Long[] ids);

    /**
     * 批量删除销售明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesDetailBySalesMainIds(Long[] ids);
    
    /**
     * 批量新增销售明细
     * 
     * @param salesDetailList 销售明细列表
     * @return 结果
     */
    public int batchSalesDetail(List<SalesDetail> salesDetailList);
    

    /**
     * 通过销售合同管理主键删除销售明细信息
     * 
     * @param id 销售合同管理ID
     * @return 结果
     */
    public int deleteSalesDetailBySalesMainId(Long id);
}

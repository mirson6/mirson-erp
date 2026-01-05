package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.SalesMain;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * 销售合同管理Service接口
 * 
 * @author ruoyi
 * @date 2023-12-15
 */
public interface ISalesMainService 
{


    /**
     *  根据销售合同获取所有销售明细
     * @param id
     * @return
     */
    List<SalesDetail> getSalesDetailList(Long id);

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

    Workbook generateExportWorkbook(Long id, String layoutStyle);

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

    int approveSalesMain(SalesMain salesMain);

    /**
     * 批量删除销售合同管理
     * 
     * @param ids 需要删除的销售合同管理主键集合
     * @return 结果
     */
    public int deleteSalesMainByIds(Long[] ids);

    /**
     * 删除销售合同管理信息
     * 
     * @param id 销售合同管理主键
     * @return 结果
     */
    public int deleteSalesMainById(Long id);
}

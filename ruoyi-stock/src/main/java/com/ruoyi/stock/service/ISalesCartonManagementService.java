package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.SalesCartonManagement;
import org.apache.poi.ss.usermodel.Workbook;

/**
 * 纸箱管理Service接口
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
public interface ISalesCartonManagementService 
{
    /**
     * 查询纸箱管理
     * 
     * @param id 纸箱管理主键
     * @return 纸箱管理
     */
    public SalesCartonManagement selectSalesCartonManagementById(Long id);

    Workbook batchExport(Long[] ids, String layoutStyle);

    Workbook generateBatchExportWorkbook(List<SalesCartonManagement> salesCartonManagementList);

    Workbook generateExportWorkbook(SalesCartonManagement salesCartonManagement);

    /**
     * 查询纸箱管理列表
     * 
     * @param salesCartonManagement 纸箱管理
     * @return 纸箱管理集合
     */
    public List<SalesCartonManagement> selectSalesCartonManagementList(SalesCartonManagement salesCartonManagement);

    /**
     * 新增纸箱管理
     * 
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    public int insertSalesCartonManagement(SalesCartonManagement salesCartonManagement);

    /**
     * 修改纸箱管理
     * 
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    public int updateSalesCartonManagement(SalesCartonManagement salesCartonManagement);

    /**
     * 批量删除纸箱管理
     * 
     * @param ids 需要删除的纸箱管理主键集合
     * @return 结果
     */
    public int deleteSalesCartonManagementByIds(Long[] ids);

    /**
     * 修改纸箱管理
     *
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    public int updateSalesCartonManagementWithoutNullCheck(SalesCartonManagement salesCartonManagement);

    /**
     * 删除纸箱管理信息
     * 
     * @param id 纸箱管理主键
     * @return 结果
     */
    public int deleteSalesCartonManagementById(Long id);
}

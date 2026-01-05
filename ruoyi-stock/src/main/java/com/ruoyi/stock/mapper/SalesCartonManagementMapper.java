package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SalesCartonManagement;

/**
 * 纸箱管理Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
public interface SalesCartonManagementMapper 
{
    /**
     * 查询纸箱管理
     * 
     * @param id 纸箱管理主键
     * @return 纸箱管理
     */
    public SalesCartonManagement selectSalesCartonManagementById(Long id);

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
     * 修改纸箱管理
     *
     * @param salesCartonManagement 纸箱管理
     * @return 结果
     */
    public int updateSalesCartonManagementWithoutNullCheck(SalesCartonManagement salesCartonManagement);

    /**
     * 删除纸箱管理
     * 
     * @param id 纸箱管理主键
     * @return 结果
     */
    public int deleteSalesCartonManagementById(Long id);


    /**
     * 根据销售合同id删除纸箱管理
     * @param salesMainId
     * @return
     */
    public int deleteSalesCartonManagementBySalesMainId(Long salesMainId);

    /**
     * 批量删除纸箱管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesCartonManagementByIds(Long[] ids);
}

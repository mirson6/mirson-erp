package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ReportworkTimeWage;
import com.ruoyi.stock.domain.ReportworkTimeWageDetails;

/**
 * 计时报工Mapper接口
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
public interface ReportworkTimeWageMapper 
{
    /**
     * 查询计时报工
     * 
     * @param id 计时报工主键
     * @return 计时报工
     */
    public ReportworkTimeWage selectReportworkTimeWageById(Long id);

    /**
     * 查询计时报工列表
     * 
     * @param reportworkTimeWage 计时报工
     * @return 计时报工集合
     */
    public List<ReportworkTimeWage> selectReportworkTimeWageList(ReportworkTimeWage reportworkTimeWage);

    /**
     * 新增计时报工
     * 
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    public int insertReportworkTimeWage(ReportworkTimeWage reportworkTimeWage);

    /**
     * 修改计时报工
     * 
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    public int updateReportworkTimeWage(ReportworkTimeWage reportworkTimeWage);


    /**
     * 修改计时报工
     *
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    public int updateReportworkTimeWageWithoutNullCheck(ReportworkTimeWage reportworkTimeWage);


    /**
     * 删除计时报工
     * 
     * @param id 计时报工主键
     * @return 结果
     */
    public int deleteReportworkTimeWageById(Long id);

    /**
     * 批量删除计时报工
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteReportworkTimeWageByIds(Long[] ids);

    /**
     * 批量删除计时报工明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteReportworkTimeWageDetailsByReportworkTimeWageIds(Long[] ids);
    
    /**
     * 批量新增计时报工明细
     * 
     * @param reportworkTimeWageDetailsList 计时报工明细列表
     * @return 结果
     */
    public int batchReportworkTimeWageDetails(List<ReportworkTimeWageDetails> reportworkTimeWageDetailsList);
    

    /**
     * 通过计时报工主键删除计时报工明细信息
     * 
     * @param id 计时报工ID
     * @return 结果
     */
    public int deleteReportworkTimeWageDetailsByReportworkTimeWageId(Long id);
}

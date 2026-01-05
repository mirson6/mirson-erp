package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.ReportworkTimeWageDetails;

/**
 * 计时报工明细Mapper接口
 * 
 * @author mirson
 * @date 2025-03-16
 */
public interface ReportworkTimeWageDetailsMapper 
{
    /**
     * 查询计时报工明细
     * 
     * @param id 计时报工明细主键
     * @return 计时报工明细
     */
    public ReportworkTimeWageDetails selectReportworkTimeWageDetailsById(Long id);

    /**
     * 查询计时报工明细列表
     * 
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 计时报工明细集合
     */
    public List<ReportworkTimeWageDetails> selectReportworkTimeWageDetailsList(ReportworkTimeWageDetails reportworkTimeWageDetails);

    /**
     * 新增计时报工明细
     * 
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 结果
     */
    public int insertReportworkTimeWageDetails(ReportworkTimeWageDetails reportworkTimeWageDetails);

    /**
     * 修改计时报工明细
     * 
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 结果
     */
    public int updateReportworkTimeWageDetails(ReportworkTimeWageDetails reportworkTimeWageDetails);


    /**
     * 修改计时报工明细
     *
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 结果
     */
    public int updateReportworkTimeWageDetailsWithoutNullCheck(ReportworkTimeWageDetails reportworkTimeWageDetails);


    /**
     * 删除计时报工明细
     * 
     * @param id 计时报工明细主键
     * @return 结果
     */
    public int deleteReportworkTimeWageDetailsById(Long id);

    /**
     * 批量删除计时报工明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteReportworkTimeWageDetailsByIds(Long[] ids);
}

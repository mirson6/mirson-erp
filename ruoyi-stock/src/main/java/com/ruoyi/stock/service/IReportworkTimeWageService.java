package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.stock.domain.ImportReportworkTimeWage;
import com.ruoyi.stock.domain.ReportworkTimeWage;
import org.springframework.transaction.annotation.Transactional;

/**
 * 计时报工Service接口
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
public interface IReportworkTimeWageService 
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
     * 更新表单状态
     * @param  reportworkTimeWage 计时报工
     * @param opt
     * @return
     */
    public int updateFormStatus(ReportworkTimeWage reportworkTimeWage, String opt);

    @Transactional
    int batchApprove(Long[] ids, String username);

    /**
     * 修改计时报工
     *
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    public int updateReportworkTimeWageWithoutNullCheck(ReportworkTimeWage reportworkTimeWage);

    int importReportworkTimeWageList(List<ImportReportworkTimeWage> importReportworkTimeWageList, String userName);

    /**
     * 批量删除计时报工
     * 
     * @param ids 需要删除的计时报工主键集合
     * @return 结果
     */
    public int deleteReportworkTimeWageByIds(Long[] ids);

    /**
     * 删除计时报工信息
     * 
     * @param id 计时报工主键
     * @return 结果
     */
    public int deleteReportworkTimeWageById(Long id);
}

package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.ReportworkTimeWageDetailsMapper;
import com.ruoyi.stock.domain.ReportworkTimeWageDetails;
import com.ruoyi.stock.service.IReportworkTimeWageDetailsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 计时报工明细Service业务层处理
 * 
 * @author mirson
 * @date 2025-03-16
 */
@Service
public class ReportworkTimeWageDetailsServiceImpl implements IReportworkTimeWageDetailsService 
{
    private static final Logger log = LoggerFactory.getLogger(ReportworkTimeWageDetailsServiceImpl.class);

    @Autowired
    private ReportworkTimeWageDetailsMapper reportworkTimeWageDetailsMapper;

    /**
     * 查询计时报工明细
     * 
     * @param id 计时报工明细主键
     * @return 计时报工明细
     */
    @Override
    public ReportworkTimeWageDetails selectReportworkTimeWageDetailsById(Long id)
    {
        return reportworkTimeWageDetailsMapper.selectReportworkTimeWageDetailsById(id);
    }

    /**
     * 查询计时报工明细列表
     * 
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 计时报工明细
     */
    @Override
    public List<ReportworkTimeWageDetails> selectReportworkTimeWageDetailsList(ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        return reportworkTimeWageDetailsMapper.selectReportworkTimeWageDetailsList(reportworkTimeWageDetails);
    }

    /**
     * 新增计时报工明细
     * 
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 结果
     */
    @Override
    public int insertReportworkTimeWageDetails(ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        return reportworkTimeWageDetailsMapper.insertReportworkTimeWageDetails(reportworkTimeWageDetails);
    }

    /**
     * 修改计时报工明细
     * 
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 结果
     */
    @Override
    public int updateReportworkTimeWageDetails(ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        return reportworkTimeWageDetailsMapper.updateReportworkTimeWageDetails(reportworkTimeWageDetails);
    }

    /**
     * 更新表单状态
     * @param  reportworkTimeWageDetails 计时报工明细
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ReportworkTimeWageDetails reportworkTimeWageDetails, String opt){
        ReportworkTimeWageDetails updateReportworkTimeWageDetails = new ReportworkTimeWageDetails();
        updateReportworkTimeWageDetails.setId(reportworkTimeWageDetails.getId());
        updateReportworkTimeWageDetails.setUpdateBy(reportworkTimeWageDetails.getUpdateBy());
        updateReportworkTimeWageDetails.setUpdateTime(reportworkTimeWageDetails.getUpdateTime());
        updateReportworkTimeWageDetails.setApprover(reportworkTimeWageDetails.getApprover());
        updateReportworkTimeWageDetails.setApprovalDate(reportworkTimeWageDetails.getApprovalDate());
        return reportworkTimeWageDetailsMapper.updateReportworkTimeWageDetails(updateReportworkTimeWageDetails);
    }

    /**
     * 修改计时报工明细
     *
     * @param reportworkTimeWageDetails 计时报工明细
     * @return 结果
     */
    @Override
    public int updateReportworkTimeWageDetailsWithoutNullCheck(ReportworkTimeWageDetails reportworkTimeWageDetails)
    {
        return reportworkTimeWageDetailsMapper.updateReportworkTimeWageDetailsWithoutNullCheck(reportworkTimeWageDetails);
    }


    /**
     * 批量删除计时报工明细
     * 
     * @param ids 需要删除的计时报工明细主键
     * @return 结果
     */
    @Override
    public int deleteReportworkTimeWageDetailsByIds(Long[] ids)
    {
        return reportworkTimeWageDetailsMapper.deleteReportworkTimeWageDetailsByIds(ids);
    }

    /**
     * 删除计时报工明细信息
     * 
     * @param id 计时报工明细主键
     * @return 结果
     */
    @Override
    public int deleteReportworkTimeWageDetailsById(Long id)
    {
        return reportworkTimeWageDetailsMapper.deleteReportworkTimeWageDetailsById(id);
    }
}

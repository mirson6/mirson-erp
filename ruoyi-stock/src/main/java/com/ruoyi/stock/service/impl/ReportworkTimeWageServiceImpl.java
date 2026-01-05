package com.ruoyi.stock.service.impl;

import java.util.*;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.stock.domain.ImportReportworkTimeWage;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.domain.ReportworkTimeWageDetails;
import com.ruoyi.stock.mapper.ReportworkTimeWageMapper;
import com.ruoyi.stock.domain.ReportworkTimeWage;
import com.ruoyi.stock.service.IReportworkTimeWageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 计时报工Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-12
 */
@Service
public class ReportworkTimeWageServiceImpl implements IReportworkTimeWageService 
{
    private static final Logger log = LoggerFactory.getLogger(ReportworkTimeWageServiceImpl.class);

    private static final Map<String, String> WORKCENTER_PINYIN = new HashMap<>();

    static {
        WORKCENTER_PINYIN.put("冲床部", "CC");
        WORKCENTER_PINYIN.put("染色部", "RS");
        WORKCENTER_PINYIN.put("定型部", "DX");
        WORKCENTER_PINYIN.put("啤机部", "PJ");
        WORKCENTER_PINYIN.put("射骨部", "SG");
        WORKCENTER_PINYIN.put("水口部", "SK");
        WORKCENTER_PINYIN.put("效果部", "XG");
        WORKCENTER_PINYIN.put("组装部", "ZZ");
        WORKCENTER_PINYIN.put("包装部", "BZ");
        WORKCENTER_PINYIN.put("铁线部", "TX");
        WORKCENTER_PINYIN.put("丝印部", "SY");
        WORKCENTER_PINYIN.put("彩印部", "CY");
        WORKCENTER_PINYIN.put("外发部", "WF");
        WORKCENTER_PINYIN.put("仓库部", "CK");
        WORKCENTER_PINYIN.put("总厂人事部", "ZR");
        WORKCENTER_PINYIN.put("船务部", "CW");
        WORKCENTER_PINYIN.put("生产部", "SC");
        WORKCENTER_PINYIN.put("采购、财务部", "CG");
        WORKCENTER_PINYIN.put("开发部（样板间）", "KF");
    }

    @Autowired
    private ReportworkTimeWageMapper reportworkTimeWageMapper;

    /**
     * 查询计时报工
     * 
     * @param id 计时报工主键
     * @return 计时报工
     */
    @Override
    public ReportworkTimeWage selectReportworkTimeWageById(Long id)
    {
        return reportworkTimeWageMapper.selectReportworkTimeWageById(id);
    }

    /**
     * 查询计时报工列表
     * 
     * @param reportworkTimeWage 计时报工
     * @return 计时报工
     */
    @Override
    public List<ReportworkTimeWage> selectReportworkTimeWageList(ReportworkTimeWage reportworkTimeWage)
    {
        return reportworkTimeWageMapper.selectReportworkTimeWageList(reportworkTimeWage);
    }

    /**
     * 新增计时报工
     * 
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    @Transactional
    @Override
    public int insertReportworkTimeWage(ReportworkTimeWage reportworkTimeWage)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(reportworkTimeWage.getFormStatus()) && StringUtils.isEmpty(reportworkTimeWage.getReportworkNo())) {
            generateReportworkNo(reportworkTimeWage);
        }
        int rows = reportworkTimeWageMapper.insertReportworkTimeWage(reportworkTimeWage);
        insertReportworkTimeWageDetails(reportworkTimeWage);
        return rows;
    }

    /**
     * 修改计时报工
     * 
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReportworkTimeWage(ReportworkTimeWage reportworkTimeWage)
    {
        reportworkTimeWageMapper.deleteReportworkTimeWageDetailsByReportworkTimeWageId(reportworkTimeWage.getId());
        insertReportworkTimeWageDetails(reportworkTimeWage);
        return reportworkTimeWageMapper.updateReportworkTimeWage(reportworkTimeWage);
    }

    /**
     * 更新表单状态
     * @param  reportworkTimeWage 计时报工
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(ReportworkTimeWage reportworkTimeWage, String opt){
        ReportworkTimeWage updateReportworkTimeWage = new ReportworkTimeWage();
        updateReportworkTimeWage.setId(reportworkTimeWage.getId());
        updateReportworkTimeWage.setFormStatus(reportworkTimeWage.getFormStatus());
        updateReportworkTimeWage.setUpdateBy(reportworkTimeWage.getUpdateBy());
        updateReportworkTimeWage.setUpdateTime(reportworkTimeWage.getUpdateTime());
        updateReportworkTimeWage.setApprover(reportworkTimeWage.getApprover());
        updateReportworkTimeWage.setApprovalDate(reportworkTimeWage.getApprovalDate());
        if (Constants.BILL_STATUS_SUBMIT.equals(reportworkTimeWage.getFormStatus()) && StringUtils.isEmpty(reportworkTimeWage.getReportworkNo())) {
            generateReportworkNo(reportworkTimeWage);
        }
        return reportworkTimeWageMapper.updateReportworkTimeWage(updateReportworkTimeWage);
    }

    @Transactional
    @Override
    public int batchApprove(Long[] ids, String username) {
        int result = 0;
        for(Long id : ids ) {
            ReportworkTimeWage reportworkTimeWage = new ReportworkTimeWage();
            reportworkTimeWage.setId(id);
            reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_APPROVED);
            reportworkTimeWage.setModifier(username);
            reportworkTimeWage.setModificationTime(DateUtils.getNowDate());
            reportworkTimeWage.setApprover(username);
            reportworkTimeWage.setApprovalDate(DateUtils.getNowDate());
            reportworkTimeWage.setUpdateBy(reportworkTimeWage.getUpdateBy());
            reportworkTimeWage.setUpdateTime(reportworkTimeWage.getUpdateTime());
            reportworkTimeWageMapper.updateReportworkTimeWage(reportworkTimeWage);
            result ++;
        }

        return result;
    }

    /**
     * 修改计时报工
     *
     * @param reportworkTimeWage 计时报工
     * @return 结果
     */
    @Transactional
    @Override
    public int updateReportworkTimeWageWithoutNullCheck(ReportworkTimeWage reportworkTimeWage)
    {
        reportworkTimeWageMapper.deleteReportworkTimeWageDetailsByReportworkTimeWageId(reportworkTimeWage.getId());
        insertReportworkTimeWageDetails(reportworkTimeWage);
        if (Constants.BILL_STATUS_SUBMIT.equals(reportworkTimeWage.getFormStatus()) && StringUtils.isEmpty(reportworkTimeWage.getReportworkNo())) {
            generateReportworkNo(reportworkTimeWage);
        }

        return reportworkTimeWageMapper.updateReportworkTimeWageWithoutNullCheck(reportworkTimeWage);
    }


    private void generateReportworkNo(ReportworkTimeWage reportworkTimeWage) {
        if(StringUtils.isEmpty(reportworkTimeWage.getFactory())) {
            throw new ServiceException("请选择分厂");
        }
        String workcenter = WORKCENTER_PINYIN.get(reportworkTimeWage.getWorkCenter());
        if(null == workcenter) {
            throw new ServiceException("请选择工作中心");
        }
        String date = DateUtils.parseDateToStr("yyMMdd", reportworkTimeWage.getReportingDate());
        String reportWorkNo = reportworkTimeWage.getFactory().substring(0, 1) + workcenter + date ;
        reportworkTimeWage.setReportworkNo(reportWorkNo);
    }


    @Override
    public int importReportworkTimeWageList(List<ImportReportworkTimeWage> importReportworkTimeWageList, String userName) {
        // 保存导入的数据
        int successNum = 0;
        if(null != importReportworkTimeWageList && importReportworkTimeWageList.size() > 0) {
            Date curDate = new Date();
            for(ImportReportworkTimeWage importReportworkTimeWage : importReportworkTimeWageList) {
                ReportworkTimeWage reportworkTimeWage = new ReportworkTimeWage();
                BeanUtils.copyProperties(importReportworkTimeWage, reportworkTimeWage, "id");
                reportworkTimeWage.setFormStatus(Constants.BILL_STATUS_SUBMIT);
                reportworkTimeWage.setCreator(userName);
                reportworkTimeWage.setCreateTime(curDate);
                reportworkTimeWage.setCreationTime(curDate);
                reportworkTimeWage.setModificationTime(curDate);
                reportworkTimeWage.setModifier(userName);
                reportworkTimeWage.setUpdateBy(userName);
                reportworkTimeWage.setUpdateTime(curDate);
                reportworkTimeWageMapper.insertReportworkTimeWage(reportworkTimeWage);
                successNum++;
            }
        }
        return successNum;
    }

    /**
     * 批量删除计时报工
     * 
     * @param ids 需要删除的计时报工主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReportworkTimeWageByIds(Long[] ids)
    {
        reportworkTimeWageMapper.deleteReportworkTimeWageDetailsByReportworkTimeWageIds(ids);
        return reportworkTimeWageMapper.deleteReportworkTimeWageByIds(ids);
    }

    /**
     * 删除计时报工信息
     * 
     * @param id 计时报工主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteReportworkTimeWageById(Long id)
    {
        reportworkTimeWageMapper.deleteReportworkTimeWageDetailsByReportworkTimeWageId(id);
        return reportworkTimeWageMapper.deleteReportworkTimeWageById(id);
    }

    /**
     * 新增计时报工明细信息
     * 
     * @param reportworkTimeWage 计时报工对象
     */
    public void insertReportworkTimeWageDetails(ReportworkTimeWage reportworkTimeWage)
    {
        List<ReportworkTimeWageDetails> reportworkTimeWageDetailsList = reportworkTimeWage.getReportworkTimeWageDetailsList();
        Long id = reportworkTimeWage.getId();
        if (StringUtils.isNotNull(reportworkTimeWageDetailsList))
        {
            List<ReportworkTimeWageDetails> list = new ArrayList<ReportworkTimeWageDetails>();
            for (ReportworkTimeWageDetails reportworkTimeWageDetails : reportworkTimeWageDetailsList)
            {
                reportworkTimeWageDetails.setReportworkTimeWageId(id);
                reportworkTimeWageDetails.setModificationDate(reportworkTimeWage.getModificationTime());
                reportworkTimeWageDetails.setModifier(reportworkTimeWage.getModifier());
                reportworkTimeWageDetails.setCreationDate(reportworkTimeWage.getCreationTime());
                reportworkTimeWageDetails.setCreator(reportworkTimeWage.getCreator());
                reportworkTimeWageDetails.setDocumentStatus(reportworkTimeWage.getFormStatus());
                list.add(reportworkTimeWageDetails);
            }
            if (list.size() > 0)
            {
                reportworkTimeWageMapper.batchReportworkTimeWageDetails(list);
            }
        }
    }
}

package com.ruoyi.stock.service.impl;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.stock.domain.SampleInfo;
import com.ruoyi.stock.mapper.SampleInfoMapper;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.ISampleInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 样品信息Service业务层处理
 * 
 * @author admin
 * @date 2023-12-04
 */
@Service
public class SampleInfoServiceImpl implements ISampleInfoService 
{
    @Autowired
    private SampleInfoMapper sampleInfoMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private IAssistService assistService;

    /**
     * 查询样品信息
     *
     * @param id     样品信息主键
     * @param source
     * @return 样品信息
     */
    @Override
    public SampleInfo selectSampleInfoById(String source, Long id)
    {
        return sampleInfoMapper.selectSampleInfoById(id);
    }

    /**
     * 查询样品信息列表
     * 
     * @param sampleInfo 样品信息
     * @return 样品信息
     */
    @Override
    public List<SampleInfo> selectSampleInfoList(SampleInfo sampleInfo)
    {
        return sampleInfoMapper.selectSampleInfoList(sampleInfo);
    }

    /**
     * 新增样品信息
     * 
     * @param sampleInfo 样品信息
     * @return 结果
     */
    @Override
    public int insertSampleInfo(SampleInfo sampleInfo)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(sampleInfo.getBillStatus()) && StringUtils.isEmpty(sampleInfo.getApprovalNumber())) {
            sampleInfo.setApprovalNumber(assistService.getAndUpdateSampleNo());
        }

        return sampleInfoMapper.insertSampleInfo(sampleInfo);
    }

    /**
     * 修改样品信息
     * 
     * @param sampleInfo 样品信息
     * @return 结果
     */
    @Override
    public int updateSampleInfo(SampleInfo sampleInfo)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(sampleInfo.getBillStatus()) && StringUtils.isEmpty(sampleInfo.getApprovalNumber())) {
            sampleInfo.setApprovalNumber(assistService.getAndUpdateSampleNo());
        }
        return sampleInfoMapper.updateSampleInfo(sampleInfo);
    }

    /**
     * 提交样品信息
     *
     * @return 结果
     */
    public int submit(Long id, String opt, String username)
    {
        // 修改提交状态
        SampleInfo sampleInfo = sampleInfoMapper.selectSampleInfoById(id);
        // 提交
        if (Constants.BILL_STATUS_SUBMIT.equals(sampleInfo.getBillStatus()) && StringUtils.isEmpty(sampleInfo.getApprovalNumber())) {
            sampleInfo.setApprovalNumber(assistService.getAndUpdateSampleNo());
        }
        if(null != sampleInfo) {
            if("Y".equalsIgnoreCase(opt)) {
                sampleInfo.setBillStatus(Constants.BILL_STATUS_SUBMIT);
            }else {
                // 撤回
                sampleInfo.setBillStatus(Constants.BILL_STATUS_INIT);
            }
            sampleInfo.setModifier(username);
            sampleInfo.setModificationDate(new Date());
            return sampleInfoMapper.updateSampleInfo(sampleInfo);
        }
        return 0;
    }


    /**
     * 审批样品信息
     *
     * @return 结果
     */
    @Transactional
    @Override
    public int approve(Long id , String opt, String username)
    {
        // 修改审批状态
        SampleInfo sampleInfo = sampleInfoMapper.selectSampleInfoById(id);
        int rows = 0;
        if(null != sampleInfo) {
            if("Y".equalsIgnoreCase(opt)) {
                sampleInfo.setBillStatus(Constants.BILL_STATUS_APPROVED);
            }else {
                sampleInfo.setBillStatus(Constants.BILL_STATUS_REJECTED);
            }
            sampleInfo.setApprover(username);
            sampleInfo.setApprovalDate(new Date());
            sampleInfo.setModifier(username);
            sampleInfo.setModificationDate(DateUtils.getNowDate());
            rows = sampleInfoMapper.updateSampleInfo(sampleInfo);
            // 生成成品信息
            bomMainService.generateBomMainBySample(sampleInfo);;
        }
        return rows;
    }

    /**
     * 批量删除样品信息
     * 
     * @param ids 需要删除的样品信息主键
     * @return 结果
     */
    @Override
    public int deleteSampleInfoByIds(Long[] ids)
    {
        return sampleInfoMapper.deleteSampleInfoByIds(ids);
    }

    /**
     * 删除样品信息信息
     * 
     * @param id 样品信息主键
     * @return 结果
     */
    @Override
    public int deleteSampleInfoById(Long id)
    {
        return sampleInfoMapper.deleteSampleInfoById(id);
    }
}

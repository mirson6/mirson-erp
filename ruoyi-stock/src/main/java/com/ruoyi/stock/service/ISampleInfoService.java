package com.ruoyi.stock.service;

import com.ruoyi.stock.domain.SampleInfo;

import java.util.List;

/**
 * 样品信息Service接口
 * 
 * @author admin
 * @date 2023-12-04
 */
public interface ISampleInfoService 
{
    /**
     * 查询样品信息
     *
     * @param id     样品信息主键
     * @param source
     * @return 样品信息
     */
    public SampleInfo selectSampleInfoById(String source, Long id);

    /**
     * 提交样品信息
     *
     * @return 结果
     */
    public int submit(Long id, String opt, String username);

    /**
     * 查询样品信息列表
     * 
     * @param sampleInfo 样品信息
     * @return 样品信息集合
     */
    public List<SampleInfo> selectSampleInfoList(SampleInfo sampleInfo);

    /**
     * 新增样品信息
     * 
     * @param sampleInfo 样品信息
     * @return 结果
     */
    public int insertSampleInfo(SampleInfo sampleInfo);


    /**
     * 审批样品信息
     *
     * @return 结果
     */
    public int approve(Long id , String opt, String username);

    /**
     * 修改样品信息
     * 
     * @param sampleInfo 样品信息
     * @return 结果
     */
    public int updateSampleInfo(SampleInfo sampleInfo);

    /**
     * 批量删除样品信息
     * 
     * @param ids 需要删除的样品信息主键集合
     * @return 结果
     */
    public int deleteSampleInfoByIds(Long[] ids);

    /**
     * 删除样品信息信息
     * 
     * @param id 样品信息主键
     * @return 结果
     */
    public int deleteSampleInfoById(Long id);
}

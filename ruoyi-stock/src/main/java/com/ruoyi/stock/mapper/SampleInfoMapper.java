package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SampleInfo;

/**
 * 样品信息Mapper接口
 * 
 * @author admin
 * @date 2023-12-04
 */
public interface SampleInfoMapper 
{

    /**
     * 查询样品信息
     * 
     * @param id 样品信息主键
     * @return 样品信息
     */
    public SampleInfo selectSampleInfoById(Long id);

    /**
     * 查询样品信息列表
     * 
     * @param sampleInfo 样品信息
     * @return 样品信息集合
     */
    public List<SampleInfo> selectSampleInfoList(SampleInfo sampleInfo);

    /**
     * 修改样品信息
     *
     * @param sampleInfo 样品信息
     * @return 结果
     */
    public int updateSampleInfoWithoutNullCheck(SampleInfo sampleInfo);

    /**
     * 新增样品信息
     * 
     * @param sampleInfo 样品信息
     * @return 结果
     */
    public int insertSampleInfo(SampleInfo sampleInfo);

    /**
     * 修改样品信息
     * 
     * @param sampleInfo 样品信息
     * @return 结果
     */
    public int updateSampleInfo(SampleInfo sampleInfo);

    /**
     * 删除样品信息
     * 
     * @param id 样品信息主键
     * @return 结果
     */
    public int deleteSampleInfoById(Long id);

    /**
     * 批量删除样品信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSampleInfoByIds(Long[] ids);
}

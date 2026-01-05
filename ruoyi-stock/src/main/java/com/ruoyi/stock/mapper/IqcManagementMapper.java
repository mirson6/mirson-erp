package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.IqcManagement;
import com.ruoyi.stock.domain.IqcManagementDetails;

/**
 * IQC管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
public interface IqcManagementMapper 
{
    /**
     * 查询IQC管理
     * 
     * @param id IQC管理主键
     * @return IQC管理
     */
    public IqcManagement selectIqcManagementById(Long id);


    /**
     * 根据sourceFrom 获取IQC管理信息
     * @param sourceFrom
     * @return
     */
    public List<IqcManagement> selectIqcManagementBySourceFrom(String sourceFrom);

    /**
     * 查询IQC管理列表
     * 
     * @param iqcManagement IQC管理
     * @return IQC管理集合
     */
    public List<IqcManagement> selectIqcManagementList(IqcManagement iqcManagement);

    /**
     * 新增IQC管理
     * 
     * @param iqcManagement IQC管理
     * @return 结果
     */
    public int insertIqcManagement(IqcManagement iqcManagement);

    /**
     * 修改IQC管理
     * 
     * @param iqcManagement IQC管理
     * @return 结果
     */
    public int updateIqcManagement(IqcManagement iqcManagement);


    /**
     * 修改IQC管理
     *
     * @param iqcManagement IQC管理
     * @return 结果
     */
    public int updateIqcManagementWithoutNullCheck(IqcManagement iqcManagement);


    /**
     * 删除IQC管理
     * 
     * @param id IQC管理主键
     * @return 结果
     */
    public int deleteIqcManagementById(Long id);

    /**
     * 批量删除IQC管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteIqcManagementByIds(Long[] ids);

    /**
     * 批量删除IQC管理明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteIqcManagementDetailsByIqcManagementIds(Long[] ids);
    
    /**
     * 批量新增IQC管理明细
     * 
     * @param iqcManagementDetailsList IQC管理明细列表
     * @return 结果
     */
    public int batchIqcManagementDetails(List<IqcManagementDetails> iqcManagementDetailsList);
    

    /**
     * 通过IQC管理主键删除IQC管理明细信息
     * 
     * @param id IQC管理ID
     * @return 结果
     */
    public int deleteIqcManagementDetailsByIqcManagementId(Long id);
}

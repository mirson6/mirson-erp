package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.IqcManagement;
import com.ruoyi.stock.domain.print.PrintIqcManagement;

/**
 * IQC管理Service接口
 * 
 * @author ruoyi
 * @date 2024-04-27
 */
public interface IIqcManagementService 
{
    PrintIqcManagement selectIqcManagementById(Long[] ids, String type);

    /**
     * 查询IQC管理
     *
     * @param id   IQC管理主键
     * @param type
     * @return IQC管理
     */
    public IqcManagement selectIqcManagementById(Long id, String type);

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
     * 更新表单状态
     * @param  iqcManagement IQC管理
     * @param opt
     * @return
     */
    public int updateFormStatus(IqcManagement iqcManagement, String opt);

    /**
     * 修改IQC管理
     *
     * @param iqcManagement IQC管理
     * @return 结果
     */
    public int updateIqcManagementWithoutNullCheck(IqcManagement iqcManagement);

    /**
     * 批量删除IQC管理
     * 
     * @param ids 需要删除的IQC管理主键集合
     * @return 结果
     */
    public int deleteIqcManagementByIds(Long[] ids);

    /**
     * 删除IQC管理信息
     * 
     * @param id IQC管理主键
     * @return 结果
     */
    public int deleteIqcManagementById(Long id);
}

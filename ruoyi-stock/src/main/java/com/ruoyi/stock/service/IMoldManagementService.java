package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.MoldManagement;
import org.springframework.transaction.annotation.Transactional;

/**
 * 工模管理Service接口
 * 
 * @author ruoyi
 * @date 2024-01-06
 */
public interface IMoldManagementService 
{
    /**
     * 查询工模管理
     * 
     * @param id 工模管理主键
     * @return 工模管理
     */
    public MoldManagement selectMoldManagementById(Long id);

    /**
     * 查询工模管理列表
     * 
     * @param moldManagement 工模管理
     * @return 工模管理集合
     */
    public List<MoldManagement> selectMoldManagementList(MoldManagement moldManagement);

    int updateFormStatus(MoldManagement moldManagement, String opt);

    /**
     * 新增工模管理
     * 
     * @param moldManagement 工模管理
     * @return 结果
     */
    public int insertMoldManagement(MoldManagement moldManagement);

    @Transactional
    String importMoldManagement(List<MoldManagement> moldManagementList, boolean updateSupport);

    /**
     * 修改工模管理
     * 
     * @param moldManagement 工模管理
     * @return 结果
     */
    public int updateMoldManagement(MoldManagement moldManagement);

    /**
     * 修改工模管理
     *
     * @param moldManagement 工模管理
     * @return 结果
     */
    public int updateMoldManagementWithoutNullCheck(MoldManagement moldManagement);


    /**
     * 批量删除工模管理
     * 
     * @param ids 需要删除的工模管理主键集合
     * @return 结果
     */
    public int deleteMoldManagementByIds(Long[] ids);

    /**
     * 删除工模管理信息
     * 
     * @param id 工模管理主键
     * @return 结果
     */
    public int deleteMoldManagementById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.stock.domain.MoldManagement;

/**
 * 工模管理Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-06
 */
public interface MoldManagementMapper 
{
    /**
     * 查询工模管理
     * 
     * @param id 工模管理主键
     * @return 工模管理
     */
    public MoldManagement selectMoldManagementById(Long id);

    public Map<String, Long> selectMoldManagementIds();

    /**
     * 根据模具编号查询工模管理信息
     * @param moldCode
     * @return
     */
    public MoldManagement selectMoldManagementByMoldCode(String moldCode);


    /**
     * 查询工模管理列表
     * 
     * @param moldManagement 工模管理
     * @return 工模管理集合
     */
    public List<MoldManagement> selectMoldManagementList(MoldManagement moldManagement);

    /**
     * 新增工模管理
     * 
     * @param moldManagement 工模管理
     * @return 结果
     */
    public int insertMoldManagement(MoldManagement moldManagement);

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
     * 删除工模管理
     * 
     * @param id 工模管理主键
     * @return 结果
     */
    public int deleteMoldManagementById(Long id);

    /**
     * 批量删除工模管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoldManagementByIds(Long[] ids);
}

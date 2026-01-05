package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SupplierInfo;

/**
 * 供应商信息Mapper接口
 * 
 * @author ruoyi
 * @date 2024-03-03
 */
public interface SupplierInfoMapper 
{
    /**
     * 查询供应商信息
     * 
     * @param id 供应商信息主键
     * @return 供应商信息
     */
    public SupplierInfo selectSupplierInfoById(Long id);

    /**
     * 查询供应商信息
     *
     * @return 供应商信息
     */
    public SupplierInfo selectSupplierInfoByCode(String code);


    /**
     * 根据名称查询供应商
     * @param name
     * @return
     */
    public SupplierInfo selectSupplierInfoByName(String name);

    /**
     * 查询供应商信息列表
     * 
     * @param supplierInfo 供应商信息
     * @return 供应商信息集合
     */
    public List<SupplierInfo> selectSupplierInfoList(SupplierInfo supplierInfo);


    /**
     * 根据供应商编码获取供应商信息
     * @param supplierCodes
     * @return
     */
    public List<SupplierInfo> selectSupplierInfoBySupplierCodes(List<String> supplierCodes);


    /**
     * 新增供应商信息
     * 
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    public int insertSupplierInfo(SupplierInfo supplierInfo);

    /**
     * 修改供应商信息
     * 
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    public int updateSupplierInfo(SupplierInfo supplierInfo);


    /**
     * 修改供应商信息
     *
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    public int updateSupplierInfoWithoutNullCheck(SupplierInfo supplierInfo);


    /**
     * 删除供应商信息
     * 
     * @param id 供应商信息主键
     * @return 结果
     */
    public int deleteSupplierInfoById(Long id);

    /**
     * 批量删除供应商信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSupplierInfoByIds(Long[] ids);
}

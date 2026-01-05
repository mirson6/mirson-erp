package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.stock.domain.SupplierInfo;
import org.springframework.web.multipart.MultipartFile;

/**
 * 供应商信息Service接口
 * 
 * @author ruoyi
 * @date 2024-03-03
 */
public interface ISupplierInfoService 
{
    /**
     * 查询供应商信息
     * 
     * @param id 供应商信息主键
     * @return 供应商信息
     */
    public SupplierInfo selectSupplierInfoById(Long id);

    SupplierInfo selectSupplierInfoByCode(String supplierCode, LoginUser loginUser);

    /**
     * 查询供应商信息列表
     * 
     * @param supplierInfo 供应商信息
     * @return 供应商信息集合
     */
    public List<SupplierInfo> selectSupplierInfoList(SupplierInfo supplierInfo);

    String importData(String sheetName, MultipartFile file);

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
     * 更新表单状态
     * @param  supplierInfo 供应商信息
     * @param opt
     * @return
     */
    public int updateFormStatus(SupplierInfo supplierInfo, String opt);

    /**
     * 修改供应商信息
     *
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    public int updateSupplierInfoWithoutNullCheck(SupplierInfo supplierInfo);

    /**
     * 批量删除供应商信息
     * 
     * @param ids 需要删除的供应商信息主键集合
     * @return 结果
     */
    public int deleteSupplierInfoByIds(Long[] ids);

    /**
     * 删除供应商信息信息
     * 
     * @param id 供应商信息主键
     * @return 结果
     */
    public int deleteSupplierInfoById(Long id);
}

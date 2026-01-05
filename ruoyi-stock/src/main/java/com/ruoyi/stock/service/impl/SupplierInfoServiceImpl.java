package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.SupplierInfoMapper;
import com.ruoyi.stock.domain.SupplierInfo;
import com.ruoyi.stock.service.ISupplierInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 供应商信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-03-03
 */
@Service
public class SupplierInfoServiceImpl implements ISupplierInfoService 
{
    private static final Logger log = LoggerFactory.getLogger(SupplierInfoServiceImpl.class);

    @Autowired
    private SupplierInfoMapper supplierInfoMapper;

    /**
     * 查询供应商信息
     * 
     * @param id 供应商信息主键
     * @return 供应商信息
     */
    @Override
    public SupplierInfo selectSupplierInfoById(Long id)
    {
        return supplierInfoMapper.selectSupplierInfoById(id);
    }

    /**
     * 根据供应商编码获取供应商信息
     * @return
     */
    @Override
    public SupplierInfo selectSupplierInfoByCode(String supplierCode, LoginUser loginUser)
    {
        SupplierInfo supplierInfo =  supplierInfoMapper.selectSupplierInfoByCode(supplierCode);
        if(null != supplierInfo && null != loginUser) {
            supplierInfo.setApplicantId(loginUser.getUserId());
            supplierInfo.setApplicant(loginUser.getUsername());
            supplierInfo.setApplicantDepartment(loginUser.getUser().getDept().getDeptName());
        }
        return supplierInfo;
    }

    /**
     * 查询供应商信息列表
     * 
     * @param supplierInfo 供应商信息
     * @return 供应商信息
     */
    @Override
    public List<SupplierInfo> selectSupplierInfoList(SupplierInfo supplierInfo)
    {
        return supplierInfoMapper.selectSupplierInfoList(supplierInfo);
    }


    /**
     * 数据导入
     * @param sheetName
     * @param file
     * @return
     */
    @Transactional
    @Override
    public String importData(String sheetName, MultipartFile file) {
        int rows = 0;
        try {
            Date curDate = new Date();
            String userName = "system";
            ExcelUtil<SupplierInfo> util = new ExcelUtil<SupplierInfo>(SupplierInfo.class);
            List<SupplierInfo> supplierInfoList = util.importExcel(sheetName, file.getInputStream(), 0);
            if(null != supplierInfoList && supplierInfoList.size() > 0 ) {
                for(SupplierInfo supplierInfo : supplierInfoList) {
                    supplierInfo.setCreator(userName);
                    supplierInfo.setCreationTime(curDate);
                    supplierInfo.setModifier(userName);
                    supplierInfo.setModificationTime(curDate);
                    supplierInfo.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
                    supplierInfo.setApprover(userName);
                    supplierInfo.setApprovalDate(curDate);
                    supplierInfoMapper.insertSupplierInfo(supplierInfo);
                    rows ++ ;
                }
            }
        }catch (ServiceException e) {
            throw e;
        }catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("出现异常:" + e.getMessage());
        }
        return "共导入:" + rows + "数据";
    }


    /**
     * 新增供应商信息
     * 
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    @Override
    public int insertSupplierInfo(SupplierInfo supplierInfo)
    {
        return supplierInfoMapper.insertSupplierInfo(supplierInfo);
    }

    /**
     * 修改供应商信息
     * 
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    @Override
    public int updateSupplierInfo(SupplierInfo supplierInfo)
    {
        return supplierInfoMapper.updateSupplierInfo(supplierInfo);
    }

    /**
     * 更新表单状态
     * @param  supplierInfo 供应商信息
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(SupplierInfo supplierInfo, String opt){
        SupplierInfo updateSupplierInfo = new SupplierInfo();
        updateSupplierInfo.setId(supplierInfo.getId());
        updateSupplierInfo.setDocumentStatus(supplierInfo.getDocumentStatus());
        return supplierInfoMapper.updateSupplierInfo(supplierInfo);
    }

    /**
     * 修改供应商信息
     *
     * @param supplierInfo 供应商信息
     * @return 结果
     */
    @Override
    public int updateSupplierInfoWithoutNullCheck(SupplierInfo supplierInfo)
    {
        return supplierInfoMapper.updateSupplierInfoWithoutNullCheck(supplierInfo);
    }


    /**
     * 批量删除供应商信息
     * 
     * @param ids 需要删除的供应商信息主键
     * @return 结果
     */
    @Override
    public int deleteSupplierInfoByIds(Long[] ids)
    {
        return supplierInfoMapper.deleteSupplierInfoByIds(ids);
    }

    /**
     * 删除供应商信息信息
     * 
     * @param id 供应商信息主键
     * @return 结果
     */
    @Override
    public int deleteSupplierInfoById(Long id)
    {
        return supplierInfoMapper.deleteSupplierInfoById(id);
    }
}

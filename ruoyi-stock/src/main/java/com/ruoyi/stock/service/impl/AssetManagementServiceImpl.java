package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.AssetManagementMapper;
import com.ruoyi.stock.domain.AssetManagement;
import com.ruoyi.stock.service.IAssetManagementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 资产管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-25
 */
@Service
public class AssetManagementServiceImpl implements IAssetManagementService 
{
    private static final Logger log = LoggerFactory.getLogger(AssetManagementServiceImpl.class);

    @Autowired
    private AssetManagementMapper assetManagementMapper;

    /**
     * 查询资产管理
     * 
     * @param id 资产管理主键
     * @return 资产管理
     */
    @Override
    public AssetManagement selectAssetManagementById(Long id)
    {
        return assetManagementMapper.selectAssetManagementById(id);
    }

    /**
     * 查询资产管理列表
     * 
     * @param assetManagement 资产管理
     * @return 资产管理
     */
    @Override
    public List<AssetManagement> selectAssetManagementList(AssetManagement assetManagement)
    {
        return assetManagementMapper.selectAssetManagementList(assetManagement);
    }

    /**
     * 获取资产缓存
     * @return
     */
    @Override
    public Map<String, AssetManagement> selectAssetManagementMap() {
        List<AssetManagement> assetManagementMapList = assetManagementMapper.selectAssetManagementList(new AssetManagement());
        Map<String, AssetManagement> results = new HashMap<>();
        if(null != assetManagementMapList && assetManagementMapList.size() > 0) {
            for(AssetManagement assetManagement : assetManagementMapList) {
                results.put(assetManagement.getAssetCode().toUpperCase(), assetManagement);
            }
        }
        return results;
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
            ExcelUtil<AssetManagement> util = new ExcelUtil<AssetManagement>(AssetManagement.class);
            List<AssetManagement> assetManagementList = util.importExcel(sheetName, file.getInputStream(), 0);
            Date curDate = new Date();
            String userName = "system";
            if(null != assetManagementList && assetManagementList.size() > 0){
                for(AssetManagement assetManagement: assetManagementList) {
                    assetManagement.setFactory("K厂");
                    assetManagement.setCurrentLocation("K厂");
                    assetManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
                    assetManagement.setApprover(userName);
                    assetManagement.setApprovalDate(curDate);
                    assetManagement.setCreator(userName);
                    assetManagement.setCreationTime(curDate);
                    assetManagement.setModifier(userName);
                    assetManagement.setModificationTime(curDate);
                    assetManagementMapper.insertAssetManagement(assetManagement);
                    rows ++;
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
     * 新增资产管理
     * 
     * @param assetManagement 资产管理
     * @return 结果
     */
    @Override
    public int insertAssetManagement(AssetManagement assetManagement)
    {
        return assetManagementMapper.insertAssetManagement(assetManagement);
    }

    /**
     * 修改资产管理
     * 
     * @param assetManagement 资产管理
     * @return 结果
     */
    @Override
    public int updateAssetManagement(AssetManagement assetManagement)
    {
        return assetManagementMapper.updateAssetManagement(assetManagement);
    }

    /**
     * 更新表单状态
     * @param  assetManagement 资产管理
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetManagement assetManagement, String opt){
        AssetManagement updateAssetManagement = new AssetManagement();
        updateAssetManagement.setId(assetManagement.getId());
        updateAssetManagement.setFormStatus(assetManagement.getFormStatus());
        updateAssetManagement.setUpdateBy(assetManagement.getUpdateBy());
        updateAssetManagement.setUpdateTime(assetManagement.getUpdateTime());
        updateAssetManagement.setApprover(assetManagement.getApprover());
        updateAssetManagement.setApprovalDate(assetManagement.getApprovalDate());
        return assetManagementMapper.updateAssetManagement(updateAssetManagement);
    }

    /**
     * 修改资产管理
     *
     * @param assetManagement 资产管理
     * @return 结果
     */
    @Override
    public int updateAssetManagementWithoutNullCheck(AssetManagement assetManagement)
    {
        return assetManagementMapper.updateAssetManagementWithoutNullCheck(assetManagement);
    }


    /**
     * 批量删除资产管理
     * 
     * @param ids 需要删除的资产管理主键
     * @return 结果
     */
    @Override
    public int deleteAssetManagementByIds(Long[] ids)
    {
        return assetManagementMapper.deleteAssetManagementByIds(ids);
    }

    /**
     * 删除资产管理信息
     * 
     * @param id 资产管理主键
     * @return 结果
     */
    @Override
    public int deleteAssetManagementById(Long id)
    {
        return assetManagementMapper.deleteAssetManagementById(id);
    }
}

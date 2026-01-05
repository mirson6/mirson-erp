package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.AssetManagement;
import com.ruoyi.stock.domain.WarehouseConfiguration;
import com.ruoyi.stock.mapper.AssetManagementMapper;
import com.ruoyi.stock.service.IAssetManagementService;
import com.ruoyi.stock.service.IInventoryManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.AssetManagementInventoryMapper;
import com.ruoyi.stock.domain.AssetManagementInventory;
import com.ruoyi.stock.service.IAssetManagementInventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 资产库存Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-06-11
 */
@Service
public class AssetManagementInventoryServiceImpl implements IAssetManagementInventoryService 
{
    private static final Logger log = LoggerFactory.getLogger(AssetManagementInventoryServiceImpl.class);

    @Autowired
    private AssetManagementInventoryMapper assetManagementInventoryMapper;

    @Autowired
    private AssetManagementMapper assetManagementMapper;

    @Autowired
    private IAssetManagementService assetManagementService;

    @Autowired
    private IInventoryManagementService inventoryManagementService;

    /**
     * 查询资产库存
     * 
     * @param id 资产库存主键
     * @return 资产库存
     */
    @Override
    public AssetManagementInventory selectAssetManagementInventoryById(Long id)
    {
        return assetManagementInventoryMapper.selectAssetManagementInventoryById(id);
    }

    @Override
    public AssetManagementInventory selectAssetManagementInventoryByAsset(Long assetId, String warehouseCode) {
        return assetManagementInventoryMapper.selectAssetManagementInventoryByAsset(assetId, warehouseCode);
    }

    /**
     * 查询资产库存列表
     * 
     * @param assetManagementInventory 资产库存
     * @return 资产库存
     */
    @Override
    public List<AssetManagementInventory> selectAssetManagementInventoryList(AssetManagementInventory assetManagementInventory)
    {
        return assetManagementInventoryMapper.selectAssetManagementInventoryList(assetManagementInventory);
    }

    /**
     * 新增资产库存
     * 
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    @Override
    public int insertAssetManagementInventory(AssetManagementInventory assetManagementInventory)
    {
        return assetManagementInventoryMapper.insertAssetManagementInventory(assetManagementInventory);
    }

    @Transactional
    @Override
    public String importData(String sheetName, MultipartFile file) {
        int rows = 0;
        try {
            Date curDate = new Date();
            String userName = "system";
            ExcelUtil<AssetManagementInventory> util = new ExcelUtil<>(AssetManagementInventory.class);
            List<AssetManagementInventory> assetManagementInventoryList = util.importExcel(sheetName, file.getInputStream(), 0);
            Map<String, AssetManagement> assetManagementMap = assetManagementService.selectAssetManagementMap();
            if (null != assetManagementInventoryList && assetManagementInventoryList.size() > 0) {
                Map<String, WarehouseConfiguration> warehouseConfigurationMap = inventoryManagementService.selectInventoryMap();

                for (AssetManagementInventory assetManagementInventory : assetManagementInventoryList) {
                    AssetManagement assetManagement = assetManagementMap.get(assetManagementInventory.getAssetCode().toUpperCase());
                    if (null == assetManagement) {
                        log.warn("资产库存导入, 未找到资产信息: " + assetManagementInventory.getAssetCode());
                        throw new ServiceException("资产库存导入, 未找到资产信息: " + assetManagementInventory.getAssetCode());
                    }
                    WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMap.get(assetManagementInventory.getWarehouseCode());
                    if(null == warehouseConfiguration){
                        throw new ServiceException("未找到仓库配置， 仓库代码：" + assetManagementInventory.getWarehouseCode());
                    }
                    assetManagementInventory.setAssetId(assetManagement.getId());
                    assetManagementInventory.setWarehouseCode(warehouseConfiguration.getWarehouseCode());
                    assetManagementInventory.setWarehouseName(warehouseConfiguration.getWarehouseName());
                    assetManagementInventory.setOldAssetCode(assetManagement.getOldAssetCode());
                    assetManagementInventory.setAssetType(assetManagement.getAssetType());
                    assetManagementInventory.setCreator(userName);
                    assetManagementInventory.setCreationTime(curDate);
                    assetManagementInventory.setModifier(userName);
                    assetManagementInventory.setModificationTime(curDate);
                    assetManagementInventory.setApprover(userName);
                    assetManagementInventory.setApprovalDate(curDate);
                    assetManagementInventory.setFormStatus(Constants.BILL_STATUS_APPROVED);
                    rows += assetManagementInventoryMapper.insertAssetManagementInventory(assetManagementInventory);
                }
            }
        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("导入资产库存失败："+ e.getMessage(), e);
            throw new ServiceException("导入资产库存失败：" + e.getMessage());
        }
        return "成功导入 " + rows + " 条资产库存数据";
    }

    /**
     * 修改资产库存
     * 
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    @Override
    public int updateAssetManagementInventory(AssetManagementInventory assetManagementInventory)
    {
        return assetManagementInventoryMapper.updateAssetManagementInventory(assetManagementInventory);
    }

    /**
     * 更新表单状态
     * @param  assetManagementInventory 资产库存
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(AssetManagementInventory assetManagementInventory, String opt){
        AssetManagementInventory updateAssetManagementInventory = new AssetManagementInventory();
        updateAssetManagementInventory.setId(assetManagementInventory.getId());
        updateAssetManagementInventory.setFormStatus(assetManagementInventory.getFormStatus());
        updateAssetManagementInventory.setUpdateBy(assetManagementInventory.getUpdateBy());
        updateAssetManagementInventory.setUpdateTime(assetManagementInventory.getUpdateTime());
        updateAssetManagementInventory.setApprover(assetManagementInventory.getApprover());
        updateAssetManagementInventory.setApprovalDate(assetManagementInventory.getApprovalDate());
        return assetManagementInventoryMapper.updateAssetManagementInventory(updateAssetManagementInventory);
    }

    /**
     * 修改资产库存
     *
     * @param assetManagementInventory 资产库存
     * @return 结果
     */
    @Override
    public int updateAssetManagementInventoryWithoutNullCheck(AssetManagementInventory assetManagementInventory)
    {
        return assetManagementInventoryMapper.updateAssetManagementInventoryWithoutNullCheck(assetManagementInventory);
    }


    /**
     * 批量删除资产库存
     * 
     * @param ids 需要删除的资产库存主键
     * @return 结果
     */
    @Override
    public int deleteAssetManagementInventoryByIds(Long[] ids)
    {
        return assetManagementInventoryMapper.deleteAssetManagementInventoryByIds(ids);
    }

    /**
     * 删除资产库存信息
     * 
     * @param id 资产库存主键
     * @return 结果
     */
    @Override
    public int deleteAssetManagementInventoryById(Long id)
    {
        return assetManagementInventoryMapper.deleteAssetManagementInventoryById(id);
    }
}

package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.*;
import com.ruoyi.stock.mapper.*;
import com.ruoyi.stock.service.IAssetManagementService;
import com.ruoyi.stock.service.IBomMainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.service.IInventoryManagementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 库存管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-05-31
 */
@Service
public class InventoryManagementServiceImpl implements IInventoryManagementService 
{
    private static final Logger log = LoggerFactory.getLogger(InventoryManagementServiceImpl.class);

    @Autowired
    private InventoryManagementMapper inventoryManagementMapper;

    @Autowired
    private IBomMainService bomMainService;

    @Autowired
    private BomMainMapper bomMainMapper;

    @Autowired
    private AssetManagementMapper assetManagementMapper;

    @Autowired
    private AssetManagementInventoryMapper assetManagementInventoryMapper;

    @Autowired
    private IAssetManagementService assetManagementService;

    @Autowired
    private WarehouseConfigurationMapper warehouseConfigurationMapper;

    /**
     * 查询库存管理
     * 
     * @param id 库存管理主键
     * @return 库存管理
     */
    @Override
    public InventoryManagement selectInventoryManagementById(Long id)
    {
        return inventoryManagementMapper.selectInventoryManagementById(id);
    }

    /**
     * 根据物料查询库存信息
     * @param materialId
     * @param inWarehouseCode
     * @param outWarehouseCode
     * @return
     */
    @Override
    public List<InventoryManagement> selectInventoryManagementByMaterialWarehouse(Long materialId, String inWarehouseCode, String outWarehouseCode) {
        return inventoryManagementMapper.selectInventoryManagementByMaterialWarehouse(materialId, inWarehouseCode, outWarehouseCode);
    }

    /**
     * 根据物料ID查询库存信息(过滤库存数需大于0)
     * @param materialId
     * @return
     */
    @Override
    public List<InventoryManagement> selectInventoryManagementByMaterialId(Long materialId) {
        return inventoryManagementMapper.selectInventoryManagementWarehouseInfo(materialId);
    }

    /**
     * 查询库存管理列表
     * 
     * @param inventoryManagement 库存管理
     * @return 库存管理
     */
    @Override
    public List<InventoryManagement> selectInventoryManagementList(InventoryManagement inventoryManagement)
    {
        return inventoryManagementMapper.selectInventoryManagementList(inventoryManagement);
    }

    @Override
    public Map<String, WarehouseConfiguration> selectInventoryMap() {
        List<WarehouseConfiguration> warehouseConfigurationList = warehouseConfigurationMapper.selectWarehouseConfigurationList(new WarehouseConfiguration());
        Map<String, WarehouseConfiguration> results = new HashMap<>();
        if(null != warehouseConfigurationList && warehouseConfigurationList.size() > 0) {
            for(WarehouseConfiguration warehouseConfiguration : warehouseConfigurationList) {
                results.put(warehouseConfiguration.getWarehouseCode(), warehouseConfiguration);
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
            Date curDate = new Date();
            String userName = "system";
            ExcelUtil<InventoryManagement> util = new ExcelUtil<InventoryManagement>(InventoryManagement.class);
            List<InventoryManagement> inventoryManagementList = util.importExcel(sheetName, file.getInputStream(), 0);
            if(null != inventoryManagementList && inventoryManagementList.size() > 0) {
                Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
                Map<String, AssetManagement> assetManagementMap = assetManagementService.selectAssetManagementMap();
                Map<String, WarehouseConfiguration> warehouseConfigurationMap = selectInventoryMap();
                for(InventoryManagement inventoryManagement : inventoryManagementList) {
                    BomMain bomMain = bomMainMap.get(inventoryManagement.getMaterialCode());
                    if(null == bomMain) {
                        AssetManagement assetManagement = assetManagementMap.get(inventoryManagement.getMaterialCode().toUpperCase());
                        if(null == assetManagement) {
                            log.warn("库存管理导入, 未找到物料信息: " + inventoryManagement.getMaterialCode());
                            throw new ServiceException("库存管理导入, 未找到物料信息: " + inventoryManagement.getMaterialCode());
                        }
                        AssetManagementInventory assetManagementInventory = new AssetManagementInventory();
                        assetManagementInventory.setBranchFactory(inventoryManagement.getBranchFactory());
                        assetManagementInventory.setAssetCode(inventoryManagement.getMaterialCode());
                        assetManagementInventory.setAssetName(assetManagement.getAssetName());
                        assetManagementInventory.setWarehouseCode(inventoryManagement.getWarehouseCode());
                        assetManagementInventory.setWarehouseName(inventoryManagement.getWarehouseName());
                        assetManagementInventory.setOldAssetCode(assetManagement.getOldAssetCode());
                        assetManagementInventory.setUnit(inventoryManagement.getUnit());
                        assetManagementInventory.setInventoryQuantity(inventoryManagement.getInventoryQuantity());
                        assetManagementInventory.setAssetType(assetManagement.getAssetType());
                        assetManagementInventory.setFormStatus(Constants.BILL_STATUS_APPROVED);
                        assetManagementInventory.setCreator(userName);
                        assetManagementInventory.setCreationTime(curDate);
                        assetManagementInventory.setModifier(userName);
                        assetManagementInventory.setModificationTime(curDate);
                        assetManagementInventory.setApprover(userName);
                        assetManagementInventory.setApprovalDate(curDate);
                        assetManagementInventoryMapper.insertAssetManagementInventory(assetManagementInventory);
                        assetManagementMapper.updateAssetManagementQuantity(assetManagement.getId(), inventoryManagement.getInventoryQuantity(), "add");

                    }else {
                        WarehouseConfiguration warehouseConfiguration = warehouseConfigurationMap.get(inventoryManagement.getWarehouseCode());
                        if(null == warehouseConfiguration){
                            throw new ServiceException("未找到仓库配置， 仓库代码：" + inventoryManagement.getWarehouseCode());
                        }
//                        inventoryManagement.setWarehouseCode(inventoryManagement.getWarehouseName());
                        inventoryManagement.setWarehouseType(warehouseConfiguration.getWarehouseType());
                        inventoryManagement.setMaterialId(bomMain.getId());
                        inventoryManagement.setMaterialType(bomMain.getMaterialType());
                        inventoryManagement.setMaterialCategory(bomMain.getMaterialCategory());
                        inventoryManagement.setMaterialImagePath(bomMain.getMaterialImagePath());
                        inventoryManagement.setSubMaterialCategory(bomMain.getSubMaterialCategory());
                        inventoryManagement.setFormStatus(Constants.BILL_STATUS_APPROVED);
                        inventoryManagement.setCreator(userName);
                        inventoryManagement.setCreationTime(curDate);
                        inventoryManagement.setModifier(userName);
                        inventoryManagement.setModificationTime(curDate);
                        inventoryManagement.setApprover(userName);
                        inventoryManagement.setApprovalDate(curDate);
                        inventoryManagementMapper.insertInventoryManagement(inventoryManagement);
                        rows++;
                        bomMainMapper.updateBomMainInventoryQuantity(bomMain.getId(), inventoryManagement.getInventoryQuantity(), "add");
                    }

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
     * 新增库存管理
     * 
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    @Override
    public int insertInventoryManagement(InventoryManagement inventoryManagement)
    {
        return inventoryManagementMapper.insertInventoryManagement(inventoryManagement);
    }

    /**
     * 修改库存管理
     * 
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    @Override
    public int updateInventoryManagement(InventoryManagement inventoryManagement)
    {
        return inventoryManagementMapper.updateInventoryManagement(inventoryManagement);
    }

    /**
     * 更新表单状态
     * @param  inventoryManagement 库存管理
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(InventoryManagement inventoryManagement, String opt){
        InventoryManagement updateInventoryManagement = new InventoryManagement();
        updateInventoryManagement.setId(inventoryManagement.getId());
        updateInventoryManagement.setFormStatus(inventoryManagement.getFormStatus());
        updateInventoryManagement.setUpdateBy(inventoryManagement.getUpdateBy());
        updateInventoryManagement.setUpdateTime(inventoryManagement.getUpdateTime());
        updateInventoryManagement.setModifier(inventoryManagement.getUpdateBy());
        updateInventoryManagement.setModificationTime(inventoryManagement.getUpdateTime());
        updateInventoryManagement.setApprover(inventoryManagement.getApprover());
        updateInventoryManagement.setApprovalDate(inventoryManagement.getApprovalDate());
        return inventoryManagementMapper.updateInventoryManagement(updateInventoryManagement);
    }

    /**
     * 修改库存管理
     *
     * @param inventoryManagement 库存管理
     * @return 结果
     */
    @Override
    public int updateInventoryManagementWithoutNullCheck(InventoryManagement inventoryManagement)
    {
        return inventoryManagementMapper.updateInventoryManagementWithoutNullCheck(inventoryManagement);
    }


    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的库存管理主键
     * @return 结果
     */
    @Override
    public int deleteInventoryManagementByIds(Long[] ids)
    {
        return inventoryManagementMapper.deleteInventoryManagementByIds(ids);
    }

    /**
     * 删除库存管理信息
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    @Override
    public int deleteInventoryManagementById(Long id)
    {
        return inventoryManagementMapper.deleteInventoryManagementById(id);
    }
}

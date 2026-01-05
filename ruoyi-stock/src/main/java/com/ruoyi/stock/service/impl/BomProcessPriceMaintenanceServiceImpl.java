package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.CommonUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.BomMain;
import com.ruoyi.stock.domain.BomOperationRoute;
import com.ruoyi.stock.service.IBomMainService;
import com.ruoyi.stock.service.IBomOperationRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.BomProcessPriceMaintenanceMapper;
import com.ruoyi.stock.domain.BomProcessPriceMaintenance;
import com.ruoyi.stock.service.IBomProcessPriceMaintenanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工序单价维护Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
@Service
public class BomProcessPriceMaintenanceServiceImpl implements IBomProcessPriceMaintenanceService 
{
    private static final Logger log = LoggerFactory.getLogger(BomProcessPriceMaintenanceServiceImpl.class);

    @Autowired
    private BomProcessPriceMaintenanceMapper bomProcessPriceMaintenanceMapper;

    @Autowired
    private IBomOperationRouteService bomOperationRouteService;

    @Autowired
    private IBomMainService bomMainService;

    /**
     * 查询工序单价维护
     * 
     * @param id 工序单价维护主键
     * @return 工序单价维护
     */
    @Override
    public BomProcessPriceMaintenance selectBomProcessPriceMaintenanceById(Long id)
    {
        return bomProcessPriceMaintenanceMapper.selectBomProcessPriceMaintenanceById(id);
    }

    /**
     * 查询工序单价维护列表
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 工序单价维护
     */
    @Override
    public List<BomProcessPriceMaintenance> selectBomProcessPriceMaintenanceList(BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        return bomProcessPriceMaintenanceMapper.selectBomProcessPriceMaintenanceList(bomProcessPriceMaintenance);
    }


    /**
     * 数据导入
     * @param sheetName
     * @param file
     * @return
     */
    @Transactional
    @Override
    public String importData(String sheetName, MultipartFile file, boolean updateSupport) {
        int rows = 0;
        try {
            Map<String, BomOperationRoute> bomOperationRouteMap = bomOperationRouteService.selectBomOperationRouteMap();
            Map<String, BomMain> bomMainMap = bomMainService.selectBomMainMap();
            Date curDate = new Date();
            String userName = "system";
            ExcelUtil<BomProcessPriceMaintenance> util = new ExcelUtil<BomProcessPriceMaintenance>(BomProcessPriceMaintenance.class);
            List<BomProcessPriceMaintenance> processPriceMaintenanceList = util.importExcel(sheetName, file.getInputStream(), 0);
            if(null != processPriceMaintenanceList && processPriceMaintenanceList.size() > 0 ) {
                for(BomProcessPriceMaintenance bomProcessPriceMaintenance : processPriceMaintenanceList) {
                    bomProcessPriceMaintenance.setFactory(CommonUtils.convertFactory(bomProcessPriceMaintenance.getFactory()));
                    BomMain bomMain = bomMainMap.get(bomProcessPriceMaintenance.getMaterialCode());
                    if(null == bomMain) {
                        log.error("未找到物料编码: " + bomProcessPriceMaintenance.getMaterialCode());
//                        throw new ServiceException("未找到物料编码: " + bomProcessPriceMaintenance.getMaterialCode());
                    }else {
                        bomProcessPriceMaintenance.setMaterialId(bomMain.getId());
                    }
                    BomOperationRoute bomOperationRoute = bomOperationRouteMap.get(bomProcessPriceMaintenance.getMaterialCode() + bomProcessPriceMaintenance.getProcessName() + bomProcessPriceMaintenance.getOperationSequence()) ;
                    if(null == bomOperationRoute) {
                        // log.error("未找到工序信息, 物料编码: " + bomProcessPriceMaintenance.getMaterialCode() + ", 工序名称: " + bomProcessPriceMaintenance.getProcessName() + ", 操作顺序：" + bomProcessPriceMaintenance.getOperationSequence() + ", 操作工序: "+ bomProcessPriceMaintenance.getOperationProcess());
                        throw new ServiceException("未找到工序信息, 物料编码: " + bomProcessPriceMaintenance.getMaterialCode() + ", 工序名称: " + bomProcessPriceMaintenance.getProcessName() + ", 操作顺序：" + bomProcessPriceMaintenance.getOperationSequence() + ", 操作工序: "+ bomProcessPriceMaintenance.getOperationProcess());
                    }else {
                        bomProcessPriceMaintenance.setProcessId(bomOperationRoute.getId());
                    }

                    bomProcessPriceMaintenance.setFormStatus(Constants.BILL_STATUS_APPROVED);
                    bomProcessPriceMaintenance.setApprover(userName);
                    bomProcessPriceMaintenance.setApprovalDate(curDate);
                    bomProcessPriceMaintenance.setCreator(userName);
                    bomProcessPriceMaintenance.setCreationTime(curDate);
                    bomProcessPriceMaintenance.setModifier(userName);
                    bomProcessPriceMaintenance.setModificationTime(curDate);
                    bomProcessPriceMaintenanceMapper.insertBomProcessPriceMaintenance(bomProcessPriceMaintenance);
                    rows++;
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
     * 新增工序单价维护
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    @Override
    public int insertBomProcessPriceMaintenance(BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        return bomProcessPriceMaintenanceMapper.insertBomProcessPriceMaintenance(bomProcessPriceMaintenance);
    }

    /**
     * 修改工序单价维护
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    @Override
    public int updateBomProcessPriceMaintenance(BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        return bomProcessPriceMaintenanceMapper.updateBomProcessPriceMaintenance(bomProcessPriceMaintenance);
    }

    /**
     * 更新表单状态
     * @param  bomProcessPriceMaintenance 工序单价维护
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(BomProcessPriceMaintenance bomProcessPriceMaintenance, String opt){
        BomProcessPriceMaintenance updateBomProcessPriceMaintenance = new BomProcessPriceMaintenance();
        updateBomProcessPriceMaintenance.setId(bomProcessPriceMaintenance.getId());
        updateBomProcessPriceMaintenance.setFormStatus(bomProcessPriceMaintenance.getFormStatus());
        updateBomProcessPriceMaintenance.setUpdateBy(bomProcessPriceMaintenance.getUpdateBy());
        updateBomProcessPriceMaintenance.setUpdateTime(bomProcessPriceMaintenance.getUpdateTime());
        updateBomProcessPriceMaintenance.setApprover(bomProcessPriceMaintenance.getApprover());
        updateBomProcessPriceMaintenance.setApprovalDate(bomProcessPriceMaintenance.getApprovalDate());
        return bomProcessPriceMaintenanceMapper.updateBomProcessPriceMaintenance(updateBomProcessPriceMaintenance);
    }

    /**
     * 修改工序单价维护
     *
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    @Override
    public int updateBomProcessPriceMaintenanceWithoutNullCheck(BomProcessPriceMaintenance bomProcessPriceMaintenance)
    {
        return bomProcessPriceMaintenanceMapper.updateBomProcessPriceMaintenanceWithoutNullCheck(bomProcessPriceMaintenance);
    }


    /**
     * 批量删除工序单价维护
     * 
     * @param ids 需要删除的工序单价维护主键
     * @return 结果
     */
    @Override
    public int deleteBomProcessPriceMaintenanceByIds(Long[] ids)
    {
        return bomProcessPriceMaintenanceMapper.deleteBomProcessPriceMaintenanceByIds(ids);
    }

    /**
     * 删除工序单价维护信息
     * 
     * @param id 工序单价维护主键
     * @return 结果
     */
    @Override
    public int deleteBomProcessPriceMaintenanceById(Long id)
    {
        return bomProcessPriceMaintenanceMapper.deleteBomProcessPriceMaintenanceById(id);
    }
}

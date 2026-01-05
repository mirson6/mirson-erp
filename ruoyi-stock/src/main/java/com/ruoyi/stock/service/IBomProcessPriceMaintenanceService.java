package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.BomProcessPriceMaintenance;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工序单价维护Service接口
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
public interface IBomProcessPriceMaintenanceService 
{
    /**
     * 查询工序单价维护
     * 
     * @param id 工序单价维护主键
     * @return 工序单价维护
     */
    public BomProcessPriceMaintenance selectBomProcessPriceMaintenanceById(Long id);

    /**
     * 查询工序单价维护列表
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 工序单价维护集合
     */
    public List<BomProcessPriceMaintenance> selectBomProcessPriceMaintenanceList(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    @Transactional
    String importData(String sheetName, MultipartFile file, boolean updateSupport);

    /**
     * 新增工序单价维护
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    public int insertBomProcessPriceMaintenance(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    /**
     * 修改工序单价维护
     * 
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    public int updateBomProcessPriceMaintenance(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    /**
     * 更新表单状态
     * @param  bomProcessPriceMaintenance 工序单价维护
     * @param opt
     * @return
     */
    public int updateFormStatus(BomProcessPriceMaintenance bomProcessPriceMaintenance, String opt);

    /**
     * 修改工序单价维护
     *
     * @param bomProcessPriceMaintenance 工序单价维护
     * @return 结果
     */
    public int updateBomProcessPriceMaintenanceWithoutNullCheck(BomProcessPriceMaintenance bomProcessPriceMaintenance);

    /**
     * 批量删除工序单价维护
     * 
     * @param ids 需要删除的工序单价维护主键集合
     * @return 结果
     */
    public int deleteBomProcessPriceMaintenanceByIds(Long[] ids);

    /**
     * 删除工序单价维护信息
     * 
     * @param id 工序单价维护主键
     * @return 结果
     */
    public int deleteBomProcessPriceMaintenanceById(Long id);
}

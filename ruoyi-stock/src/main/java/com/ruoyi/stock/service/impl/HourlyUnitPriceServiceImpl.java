package com.ruoyi.stock.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.HourlyUnitPriceMapper;
import com.ruoyi.stock.domain.HourlyUnitPrice;
import com.ruoyi.stock.service.IHourlyUnitPriceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 计时单价Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
@Service
public class HourlyUnitPriceServiceImpl implements IHourlyUnitPriceService 
{
    private static final Logger log = LoggerFactory.getLogger(HourlyUnitPriceServiceImpl.class);

    @Autowired
    private HourlyUnitPriceMapper hourlyUnitPriceMapper;

    /**
     * 查询计时单价
     * 
     * @param id 计时单价主键
     * @return 计时单价
     */
    @Override
    public HourlyUnitPrice selectHourlyUnitPriceById(Long id)
    {
        return hourlyUnitPriceMapper.selectHourlyUnitPriceById(id);
    }

    /**
     * 查询计时单价列表
     * 
     * @param hourlyUnitPrice 计时单价
     * @return 计时单价
     */
    @Override
    public List<HourlyUnitPrice> selectHourlyUnitPriceList(HourlyUnitPrice hourlyUnitPrice)
    {
        return hourlyUnitPriceMapper.selectHourlyUnitPriceList(hourlyUnitPrice);
    }

    /**
     * 新增计时单价
     * 
     * @param hourlyUnitPrice 计时单价
     * @return 结果
     */
    @Override
    public int insertHourlyUnitPrice(HourlyUnitPrice hourlyUnitPrice)
    {
        return hourlyUnitPriceMapper.insertHourlyUnitPrice(hourlyUnitPrice);
    }

    /**
     * 修改计时单价
     * 
     * @param hourlyUnitPrice 计时单价
     * @return 结果
     */
    @Override
    public int updateHourlyUnitPrice(HourlyUnitPrice hourlyUnitPrice)
    {
        return hourlyUnitPriceMapper.updateHourlyUnitPrice(hourlyUnitPrice);
    }

    /**
     * 更新表单状态
     * @param  hourlyUnitPrice 计时单价
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(HourlyUnitPrice hourlyUnitPrice, String opt){
        HourlyUnitPrice updateHourlyUnitPrice = new HourlyUnitPrice();
        updateHourlyUnitPrice.setId(hourlyUnitPrice.getId());
        updateHourlyUnitPrice.setFormStatus(hourlyUnitPrice.getFormStatus());
        updateHourlyUnitPrice.setUpdateBy(hourlyUnitPrice.getUpdateBy());
        updateHourlyUnitPrice.setUpdateTime(hourlyUnitPrice.getUpdateTime());
        updateHourlyUnitPrice.setApprover(hourlyUnitPrice.getApprover());
        updateHourlyUnitPrice.setApprovalDate(hourlyUnitPrice.getApprovalDate());
        return hourlyUnitPriceMapper.updateHourlyUnitPrice(updateHourlyUnitPrice);
    }

    /**
     * 修改计时单价
     *
     * @param hourlyUnitPrice 计时单价
     * @return 结果
     */
    @Override
    public int updateHourlyUnitPriceWithoutNullCheck(HourlyUnitPrice hourlyUnitPrice)
    {
        return hourlyUnitPriceMapper.updateHourlyUnitPriceWithoutNullCheck(hourlyUnitPrice);
    }


    /**
     * 批量删除计时单价
     * 
     * @param ids 需要删除的计时单价主键
     * @return 结果
     */
    @Override
    public int deleteHourlyUnitPriceByIds(Long[] ids)
    {
        return hourlyUnitPriceMapper.deleteHourlyUnitPriceByIds(ids);
    }

    /**
     * 删除计时单价信息
     * 
     * @param id 计时单价主键
     * @return 结果
     */
    @Override
    public int deleteHourlyUnitPriceById(Long id)
    {
        return hourlyUnitPriceMapper.deleteHourlyUnitPriceById(id);
    }
}

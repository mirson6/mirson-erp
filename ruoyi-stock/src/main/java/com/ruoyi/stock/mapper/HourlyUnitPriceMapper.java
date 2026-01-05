package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.HourlyUnitPrice;

/**
 * 计时单价Mapper接口
 * 
 * @author ruoyi
 * @date 2024-04-16
 */
public interface HourlyUnitPriceMapper 
{
    /**
     * 查询计时单价
     * 
     * @param id 计时单价主键
     * @return 计时单价
     */
    public HourlyUnitPrice selectHourlyUnitPriceById(Long id);

    /**
     * 查询计时单价列表
     * 
     * @param hourlyUnitPrice 计时单价
     * @return 计时单价集合
     */
    public List<HourlyUnitPrice> selectHourlyUnitPriceList(HourlyUnitPrice hourlyUnitPrice);

    /**
     * 新增计时单价
     * 
     * @param hourlyUnitPrice 计时单价
     * @return 结果
     */
    public int insertHourlyUnitPrice(HourlyUnitPrice hourlyUnitPrice);

    /**
     * 修改计时单价
     * 
     * @param hourlyUnitPrice 计时单价
     * @return 结果
     */
    public int updateHourlyUnitPrice(HourlyUnitPrice hourlyUnitPrice);


    /**
     * 修改计时单价
     *
     * @param hourlyUnitPrice 计时单价
     * @return 结果
     */
    public int updateHourlyUnitPriceWithoutNullCheck(HourlyUnitPrice hourlyUnitPrice);


    /**
     * 删除计时单价
     * 
     * @param id 计时单价主键
     * @return 结果
     */
    public int deleteHourlyUnitPriceById(Long id);

    /**
     * 批量删除计时单价
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHourlyUnitPriceByIds(Long[] ids);
}

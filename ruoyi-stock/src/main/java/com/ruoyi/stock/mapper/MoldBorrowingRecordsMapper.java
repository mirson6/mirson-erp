package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.MoldBorrowingRecords;

/**
 * 工模借用记录Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-31
 */
public interface MoldBorrowingRecordsMapper 
{
    /**
     * 查询工模借用记录
     * 
     * @param id 工模借用记录主键
     * @return 工模借用记录
     */
    public MoldBorrowingRecords selectMoldBorrowingRecordsById(Long id);

    /**
     * 查询工模借用记录列表
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 工模借用记录集合
     */
    public List<MoldBorrowingRecords> selectMoldBorrowingRecordsList(MoldBorrowingRecords moldBorrowingRecords);

    /**
     * 新增工模借用记录
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    public int insertMoldBorrowingRecords(MoldBorrowingRecords moldBorrowingRecords);

    /**
     * 修改工模借用记录
     *
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    public int updateMoldBorrowingRecordsWithoutNullCheck(MoldBorrowingRecords moldBorrowingRecords);

    /**
     * 修改工模借用记录
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    public int updateMoldBorrowingRecords(MoldBorrowingRecords moldBorrowingRecords);

    /**
     * 删除工模借用记录
     * 
     * @param id 工模借用记录主键
     * @return 结果
     */
    public int deleteMoldBorrowingRecordsById(Long id);

    /**
     * 批量删除工模借用记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMoldBorrowingRecordsByIds(Long[] ids);
}

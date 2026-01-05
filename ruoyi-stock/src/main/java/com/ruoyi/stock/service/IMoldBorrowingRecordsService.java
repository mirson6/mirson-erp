package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.MoldBorrowingRecords;
import com.ruoyi.stock.domain.print.PrintMoldBorrowingRecords;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工模借用记录Service接口
 * 
 * @author ruoyi
 * @date 2023-12-31
 */
public interface IMoldBorrowingRecordsService 
{
    /**
     * 查询工模借用记录
     *
     * @param ids     工模借用记录主键
     * @param source
     * @return 工模借用记录
     */
    public PrintMoldBorrowingRecords selectMoldBorrowingRecordsById(Long[] ids, String source);

    /**
     * 查询工模借用记录
     *
     * @param id     工模借用记录主键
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

    String importData(String sheetName, MultipartFile file);

    /**
     * 新增工模借用记录
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    public int insertMoldBorrowingRecords(MoldBorrowingRecords moldBorrowingRecords);

    int updateFormStatus(MoldBorrowingRecords moldBorrowingRecords, String opt);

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
     * 批量删除工模借用记录
     * 
     * @param ids 需要删除的工模借用记录主键集合
     * @return 结果
     */
    public int deleteMoldBorrowingRecordsByIds(Long[] ids);

    int borrowOperation(Long[] ids, String opt, String username);

    /**
     * 删除工模借用记录信息
     * 
     * @param id 工模借用记录主键
     * @return 结果
     */
    public int deleteMoldBorrowingRecordsById(Long id);
}

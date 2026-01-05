package com.ruoyi.stock.service;

import java.util.List;
import com.ruoyi.stock.domain.SizeBook;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 尺码簿Service接口
 * 
 * @author ruoyi
 * @date 2023-12-26
 */
public interface ISizeBookService 
{
    /**
     * 查询尺码簿
     * 
     * @param id 尺码簿主键
     * @return 尺码簿
     */
    public SizeBook selectSizeBookById(Long id);

    /**
     * 查询尺码簿列表
     * 
     * @param sizeBook 尺码簿
     * @return 尺码簿集合
     */
    public List<SizeBook> selectSizeBookList(SizeBook sizeBook);

    @Transactional
    String importData(String sheetName, MultipartFile file);

    /**
     * 新增尺码簿
     * 
     * @param sizeBook 尺码簿
     * @return 结果
     */
    public int insertSizeBook(SizeBook sizeBook);

    /**
     * 修改尺码簿
     * 
     * @param sizeBook 尺码簿
     * @return 结果
     */
    public int updateSizeBook(SizeBook sizeBook,String opt);

    @Transactional
    int approveSizeBook(SizeBook sizeBook);

    /**
     * 批量删除尺码簿
     * 
     * @param ids 需要删除的尺码簿主键集合
     * @return 结果
     */
    public int deleteSizeBookByIds(Long[] ids);

    /**
     * 删除尺码簿信息
     * 
     * @param id 尺码簿主键
     * @return 结果
     */
    public int deleteSizeBookById(Long id);
}

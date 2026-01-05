package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.SizeBook;
import com.ruoyi.stock.domain.PackagingMaterial;
import com.ruoyi.stock.domain.SizeBookRoute;
import org.apache.ibatis.annotations.Param;
/**
 * 尺码簿Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-26
 */
public interface SizeBookMapper 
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
    public int updateSizeBook(SizeBook sizeBook);

    /**
     * 修改尺码簿
     *
     * @param sizeBook 尺码簿
     * @return 结果
     */
    public int updateSizeBookWithoutNullCheck(SizeBook sizeBook);

    // 在SizeBookMapper接口中增加
    int checkSequenceNumberExist(
            @Param("customerCode") String customerCode,
            @Param("productNo") String productNo,
            @Param("sequenceNumber") String sequenceNumber,
            @Param("excludeId") Long excludeId);


    /**
     * 删除尺码簿
     * 
     * @param id 尺码簿主键
     * @return 结果
     */
    public int deleteSizeBookById(Long id);

    /**
     * 批量删除尺码簿
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSizeBookByIds(Long[] ids);

    /**
     * 批量删除包装材料
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePackagingMaterialBySizeBookIds(Long[] ids);
    
    /**
     * 批量新增包装材料
     * 
     * @param packagingMaterialList 包装材料列表
     * @return 结果
     */
    public int batchPackagingMaterial(List<PackagingMaterial> packagingMaterialList);
    

    public int insertPackagingMaterial(PackagingMaterial packagingMaterial);


    /**
     * 通过尺码簿主键删除包装材料信息
     * 
     * @param id 尺码簿ID
     * @return 结果
     */
    public int deletePackagingMaterialBySizeBookId(Long id);


    /**
     * 根据尺码簿ID删除尺码簿路由信息
     * 
     * @param sizeBookId 尺码簿ID
     * @return 结果
     */
    int deleteSizeBookRouteBySizeBookId(Long sizeBookId);


    /**
     * 更新尺码簿的包装材料信息
     * @param materialCode
     * @param materialName
     * @param materialCategory
     * @param subMaterialCategory
     * @param basicUnit
     * @return
     */
    int updatePackagingMaterialFields(
            @Param("materialCode") String materialCode,
            @Param("materialName") String materialName,
            @Param("materialCategory") String materialCategory,
            @Param("subMaterialCategory") String subMaterialCategory,
            @Param("basicUnit") String basicUnit
    );


}

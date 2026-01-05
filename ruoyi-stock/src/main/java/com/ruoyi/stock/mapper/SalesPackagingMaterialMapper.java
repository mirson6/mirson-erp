package com.ruoyi.stock.mapper;

import java.math.BigDecimal;
import java.util.List;
import com.ruoyi.stock.domain.SalesPackagingMaterial;
import org.apache.ibatis.annotations.Param;

/**
 * 销售货号包装物料Mapper接口
 * 
 * @author ruoyi
 * @date 2024-01-22
 */
public interface SalesPackagingMaterialMapper 
{
    /**
     * 查询销售货号包装物料
     * 
     * @param id 销售货号包装物料主键
     * @return 销售货号包装物料
     */
    public SalesPackagingMaterial selectSalesPackagingMaterialById(Long id);

    /**
     * 查询销售货号包装物料列表
     * 
     * @param salesPackagingMaterial 销售货号包装物料
     * @return 销售货号包装物料集合
     */
    public List<SalesPackagingMaterial> selectSalesPackagingMaterialList(SalesPackagingMaterial salesPackagingMaterial);

    /**
     * 修改销售货号包装物料
     *
     * @param salesPackagingMaterial 销售货号包装物料
     * @return 结果
     */
    public int updateSalesPackagingMaterialWithoutNullCheck(SalesPackagingMaterial salesPackagingMaterial);

    /**
     * 新增销售货号包装物料
     * 
     * @param salesPackagingMaterial 销售货号包装物料
     * @return 结果
     */
    public int insertSalesPackagingMaterial(SalesPackagingMaterial salesPackagingMaterial);

    /**
     * 修改销售货号包装物料
     * 
     * @param salesPackagingMaterial 销售货号包装物料
     * @return 结果
     */
    public int updateSalesPackagingMaterial(SalesPackagingMaterial salesPackagingMaterial);

    /**
     * 删除销售货号包装物料
     * 
     * @param id 销售货号包装物料主键
     * @return 结果
     */
    public int deleteSalesPackagingMaterialById(Long id);

    /**
     * 根据销售货号及包装表ID删除销售货号包装物料
     *
     * @param salesPackagingId 销售货号及包装表ID
     * @return 结果
     */
    int deleteSalesPackagingMaterialBySalesPackagingId(Long salesPackagingId);

    /**
     * 批量删除销售货号包装物料
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSalesPackagingMaterialByIds(Long[] ids);

    /**
     * 批量新增销售货号关联物料信息
     *
     * @param list 销售货号关联物料信息列表
     * @return 结果
     */
    public int batchInsertSalesPackagingMaterial(List<SalesPackagingMaterial> list);

    /**
     * 更新销售货号的包装材料信息
     * @param name
     * @param boxColor
     * @param basicQuantity
     * @param materialCode
     * @return
     */
    int updatePackagingMaterialByBomMain(
            @Param("name") String name,
            @Param("boxColor") String boxColor,
            @Param("basicQuantity") BigDecimal basicQuantity,
            @Param("materialCode") String materialCode);

}

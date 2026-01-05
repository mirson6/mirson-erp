package com.ruoyi.stock.service;

import java.util.List;

import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.SalesPackagingProductRelation;
import com.ruoyi.stock.domain.SalesPackagingMaterial;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 销售货号及包装Service接口
 * 
 * @author ruoyi
 * @date 2023-12-28
 */
public interface ISalesAndPackagingService 
{
    @Transactional
    String importData(String sheetName, MultipartFile file);

    /**
     * 查询销售货号包装物料
     *
     * @param id 尺码簿主键
     * @return 包装物料
     */
    public List<SalesPackagingMaterial> selectPackagingMaterialListBySizeBookId(Long id);

    SalesAndPackaging selectSalesPackagingProductBySalesNumber(String salesNumber);

    /**
     * 查询销售货号及包装
     * 
     * @param id 销售货号及包装主键
     * @return 销售货号及包装
     */
    public SalesAndPackaging selectSalesAndPackagingById(Integer id);

    String getSalesNumberByCustomer(String customer);

    String getSalesNumberByProductNumber(String productNumber);

    /**
     * 查询销售货号及包装列表
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 销售货号及包装集合
     */
    public List<SalesAndPackaging> selectSalesAndPackagingList(SalesAndPackaging salesAndPackaging);

    /**
     * 新增销售货号及包装
     * 
     * @param salesAndPackaging 销售货号及包装
     * @return 结果
     */
    public int insertSalesAndPackaging(SalesAndPackaging salesAndPackaging);

    @Transactional
    int approveSalesAndPackaging(SalesAndPackaging salesAndPackaging, String opt);

    int updateFormStatus(SalesAndPackaging salesAndPackaging, String opt);

    @Transactional
    int generateSalesAndPackagingBom(Integer id);

    /**
     * 修改销售货号及包装
     *
     * @param salesAndPackaging 销售货号及包装
     * @param opt
     * @return 结果
     */
    public int updateSalesAndPackaging(SalesAndPackaging salesAndPackaging, String opt);

    /**
     * 根据销售货号查询SalesPackagingProductRelation
     * @param salesNumberList
     */
    public List<SalesAndPackaging> selectSalesPackagingProductRelationBySalesNumber(List<String> salesNumberList);

    /**
     * 批量删除销售货号及包装
     * 
     * @param ids 需要删除的销售货号及包装主键集合
     * @return 结果
     */
    public int deleteSalesAndPackagingByIds(Long[] ids);

    /**
     * 删除销售货号及包装信息
     * 
     * @param id 销售货号及包装主键
     * @return 结果
     */
    public int deleteSalesAndPackagingById(Long id);
}

package com.ruoyi.stock.mapper;

import java.util.List;
import com.ruoyi.stock.domain.QuotationDetails;

/**
 * 报价单明细查询Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-22
 */
public interface QuotationDetailsMapper
{
    /**
     * 查询报价单明细查询
     *
     * @param id 报价单明细查询主键
     * @return 报价单明细查询
     */
    public QuotationDetails selectQuotationDetailsById(Long id);

    /**
     * 查询报价单明细查询列表
     *
     * @param quotationDetails 报价单明细查询
     * @return 报价单明细查询集合
     */
    public List<QuotationDetails> selectQuotationDetailsList(QuotationDetails quotationDetails);

    /**
     * 新增报价单明细查询
     *
     * @param quotationDetails 报价单明细查询
     * @return 结果
     */
    public int insertQuotationDetails(QuotationDetails quotationDetails);

    /**
     * 修改报价单明细查询
     *
     * @param quotationDetails 报价单明细查询
     * @return 结果
     */
    public int updateQuotationDetails(QuotationDetails quotationDetails);


    /**
     * 修改报价单明细查询
     *
     * @param quotationDetails 报价单明细查询
     * @return 结果
     */
    public int updateQuotationDetailsWithoutNullCheck(QuotationDetails quotationDetails);


    /**
     * 删除报价单明细查询
     *
     * @param id 报价单明细查询主键
     * @return 结果
     */
    public int deleteQuotationDetailsById(Long id);

    /**
     * 批量删除报价单明细查询
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteQuotationDetailsByIds(Long[] ids);
}

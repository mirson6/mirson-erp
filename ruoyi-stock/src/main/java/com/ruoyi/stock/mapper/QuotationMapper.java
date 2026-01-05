package com.ruoyi.stock.mapper;

import com.ruoyi.stock.domain.Quotation;
import com.ruoyi.stock.domain.QuotationDetails;
import com.ruoyi.stock.domain.vo.QuotationDetailVO;

import java.util.List;

/**
 * 报价单Mapper接口
 * 
 * @author ruoyi
 * @date 2023-12-21
 */
public interface QuotationMapper 
{
    /**
     * 查询报价单
     * 
     * @param id 报价单主键
     * @return 报价单
     */
    public Quotation selectQuotationById(Long id);

    /**
     * 查询报价单列表
     * 
     * @param quotation 报价单
     * @return 报价单集合
     */
    public List<Quotation> selectQuotationList(Quotation quotation);

    /**
     * 查询报价单明细列表
     *
     * @param quotation 报价单
     * @return 报价单集合
     */
    public List<QuotationDetailVO> selectQuotationDetailList(Quotation quotation);

    /**
     * 新增报价单
     * 
     * @param quotation 报价单
     * @return 结果
     */
    public int insertQuotation(Quotation quotation);

    /**
     * 修改报价单
     *
     * @param quotation 报价单
     * @return 结果
     */
    public int updateQuotationWithoutNullCheck(Quotation quotation);


    /**
     * 修改报价单
     * 
     * @param quotation 报价单
     * @return 结果
     */
    public int updateQuotation(Quotation quotation);

    /**
     * 删除报价单
     * 
     * @param id 报价单主键
     * @return 结果
     */
    public int deleteQuotationById(Long id);

    /**
     * 批量删除报价单
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteQuotationByIds(Long[] ids);

    /**
     * 批量删除报价单明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteQuotationDetailsByQuotationIds(Long[] ids);
    
    /**
     * 批量新增报价单明细
     * 
     * @param quotationDetailsList 报价单明细列表
     * @return 结果
     */
    public int batchQuotationDetails(List<QuotationDetails> quotationDetailsList);
    

    /**
     * 通过报价单主键删除报价单明细信息
     * 
     * @param id 报价单ID
     * @return 结果
     */
    public int deleteQuotationDetailsByQuotationId(Long id);
}

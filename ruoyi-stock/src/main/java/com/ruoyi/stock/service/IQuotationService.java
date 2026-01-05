package com.ruoyi.stock.service;

import com.ruoyi.stock.domain.Quotation;
import com.ruoyi.stock.domain.vo.QuotationDetailVO;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 报价单Service接口
 * 
 * @author ruoyi
 * @date 2023-12-21
 */
public interface IQuotationService 
{

    /**
     * 查询报价单
     *
     * @param id 报价单主键
     * @return 报价单
     */
    public Quotation selectQuotationById(Long id);

    /**
     * 查询报价单明细列表
     *
     * @param quotation 报价单
     * @return 报价单
     */
    public List<QuotationDetailVO> selectQuotationDetailList(Quotation quotation);

    /**
     * 查询报价单列表
     *
     * @param quotation 报价单
     * @return 报价单集合
     */
    public List<Quotation> selectQuotationList(Quotation quotation);

    Workbook generateExportWorkbook(Quotation quotation);

    /**
     * 新增报价单
     *
     * @param quotation 报价单
     * @return 结果
     */
    public int insertQuotation(Quotation quotation);

    @Transactional
    int insertQuotationMobile(Quotation quotation);

    /**
     * 修改报价单
     *
     * @param quotation 报价单
     * @return 结果
     */
    public int updateQuotation(Quotation quotation);

    /**
     * 修改报价单
     *
     * @param quotation 报价单
     * @return 结果
     */
    public int updateQuotationWithoutNullCheck(Quotation quotation);

    /**
     * 批量删除报价单
     *
     * @param ids 需要删除的报价单主键集合
     * @return 结果
     */
    public int deleteQuotationByIds(Long[] ids);

    /**
     * 删除报价单信息
     *
     * @param id 报价单主键
     * @return 结果
     */
    public int deleteQuotationById(Long id);

    @Transactional
    int updateQuotationMobile(Quotation quotation);
}

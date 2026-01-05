package com.ruoyi.stock.service.impl;

import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.stock.domain.SalesDetail;
import com.ruoyi.stock.domain.SalesMain;
import com.ruoyi.stock.service.IAssistService;
import com.ruoyi.stock.service.ISalesMainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.stock.domain.VariationSalesDetail;
import com.ruoyi.stock.mapper.VariationSalesMainMapper;
import com.ruoyi.stock.domain.VariationSalesMain;
import com.ruoyi.stock.service.IVariationSalesMainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 销售合同修改Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-02-14
 */
@Service
public class VariationSalesMainServiceImpl implements IVariationSalesMainService 
{
    private static final Logger log = LoggerFactory.getLogger(VariationSalesMainServiceImpl.class);

    @Autowired
    private VariationSalesMainMapper variationSalesMainMapper;

    @Autowired
    private ISalesMainService salesMainService;

    @Autowired
    private IAssistService assistService;

    /**
     * 查询销售合同修改
     * 
     * @param id 销售合同修改主键
     * @return 销售合同修改
     */
    @Override
    public VariationSalesMain selectVariationSalesMainById(Long id)
    {
        return variationSalesMainMapper.selectVariationSalesMainById(id);
    }

    /**
     * 查询销售合同修改列表
     * 
     * @param variationSalesMain 销售合同修改
     * @return 销售合同修改
     */
    @Override
    public List<VariationSalesMain> selectVariationSalesMainList(VariationSalesMain variationSalesMain)
    {
        return variationSalesMainMapper.selectVariationSalesMainList(variationSalesMain);
    }

    /**
     * 新增销售合同修改
     * 
     * @param variationSalesMain 销售合同修改
     * @return 结果
     */
    @Transactional
    @Override
    public int insertVariationSalesMain(VariationSalesMain variationSalesMain)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(variationSalesMain.getFormStatus()) && StringUtils.isEmpty(variationSalesMain.getVariationContractNumber())) {
            variationSalesMain.setVariationContractNumber(getVariationContractNumber(variationSalesMain));
        }
        int rows = variationSalesMainMapper.insertVariationSalesMain(variationSalesMain);
        insertVariationSalesDetail(variationSalesMain);
        return rows;
    }

    private String getVariationContractNumber(VariationSalesMain variationSalesMain) {
        VariationSalesMain salesMain = variationSalesMainMapper.selectVariationSalesBySalesMainId(variationSalesMain.getSalesMainId());
        if(null != salesMain && !StringUtils.isEmpty(salesMain.getVariationContractNumber())) {
            String variationContractNumber = salesMain.getVariationContractNumber();
            if(variationContractNumber.contains("-")) {
                int seq = Integer.valueOf(variationContractNumber.split("\\-")[1]) + 1;
                return variationSalesMain.getContractNumber() + "-" + seq;
            };
        }
        return variationSalesMain.getContractNumber() + "-1";
    }

    /**
     * null转成空字符串
     * @param str
     * @return
     */
    private String null2Empty(String str){
        return str == null ? "" : str;
    }
    /**
     * 修改销售合同修改
     * 
     * @param variationSalesMain 销售合同修改
     * @return 结果
     */
    @Transactional
    @Override
    public int updateVariationSalesMain(VariationSalesMain variationSalesMain)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(variationSalesMain.getFormStatus()) && StringUtils.isEmpty(variationSalesMain.getVariationContractNumber())) {
            variationSalesMain.setVariationContractNumber(getVariationContractNumber(variationSalesMain));
        }

        if(Constants.BILL_STATUS_APPROVED.equalsIgnoreCase(variationSalesMain.getFormStatus())) {
            // 审批通过返写销售合同
            SalesMain salesMain = salesMainService.selectSalesMainById(variationSalesMain.getSalesMainId());
            if(null != salesMain) {
                // 变更合同号
                salesMain.setContractNumber(variationSalesMain.getVariationContractNumber());
                if(salesMain.getSalesDetailList() != null && salesMain.getSalesDetailList().size() > 0 ) {
                    for (SalesDetail salesDetail : salesMain.getSalesDetailList()) {
                        for (VariationSalesDetail variationSalesDetail : variationSalesMain.getVariationSalesDetailList()) {
                            if (null2Empty(salesDetail.getSalesItemNumber()).equals(null2Empty(variationSalesDetail.getSalesItemNumber()))
                            && null2Empty(salesDetail.getProductItemNumber()).equals(null2Empty(variationSalesDetail.getProductItemNumber()))
                            && null2Empty(salesDetail.getFactory()).equals(null2Empty(variationSalesDetail.getFactory()))) {
                                // 将变更后的属性值赋值给原来的属性值
                                salesDetail.setAmount(variationSalesDetail.getVariationAmount());
                                salesDetail.setCartonNumber(variationSalesDetail.getVariationCartonNumber());
                                salesDetail.setCartonRange(variationSalesDetail.getVariationCartonRange());
                                salesDetail.setPackingRate(variationSalesDetail.getVariationPackingRate());
                                salesDetail.setPressNumber(variationSalesDetail.getVariationPressNumber());
                                salesDetail.setQuantity(variationSalesDetail.getVariationQuantity());
                                salesDetail.setTotalVolumeCubicFeet(variationSalesDetail.getVariationTotalVolumeCubicFeet());
                                salesDetail.setUnitPrice(variationSalesDetail.getVariationUnitPrice());
                                salesDetail.setVolumeCubicFeet(variationSalesDetail.getVariationVolumeCubicFeet());
                            }
                        }
                    }
                }
                // 更新销售合同
                salesMainService.updateSalesMain(salesMain);
            }
        }

        variationSalesMainMapper.deleteVariationSalesDetailByVariationSalesMainId(variationSalesMain.getId());
        insertVariationSalesDetail(variationSalesMain);
        return variationSalesMainMapper.updateVariationSalesMain(variationSalesMain);
    }

    /**
     * 修改销售合同修改
     *
     * @param variationSalesMain 销售合同修改
     * @return 结果
     */
    @Transactional
    @Override
    public int updateVariationSalesMainWithoutNullCheck(VariationSalesMain variationSalesMain)
    {
        if (Constants.BILL_STATUS_SUBMIT.equals(variationSalesMain.getFormStatus()) && StringUtils.isEmpty(variationSalesMain.getVariationContractNumber())) {
            variationSalesMain.setVariationContractNumber(getVariationContractNumber(variationSalesMain));
        }
        // 更新变更后销售明细
        variationSalesMainMapper.deleteVariationSalesDetailByVariationSalesMainId(variationSalesMain.getId());
        insertVariationSalesDetail(variationSalesMain);
        return variationSalesMainMapper.updateVariationSalesMainWithoutNullCheck(variationSalesMain);
    }


    /**
     * 批量删除销售合同修改
     * 
     * @param ids 需要删除的销售合同修改主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteVariationSalesMainByIds(Long[] ids)
    {
        variationSalesMainMapper.deleteVariationSalesDetailByVariationSalesMainIds(ids);
        return variationSalesMainMapper.deleteVariationSalesMainByIds(ids);
    }

    /**
     * 删除销售合同修改信息
     * 
     * @param id 销售合同修改主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteVariationSalesMainById(Long id)
    {
        variationSalesMainMapper.deleteVariationSalesDetailByVariationSalesMainId(id);
        return variationSalesMainMapper.deleteVariationSalesMainById(id);
    }

    /**
     * 新增变更后销售明细信息
     * 
     * @param variationSalesMain 销售合同修改对象
     */
    public void insertVariationSalesDetail(VariationSalesMain variationSalesMain)
    {
        List<VariationSalesDetail> variationSalesDetailList = variationSalesMain.getVariationSalesDetailList();
        Long id = variationSalesMain.getId();
        if (StringUtils.isNotNull(variationSalesDetailList))
        {
            List<VariationSalesDetail> list = new ArrayList<VariationSalesDetail>();
            for (VariationSalesDetail variationSalesDetail : variationSalesDetailList)
            {
                variationSalesDetail.setContractNumber(variationSalesMain.getContractNumber());
                variationSalesDetail.setCreationTime(variationSalesMain.getCreationTime());
                variationSalesDetail.setCreator(variationSalesMain.getCreator());
                variationSalesDetail.setModifier(variationSalesMain.getUpdateBy());
                variationSalesDetail.setModificationTime(variationSalesMain.getUpdateTime());
                variationSalesDetail.setVariationSalesMainId(id);
                list.add(variationSalesDetail);
            }
            if (list.size() > 0)
            {
                variationSalesMainMapper.batchVariationSalesDetail(list);
            }
        }
    }
}

package com.ruoyi.stock.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.CommonUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.stock.domain.print.PrintMoldBorrowingRecords;
import org.apache.tomcat.util.bcel.Const;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.MoldBorrowingRecordsMapper;
import com.ruoyi.stock.domain.MoldBorrowingRecords;
import com.ruoyi.stock.service.IMoldBorrowingRecordsService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * 工模借用记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-12-31
 */
@Service
public class MoldBorrowingRecordsServiceImpl implements IMoldBorrowingRecordsService
{

    private static final Logger log = LoggerFactory.getLogger(MoldBorrowingRecordsServiceImpl.class);

    @Autowired
    private MoldBorrowingRecordsMapper moldBorrowingRecordsMapper;

    /**
     * 查询工模借用记录
     *
     * @param ids     工模借用记录主键
     * @param source
     * @return 工模借用记录
     */
    @Override
    public PrintMoldBorrowingRecords selectMoldBorrowingRecordsById(Long[] ids, String source)
    {
        PrintMoldBorrowingRecords printMoldBorrowingRecords = new PrintMoldBorrowingRecords();
        List<MoldBorrowingRecords> moldBorrowingRecordsList = new ArrayList<>();
        BigDecimal totalQuantity = BigDecimal.ZERO;
        for(Long id : ids) {
            MoldBorrowingRecords borrowingRecords = moldBorrowingRecordsMapper.selectMoldBorrowingRecordsById(id);
            totalQuantity = totalQuantity.add(DecimalUtil.long2Decimal(borrowingRecords.getBorrowingQuantity()));
            moldBorrowingRecordsList.add(borrowingRecords);
        }
        printMoldBorrowingRecords.setMoldBorrowingRecordsList(moldBorrowingRecordsList);
        printMoldBorrowingRecords.setAssetFactory(moldBorrowingRecordsList.get(0).getAssetFactory());
        printMoldBorrowingRecords.setBorrowingDestination(moldBorrowingRecordsList.get(0).getBorrowingDestination());
        printMoldBorrowingRecords.setTotalQuantity(totalQuantity);

        return printMoldBorrowingRecords;
    }


    /**
     * 查询工模借用记录
     *
     * @param id     工模借用记录主键
     * @return 工模借用记录
     */
    @Override
    public MoldBorrowingRecords selectMoldBorrowingRecordsById(Long id)
    {
        MoldBorrowingRecords borrowingRecords = moldBorrowingRecordsMapper.selectMoldBorrowingRecordsById(id);
        return borrowingRecords;
    }


    /**
     * 查询工模借用记录列表
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 工模借用记录
     */
    @Override
    public List<MoldBorrowingRecords> selectMoldBorrowingRecordsList(MoldBorrowingRecords moldBorrowingRecords)
    {
        return moldBorrowingRecordsMapper.selectMoldBorrowingRecordsList(moldBorrowingRecords);
    }

    /**
     * 数据导入
     * @param sheetName
     * @param file
     * @return
     */
    @Transactional
    @Override
    public String importData(String sheetName, MultipartFile file) {
        int rows = 0;
        try {
            Date curDate = new Date();
            String userName = "system";
            ExcelUtil<MoldBorrowingRecords> util = new ExcelUtil<MoldBorrowingRecords>(MoldBorrowingRecords.class);
            List<MoldBorrowingRecords> moldBorrowingRecordsList = util.importExcel(sheetName, file.getInputStream(), 0);
            if(null != moldBorrowingRecordsList && moldBorrowingRecordsList.size() > 0) {
                for(MoldBorrowingRecords moldBorrowingRecords : moldBorrowingRecordsList) {
                    moldBorrowingRecords.setAssetFactory(CommonUtils.convertFactory(moldBorrowingRecords.getAssetFactory()));
                    moldBorrowingRecords.setBorrowingDestination(CommonUtils.convertFactory(moldBorrowingRecords.getBorrowingDestination()));
                    if("借模中".equals(moldBorrowingRecords.getUsageStatus())){
                        moldBorrowingRecords.setUsageStatus("是");
                    }else {
                        moldBorrowingRecords.setUsageStatus("否");
                    }
                    moldBorrowingRecords.setDocumentStatus(Constants.BILL_STATUS_APPROVED);
                    moldBorrowingRecords.setApprover(userName);
                    moldBorrowingRecords.setApprovalDate(curDate);
                    moldBorrowingRecords.setCreator(userName);
                    moldBorrowingRecords.setCreationDate(curDate);
                    moldBorrowingRecords.setModifier(userName);
                    moldBorrowingRecords.setModificationDate(curDate);
                    moldBorrowingRecordsMapper.insertMoldBorrowingRecords(moldBorrowingRecords);
                    rows++;
                }
            }
        }catch (ServiceException e) {
            throw e;
        }catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("出现异常:" + e.getMessage());
        }
        return "共导入:" + rows + "数据";
    }

    /**
     * 新增工模借用记录
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    @Override
    public int insertMoldBorrowingRecords(MoldBorrowingRecords moldBorrowingRecords)
    {
        return moldBorrowingRecordsMapper.insertMoldBorrowingRecords(moldBorrowingRecords);
    }

    /**
     * 更新表单状态
     * @param  moldBorrowingRecords 工模借用记录
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(MoldBorrowingRecords moldBorrowingRecords, String opt){
        MoldBorrowingRecords updateMoldBorrowingRecords = new MoldBorrowingRecords();
        updateMoldBorrowingRecords.setId(moldBorrowingRecords.getId());
        updateMoldBorrowingRecords.setDocumentStatus(moldBorrowingRecords.getDocumentStatus());
        return moldBorrowingRecordsMapper.updateMoldBorrowingRecords(moldBorrowingRecords);
    }

    /**
     * 修改工模借用记录
     *
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    @Override
    public int updateMoldBorrowingRecordsWithoutNullCheck(MoldBorrowingRecords moldBorrowingRecords)
    {
        return moldBorrowingRecordsMapper.updateMoldBorrowingRecordsWithoutNullCheck(moldBorrowingRecords);
    }

    /**
     * 修改工模借用记录
     * 
     * @param moldBorrowingRecords 工模借用记录
     * @return 结果
     */
    @Override
    public int updateMoldBorrowingRecords(MoldBorrowingRecords moldBorrowingRecords)
    {
        return moldBorrowingRecordsMapper.updateMoldBorrowingRecords(moldBorrowingRecords);
    }

    /**
     * 批量删除工模借用记录
     * 
     * @param ids 需要删除的工模借用记录主键
     * @return 结果
     */
    @Override
    public int deleteMoldBorrowingRecordsByIds(Long[] ids)
    {
        return moldBorrowingRecordsMapper.deleteMoldBorrowingRecordsByIds(ids);
    }

    /**
     * 借还操作
     * @param ids
     * @param opt
     * @param username
     * @return
     */
    @Override
    @Transactional
    public int borrowOperation(Long[] ids, String opt, String username)
    {
        int rows = 0;
        Date curDate = new Date();
        for(Long id : ids) {
            MoldBorrowingRecords moldBorrowingRecords = moldBorrowingRecordsMapper.selectMoldBorrowingRecordsById(id);
            if(null == moldBorrowingRecords) {
                throw new ServiceException("未找到记录, id: " + id);
            }
            if("recv".equals(opt)) {
                moldBorrowingRecords.setBorrowingReceiptDate(curDate);
                moldBorrowingRecords.setBorrowingReceiver(username);
                moldBorrowingRecords.setBorrowingStatus(Constants.BORROW_STATUS_RECV);
            }else if("return".equals(opt)){
                moldBorrowingRecords.setReturnPerson(username);
                moldBorrowingRecords.setReturnDate(curDate);
                moldBorrowingRecords.setBorrowingStatus(Constants.BORROW_STATUS_RETURN);
            }else if("confirm".equals(opt)){
                moldBorrowingRecords.setReturnReceiptDate(curDate);
                moldBorrowingRecords.setReturnReceiver(username);
                moldBorrowingRecords.setBorrowingStatus(Constants.BORROW_STATUS_CONFIRM);
            }
            moldBorrowingRecords.setModificationDate(curDate);
            moldBorrowingRecords.setModifier(username);
            moldBorrowingRecordsMapper.updateMoldBorrowingRecords(moldBorrowingRecords);
            rows ++ ;
        }
        return rows;
    }


    /**
     * 删除工模借用记录信息
     * 
     * @param id 工模借用记录主键
     * @return 结果
     */
    @Override
    public int deleteMoldBorrowingRecordsById(Long id)
    {
        return moldBorrowingRecordsMapper.deleteMoldBorrowingRecordsById(id);
    }
}

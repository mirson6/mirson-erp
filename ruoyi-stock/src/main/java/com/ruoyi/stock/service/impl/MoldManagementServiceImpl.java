package com.ruoyi.stock.service.impl;

import java.util.Date;
import java.util.List;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.CommonUtils;
import com.ruoyi.common.utils.DecimalUtil;
import com.ruoyi.stock.domain.BomOperationRoute;
import com.ruoyi.stock.domain.MoldBorrowingRecords;
import com.ruoyi.stock.mapper.BomOperationRouteMapper;
import com.ruoyi.stock.mapper.MoldBorrowingRecordsMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.stock.mapper.MoldManagementMapper;
import com.ruoyi.stock.domain.MoldManagement;
import com.ruoyi.stock.service.IMoldManagementService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 工模管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2024-01-06
 */
@Service
public class MoldManagementServiceImpl implements IMoldManagementService 
{
    @Autowired
    private MoldManagementMapper moldManagementMapper;

    @Autowired
    private BomOperationRouteMapper bomOperationRouteMapper;

    @Autowired
    private MoldBorrowingRecordsMapper moldBorrowingRecordsMapper;

    /**
     * 查询工模管理
     * 
     * @param id 工模管理主键
     * @return 工模管理
     */
    @Override
    public MoldManagement selectMoldManagementById(Long id)
    {
        MoldManagement moldManagement = moldManagementMapper.selectMoldManagementById(id);
        if(null != moldManagement) {
            MoldBorrowingRecords query = new MoldBorrowingRecords();
            query.setMoldCode(moldManagement.getMoldCode());
            List<MoldBorrowingRecords>  moldBorrowingRecordsList = moldBorrowingRecordsMapper.selectMoldBorrowingRecordsList(query);
            if(null != moldBorrowingRecordsList && moldBorrowingRecordsList.size() > 0) {
                moldManagement.setMoldCurrentFactory(moldBorrowingRecordsList.get(0).getBorrowingDestination());
            }
        }
        return moldManagement;
    }

    /**
     * 查询工模管理列表
     * 
     * @param moldManagement 工模管理
     * @return 工模管理
     */
    @Override
    public List<MoldManagement> selectMoldManagementList(MoldManagement moldManagement)
    {
        return moldManagementMapper.selectMoldManagementList(moldManagement);
    }


    /**
     * 更新表单状态
     * @param  moldManagement 工模管理
     * @param opt
     * @return
     */
    @Override
    public int updateFormStatus(MoldManagement moldManagement, String opt){
        MoldManagement updateMoldManagement = new MoldManagement();
        updateMoldManagement.setId(moldManagement.getId());
        updateMoldManagement.setDocumentStatus(moldManagement.getDocumentStatus());
        return moldManagementMapper.updateMoldManagement(moldManagement);
    }

    /**
     * 新增工模管理
     * 
     * @param moldManagement 工模管理
     * @return 结果
     */
    @Override
    public int insertMoldManagement(MoldManagement moldManagement)
    {
        return moldManagementMapper.insertMoldManagement(moldManagement);
    }

    /**
     * 导入工模资料
     *
     * @param moldManagementList
     * @param updateSupport
     * @return
     */
    @Override
    @Transactional
    public String importMoldManagement(List<MoldManagement> moldManagementList, boolean updateSupport)
    {
        int rows = 0;
        Date curDate = new Date();
        String userName = "system";
        for(MoldManagement moldManagement : moldManagementList) {
            MoldManagement moldManagementDB = moldManagementMapper.selectMoldManagementByMoldCode(moldManagement.getMoldCode());

            moldManagement.setFactoryOfMold(CommonUtils.convertFactory(moldManagement.getFactoryOfMold()));
            moldManagement.setMoldCurrentFactory(CommonUtils.convertFactory(moldManagement.getMoldCurrentFactory()));
            if("在用".equals(moldManagement.getUsageStatus())) {
                moldManagement.setUsageStatus("是");
            }else {
                moldManagement.setUsageStatus("否");
            }
            moldManagement.setCreator(userName);
            moldManagement.setCreationDate(curDate);
            moldManagement.setModifier(userName);
            moldManagement.setModificationDate(curDate);
            moldManagement.setApprover(userName);
            moldManagement.setApprovalDate(curDate);
            moldManagement.setDocumentStatus(Constants.BILL_STATUS_APPROVED);

            if(null != moldManagementDB) {
                BeanUtils.copyProperties(moldManagement, moldManagementDB, "id");
                moldManagementMapper.updateMoldManagement(moldManagementDB);
            }else {
                moldManagementMapper.insertMoldManagement(moldManagement);
            }

            rows ++;
        }
        return "共导入: " + rows + "条记录.";
    }

    /**
     * 修改工模管理
     * 
     * @param moldManagement 工模管理
     * @return 结果
     */
    @Override
    @Transactional
    public int updateMoldManagement(MoldManagement moldManagement)
    {
        if(Constants.BILL_STATUS_SUBMIT.equals(moldManagement.getDocumentStatus())) {
            BomOperationRoute queryRoute = new BomOperationRoute();
            queryRoute.setMoldCode(moldManagement.getMoldCode());
            List<BomOperationRoute>  bomOperationRouteList = bomOperationRouteMapper.selectBomOperationRouteList(queryRoute);
            if(null != bomOperationRouteList && bomOperationRouteList.size() > 0) {
                for(BomOperationRoute route : bomOperationRouteList) {
                    route.setMoldName(moldManagement.getMoldName());
                    route.setOldToolingNumber(moldManagement.getOldMoldCode());
                    route.setShapingMoldHoleCount(DecimalUtil.decimal2Long(moldManagement.getMoldOutCount()));
                    route.setPunchingMoldHoleCount(DecimalUtil.decimal2Long(moldManagement.getMoldOutCount()));
                    route.setBlowoutPerOutputCount(moldManagement.getMoldOutCount());
                    route.setBonePerOutputCount(moldManagement.getMoldHoldCount());
                    route.setWaterOutCount(DecimalUtil.decimal2Long(moldManagement.getMoldHoldCount()));
                    bomOperationRouteMapper.updateBomOperationRoute(route);
                }
            }
        }
        return moldManagementMapper.updateMoldManagement(moldManagement);
    }

    /**
     * 修改工模管理
     *
     * @param moldManagement 工模管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateMoldManagementWithoutNullCheck(MoldManagement moldManagement)
    {
        if(Constants.BILL_STATUS_SUBMIT.equals(moldManagement.getDocumentStatus())) {
            BomOperationRoute queryRoute = new BomOperationRoute();
            queryRoute.setMoldCode(moldManagement.getMoldCode());
            List<BomOperationRoute>  bomOperationRouteList = bomOperationRouteMapper.selectBomOperationRouteList(queryRoute);
            if(null != bomOperationRouteList && bomOperationRouteList.size() > 0) {
                for(BomOperationRoute route : bomOperationRouteList) {
                    route.setMoldName(moldManagement.getMoldName());
                    route.setOldToolingNumber(moldManagement.getOldMoldCode());
                    route.setShapingMoldHoleCount(DecimalUtil.decimal2Long(moldManagement.getMoldOutCount()));
                    bomOperationRouteMapper.updateBomOperationRoute(route);
                }
            }
        }

        return moldManagementMapper.updateMoldManagementWithoutNullCheck(moldManagement);
    }


    /**
     * 批量删除工模管理
     * 
     * @param ids 需要删除的工模管理主键
     * @return 结果
     */
    @Override
    public int deleteMoldManagementByIds(Long[] ids)
    {
        return moldManagementMapper.deleteMoldManagementByIds(ids);
    }

    /**
     * 删除工模管理信息
     * 
     * @param id 工模管理主键
     * @return 结果
     */
    @Override
    public int deleteMoldManagementById(Long id)
    {
        return moldManagementMapper.deleteMoldManagementById(id);
    }
}

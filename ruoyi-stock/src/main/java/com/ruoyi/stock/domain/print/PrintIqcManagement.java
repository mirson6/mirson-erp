package com.ruoyi.stock.domain.print;

import com.ruoyi.stock.domain.IqcManagementDetails;
import lombok.Data;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2024-11-17
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class PrintIqcManagement {

    /**
     * 制单日期
     */
    private String billDate;

    /** IQC管理明细信息 */
    private List<IqcManagementDetails> iqcManagementDetailsList;
}

package com.ruoyi.stock.service;

import com.ruoyi.stock.domain.SalesAndPackaging;
import com.ruoyi.stock.domain.SizeBook;

/**
 * <p>Description: </p>
 * @date 2024/4/28
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
public interface IAssistService {
    String getAndUpdateSalesAndPackageNo(SalesAndPackaging salesAndPackaging);

    String getAndUpdateWarehouseInBoundOrderNo();

    String getAndUpdateAssetWarehouseInBoundOrderNo();

    String getAndUpdateSampleNo();

    String getAndUpdateOutsourcingOrderNo(String factory);

    String getAndUpdateProductionTaskTransferNo();

    String getAndUpdateWarehouseOutBoundOrderNo();

    String getAndUpdateAssetWarehouseOutBoundOrderNo();

    String getAndUpdateIqcNo();

    String getAndUpdatePaymentNo();

    String getAndUpdateAssetPaymentNo();

    String getAndUpdatePurchaseTaskNo();

    String getAndUpdatePurchaseNo();

    String getAndUpdateAssetPurchaseNo();

    String getAndUpdateWarehouseTransferNo();

    String getAndUpdateReceiptNumber();

    String getAndUpdateSizeBookSeq(SizeBook sizeBook);
}

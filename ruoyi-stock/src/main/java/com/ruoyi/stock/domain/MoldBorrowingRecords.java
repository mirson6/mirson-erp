package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 工模借用记录对象 mold_borrowing_records
 * 
 * @author ruoyi
 * @date 2023-12-31
 */
public class MoldBorrowingRecords extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 工模ID */
    @Excel(name = "工模主键")
    private Long moldId;

    /** 工模编号 */
    @Excel(name = "工模编号")
    private String moldCode;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String moldName;

    /** 旧工模编码 */
    @Excel(name = "旧工模编码")
    private String oldMoldCode;

    /** 工作中心 */
    @Excel(name = "工作中心")
    private String workCenter;

    /** 出借状态 */
    @Excel(name = "出借状态")
    private String borrowingStatus;

    /** 资产所属分厂 */
    @Excel(name = "资产所属分厂")
    private String assetFactory;

    /** 出借目的地 */
    @Excel(name = "出借目的地")
    private String borrowingDestination;

    /** 借用数量 */
    @Excel(name = "借用数量")
    private Long borrowingQuantity;

    /** 出借人 */
    @Excel(name = "出借人")
    private String lender;

    /** 出借收货人 */
    @Excel(name = "出借收货人")
    private String borrowingReceiver;

    /** 还模收货人 */
    @Excel(name = "还模收货人")
    private String returnReceiver;

    /** 还模人 */
    @Excel(name = "还模人")
    private String returnPerson;

    /** 还模日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "还模日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date returnDate;

    /** 单据日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "借模日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date documentDate;

    /** 出借单号 */
    @Excel(name = "出借单号")
    private String borrowingNumber;

    /** 出借收货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出借收货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date borrowingReceiptDate;

    /** 归还收货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "归还收货日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date returnReceiptDate;

    /** 目的地货架 */
    @Excel(name = "目的地货架")
    private String destinationShelf;

    /** 模具类型 */
    @Excel(name = "模具类型")
    private String moldType;

    /** 使用状态 */
    @Excel(name = "使用状态")
    private String usageStatus;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    /** 表单状态 */
    @Excel(name = "表单状态")
    private String documentStatus;

    /** 审核人 */
    @Excel(name = "审核人")
    private String approver;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /** 创建人 */
    @Excel(name = "创建人")
    private String creator;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationDate;

    /** 修改人 */
    @Excel(name = "修改人")
    private String modifier;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationDate;

    /** 装车日期(打印日期) */
    private String carDate;

    /** 装车人(打印日期) */
    private String carPerson;

    /** 收模确认(打印日期) */
    private String recvConfirm;


    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMoldId(Long moldId) 
    {
        this.moldId = moldId;
    }

    public Long getMoldId() 
    {
        return moldId;
    }
    public void setMoldCode(String moldCode) 
    {
        this.moldCode = moldCode;
    }

    public String getMoldCode() 
    {
        return moldCode;
    }
    public void setMoldName(String moldName) 
    {
        this.moldName = moldName;
    }

    public String getMoldName() 
    {
        return moldName;
    }
    public void setOldMoldCode(String oldMoldCode) 
    {
        this.oldMoldCode = oldMoldCode;
    }

    public String getOldMoldCode() 
    {
        return oldMoldCode;
    }
    public void setWorkCenter(String workCenter) 
    {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() 
    {
        return workCenter;
    }
    public void setBorrowingStatus(String borrowingStatus) 
    {
        this.borrowingStatus = borrowingStatus;
    }

    public String getBorrowingStatus() 
    {
        return borrowingStatus;
    }
    public void setAssetFactory(String assetFactory) 
    {
        this.assetFactory = assetFactory;
    }

    public String getAssetFactory() 
    {
        return assetFactory;
    }
    public void setBorrowingDestination(String borrowingDestination) 
    {
        this.borrowingDestination = borrowingDestination;
    }

    public String getReturnReceiver() {
        return returnReceiver;
    }

    public void setReturnReceiver(String returnReceiver) {
        this.returnReceiver = returnReceiver;
    }

    public String getReturnPerson() {
        return returnPerson;
    }

    public void setReturnPerson(String returnPerson) {
        this.returnPerson = returnPerson;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }

    public String getBorrowingDestination()
    {
        return borrowingDestination;
    }
    public void setBorrowingQuantity(Long borrowingQuantity) 
    {
        this.borrowingQuantity = borrowingQuantity;
    }

    public Long getBorrowingQuantity() 
    {
        return borrowingQuantity;
    }
    public void setLender(String lender) 
    {
        this.lender = lender;
    }

    public String getLender() 
    {
        return lender;
    }
    public void setBorrowingReceiver(String borrowingReceiver) 
    {
        this.borrowingReceiver = borrowingReceiver;
    }

    public String getBorrowingReceiver() 
    {
        return borrowingReceiver;
    }
    public void setDocumentDate(Date documentDate) 
    {
        this.documentDate = documentDate;
    }

    public Date getDocumentDate() 
    {
        return documentDate;
    }
    public void setBorrowingNumber(String borrowingNumber) 
    {
        this.borrowingNumber = borrowingNumber;
    }

    public String getBorrowingNumber() 
    {
        return borrowingNumber;
    }
    public void setBorrowingReceiptDate(Date borrowingReceiptDate) 
    {
        this.borrowingReceiptDate = borrowingReceiptDate;
    }

    public Date getBorrowingReceiptDate() 
    {
        return borrowingReceiptDate;
    }
    public void setReturnReceiptDate(Date returnReceiptDate) 
    {
        this.returnReceiptDate = returnReceiptDate;
    }

    public Date getReturnReceiptDate() 
    {
        return returnReceiptDate;
    }
    public void setDestinationShelf(String destinationShelf) 
    {
        this.destinationShelf = destinationShelf;
    }

    public String getDestinationShelf() 
    {
        return destinationShelf;
    }
    public void setMoldType(String moldType) 
    {
        this.moldType = moldType;
    }

    public String getMoldType() 
    {
        return moldType;
    }
    public void setUsageStatus(String usageStatus) 
    {
        this.usageStatus = usageStatus;
    }

    public String getUsageStatus() 
    {
        return usageStatus;
    }
    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }
    public void setDocumentStatus(String documentStatus) 
    {
        this.documentStatus = documentStatus;
    }

    public String getDocumentStatus() 
    {
        return documentStatus;
    }
    public void setApprover(String approver) 
    {
        this.approver = approver;
    }

    public String getApprover() 
    {
        return approver;
    }
    public void setCreator(String creator) 
    {
        this.creator = creator;
    }

    public String getCreator() 
    {
        return creator;
    }
    public void setCreationDate(Date creationDate) 
    {
        this.creationDate = creationDate;
    }

    public Date getCreationDate() 
    {
        return creationDate;
    }
    public void setModifier(String modifier) 
    {
        this.modifier = modifier;
    }

    public String getModifier() 
    {
        return modifier;
    }
    public void setModificationDate(Date modificationDate) 
    {
        this.modificationDate = modificationDate;
    }

    public Date getModificationDate() 
    {
        return modificationDate;
    }


    public String getCarDate() {
        return carDate;
    }

    public void setCarDate(String carDate) {
        this.carDate = carDate;
    }

    public String getCarPerson() {
        return carPerson;
    }

    public void setCarPerson(String carPerson) {
        this.carPerson = carPerson;
    }

    public String getRecvConfirm() {
        return recvConfirm;
    }

    public void setRecvConfirm(String recvConfirm) {
        this.recvConfirm = recvConfirm;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("moldId", getMoldId())
            .append("moldCode", getMoldCode())
            .append("moldName", getMoldName())
            .append("oldMoldCode", getOldMoldCode())
            .append("workCenter", getWorkCenter())
            .append("borrowingStatus", getBorrowingStatus())
            .append("assetFactory", getAssetFactory())
            .append("borrowingDestination", getBorrowingDestination())
            .append("borrowingQuantity", getBorrowingQuantity())
            .append("lender", getLender())
            .append("borrowingReceiver", getBorrowingReceiver())
            .append("documentDate", getDocumentDate())
            .append("borrowingNumber", getBorrowingNumber())
            .append("borrowingReceiptDate", getBorrowingReceiptDate())
            .append("returnReceiptDate", getReturnReceiptDate())
            .append("destinationShelf", getDestinationShelf())
            .append("moldType", getMoldType())
            .append("usageStatus", getUsageStatus())
            .append("remarks", getRemarks())
            .append("documentStatus", getDocumentStatus())
            .append("approver", getApprover())
            .append("creator", getCreator())
            .append("creationDate", getCreationDate())
            .append("modifier", getModifier())
            .append("modificationDate", getModificationDate())
            .toString();
    }
}

package com.ruoyi.stock.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 工序单价维护对象 bom_process_price_maintenance
 *
 * @author ruoyi
 * @date 2024-04-16
 */
public class BomProcessPriceMaintenance extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 分厂
     */
    @Excel(name = "分厂")
    private String factory;

    /**
     * 工作中心
     */
    @Excel(name = "工作中心")
    private String workCenter;

    /**
     * 物料ID
     */
    @Excel(name = "物料ID")
    private Long materialId;

    /**
     * 物料编码
     */
    @Excel(name = "物料编码")
    private String materialCode;

    /**
     * 物料描述
     */
    @Excel(name = "物料描述")
    private String materialDescription;

    /**
     * 供应商编码
     */
    @Excel(name = "供应商编码")
    private String supplierCode;

    /**
     * 供应商名称
     */
    @Excel(name = "供应商名称")
    private String supplierName;

    /**
     * 岗位
     */
    @Excel(name = "岗位")
    private String position;

    /**
     * 人员ID
     */
    @Excel(name = "人员ID")
    private Long employeeId;

    /**
     * 人员编号
     */
    @Excel(name = "人员编号")
    private String employeeNo;

    /**
     * 人员名称
     */
    @Excel(name = "人员名称")
    private String employeeName;

    /**
     * 生产顺序
     */
    @Excel(name = "生产顺序")
    private Long productionSequence;

    /**
     * 尺码序号
     */
    @Excel(name = "尺码序号")
    private Long sizeIndex;

    /**
     * 工序ID
     */
    @Excel(name = "工序ID")
    private Long processId;

    /**
     * 工序
     */
    @Excel(name = "工序")
    private String processName;

    /**
     * 操作工序
     */
    @Excel(name = "操作工序")
    private String operationProcess;

    /**
     * 色号
     */
    @Excel(name = "色号")
    private String colorNumber;

    /**
     * PE色号
     */
    @Excel(name = "PE色号")
    private String peColorNumber;

    /**
     * 单价
     */
    @Excel(name = "单价")
    private BigDecimal unitPrice;

    /**
     * 单位
     */
    @Excel(name = "单位")
    private String unit;

    /** 工模名称 */
    @Excel(name = "工模名称")
    private String moldName;

    /** 操作顺序 */
    @Excel(name = "操作顺序")
    private String operationSequence;

    /** 色号编码 */
    @Excel(name = "色号编码")
    private String colorNumberCode;

    /**
     * 每盒用量
     */
    @Excel(name = "每盒用量")
    private BigDecimal usagePerBox;

    /**
     * 手数
     */
    @Excel(name = "手数")
    private Long manipulation;

    /**
     * 配件名称
     */
    @Excel(name = "配件名称")
    private String accessoryName;

    /**
     * 配件单位
     */
    @Excel(name = "配件单位")
    private String accessoryUnit;

    /**
     * 旧编码
     */
    @Excel(name = "旧编码")
    private String oldBomCode;

    /** 每次操作数量 */
    @Excel(name = "每次操作数量")
    private BigDecimal perOperateQuantity;

    /** 每次操作时间 */
    @Excel(name = "每次操作时间")
    private BigDecimal perOperateTime;

    /** 模号 */
    @Excel(name = "工模号")
    private String moldNo;

    /** 旧模号 */
    @Excel(name = "旧模号")
    private String oldMoldNo;

    /** 布料编码 */
    @Excel(name = "布料编码")
    private String fabricCode;

    /** 布料名称 */
    @Excel(name = "布料名称")
    private String fabricName;

    /** 工序代码 **/
    @Excel(name = "工序代码")
    private String processEncode;

    /**
     * 表单状态
     */
    @Excel(name = "表单状态")
    private String formStatus;

    /**
     * 审核人
     */
    @Excel(name = "审核人")
    private String approver;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approvalDate;

    /**
     * 创建人
     */
    @Excel(name = "创建人")
    private String creator;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date creationTime;

    /**
     * 修改人
     */
    @Excel(name = "修改人")
    private String modifier;

    /**
     * 修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date modificationTime;

    public String getProcessEncode() {
        return processEncode;
    }

    public void setProcessEncode(String processEncode) {
        this.processEncode = processEncode;
    }

    public BigDecimal getPerOperateQuantity() {
        return perOperateQuantity;
    }

    public void setPerOperateQuantity(BigDecimal perOperateQuantity) {
        this.perOperateQuantity = perOperateQuantity;
    }

    public BigDecimal getPerOperateTime() {
        return perOperateTime;
    }

    public void setPerOperateTime(BigDecimal perOperateTime) {
        this.perOperateTime = perOperateTime;
    }

    public String getMoldNo() {
        return moldNo;
    }

    public void setMoldNo(String moldNo) {
        this.moldNo = moldNo;
    }

    public String getOldMoldNo() {
        return oldMoldNo;
    }

    public void setOldMoldNo(String oldMoldNo) {
        this.oldMoldNo = oldMoldNo;
    }

    public String getFabricCode() {
        return fabricCode;
    }

    public void setFabricCode(String fabricCode) {
        this.fabricCode = fabricCode;
    }

    public String getFabricName() {
        return fabricName;
    }

    public void setFabricName(String fabricName) {
        this.fabricName = fabricName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setFactory(String factory) {
        this.factory = factory;
    }

    public String getFactory() {
        return factory;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }

    public String getWorkCenter() {
        return workCenter;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialDescription(String materialDescription) {
        this.materialDescription = materialDescription;
    }

    public String getMaterialDescription() {
        return materialDescription;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPosition() {
        return position;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setProductionSequence(Long productionSequence) {
        this.productionSequence = productionSequence;
    }

    public Long getProductionSequence() {
        return productionSequence;
    }

    public void setSizeIndex(Long sizeIndex) {
        this.sizeIndex = sizeIndex;
    }

    public Long getSizeIndex() {
        return sizeIndex;
    }

    public void setProcessId(Long processId) {
        this.processId = processId;
    }

    public Long getProcessId() {
        return processId;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public String getProcessName() {
        return processName;
    }

    public void setOperationProcess(String operationProcess) {
        this.operationProcess = operationProcess;
    }

    public String getOperationProcess() {
        return operationProcess;
    }

    public void setColorNumber(String colorNumber) {
        this.colorNumber = colorNumber;
    }

    public String getColorNumber() {
        return colorNumber;
    }

    public void setPeColorNumber(String peColorNumber) {
        this.peColorNumber = peColorNumber;
    }

    public String getPeColorNumber() {
        return peColorNumber;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getUnit() {
        return unit;
    }

    public void setUsagePerBox(BigDecimal usagePerBox) {
        this.usagePerBox = usagePerBox;
    }

    public BigDecimal getUsagePerBox() {
        return usagePerBox;
    }

    public void setManipulation(Long manipulation) {
        this.manipulation = manipulation;
    }

    public Long getManipulation() {
        return manipulation;
    }

    public void setAccessoryName(String accessoryName) {
        this.accessoryName = accessoryName;
    }

    public String getAccessoryName() {
        return accessoryName;
    }

    public void setAccessoryUnit(String accessoryUnit) {
        this.accessoryUnit = accessoryUnit;
    }

    public String getAccessoryUnit() {
        return accessoryUnit;
    }

    public void setOldBomCode(String oldBomCode) {
        this.oldBomCode = oldBomCode;
    }

    public String getOldBomCode() {
        return oldBomCode;
    }

    public void setFormStatus(String formStatus) {
        this.formStatus = formStatus;
    }

    public String getFormStatus() {
        return formStatus;
    }

    public void setApprover(String approver) {
        this.approver = approver;
    }

    public String getApprover() {
        return approver;
    }

    public void setApprovalDate(Date approvalDate) {
        this.approvalDate = approvalDate;
    }

    public Date getApprovalDate() {
        return approvalDate;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreationTime(Date creationTime) {
        this.creationTime = creationTime;
    }

    public Date getCreationTime() {
        return creationTime;
    }

    public void setModifier(String modifier) {
        this.modifier = modifier;
    }

    public String getModifier() {
        return modifier;
    }

    public void setModificationTime(Date modificationTime) {
        this.modificationTime = modificationTime;
    }

    public Date getModificationTime() {
        return modificationTime;
    }

    public String getMoldName() {
        return moldName;
    }

    public void setMoldName(String moldName) {
        this.moldName = moldName;
    }

    public String getOperationSequence() {
        return operationSequence;
    }

    public void setOperationSequence(String operationSequence) {
        this.operationSequence = operationSequence;
    }

    public String getColorNumberCode() {
        return colorNumberCode;
    }

    public void setColorNumberCode(String colorNumberCode) {
        this.colorNumberCode = colorNumberCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("factory", getFactory())
                .append("workCenter", getWorkCenter())
                .append("materialId", getMaterialId())
                .append("materialCode", getMaterialCode())
                .append("materialDescription", getMaterialDescription())
                .append("supplierCode", getSupplierCode())
                .append("supplierName", getSupplierName())
                .append("position", getPosition())
                .append("employeeId", getEmployeeId())
                .append("employeeNo", getEmployeeNo())
                .append("employeeName", getEmployeeName())
                .append("productionSequence", getProductionSequence())
                .append("sizeIndex", getSizeIndex())
                .append("processId", getProcessId())
                .append("processName", getProcessName())
                .append("operationProcess", getOperationProcess())
                .append("colorNumber", getColorNumber())
                .append("peColorNumber", getPeColorNumber())
                .append("unitPrice", getUnitPrice())
                .append("unit", getUnit())
                .append("usagePerBox", getUsagePerBox())
                .append("manipulation", getManipulation())
                .append("accessoryName", getAccessoryName())
                .append("accessoryUnit", getAccessoryUnit())
                .append("oldBomCode", getOldBomCode())
                .append("formStatus", getFormStatus())
                .append("remark", getRemark())
                .append("approver", getApprover())
                .append("approvalDate", getApprovalDate())
                .append("creator", getCreator())
                .append("creationTime", getCreationTime())
                .append("modifier", getModifier())
                .append("modificationTime", getModificationTime())
                .toString();
    }
}

package com.ruoyi.web.aspectj;

import com.ruoyi.common.bean.AuditPerson;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.domain.server.Sys;
import com.ruoyi.system.domain.AuditProcess;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.controller.common.CommonController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.*;

/**
 * <p>Description: </p>
 * @date 2024/7/11
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Component
public class ProcessManager {
    private static final Logger log = LoggerFactory.getLogger(ProcessManager.class);

    @Autowired
    private SysUserMapper sysUserMapper;

    @Autowired
    private AuditProperties auditProperties;

    private List<SysDept> sysDeptList;

    private Map<String, AuditProcess> processes = new HashMap<>();

    @Autowired
    private SysDeptMapper deptMapper;


    @PostConstruct
    public void init() {
        // 初始化部门信息
        List<SysDept> sysDeptList =  deptMapper.selectDeptList(new SysDept());
        if(null != sysDeptList && sysDeptList.size() > 0) {
            this.sysDeptList = sysDeptList;
        }
        // 初始化流程信息
        processes.put(Constants.APPROVE_SUBJECT_SAMPLE, fillProcess(auditProperties.getSample()));
        processes.put(Constants.APPROVE_SUBJECT_PURCHASE, fillProcess(auditProperties.getPurchase()));
        processes.put(Constants.APPROVE_SUBJECT_SALE_CONTRACT, fillProcess(auditProperties.getContract()));
        processes.put(Constants.APPROVE_SUBJECT_SALE_CONTRACT_VARIATION, fillProcess(auditProperties.getVariationContract()));
        processes.put(Constants.APPROVE_SUBJECT_PRODUCTION_PLAN_MANAGEMENT, fillProcess(auditProperties.getProductionPlan()));
        processes.put(Constants.APPROVE_SUBJECT_INBOUND_MATERIAL, fillProcess(auditProperties.getInboundMaterial()));
        processes.put(Constants.APPROVE_SUBJECT_INBOUND_SEMI, fillProcess(auditProperties.getInboundSemi()));
        processes.put(Constants.APPROVE_SUBJECT_OUTBOUND_GET_MATERIAL, fillProcess(auditProperties.getOutboundMaterial()));
        processes.put(Constants.APPROVE_SUBJECT_WAREHOUSE_TRANSFER_ORDER1, fillProcess(auditProperties.getTransferOrderOne()));
        processes.put(Constants.APPROVE_SUBJECT_WAREHOUSE_TRANSFER_ORDER2, fillProcess(auditProperties.getTransferOrderTwo()));
        processes.put(Constants.APPROVE_SUBJECT_PRODUCTION_TASK_TRANSFER1, fillProcess(auditProperties.getTaskTransferOne()));
        processes.put(Constants.APPROVE_SUBJECT_PRODUCTION_TASK_TRANSFER2, fillProcess(auditProperties.getTaskTransferTwo()));
        processes.put(Constants.APPROVE_SUBJECT_OUTSOURCING_PROCESSING_ORDERS, fillProcess(auditProperties.getOutsourcingOrder()));
        processes.put(Constants.APPROVE_SUBJECT_OTHERFEE_PAYMENT_BILL, fillProcess(auditProperties.getOtherfeePayment()));
        processes.put(Constants.APPROVE_SUBJECT_OUTSOURCING_PAYMENT_BILL, fillProcess(auditProperties.getOutsourcingPayment()));
        processes.put(Constants.APPROVE_SUBJECT_PURCHASE_PAYMENT_BILL, fillProcess(auditProperties.getPurchasePayment()));




    }

    /**
     * 根据审批主题获取审批流程
     * @param subject
     * @return
     */
    public AuditProcess getAuditProcess(String subject) {
        return processes.get(subject);
    }



    private AuditProcess fillProcess(Map<String, List<AuditProperties.Person>> approveInfos) {
        List<AuditProperties.Person> firstPersons = approveInfos.get(Constants.APPROVE_PROCESS_LEVEL_FIRST_ENG);
        if(null != firstPersons) {
            AuditProcess auditProcess = new AuditProcess();
            List<AuditPerson> firstAuditPersons = new ArrayList<>();
            for(AuditProperties.Person person : firstPersons) {
                firstAuditPersons.add(getAuditPerson(person.getName(), person.getDepartment()));
            }
            auditProcess.setFirstAuditPerson(firstAuditPersons);

            List<AuditProperties.Person> secondPersons = approveInfos.get(Constants.APPROVE_PROCESS_LEVEL_SECOND_ENG);
            if(null != secondPersons) {
                List<AuditPerson> secondAuditPersons = new ArrayList<>();
                for(AuditProperties.Person person : secondPersons) {
                    secondAuditPersons.add(getAuditPerson(person.getName(), person.getDepartment()));
                }
                auditProcess.setSecondAuditPerson(secondAuditPersons);
            }
            return auditProcess;
        }
        return null;
    }


    /**
     * 获取审批人信息
     * @param name
     * @param deptName
     * @return
     */
    private AuditPerson getAuditPerson(String name, String deptName) {
        AuditPerson auditPerson = new AuditPerson();
        SysUser sysUser = getUserByName(name, deptName);
        if(null != sysUser) {
            auditPerson.setUserId(sysUser.getUserId());
            auditPerson.setUserNo(sysUser.getUserNo());
            auditPerson.setUserName(sysUser.getUserName());
            auditPerson.setUserNickName(sysUser.getNickName());
            auditPerson.setDeptName(deptName);
        }else {
            log.error("没有找到用户信息, 用户名: {}, 部门: {}", name, deptName);
        }
        return auditPerson;
    }

    /**
     * 根据用户和部门获取用户对象
     * @param name
     * @param deptName
     * @return
     */
    private SysUser getUserByName(String name, String deptName) {
        Long deptId = getDeptIdByName(sysDeptList, deptName);
        return sysUserMapper.selectUserByNickName(name, deptId);
    }

    /**
     * 根据部门名称查找部门ID
     * @param sysDeptList
     * @param name
     * @return
     */
    private Long getDeptIdByName(List<SysDept> sysDeptList , String name) {
        for(SysDept sysDept : sysDeptList) {
            if(sysDept.getDeptName().equals(name)) {
                return sysDept.getDeptId();
            }
        }
        return null;
    }

    /**
     * 检查审批人各部门是否都审批
     * @param auditPerson
     * @param actPerson
     * @return
     */
    public boolean checkAuditPersons(String auditPerson, String actPerson) {
        if(StringUtils.isEmpty(actPerson)) {
            return false;
        }
        Map<String, Set<String>> auditMap = parsePersonDepartment(auditPerson);
        Map<String, Set<String>> actMap = parsePersonDepartment(actPerson);

        for (String department : auditMap.keySet()) {
            if (!actMap.containsKey(department)) {
                return false;
            }
            Set<String> actPersons = actMap.get(department);
            boolean personFound = false;
            for (String person : auditMap.get(department)) {
                if (actPersons.contains(person)) {
                    personFound = true;
                    break;
                }
            }
            if (!personFound) {
                return false;
            }
        }

        return true;
    }

    private Map<String, Set<String>> parsePersonDepartment(String personDepartmentString) {
        Map<String, Set<String>> map = new HashMap<>();
        String[] pairs = personDepartmentString.split(",");
        for (String pair : pairs) {
            String[] parts = pair.split("-");
            String person = parts[0].trim();
            String department = parts[1].trim();
            map.computeIfAbsent(department, k -> new HashSet<>()).add(person);
        }
        return map;
    }



}

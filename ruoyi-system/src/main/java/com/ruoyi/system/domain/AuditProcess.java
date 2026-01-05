package com.ruoyi.system.domain;

import com.ruoyi.common.bean.AuditPerson;
import lombok.Data;

import java.util.List;

/**
 * <p>Description: </p>
 * @date 2024/7/11
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
public class AuditProcess {
    private List<AuditPerson> firstAuditPerson;
    private List<AuditPerson> secondAuditPerson;
    private List<AuditPerson> thirdAuditPerson;


    /**
     * 转换成字符串
     * @param auditPersons
     * @return
     */
    public String cvt2Str(List<AuditPerson> auditPersons) {
        String result = "";
        if(null != auditPersons && auditPersons.size() > 0) {
            for (AuditPerson auditPerson : auditPersons) {
                result += auditPerson.getUserNickName() + "-" + auditPerson.getDeptName() + ",";
            }
        }
        return result.replaceAll(",$", "");
    }

    public boolean isExistFirst(String userName, String deptName) {
        if(null != firstAuditPerson && firstAuditPerson.size() > 0) {
            for(AuditPerson auditPerson : firstAuditPerson) {
                if(userName.equalsIgnoreCase(auditPerson.getUserName()) && deptName.equalsIgnoreCase(auditPerson.getDeptName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isExistSecond(String userName, String deptName) {
        if(null != secondAuditPerson && secondAuditPerson.size() > 0) {
            for(AuditPerson auditPerson : secondAuditPerson) {
                if(userName.equalsIgnoreCase(auditPerson.getUserName()) && deptName.equalsIgnoreCase(auditPerson.getDeptName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isExistThird(String userName, String deptName) {
        if(null != thirdAuditPerson && thirdAuditPerson.size() > 0) {
            for(AuditPerson auditPerson : thirdAuditPerson) {
                if(userName.equalsIgnoreCase(auditPerson.getUserName()) && deptName.equalsIgnoreCase(auditPerson.getDeptName())) {
                    return true;
                }
            }
        }
        return false;
    }

}

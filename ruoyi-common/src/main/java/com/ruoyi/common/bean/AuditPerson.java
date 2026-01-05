package com.ruoyi.common.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>Description: </p>
 * @date 2024/7/11
 * @author 贺锟 
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditPerson {

    private Long userId;

    private String userNo;

    private String userName;

    private String userNickName;

    private String deptName;


}

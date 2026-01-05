package com.ruoyi.framework.weixin;

import com.github.shuaidd.client.config.WeChatConfigurationProperties;
import com.github.shuaidd.dto.message.MsgText;
import com.github.shuaidd.dto.message.MsgTextCard;
import com.github.shuaidd.enums.MsgType;
import com.github.shuaidd.resquest.message.SendMessageRequest;
import com.github.shuaidd.support.WeChatManager;
import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.ApprovalProcessInfo;
import com.ruoyi.system.domain.AuditProcess;
import com.ruoyi.system.mapper.SysDeptMapper;
import com.ruoyi.system.mapper.SysUserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>Description: </p>
 *
 * @author 贺锟
 * @version 1.0
 * <p>Company:Mopon</p>
 * <p>Copyright:Copyright(c)2017</p>
 * @date 2024/9/28
 */
@Component
public class WeiXinUtils {

    public static String APP = "audit-messages";
    public static String AGENT_ID = "1000002";

    private static final Logger log = LoggerFactory.getLogger(WeiXinUtils.class);

    @Autowired
    private WeChatManager weChatManager;

    @Autowired
    private SysUserMapper sysUserMapper;

    private List<SysDept> sysDeptList;

    @Autowired
    private SysDeptMapper deptMapper;

    @Autowired
    protected WeChatConfigurationProperties properties;


    @PostConstruct
    public void init() {

        // 初始化部门信息
        List<SysDept> sysDeptList = deptMapper.selectDeptList(new SysDept());
        if (null != sysDeptList && sysDeptList.size() > 0) {
            this.sysDeptList = sysDeptList;
        }

        if (null != properties && null != properties.getApplicationList()) {
            AGENT_ID = properties.getApplicationList().get(0).getAgentId();
        }

    }

    private SysUser getUserByName(String name, String deptName) {
        Long deptId = getDeptIdByName(sysDeptList, deptName);
        return sysUserMapper.selectUserByNickName(name, deptId);
    }

    /**
     * 根据部门名称查找部门ID
     *
     * @param sysDeptList
     * @param name
     * @return
     */
    private Long getDeptIdByName(List<SysDept> sysDeptList, String name) {
        for (SysDept sysDept : sysDeptList) {
            if (sysDept.getDeptName().equals(name)) {
                return sysDept.getDeptId();
            }
        }
        return null;
    }

    /**
     * 发送审核通知
     */
    public void sendAuditMsg(ApprovalProcessInfo approvalProcessInfo) {
        if (null != approvalProcessInfo) {
            SendMessageRequest textCardRequest = new SendMessageRequest();
            textCardRequest.setAgentId(AGENT_ID);
            textCardRequest.setMsgType(MsgType.TEXTCARD);

            String currentApprover = approvalProcessInfo.getCurrentApprover();
            String toUser = "";
            if (null != currentApprover) {
                if (currentApprover.indexOf(",") != -1) {
                    String[] currApprovers = currentApprover.split(",");
                    for (String approver : currApprovers) {
                        String[] approverInfos = approver.split("\\-");
                        SysUser sysUser = getUserByName(approverInfos[0], approverInfos[1]);
                        if (null != sysUser && !StringUtils.isEmpty(sysUser.getWeixinNo())) {
                            if (toUser.indexOf(sysUser.getWeixinNo()) == -1) {
                                toUser += sysUser.getWeixinNo() + ",";
                            }
                        }
                    }
                } else {
                    if (currentApprover.indexOf("-") != -1) {
                        String[] approverInfos = currentApprover.split("\\-");
                        SysUser sysUser = getUserByName(approverInfos[0], approverInfos[1]);
                        if (null != sysUser && !StringUtils.isEmpty(sysUser.getWeixinNo())) {
                            toUser = sysUser.getWeixinNo() + ",";
                        }
                    }
                }
            }
            textCardRequest.setToUser(toUser.replaceAll(",$", ""));
            log.info("企业微信通知, 流程: " + approvalProcessInfo.getApprovalSubject() + ", 当前审批人: " + currentApprover + ", 通知用户: " + toUser);

            MsgTextCard textCard = new MsgTextCard();
            textCard.setTitle("审批通知");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");

            String messages = "<div class=\"normal\">审批主题: " + approvalProcessInfo.getApprovalSubject() + "</div>" +
                    "<div class=\"normal\">审批编号: " + approvalProcessInfo.getApprovalNumber() + "</div>" +
                    "<div class=\"normal\">当前审批状态: " + approvalProcessInfo.getCurrentApprovalStatus() + "</div>";
            textCard.setDescription("<div class=\"gray\">" + sdf.format(new Date()) + "</div>" + messages + "<div class=\"highlight\"></div>");
            textCard.setUrl("http://124.71.60.52:8083");
//            textCard.setUrl("#");
            textCard.setBtntxt("");
            textCardRequest.setTextcard(textCard);
            weChatManager.messageService().sendMessage(textCardRequest, APP);
        }
    }


    /**
     * 发送普通文本消息
     */
    public void sendTxtMsg() {
        /*
         * 文本消息
         */
        SendMessageRequest textRequest = new SendMessageRequest();
        textRequest.setAgentId(AGENT_ID);
        textRequest.setMsgType(MsgType.TEXT);
//        textRequest.setToUser("HuiFeiDeYu");

        MsgText text = new MsgText();
        text.setContent("明天下午五点开会");
        textRequest.setText(text);
        weChatManager.messageService().sendMessage(textRequest, APP);
    }


}

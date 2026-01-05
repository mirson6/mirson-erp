package com.ruoyi.web.controller.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.utils.PageUtils;
import com.ruoyi.stock.service.ITableService;
import com.ruoyi.system.domain.SysLogininfor;
import com.ruoyi.system.service.ISysLogininforService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysMenu;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginBody;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.framework.web.service.SysLoginService;
import com.ruoyi.framework.web.service.SysPermissionService;
import com.ruoyi.system.service.ISysMenuService;

/**
 * 登录验证
 *
 * @author ruoyi
 */
@RestController
public class SysLoginController {
    @Autowired
    private SysLoginService loginService;

    @Autowired
    private ISysMenuService menuService;

    @Autowired
    private SysPermissionService permissionService;
    @Autowired
    private ISysLogininforService sysLogininforService;
    @Autowired
    ITableService tableService;

    /**
     * 登录方法
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @RequestMapping("/login")
    public AjaxResult login(@RequestBody LoginBody loginBody) {
        AjaxResult ajax = AjaxResult.success();

//        tableService.getTableInfo();

        // 生成令牌
        Map<String,String> results = loginService.login(loginBody.getUsername(), loginBody.getPassword(), loginBody.getCode(),
                loginBody.getUuid());
        ajax.put(Constants.TOKEN, results.get(Constants.TOKEN));
        ajax.put(Constants.USER_NO, results.get(Constants.USER_NO));
        ajax.put(Constants.USER_ID, results.get(Constants.USER_ID));
        ajax.put(Constants.USER_DEPT, results.get(Constants.USER_DEPT));
        ajax.put(Constants.NICK_NAME, results.get(Constants.NICK_NAME));
        return ajax;
    }

    /**
     * 登录方法（移动端）
     *
     * @param loginBody 登录信息
     * @return 结果
     */
    @PostMapping("/mLogin")
    public AjaxResult mLogin(@RequestBody LoginBody loginBody) {
        // 生成令牌
        try {
            Map<String,String> results = new HashMap<>();
            String token = loginService.mLogin(loginBody.getUsername(), loginBody.getPassword());
            results.put(Constants.TOKEN, token);
            return AjaxResult.success(results);
        }catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }

    }

    /**
     * 获取用户信息
     *
     * @return 用户信息
     */
    @GetMapping("getInfo")
    public AjaxResult getInfo() {
        SysUser user = SecurityUtils.getLoginUser().getUser();
        // 角色集合
        Set<String> roles = permissionService.getRolePermission(user);
        // 权限集合
        Set<String> permissions = permissionService.getMenuPermission(user);
        AjaxResult ajax = AjaxResult.success();
        ajax.put("user", user);
        ajax.put("roles", roles);
        ajax.put("permissions", permissions);
        return ajax;
    }

    /**
     * 获取路由信息
     *
     * @return 路由信息
     */
    @GetMapping("getRouters")
    public AjaxResult getRouters() {
        Long userId = SecurityUtils.getUserId();
        List<SysMenu> menus = menuService.selectMenuTreeByUserId(userId);
        return AjaxResult.success(menuService.buildMenus(menus));
    }

    /**
     * 获取登录信息
     */
    @GetMapping("logininfor")
    public AjaxResult logininfor(SysLogininfor sysLogininfor) {
        PageUtils.startPage();
        List<SysLogininfor> infoList = sysLogininforService.selectLogininforList(sysLogininfor);
        return AjaxResult.success(infoList);
    }

}

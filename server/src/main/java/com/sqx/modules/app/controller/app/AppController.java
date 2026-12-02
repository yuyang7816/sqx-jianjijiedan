package com.sqx.modules.app.controller.app;


import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.annotation.LoginUser;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.entity.UserVip;
import com.sqx.modules.app.service.*;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.task.service.HelpTakeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * APP登录授权
 */
@RestController
@RequestMapping("/app/user")
@Api(value = "APP管理", tags = {"APP管理"})
public class AppController {

    @Autowired
    private UserService userService;
    @Autowired
    private AppService appService;
    @Autowired
    private HelpTakeService helpTakeService;

    @RequestMapping(value = "/selectUserByIds", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserByIds(Long userId) {
        return Result.success().put("data", userService.selectUserById(userId));
    }

    @Login
    @RequestMapping(value = "/updatePwd", method = RequestMethod.POST)
    @ResponseBody
    @ApiOperation("用户端修改密码")
    public Result updatePwd(@LoginUser UserEntity user, String pwd, String oldPwd) {
        if (!user.getPassword().equals(DigestUtils.sha256Hex(oldPwd))) {
            return Result.error("原始密码不正确！");
        }
        if (pwd.equals(oldPwd)) {
            return Result.error("新密码不能与旧密码相同！");
        }
        user.setPassword(DigestUtils.sha256Hex(pwd));
        userService.updateById(user);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updatePhone", method = RequestMethod.POST)
    @ApiOperation("用户端换绑手机号")
    @ResponseBody
    public Result updatePhone(@RequestAttribute("userId") Long userId, @RequestParam String phone, @RequestParam String msg, Integer userType) {
        return userService.updatePhone(phone, msg, userId, userType);
    }

    @Login
    @RequestMapping(value = "/updateUser", method = RequestMethod.POST)
    @ApiOperation("用户修改个人信息")
    @ResponseBody
    public Result updateUser(@RequestBody UserEntity userEntity, @RequestAttribute("userId") Long userId) {
        userEntity.setUserId(userId);
        userService.updateById(userEntity);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updateMasterUser", method = RequestMethod.POST)
    @ApiOperation("师傅修改个人信息")
    @ResponseBody
    public Result updateMasterUser(@RequestBody UserEntity userEntity, @RequestAttribute("userId") Long userId) {
        userService.update(null, Wrappers.<UserEntity>lambdaUpdate()
                .set(UserEntity::getMasterAddress,userEntity.getMasterAddress())
                .set(UserEntity::getMasterLatitude,userEntity.getMasterLatitude())
                .set(UserEntity::getMasterLongitude,userEntity.getMasterLongitude())
                .eq(UserEntity::getUserId,userId));
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updateUserImageUrl", method = RequestMethod.POST)
    @ApiOperation("用户修改头像")
    @ResponseBody
    public Result updateUserImageUrl(@LoginUser UserEntity user, String avatar) {
        user.setAvatar(avatar);
        userService.updateById(user);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updateUserName", method = RequestMethod.POST)
    @ApiOperation("用户修改昵称")
    @ResponseBody
    public Result updateUserName(@LoginUser UserEntity user, String userName) {
        user.setUserName(userName);
        userService.updateById(user);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/selectUserById", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserById(@LoginUser UserEntity user) {
        return Result.success().put("data", user);
    }

    @Login
    @GetMapping("/selectStaffUser")
    @ApiOperation("查询员工用户信息")
    public Result selectStaffUser(Long userId) {
        return Result.success().put("data", userService.getById(userId));
    }


    @RequestMapping(value = "/selectNewApp", method = RequestMethod.GET)
    @ApiOperation("升级检测")
    @ResponseBody
    public Result selectNewApp() {
        return Result.success().put("data", appService.selectNewApp());
    }

    @RequestMapping(value = "/updateClientId", method = RequestMethod.POST)
    @ApiOperation("绑定ClientId")
    @ResponseBody
    public Result updateClientId(String clientId, Long userId, Integer sysPhone) {
        userService.updateUserClientIdIsNull(clientId);
        UserEntity userEntity = new UserEntity();
        userEntity.setSysPhone(sysPhone);
        userEntity.setUserId(userId);
        userEntity.setClientid(clientId);
        userService.updateById(userEntity);
        return Result.success();
    }

    @Login
    @PostMapping("/insertStaffUser")
    @ApiOperation("关联员工")
    public Result insertStaffUser(@RequestAttribute Long userId, String phone, String msg) {
        return userService.insertStaffUser(userId, phone, msg);
    }

    @Login
    @PostMapping("/exitCompany")
    @ApiOperation("退出公司")
    public Result exitCompany(@RequestAttribute Long userId) {
        UserEntity userEntity = userService.getById(userId);
        userEntity.setCompanyId(0L);
        userService.updateById(userEntity);
        return Result.success();
    }

    @Login
    @PostMapping("/adminExitCompany")
    @ApiOperation("商家踢出员工")
    public Result adminExitCompany(@RequestAttribute Long userId, Long byUserId) {
        UserEntity userEntity = userService.getById(byUserId);
        if (userEntity.getCompanyId().equals(userId)) {
            userEntity.setCompanyId(0L);
            userService.updateById(userEntity);
            return Result.success();
        }
        return Result.error("该用户已不在公司！");
    }

    @Login
    @RequestMapping(value = "/selectUserList", method = RequestMethod.GET)
    @ApiOperation("查询所有用户列表")
    @ResponseBody
    public Result selectUserList(Integer page, Integer limit,
                                 @ApiParam("用户id 手机号 昵称 模糊搜索") String phone,
                                 @ApiParam("性别 1男 2女") Integer sex,
                                 @ApiParam("来源") String platform,
                                 @ApiParam("手机终端") String sysPhone,
                                 @ApiParam("状态 1正常 2封禁") Integer status,
                                 @RequestAttribute Long userId,
                                 Integer isAuthentication, String userName,
                                 @ApiParam("查询员工") String phoneAndUserName,
                                 String invitationCode,
                                 String inviterCode,
                                 Integer isCompany,
                                 Integer isVip) {
        return userService.selectUserPage(page, limit, phone, sex, platform, sysPhone, status, userId, isAuthentication, userName, phoneAndUserName, isCompany, null, null, invitationCode, inviterCode, isVip);
    }

    @GetMapping("/selectUserDetailsByUserId")
    @ApiOperation("查询用户主页信息")
    @ResponseBody
    public Result selectUserDetailsByUserId(Long userId){
        return userService.selectUserDetailsByUserId(userId);
    }

    @Login
    @GetMapping("/selectTeamUserList")
    @ApiOperation("获取团队列表")
    public Result selectTeamUserList(@RequestAttribute Long userId, Integer page, Integer limit, Integer type) {
        UserEntity user = userService.selectUserById(userId);
        return userService.selectTeamUserList(page, limit, user.getInvitationCode(), type, userId);
    }

    @Login
    @GetMapping("/selectTeamStatistics")
    @ApiOperation("团队统计")
    public Result selectTeamStatistics(@LoginUser UserEntity user){
        Double oneTeamMoney = helpTakeService.selectOrdersMoneyCountByUserId(user.getUserId(), 1);
        Integer oneTeamCount = userService.selectUserCountByInvitationCode(user.getInvitationCode(), 1);
        Double twoTeamMoney = helpTakeService.selectOrdersMoneyCountByUserId(user.getUserId(), 2);
        Integer twoTeamCount = userService.selectUserCountByInvitationCode(user.getInvitationCode(), 2);
        Integer teamCount=oneTeamCount+twoTeamCount;
        BigDecimal teamMoney=BigDecimal.valueOf(oneTeamMoney).add(BigDecimal.valueOf(twoTeamMoney));
        Map<String,Object> result=new HashMap<>();
        result.put("teamMoney",teamMoney);
        result.put("teamCount",teamCount);
        result.put("oneTeamMoney",oneTeamMoney);
        result.put("oneTeamCount",oneTeamCount);
        result.put("twoTeamMoney",twoTeamMoney);
        result.put("twoTeamCount",twoTeamCount);
        return Result.success().put("data",result);
    }

}

package com.ht.vip.controller;


import com.ht.merchant.entity.Info;
import com.ht.vip.entity.ReqWXUserData;
import com.ht.vip.entity.UserVipUser;
import com.ht.vip.entity.WxUser;
import com.ht.vip.service.IUserVipUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ${author}
 * @since 2025-11-06
 */
@RestController
@RequestMapping("/vip/user")
public class UserVipUserController {

    @Autowired
    private IUserVipUserService userVipUserService;


    @PostMapping("/userInfo")
    public UserVipUser userInfo(@RequestBody ReqWXUserData reqWXUserData) throws Exception {
        String code = reqWXUserData.getCode();
        WxUser userInfo = reqWXUserData.getUserInfo();
        return userVipUserService.getOpenidAndUserMsg(code,userInfo);
    }
}


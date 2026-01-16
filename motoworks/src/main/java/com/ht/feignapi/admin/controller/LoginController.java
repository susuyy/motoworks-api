package com.ht.feignapi.admin.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.ht.auth2.result.Result;
import com.ht.feignapi.admin.entity.LoginVo;
import com.ht.feignapi.admin.entity.ReqAddressData;
import com.ht.feignapi.auth.client.AuthClientService;
import com.ht.auth2.entity.LoginData;
import com.ht.feignapi.auth.entity.UserUsers;
import com.ht.feignapi.result.CheckException;
import com.ht.feignapi.result.ResultTypeEnum;


import com.ht.feignapi.util.StringGeneralUtil;

import com.ht.merchant.entity.Info;
import com.ht.merchant.service.IInfoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;

import java.util.List;
import java.util.Map;

/**
 * @author: zheng weiguang
 * @Date: 2020/6/17 10:19
 */
@RestController
@RequestMapping("/m-feign-api/tonglian/adminLogin")
public class LoginController {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private AuthClientService authClientService;

    @Autowired
    private IInfoService iInfoService;



    /**
     * 后台控制器登录
     *
     * @param loginVo 登录参数
     * @return 登录结果
     */
    @PostMapping("/login")
    public Map login(@RequestBody LoginVo loginVo) {
        LoginData loginData = new LoginData();
        loginData.setUsername(loginVo.getUserName());
        loginData.setPassword(loginVo.getPassword());
        Result result = authClientService.login(loginData);
        logger.info("***************************result***************************" + result);
        if (!result.getCode().equals(ResultTypeEnum.SERVICE_SUCCESS.getCode())){
            throw new CheckException(ResultTypeEnum.LOGIN_ERROR);
        }
        Object data = result.getData();
        String string = JSONObject.toJSONString(data);
        UserUsers userUsers = JSONObject.parseObject(string, UserUsers.class);

        logger.info("***************************loginVo*****************************" + loginVo);

        try {

        } catch (Exception e) {
            logger.info("记录登录信息失败,用户账号" + loginVo.getUserName());
        }

        Info info = iInfoService.queryByMerchantAccount(userUsers.getAccount());
        if (info==null){
            throw new CheckException(ResultTypeEnum.LOGIN_ERROR);
        }
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put("token",userUsers.getToken());
        hashMap.put("merchantCode",info.getMerchantCode());
        hashMap.put("merchantName",info.getMerchantName());
        hashMap.put("adminId",userUsers.getId());
        hashMap.put("account",userUsers.getAccount());
        return hashMap;
    }

    /**
     * 退出登录
     * @param request
     * @return
     */
    @GetMapping("/logout")
    public String logout(HttpServletRequest request){
        return "成功登出";
    }


    /**
     * 地址-经纬度
     *
     * @param reqAddressData
     * @return
     */
    @PostMapping("/testMap")
    public List<String> testMap(ReqAddressData reqAddressData) throws Exception {
        if (!StringGeneralUtil.checkNotNull(reqAddressData.getAddressStr())){
            throw new CheckException(1500,"地址不能为空");
        }

        return null;
    }
}

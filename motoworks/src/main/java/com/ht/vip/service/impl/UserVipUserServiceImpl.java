package com.ht.vip.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ht.feignapi.appconstant.AppConstant;
import com.ht.feignapi.auth.entity.RetServiceData;
import com.ht.feignapi.auth.entity.UserUsers;
import com.ht.feignapi.result.OpenIdException;
import com.ht.feignapi.result.Result;
import com.ht.feignapi.result.ResultTypeEnum;
import com.ht.vip.entity.UserVipUser;
import com.ht.vip.entity.WXData;
import com.ht.vip.entity.WxUser;
import com.ht.vip.mapper.UserVipUserMapper;
import com.ht.vip.service.IUserVipUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Map;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ${author}
 * @since 2025-11-06
 */
@Service
public class UserVipUserServiceImpl extends ServiceImpl<UserVipUserMapper, UserVipUser> implements IUserVipUserService {
    private Logger logger = LoggerFactory.getLogger(UserVipUserServiceImpl.class);

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public UserVipUser getOpenidAndUserMsg(String code, WxUser userInfo) {
        WXData weChatSession = getWeChatSession(code);
        String openid = weChatSession.getOpenid();
        UserVipUser userVipUser = queryByOpenid(openid);
        if (userVipUser!=null){
            return userVipUser;
        }else {
            UserVipUser userVipUserSave = new UserVipUser();
            userVipUserSave.setOpenid(openid);
            userVipUserSave.setVipLevel(0);
            userVipUserSave.setPoint(0);
            userVipUserSave.setNickName(userInfo.getNickName());
            userVipUserSave.setHeadImg(userInfo.getAvatarUrl());
            save(userVipUserSave);
            return userVipUserSave;
        }
    }

    @Override
    public UserVipUser queryByOpenid(String openid) {
        LambdaQueryWrapper<UserVipUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserVipUser::getOpenid,openid);
        return getOne(queryWrapper);
    }

    public WXData getWeChatSession(String code) {
        String url = String.format("%s?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                AppConstant.AUTH_URL, AppConstant.APPID, AppConstant.SECRET, code);

        // 改为接收String
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        String responseBody = response.getBody();
        System.out.println(responseBody);

        WXData session = JSONObject.parseObject(responseBody, WXData.class);


        if (session==null){
            throw new RuntimeException("微信接口调用失败: session-为空,网络不通");
        }

        if (session.getOpenid() == null) {
            throw new RuntimeException("微信接口调用失败: " + session.getErrCode() + "-" + session.getErrMsg());
        }

        return session;

    }
}

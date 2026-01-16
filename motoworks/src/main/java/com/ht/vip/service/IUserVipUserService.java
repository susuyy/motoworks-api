package com.ht.vip.service;

import com.ht.vip.entity.UserVipUser;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ht.vip.entity.WxUser;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-11-06
 */
public interface IUserVipUserService extends IService<UserVipUser> {

    UserVipUser getOpenidAndUserMsg(String code, WxUser userInfo);

    UserVipUser queryByOpenid(String openid);
}

package com.ht.vip.service;

import com.ht.order.entity.OrderDetails;
import com.ht.order.entity.Orders;
import com.ht.vip.entity.UserMapInterestsSpec;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 用户，卡绑定关系 服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-11-06
 */
public interface IUserMapInterestsSpecService extends IService<UserMapInterestsSpec> {

    List<UserMapInterestsSpec> myList(UserMapInterestsSpec userMapInterestsSpec);

    UserMapInterestsSpec queryByInterestsSpecNo(String qrCodeNo);

    void createCard(Orders orders, OrderDetails orderDetails);

}

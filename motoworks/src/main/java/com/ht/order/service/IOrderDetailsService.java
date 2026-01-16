package com.ht.order.service;

import com.ht.order.entity.OrderDetails;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 订单明细 服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-12-04
 */
public interface IOrderDetailsService extends IService<OrderDetails> {

    OrderDetails queryByOrderCode(String orderCode);


}

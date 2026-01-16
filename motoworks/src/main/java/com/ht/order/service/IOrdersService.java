package com.ht.order.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.ht.order.entity.Orders;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ht.order.entity.SubmitOrderData;

/**
 * <p>
 * 订单主表 服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-12-04
 */
public interface IOrdersService extends IService<Orders> {

    Orders createOrder(SubmitOrderData submitOrderData);

    Orders queryByOrderCode(String payOrder);

    void solveData(Orders orders,JsonNode jsonNode);

    void recordNullOrder(JsonNode orders);

}

package com.ht.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ht.order.entity.OrderDetails;
import com.ht.order.entity.Orders;
import com.ht.order.mapper.OrderDetailsMapper;
import com.ht.order.service.IOrderDetailsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单明细 服务实现类
 * </p>
 *
 * @author ${author}
 * @since 2025-12-04
 */
@Service
public class OrderDetailsServiceImpl extends ServiceImpl<OrderDetailsMapper, OrderDetails> implements IOrderDetailsService {

    @Override
    public OrderDetails queryByOrderCode(String orderCode) {
        LambdaQueryWrapper<OrderDetails> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OrderDetails::getOrderCode,orderCode);
        return getOne(queryWrapper);
    }
}

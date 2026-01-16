package com.ht.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.fasterxml.jackson.databind.JsonNode;
import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.order.entity.OrderDetails;
import com.ht.order.entity.OrderUserData;
import com.ht.order.entity.Orders;
import com.ht.order.entity.PayTrace;
import com.ht.order.entity.SubmitOrderData;
import com.ht.order.mapper.OrdersMapper;
import com.ht.order.service.IOrderDetailsService;
import com.ht.order.service.IOrdersService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ht.order.service.IPayTraceService;
import com.ht.vip.entity.UserVipUser;
import com.ht.vip.service.IUserMapInterestsSpecService;
import com.ht.vip.service.IUserVipUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * <p>
 * 订单主表 服务实现类
 * </p>
 *
 * @author ${author}
 * @since 2025-12-04
 */
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements IOrdersService {

    @Autowired
    private IUserVipUserService userVipUserService;

    @Autowired
    private IOrderDetailsService orderDetailsService;

    @Autowired
    private IPayTraceService payTraceService;

    @Autowired
    private IUserMapInterestsSpecService userMapInterestsSpecService;

    @Override
    public Orders createOrder(SubmitOrderData submitOrderData) {
        InterestsSpec interestsSpec = submitOrderData.getInterestsSpec();
        Info info = submitOrderData.getInfo();
        OrderUserData orderUserData = submitOrderData.getOrderUserData();
        String userId = orderUserData.getUserId();
        UserVipUser userVipUser = userVipUserService.queryByOpenid(userId);

        String orderCode = IdWorker.getIdStr();

        Orders orders = new Orders();
        orders.setOrderCode(orderCode);
        orders.setType("mall_shop");
        orders.setState("unpaid");
        orders.setMerchantCode(info.getMerchantCode());
        orders.setUserId(userVipUser.getId());
        orders.setSaleId(userVipUser.getOpenid());
        orders.setQuantity(BigDecimal.ONE);
        orders.setAmount(interestsSpec.getInterestSpecAmount());
        orders.setComments(interestsSpec.getInterestSpecName());
        orders.setDiscount(0);
        save(orders);

        OrderDetails orderDetails = new OrderDetails();
        orderDetails.setOrderCode(orderCode);
        orderDetails.setMerchantCode(info.getMerchantCode());
        orderDetails.setUserId(userVipUser.getId());
        orderDetails.setQuantity(BigDecimal.ONE);
        orderDetails.setAmount(interestsSpec.getInterestSpecAmount());
        orderDetails.setProductionCode(interestsSpec.getInterestSpecCode());
        orderDetails.setProductionName(interestsSpec.getInterestSpecName());
        orderDetails.setProductionCategoryCode(interestsSpec.getInterestSpecType());
        orderDetails.setState("unpaid");
        orderDetails.setType("mall_shop");
        orderDetails.setDiscount(0);
        orderDetailsService.save(orderDetails);

        return orders;
    }

    @Override
    public Orders queryByOrderCode(String orderCode) {
        LambdaQueryWrapper<Orders> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Orders::getOrderCode,orderCode);
        return getOne(queryWrapper);
    }

    @Override
    public void solveData(Orders orders,JsonNode jsonNode) {
        orders.setState("paid");
        updateById(orders);

        OrderDetails orderDetails = orderDetailsService.queryByOrderCode(orders.getOrderCode());
        orderDetails.setState("paid");
        orderDetailsService.updateById(orderDetails);

        PayTrace payTrace = new PayTrace();
        payTrace.setOrderCode(orders.getOrderCode());
        payTrace.setOrderDetailId(orderDetails.getId());
        String payCode = jsonNode.get("transaction_id")+"";
        payTrace.setPayCode(payCode);
        payTrace.setType(orders.getType());
        payTrace.setState(orders.getState());
        payTrace.setSource(orders.getSaleId());
        payTrace.setSourceId(orders.getUserId()+"");
        payTrace.setAmount(orders.getAmount());
        payTraceService.save(payTrace);

        userMapInterestsSpecService.createCard(orders,orderDetails);
    }

    @Override
    public void recordNullOrder(JsonNode jsonNode) {
        PayTrace payTrace = new PayTrace();
        String idStr = IdWorker.getIdStr();
        payTrace.setOrderCode(idStr+"-N");
        String payCode = jsonNode.get("transaction_id")+"";
        payTrace.setPayCode(payCode);
        payTrace.setState("paid");
        JsonNode amount = jsonNode.get("amount");
        String total = amount.get("total")+"";
        payTrace.setAmount(Integer.parseInt(total));
        payTraceService.save(payTrace);
    }
}

package com.ht.order.controller;


import com.fasterxml.jackson.databind.JsonNode;
import com.ht.feignapi.appconstant.AppConstant;
import com.ht.feignapi.result.CheckException;
import com.ht.feignapi.result.ResultTypeEnum;
import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.merchant.service.IInterestsSpecService;
import com.ht.order.entity.Orders;
import com.ht.order.entity.SubmitOrderData;
import com.ht.order.service.IOrdersService;
import com.ht.wechat.WXConstant;
import com.ht.wechat.WeChatPayVersionThreeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 订单主表 前端控制器
 * </p>
 *
 * @author ${author}
 * @since 2025-12-04
 */
@RestController
@RequestMapping("/order")
public class OrdersController {

    private static Logger log = LoggerFactory.getLogger(OrdersController.class);

    @Autowired
    private IOrdersService ordersService;

    @Autowired
    private WeChatPayVersionThreeService weChatPayVersionThreeService;

    @Autowired
    private IInterestsSpecService iInterestsSpecService;

    /**
     * 提交创建订单,返回支付数据
     * @throws Exception
     */
    @PostMapping("/submitOrder")
    public Map submitOrder(@RequestBody SubmitOrderData submitOrderData) throws Exception {
        InterestsSpec interestsSpec = submitOrderData.getInterestsSpec();
        InterestsSpec interestsSpecQuery = iInterestsSpecService.queryByInterestsSpecCode(interestsSpec.getInterestSpecCode());
        if (!AppConstant.SELL_STATE_YES.equals(interestsSpecQuery.getSellState())){
            throw new CheckException(ResultTypeEnum.PRODUCTION_OVERDUE);
        }

        Orders orders = ordersService.createOrder(submitOrderData);
        return weChatPayVersionThreeService.jsApiV3(WXConstant.appid,
                orders.getComments(),
                WXConstant.mchid,
                orders.getOrderCode(),
                WXConstant.NOTIFY_URL,
                Long.parseLong(orders.getAmount()+""),
                orders.getSaleId()
        );
    }

    /**
     * 微信支付异步回调通知
     * 此函数会被执行多次，如果支付状态已经修改为已支付，则下次再调的时候判断是否已经支付，如果已经支付了，则什么也执行
     * @param request
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping(value = "notifyWeiXinPay")
    public Map<String, String> notifyWeiXinPay(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String nonce = request.getHeader("Wechatpay-Nonce");
        log.info("nonce:"+nonce);
        String signature = request.getHeader("Wechatpay-Signature");
        log.info("signature:"+signature);
        String timestamp = request.getHeader("Wechatpay-Timestamp");
        log.info("timestamp:"+timestamp);
        String serial = request.getHeader("Wechatpay-Serial");
        log.info("serial:"+serial);

        Map<String,String> retWXMap = new HashMap<>();
        retWXMap.put("code","FAIL");

        //报文主体获取
        BufferedReader reader = request.getReader();
        String dataStr = "";
        StringBuilder responseBody = new StringBuilder();
        while ((dataStr = reader.readLine()) != null) {
            responseBody.append(dataStr);
        }
        log.info("获取的微信回调的报文主体数据为:"+responseBody);

        //验签
        //构建验签数据
        StringBuilder checkSignData = new StringBuilder();
        //应答时间戳\n
        checkSignData.append(timestamp).append("\n");
        //应答随机串\n
        checkSignData.append(nonce).append("\n");
        //应答报文主体\n
        checkSignData.append(responseBody.toString()).append("\n");

        boolean checkSignFlag = weChatPayVersionThreeService.checkNotifySign(serial, checkSignData.toString(), signature);
        if (!checkSignFlag){
            retWXMap.put("message","验签失败");
            return retWXMap;
        }

        //解密微信业务数据
        JsonNode jsonNode = weChatPayVersionThreeService.decryptWXServerData(responseBody.toString());
        log.info("解密的微信业务数据为:"+jsonNode);

        //验证支付状态 验证支付金额
        //处理业务逻辑
        JsonNode retPayOrder = jsonNode.get("out_trade_no");
        Orders orders = ordersService.queryByOrderCode(retPayOrder+"");
        if (orders==null){
            //记录回调错误
            ordersService.recordNullOrder(retPayOrder);
        }else {
            String state = orders.getState();
            if ("paid".equals(state)){
                retWXMap.put("code","SUCCESS");
                retWXMap.put("message","成功");
                return retWXMap;
            }else {
                //修改状态处理
                ordersService.solveData(orders,jsonNode);
            }
        }

        retWXMap.put("code","SUCCESS");
        retWXMap.put("message","成功");
        return retWXMap;
    }

}


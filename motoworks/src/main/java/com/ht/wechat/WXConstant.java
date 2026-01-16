package com.ht.wechat;

import java.util.HashMap;
import java.util.Map;

public class WXConstant {

    public static final String appid = "13123123123123";
    public static final String secret = "123123123132";
    public static final String mchid = "123123123";

    /**
     * API KEY version3
     */
    public static final String KEY_VERSION_THREE = "123123123123";


    /**
     * 商户证书内容
     */
    public static final String CERT_KEY = "-----BEGIN PRIVATE KEY-----\n" +
            "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDDimWzT1ts+rPn\n" +
            "zaLVxdEumvT26C/HFxeJQQ6puhwwkguYBJ1TkZcuv3tbmE/IkTCmc/fyqcVjb8rD\n" +
            "zEuW6/m2bNtfeAg0GBUXiNkZzW3fZBppWXH8Ed\n" +
            "-----END PRIVATE KEY-----\n";

    /**
     * 商户证书 序列号
     */
    public static final String CERT_SERIAL_NUMBER = "123123123";

    /**
     * 本地业务支付完成回调地址
     */
    public static final String NOTIFY_URL = "https://motoworks-api.jhcloudpay.com/order/notifyWeiXinPay";

    /**
     * 请求微信接口路径 v3版本
     */
    public static final String REQUEST_UNIFIEDORDER_URL = "https://api.mch.weixin.qq.com/v3/pay/transactions/jsapi";

    /**
     * 请求微信 退款 接口路径 v3用
     */
    public static final String REQUEST_REFUND_URL = "https://api.mch.weixin.qq.com/v3/refund/domestic/refunds";


    /**
     * 微信 错误与信息
     */
    public static Map<String,String> WX_CODE_MSG_MAP = new HashMap<String,String>(){

        {
            put("-1","系统繁忙，此时请开发者稍候再试");
            put("40029","code 无效");
            put("45011","频率限制，每个用户每分钟100次");
            put("40226","高风险等级用户，小程序登录拦截 。风险等级详见用户安全解方案");
        }
    };
}

package com.ht.wechat;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.wxpay.sdk.WXPayUtil;

import com.wechat.pay.contrib.apache.httpclient.WechatPayHttpClientBuilder;
import com.wechat.pay.contrib.apache.httpclient.auth.AutoUpdateCertificatesVerifier;
import com.wechat.pay.contrib.apache.httpclient.auth.PrivateKeySigner;
import com.wechat.pay.contrib.apache.httpclient.auth.WechatPay2Credentials;
import com.wechat.pay.contrib.apache.httpclient.auth.WechatPay2Validator;
import com.wechat.pay.contrib.apache.httpclient.util.AesUtil;
import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;
import com.wechat.pay.contrib.apache.httpclient.util.RsaCryptoUtil;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.PrivateKey;
import java.util.HashMap;
import java.util.Map;

@Service
public class WeChatPayVersionThreeService {

    Logger logger = LoggerFactory.getLogger(WeChatPayVersionThreeService.class);

    /**
     * 微信 原生 jsapi 支付 v3版本
     * @param appid
     * @param description
     * @param mchid
     * @param orderCode
     * @param notifyUrl
     * @param money
     * @param openId
     * @return
     * @throws Exception
     */
    public Map jsApiV3(String appid,String description,String mchid,String orderCode,String notifyUrl,Long money,String openId) throws Exception {
        // merchantId商户号。
        // merchantSerialNumber商户API证书的证书序列号。
        // merchantPrivateKey商户API私钥.
        // wechatpayCertificates微信支付平台证书。使用“自动更新证书功能”，而不需要关心平台证书的来龙去脉。

        //商户API私钥
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(
                new ByteArrayInputStream(WXConstant.CERT_KEY.getBytes("utf-8")));

        //不需要传入微信支付证书了  apiV3Key是String格式的API v3密钥
        AutoUpdateCertificatesVerifier verifier = new AutoUpdateCertificatesVerifier(
                new WechatPay2Credentials(WXConstant.mchid, new PrivateKeySigner(WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)),
                WXConstant.KEY_VERSION_THREE.getBytes("utf-8"));

        WechatPayHttpClientBuilder builder = WechatPayHttpClientBuilder.create()
                .withMerchant(WXConstant.mchid, WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)
                .withValidator(new WechatPay2Validator(verifier));


        // 通过WechatPayHttpClientBuilder构造的HttpClient，会自动的处理签名和验签
        CloseableHttpClient httpClient = builder.build();

        HttpPost httpPost = new HttpPost(WXConstant.REQUEST_UNIFIEDORDER_URL);
        httpPost.addHeader("Accept", "application/json");
        httpPost.addHeader("Content-type","application/json; charset=utf-8");

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectMapper objectMapper = new ObjectMapper();

        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("mchid",mchid)
                .put("appid", appid)
                .put("description", description)
                .put("notify_url", notifyUrl)
                .put("out_trade_no", orderCode);
        rootNode.putObject("amount")
                .put("total", money);
        rootNode.putObject("payer")
                .put("openid", openId);

        objectMapper.writeValue(bos, rootNode);

        httpPost.setEntity(new StringEntity(bos.toString("UTF-8"), "UTF-8"));
        CloseableHttpResponse response = httpClient.execute(httpPost);

        String bodyAsString = EntityUtils.toString(response.getEntity());
        logger.info("微信支付返回数据为:"+bodyAsString);
        Map map = JSONObject.parseObject(bodyAsString, Map.class);

        //处理响应前端拉起预支付数据
        if (StringUtils.isEmpty(map.get("prepay_id"))){
            throw new RuntimeException("未返回预支付标识prepay_id");
        }
        String prepayId = map.get("prepay_id").toString();
        //时间戳
        String timeStamp = System.currentTimeMillis()+"";

        //随机字符串
        String nonceStr = WXPayUtil.generateNonceStr();

        //拼装签名内容
        String packageSignStr = packageJsApiVersionThreeSignStr(prepayId,timeStamp,nonceStr);

        //签名数据
        String paySign = RsaCryptoUtil.encryptOAEP(packageSignStr, verifier.getValidCertificate());

        //封装返回前端数据
        return packageJsApiVersionThreeResponse(WXConstant.appid,timeStamp,nonceStr,prepayId,paySign);

    }

    /**
     * 封装微信支付 v3 版本参与 paysign 签名内容
     * @param prePayId
     * @param timeStamp
     * @param nonceStr
     * @return
     */
    public String packageJsApiVersionThreeSignStr(String prePayId,String timeStamp,String nonceStr) {
        StringBuilder stringBuilder = new StringBuilder();
        //appid
        stringBuilder.append(WXConstant.appid).append("\n");
        //时间戳
        stringBuilder.append(timeStamp).append("\n");
        //随机字符串
        stringBuilder.append(nonceStr).append("\n");
        //预支付id
        stringBuilder.append("prepay_id=").append(prePayId).append("\n");

        return stringBuilder.toString();
    }

    /**
     * 封装 微信支付 v3 版本响应前端内容
     * @param appId
     * @param timeStamp
     * @param nonceStr
     * @param prepayId
     * @param paySign
     * @return
     */
    public Map<String, String> packageJsApiVersionThreeResponse(String appId,String timeStamp,String nonceStr,String prepayId,String paySign) {
        HashMap<String, String> jsApiMap = new HashMap<>();
        jsApiMap.put("appId",appId);
        jsApiMap.put("timeStamp",timeStamp);
        jsApiMap.put("nonceStr",nonceStr);
        jsApiMap.put("package","prepay_id="+prepayId);
        jsApiMap.put("signType","RSA");
        jsApiMap.put("paySign",paySign);
        return jsApiMap;
    }

    /**
     * 微信支付 v3 版本 支付异步回调 验签
     * @param serial
     * @param checkData
     * @param signature
     * @return
     * @throws Exception
     */
    public boolean checkNotifySign(String serial,String checkData,String signature) throws Exception {
        //商户API私钥
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(
                new ByteArrayInputStream(WXConstant.CERT_KEY.getBytes("utf-8")));

        //不需要传入微信支付证书了  apiV3Key是String格式的API v3密钥
        AutoUpdateCertificatesVerifier verifier = new AutoUpdateCertificatesVerifier(
                new WechatPay2Credentials(WXConstant.mchid, new PrivateKeySigner(WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)),
                WXConstant.KEY_VERSION_THREE.getBytes("utf-8"));

        return verifier.verify(serial, checkData.getBytes("utf-8"), signature);
    }

    /**
     * 微信支付 v3 版本 支付异步回调 业务数据解密
     * @param responseBody
     * @return
     * @throws Exception
     */
    public JsonNode decryptWXServerData(String responseBody) throws Exception {
        AesUtil aesUtil=new AesUtil(WXConstant.KEY_VERSION_THREE.getBytes("utf-8"));

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(responseBody);

        String associatedData = jsonNode.get("associated_data").textValue();
        String nonce = jsonNode.get("nonce").textValue();
        String ciphertext = jsonNode.get("ciphertext").textValue();

        String decrypt = aesUtil.decryptToString(associatedData.getBytes("utf-8"), nonce.getBytes("utf-8"), ciphertext);

        return objectMapper.readTree(decrypt);
    }

    /**
     * 关闭订单 v3
     * @param orderCode
     * @throws Exception
     */
    public boolean closeOrderVersionThree(String orderCode) throws Exception {
        //商户API私钥
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(
                new ByteArrayInputStream(WXConstant.CERT_KEY.getBytes("utf-8")));

        //不需要传入微信支付证书了  apiV3Key是String格式的API v3密钥
        AutoUpdateCertificatesVerifier verifier = new AutoUpdateCertificatesVerifier(
                new WechatPay2Credentials(WXConstant.mchid, new PrivateKeySigner(WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)),
                WXConstant.KEY_VERSION_THREE.getBytes("utf-8"));

        WechatPayHttpClientBuilder builder = WechatPayHttpClientBuilder.create()
                .withMerchant(WXConstant.mchid, WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)
                .withValidator(new WechatPay2Validator(verifier));


        // 通过WechatPayHttpClientBuilder构造的HttpClient，会自动的处理签名和验签
        CloseableHttpClient httpClient = builder.build();

        HttpPost httpPost = new HttpPost("https://api.mch.weixin.qq.com/v3/pay/transactions/out-trade-no/"+orderCode+"/close");
        httpPost.addHeader("Accept", "application/json");
        httpPost.addHeader("Content-type","application/json; charset=utf-8");

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectMapper objectMapper = new ObjectMapper();

        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("mchid",WXConstant.mchid);

        objectMapper.writeValue(bos, rootNode);

        httpPost.setEntity(new StringEntity(bos.toString("UTF-8"), "UTF-8"));
        CloseableHttpResponse response = httpClient.execute(httpPost);

        //无返回内容 判断响应码为204 则关单成功
        int statusCode = response.getStatusLine().getStatusCode();
        if (statusCode == 204){
            return true;
        }else {
            return false;
        }
    }

    /**
     * 订单查询 v3
     * @param orderCode
     * @throws Exception
     */
    public Map queryOrderVersionThree(String orderCode) throws Exception {
        //商户API私钥
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(
                new ByteArrayInputStream(WXConstant.CERT_KEY.getBytes("utf-8")));

        //不需要传入微信支付证书了  apiV3Key是String格式的API v3密钥
        AutoUpdateCertificatesVerifier verifier = new AutoUpdateCertificatesVerifier(
                new WechatPay2Credentials(WXConstant.mchid, new PrivateKeySigner(WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)),
                WXConstant.KEY_VERSION_THREE.getBytes("utf-8"));

        WechatPayHttpClientBuilder builder = WechatPayHttpClientBuilder.create()
                .withMerchant(WXConstant.mchid, WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)
                .withValidator(new WechatPay2Validator(verifier));


        // 通过WechatPayHttpClientBuilder构造的HttpClient，会自动的处理签名和验签
        CloseableHttpClient httpClient = builder.build();

        HttpGet httpGet = new HttpGet("https://api.mch.weixin.qq.com/v3/pay/transactions/out-trade-no/"+orderCode+"?mchid="+WXConstant.mchid);
        httpGet.addHeader("Accept", "application/json");

        CloseableHttpResponse response = httpClient.execute(httpGet);

        String bodyAsString = EntityUtils.toString(response.getEntity());
        logger.info("微信订单查询响应数据为:"+bodyAsString);
        return JSONObject.parseObject(bodyAsString, Map.class);
    }

    /**
     * 微信支付 v3 退款
     * @param oriOrderCode
     * @param refundOrderCode
     * @param oriTotalMoney
     * @param refundMoney
     * @return
     * @throws Exception
     */
    public Map refundVersionThree(String oriOrderCode,String refundOrderCode,int oriTotalMoney,int refundMoney) throws Exception {
        //商户API私钥
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(
                new ByteArrayInputStream(WXConstant.CERT_KEY.getBytes("utf-8")));

        //不需要传入微信支付证书了  apiV3Key是String格式的API v3密钥
        AutoUpdateCertificatesVerifier verifier = new AutoUpdateCertificatesVerifier(
                new WechatPay2Credentials(WXConstant.mchid, new PrivateKeySigner(WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)),
                WXConstant.KEY_VERSION_THREE.getBytes("utf-8"));

        WechatPayHttpClientBuilder builder = WechatPayHttpClientBuilder.create()
                .withMerchant(WXConstant.mchid, WXConstant.CERT_SERIAL_NUMBER, merchantPrivateKey)
                .withValidator(new WechatPay2Validator(verifier));


        // 通过WechatPayHttpClientBuilder构造的HttpClient，会自动的处理签名和验签
        CloseableHttpClient httpClient = builder.build();

        HttpPost httpPost = new HttpPost(WXConstant.REQUEST_REFUND_URL);
        httpPost.addHeader("Accept", "application/json");
        httpPost.addHeader("Content-type","application/json; charset=utf-8");

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectMapper objectMapper = new ObjectMapper();

        ObjectNode rootNode = objectMapper.createObjectNode();
        rootNode.put("out_trade_no",oriOrderCode)
                .put("out_refund_no", refundOrderCode);
        rootNode.putObject("amount")
                .put("refund", refundMoney)
                .put("total", oriTotalMoney)
                .put("currency", "CNY");


        objectMapper.writeValue(bos, rootNode);

        httpPost.setEntity(new StringEntity(bos.toString("UTF-8"), "UTF-8"));
        CloseableHttpResponse response = httpClient.execute(httpPost);

        String bodyAsString = EntityUtils.toString(response.getEntity());
        logger.info("微信支付返回数据为:"+bodyAsString);
        Map map = JSONObject.parseObject(bodyAsString, Map.class);
        return map;
    }
}

package com.ht.wechat;

import java.util.HashMap;
import java.util.Map;

public class WXConstant {

    public static final String appid = "wxeba063ee6ecc9e58";
    public static final String secret = "d0638914ef112b56f5ae65ad053f612d";
    public static final String mchid = "1735621139";

    /**
     * API KEY version3
     */
    public static final String KEY_VERSION_THREE = "ycdsycdsycdsycdsycdsycds_xx_2025";


    /**
     * 商户证书内容
     */
    public static final String CERT_KEY = "-----BEGIN PRIVATE KEY-----\n" +
            "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDDimWzT1ts+rPn\n" +
            "zaLVxdEumvT26C/HFxeJQQ6puhwwkguYBJ1TkZcuv3tbmE/IkTCmc/fyqcVjb8rD\n" +
            "zEuW6/m2bNtfeAg0GBUXiNkZzW3fZBppWXH8ErHy1T+4FN7mbmI5HRKg3YZUN1qa\n" +
            "OY1Pxdk+1JhdUu/wU3nTgeUhboMjcNUU9P6o5o+OAFvivJuG2bOQyTrHCOKlhIGJ\n" +
            "wzpRKt0SssQRQBQF2YgP/kkZX/1DgF13zUTqOqlZqr74HgvbbJ5LiRsAVZPvGi6p\n" +
            "NXDvJChNKKPPU9Uy4W/VEdOdMSjpVaIm4kHxpWF05gK805tw2c68Q51z2VaQ4QSE\n" +
            "gwzUPJMdAgMBAAECggEBAIAZzKJ5nJV6cB2t071kSLPVhCG03of5EswyOJ7sc8dG\n" +
            "Bh5i94Zl3Lsdan0I/UuSAmMpmgf5PHz2Icm/rs2CbicajWSvyAAIvtiaKFAFCrPM\n" +
            "apkVpdzTioxhM8susRAYxHRSHYARYA0P7mUWywK1xKqqr96DlPjGVws/D5KlSXgP\n" +
            "Lq+NMEet9zkQ1ElKu5sPdA9so/NI+7oCmmS9YF1FvHnrJkhPTQRMfw3SZg0fvbZ/\n" +
            "aUsE1lXzUdQyxaBgKbuLtLHaivPC8Wbibiv1I16PnYYIuRfIPlraX2hzzDB3M0nK\n" +
            "rqtOV5H3VfcVeWtI8VnlGPdRn9QsS/FDwVG269VGB0ECgYEA9goAhpjybKBDGLWu\n" +
            "kNgy64HweyfpC6YQ0BgWw+YtxwKIdCf5pObz0KXT7S+nXUxRUgCOr2k7KEkLFw6M\n" +
            "givawqk12hpISBvmhvdBuougyepy+mqK7Fjtbgr5kAWoiRzwD3x2buke8nK197Dg\n" +
            "ceTdwmMNJ4a4RAL9hgiwFstNzTkCgYEAy3UE5y1J03z8R4o4kufsG76PvuUDS+5l\n" +
            "lUfLILgPpLclMewgtNyz99I9m3EZJKIExVrBEwNFmi61ImbqmF4ZfqGmZ1gL27Rd\n" +
            "LzxNIdlmjoSitKj6Pl955wk+btrzcL9NkIf5ljyDkmyTkYwh7fBzzwa1yr12jV0I\n" +
            "VvdqjtUVGQUCgYBUx/eMafHHeqYEQr7HjKhnPNxYI9WLPQs4GcTmdk+57uaEWC4P\n" +
            "I8JKWIohhjU+0giHoEeKrFFFPX5D0LCcPm5ge5xh7oKPzoVuZo9Qr8KVMWOzZLlA\n" +
            "Xhhavg9nEHwV21HhlDrfVxdh5iNMGbgNpxa/YBBtWV/vl7Qy1pWPFTlXCQKBgHxb\n" +
            "yGVtXySvzpwDtlTFAaJrtf0eigdNbjXyrgwPtTAe6dM72znxdOdTUGjElnO3vGbM\n" +
            "9Bqk81QsnHaspVQAoGCweb/NJ2JhOlv25cZ81ZzjIXh/mIWrYh1/nvOvTQFrTQO8\n" +
            "uSfFUT6csw5RsyN2x7KRDWkgqWf6p3BQxocLY1vpAoGBAJTqb8I0CWcApoZy1GqD\n" +
            "BJ4jxWhF4rD/JSaNfezAGtnTtMhXknENvGVAtmA2FhUcdmth2KhTHPzwaHnsJLjB\n" +
            "v2/Ve3RIJGvZTUVO8UfxbWfbMGuZjMdUy5qn9NR4/91EI/nm8+R1NYIxaa0aLusL\n" +
            "EAjo6foAULTqz2GQXdAuSQmd\n" +
            "-----END PRIVATE KEY-----\n";

    /**
     * 商户证书 序列号
     */
    public static final String CERT_SERIAL_NUMBER = "6FFA070CA34941D3F92E146B7DE424E8A9D86CC9";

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

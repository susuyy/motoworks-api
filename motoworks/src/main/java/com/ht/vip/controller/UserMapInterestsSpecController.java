package com.ht.vip.controller;


import com.ht.feignapi.result.CheckException;
import com.ht.feignapi.result.ResultTypeEnum;
import com.ht.feignapi.util.QrCodeUtils;
import com.ht.merchant.entity.CardUseTrace;
import com.ht.merchant.service.ICardUseTraceService;
import com.ht.vip.entity.ReqWXUserData;
import com.ht.vip.entity.UseCodeData;
import com.ht.vip.entity.UserMapInterestsSpec;
import com.ht.vip.entity.UserVipUser;
import com.ht.vip.entity.WxUser;
import com.ht.vip.service.IUserMapInterestsSpecService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 用户，卡绑定关系 前端控制器
 * </p>
 *
 * @author ${author}
 * @since 2025-11-06
 */
@RestController
@RequestMapping("/vip/user-map-interests-spec")
public class UserMapInterestsSpecController {

    @Autowired
    private IUserMapInterestsSpecService userMapInterestsSpecService;

    @Autowired
    private ICardUseTraceService cardUseTraceService;

    /**
     * 我的优惠券列表
     * @param userMapInterestsSpec
     * @return
     * @throws Exception
     */
    @PostMapping("/myList")
    public List<UserMapInterestsSpec> myList(@RequestBody UserMapInterestsSpec userMapInterestsSpec) throws Exception {
        return userMapInterestsSpecService.myList(userMapInterestsSpec);
    }

    /**
     * 券二维码横撑
     * @param userMapInterestsSpec
     * @return
     * @throws Exception
     */
    @PostMapping("/qrcode/generate")
    public String qrCodeGenerate(@RequestBody UserMapInterestsSpec userMapInterestsSpec) throws Exception {
        String qrCode = QrCodeUtils.creatRrCode(userMapInterestsSpec.getInterestsSpecNo(), 200, 200);
        String replace = qrCode.replace("\r\n", "");
        String replaceOne = replace.replace("\n", "");
        String replaceTwo = replaceOne.replace("\r", "");
        return replaceTwo;
    }

    /**
     * 商家使用核销券
     * @param useCodeData
     * @throws Exception
     */
    @PostMapping("/useCheckQrCode")
    public void useCheckQrCode(@RequestBody UseCodeData useCodeData) throws Exception {
        String merchantCode = useCodeData.getMerchantCode();
        String qrCodeNo = useCodeData.getQrCodeNo();

        UserMapInterestsSpec userMapInterestsSpec = userMapInterestsSpecService.queryByInterestsSpecNo(qrCodeNo);

        String merchantCodeCard = userMapInterestsSpec.getMerchantCode();
        if (!merchantCodeCard.equals(merchantCode)){
            throw new CheckException(ResultTypeEnum.MERCHANT_CODE_ERROR);
        }

        userMapInterestsSpec.setState("used");
        userMapInterestsSpecService.updateById(userMapInterestsSpec);

        CardUseTrace cardUseTrace = new CardUseTrace();
        BeanUtils.copyProperties(userMapInterestsSpec,cardUseTrace);
        cardUseTrace.setUseDate(new Date());
        cardUseTraceService.save(cardUseTrace);

    }
}


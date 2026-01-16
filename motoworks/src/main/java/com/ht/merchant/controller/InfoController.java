package com.ht.merchant.controller;


import com.ht.feignapi.util.DistanceCalculator;
import com.ht.merchant.entity.CalculationsData;
import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.merchant.service.IInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * <p>
 * 商户信息表 前端控制器
 * </p>
 *
 * @author ${author}
 * @since 2025-10-24
 */
@RestController
@RequestMapping("/merchant/info")
public class InfoController {

    @Autowired
    private IInfoService iInfoService;

    /**
     * 返回地图展示推荐商家
     * @param calculationsData
     * @return
     * @throws Exception
     */
    @PostMapping("/mapMchList")
    public List<Info> mapMchList(@RequestBody CalculationsData calculationsData) throws Exception {
        double myLatitude = Double.parseDouble(calculationsData.getMyLatitude());
        double myLongitude = Double.parseDouble(calculationsData.getMyLongitude());

        List<Info> infos = iInfoService.mapMchList(calculationsData);

        List<Info> retList = new ArrayList<>();

        Info myself = new Info();
        myself.setId(1L);
        myself.setMerchantName("自身位置");
        myself.setLongitude(calculationsData.getMyLongitude());
        myself.setLatitude(calculationsData.getMyLatitude());
        myself.setMerchantAddress("自身位置");
        retList.add(myself);

        for (Info info : infos) {
            double endLatitude = Double.parseDouble(info.getLatitude());
            double endLongitude = Double.parseDouble(info.getLongitude());
            double distance = DistanceCalculator.calculateDistance(myLatitude, myLongitude, endLatitude, endLongitude);
            info.setDistance(distance);
        }
        infos.sort(Comparator.comparingDouble(Info::getDistance));

        int endIndex = Math.min(infos.size(), 3);
        List<Info> list = infos.subList(0, endIndex);

        for (Info info : list) {
            retList.add(info);
        }

        return retList;
    }

    /**
     * 商家服务券展示
     * @return
     * @throws Exception
     */
    @PostMapping("/merchantCouponList")
    public List<Info> merchantCouponList() throws Exception {
        List<Info> list = iInfoService.merchantCouponList();
        for (Info info : list) {
            List<InterestsSpec> interestsSpecList = info.getInterestsSpecList();
            for (InterestsSpec interestsSpec : interestsSpecList) {
                solveGradientStyle(interestsSpec);
            }
        }
        return list;
    }

    private String solveGradientStyle(InterestsSpec interestsSpec) {
        String gradientStyle = "";
        Integer num = interestsSpec.getInterestSpecAmount();
        // 根据金额区间设置渐变背景
        if (num >= 0 && num <= 10) {
            gradientStyle = "background: linear-gradient(to bottom, #D8ECFF,#3E85C5);"; // 蓝
        } else if (num >= 11 && num <= 20) {
            gradientStyle = "background: linear-gradient(to bottom, #F7ECDF,#F89B31);"; // 橙
        } else if (num >= 21 && num <= 50) {
            gradientStyle = "background: linear-gradient(to bottom, #E0F7DF,#56BA50);"; // 绿
        } else if (num > 50) {
            gradientStyle = "background: linear-gradient(to bottom, #F7F1DF,#FADD42);"; // 浅红→深红
        } else {
            gradientStyle = "background: linear-gradient(to bottom, #D8ECFF,#3E85C5);"; // 默认样式
        }
        interestsSpec.setGradientStyle(gradientStyle);
        return gradientStyle;
    }


}


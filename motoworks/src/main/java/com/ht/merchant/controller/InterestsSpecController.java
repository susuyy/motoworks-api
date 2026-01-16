package com.ht.merchant.controller;


import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsDetail;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.merchant.service.IInfoService;
import com.ht.merchant.service.IInterestsSpecService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ${author}
 * @since 2025-10-30
 */
@RestController
@RequestMapping("/merchant/interests-spec")
public class InterestsSpecController {

    @Autowired
    private IInterestsSpecService iInterestsSpecService;

    @Autowired
    private IInfoService iInfoService;

    /**
     * 详情页数据
     * @param interestsSpec
     * @return
     * @throws Exception
     */
    @PostMapping("/interestsByCode")
    public InterestsDetail merchantCouponList(@RequestBody InterestsSpec interestsSpec) throws Exception {
        InterestsSpec interestsSpecQuery = iInterestsSpecService.queryByInterestsSpecCode(interestsSpec.getInterestSpecCode());
        Info info = iInfoService.queryByMerchantCode(interestsSpecQuery.getMerchantCode());
        InterestsDetail interestsDetail = new InterestsDetail();
        interestsDetail.setInterestsSpec(interestsSpecQuery);
        interestsDetail.setInfo(info);
        return interestsDetail;
    }


}


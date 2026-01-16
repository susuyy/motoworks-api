package com.ht.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ht.feignapi.appconstant.AppConstant;
import com.ht.merchant.entity.CalculationsData;
import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.merchant.mapper.InfoMapper;
import com.ht.merchant.service.IInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ht.merchant.service.IInterestsSpecService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 商户信息表 服务实现类
 * </p>
 *
 * @author ${author}
 * @since 2025-10-24
 */
@Service
public class InfoServiceImpl extends ServiceImpl<InfoMapper, Info> implements IInfoService {


    @Autowired
    private IInterestsSpecService iInterestsSpecService;

    @Override
    public List<Info> mapMchList(CalculationsData calculationsData) {
        LambdaQueryWrapper<Info> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Info::getMapMch, AppConstant.MAP_MCH_YES);
        return list(queryWrapper);
    }

    @Override
    public List<Info> merchantCouponList() {
        LambdaQueryWrapper<Info> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Info::getMerchantStatus, AppConstant.MERCHANT_STATUS_USE);
        queryWrapper.orderByDesc(Info::getSortFlag);
        List<Info> list = list(queryWrapper);
        for (Info info : list) {
            List<InterestsSpec> interestsSpecs =iInterestsSpecService.queryByMerchantCode(info.getMerchantCode());
            info.setInterestsSpecList(interestsSpecs);
        }
        list.removeIf(info -> (info.getInterestsSpecList()==null|| info.getInterestsSpecList().size()<1));
        return list;
    }

    @Override
    public Info queryByMerchantCode(String merchantCode) {
        LambdaQueryWrapper<Info> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Info::getMerchantCode, merchantCode);
        return getOne(queryWrapper);
    }

    @Override
    public Info queryByMerchantAccount(String account) {
        LambdaQueryWrapper<Info> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Info::getMerchantUserAccount, account);
        return getOne(queryWrapper);
    }
}

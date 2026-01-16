package com.ht.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.api.R;
import com.ht.feignapi.appconstant.AppConstant;
import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.merchant.mapper.InterestsSpecMapper;
import com.ht.merchant.service.IInterestsSpecService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ${author}
 * @since 2025-10-30
 */
@Service
public class InterestsSpecServiceImpl extends ServiceImpl<InterestsSpecMapper, InterestsSpec> implements IInterestsSpecService {

    @Override
    public List<InterestsSpec> queryByMerchantCode(String merchantCode) {
        LambdaQueryWrapper<InterestsSpec> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(InterestsSpec::getMerchantCode, merchantCode);
        queryWrapper.eq(InterestsSpec::getSellState, AppConstant.SELL_STATE_YES);
        queryWrapper.ge(InterestsSpec::getQuantity, 1);
        queryWrapper.orderByDesc(InterestsSpec::getCreateAt);
        return list(queryWrapper);
    }

    @Override
    public InterestsSpec queryByInterestsSpecCode(String interestSpecCode) {
        LambdaQueryWrapper<InterestsSpec> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(InterestsSpec::getInterestSpecCode, interestSpecCode);
        return getOne(queryWrapper);
    }
}

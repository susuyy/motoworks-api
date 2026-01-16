package com.ht.vip.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.ht.feignapi.util.StringGeneralUtil;
import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.merchant.service.IInfoService;
import com.ht.merchant.service.IInterestsService;
import com.ht.merchant.service.IInterestsSpecService;
import com.ht.order.entity.OrderDetails;
import com.ht.order.entity.Orders;
import com.ht.vip.entity.UserMapInterestsSpec;
import com.ht.vip.entity.UserVipUser;
import com.ht.vip.mapper.UserMapInterestsSpecMapper;
import com.ht.vip.service.IUserMapInterestsSpecService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 用户，卡绑定关系 服务实现类
 * </p>
 *
 * @author ${author}
 * @since 2025-11-06
 */
@Service
public class UserMapInterestsSpecServiceImpl extends ServiceImpl<UserMapInterestsSpecMapper, UserMapInterestsSpec> implements IUserMapInterestsSpecService {

    @Autowired
    private IInfoService iInfoService;

    @Autowired
    private IInterestsSpecService iInterestsSpecService;

    @Override
    public List<UserMapInterestsSpec> myList(UserMapInterestsSpec userMapInterestsSpec) {
        LambdaQueryWrapper<UserMapInterestsSpec> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserMapInterestsSpec::getUserOpenId,userMapInterestsSpec.getUserOpenId());

        if (StringGeneralUtil.checkNotNull(userMapInterestsSpec.getState())){
            queryWrapper.eq(UserMapInterestsSpec::getState,userMapInterestsSpec.getState());
        }

        return list(queryWrapper);
    }

    @Override
    public UserMapInterestsSpec queryByInterestsSpecNo(String qrCodeNo) {
        LambdaQueryWrapper<UserMapInterestsSpec> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(UserMapInterestsSpec::getInterestsSpecNo,qrCodeNo);
        return getOne(queryWrapper);
    }

    @Override
    public void createCard(Orders orders, OrderDetails orderDetails) {
        InterestsSpec interestsSpec = iInterestsSpecService.queryByInterestsSpecCode(orderDetails.getProductionCode());


        UserMapInterestsSpec userMapInterestsSpec = new UserMapInterestsSpec();
        userMapInterestsSpec.setUserOpenId(orders.getSaleId());
        userMapInterestsSpec.setUserId(orders.getUserId());
        userMapInterestsSpec.setMerchantCode(orders.getMerchantCode());

        Info info = iInfoService.queryByMerchantCode(orders.getMerchantCode());
        userMapInterestsSpec.setMerchantName(info.getMerchantName());

        userMapInterestsSpec.setInterestsSpecCode(interestsSpec.getInterestSpecCode());
        userMapInterestsSpec.setInterestsSpecName(interestsSpec.getInterestSpecName());
        userMapInterestsSpec.setInterestsSpecType(interestsSpec.getInterestSpecType());
        userMapInterestsSpec.setInterestsSpecNo(IdWorker.getIdStr());
        userMapInterestsSpec.setFaceValue("1");
        userMapInterestsSpec.setState("un_used");
        userMapInterestsSpec.setInterestsCode(interestsSpec.getInterestCode());
        save(userMapInterestsSpec);
    }
}

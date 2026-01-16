package com.ht.merchant.service;

import com.ht.merchant.entity.CalculationsData;
import com.ht.merchant.entity.Info;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 商户信息表 服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-10-24
 */
public interface IInfoService extends IService<Info> {

    List<Info> mapMchList(CalculationsData calculationsData);

    List<Info> merchantCouponList();

    Info queryByMerchantCode(String merchantCode);

    Info queryByMerchantAccount(String account);

}

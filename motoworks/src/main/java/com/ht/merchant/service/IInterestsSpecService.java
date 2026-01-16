package com.ht.merchant.service;

import com.ht.merchant.entity.InterestsSpec;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ${author}
 * @since 2025-10-30
 */
public interface IInterestsSpecService extends IService<InterestsSpec> {

    List<InterestsSpec> queryByMerchantCode(String merchantCode);

    InterestsSpec queryByInterestsSpecCode(String interestSpecCode);

}

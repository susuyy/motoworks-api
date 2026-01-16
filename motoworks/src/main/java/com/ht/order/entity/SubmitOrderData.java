package com.ht.order.entity;

import com.ht.merchant.entity.Info;
import com.ht.merchant.entity.InterestsSpec;
import com.ht.vip.entity.UserVipUser;
import lombok.Data;

import java.io.Serializable;

@Data
public class SubmitOrderData implements Serializable {

    private InterestsSpec interestsSpec;

    private OrderUserData orderUserData;

    private Info info;
}

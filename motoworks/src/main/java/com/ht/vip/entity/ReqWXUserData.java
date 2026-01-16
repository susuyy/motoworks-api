package com.ht.vip.entity;

import lombok.Data;

@Data
public class ReqWXUserData {

    private String code;

    private WxUser userInfo;
}

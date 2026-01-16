package com.ht.feignapi.admin.entity;

import lombok.Data;



/**
 * @author: zheng weiguang
 * @Date: 2020/6/17 10:11
 */
@Data
public class LoginVo {
    private String userName;

    private String password;

    private String merchantCode;
}

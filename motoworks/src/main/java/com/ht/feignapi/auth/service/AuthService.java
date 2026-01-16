package com.ht.feignapi.auth.service;


import com.ht.auth2.entity.RetServiceData;
import com.ht.auth2.entity.UserUsers;

public interface AuthService {



    /**
     * m-auth2创建用户
     * @param userUsers
     * @return
     */
    RetServiceData register(UserUsers userUsers);



}

package com.ht.feignapi.auth.service.impl;


import com.ht.feignapi.auth.client.AuthClientService;
import com.ht.auth2.entity.*;
import com.ht.feignapi.auth.service.AuthService;
import com.ht.feignapi.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuthServiceImpl implements AuthService {


    @Autowired
    private AuthClientService authClient;



    /**
     * 用户注册 auth
     * @param userUsers
     * @return
     */
    @Override
    public RetServiceData register(UserUsers userUsers) {
        RetServiceData register = authClient.register(userUsers);
        return register;
    }

}

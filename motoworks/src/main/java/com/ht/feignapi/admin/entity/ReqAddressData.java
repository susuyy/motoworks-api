package com.ht.feignapi.admin.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class ReqAddressData implements Serializable {

    private String addressStr;
}

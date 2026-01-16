package com.ht.vip.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class UseCodeData implements Serializable {

    /**
     * 券码
     */
    private String qrCodeNo;

    /**
     * 商户号
     */
    private String merchantCode;
}

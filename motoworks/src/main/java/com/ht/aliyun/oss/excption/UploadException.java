package com.ht.aliyun.oss.excption;

import lombok.Data;

/**
 * @author: zheng weiguang
 * @Date: 2021/2/22 10:55
 */
@Data
public class UploadException extends RuntimeException{

    private Integer code;

    public UploadException(String msg){
        super(msg);
        this.code = 10103;
    }
}

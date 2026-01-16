package com.ht.merchant.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author ${author}
 * @since 2025-10-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("merchant_interests")
public class Interests implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 权益编码
     */
    private String interestCode;

    /**
     * 权益名称
     */
    private String interestName;

    /**
     * 权益类别
     */
    private String interestType;

    /**
     * 权益大类主图片
     */
    private String interestMasterImg;

    /**
     * 权益主大类描述
     */
    private String interestMasterDesc;

    /**
     * 归属商家
     */
    private String merchantCode;

    /**
     * 归属商家名称
     */
    private String merchantName;

    /**
     * 上下架状态
     */
    private String sellState;

    private Date createAt;

    private Date updateAt;


}

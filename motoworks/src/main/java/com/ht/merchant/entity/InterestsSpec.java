package com.ht.merchant.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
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
@TableName("merchant_interests_spec")
public class InterestsSpec implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 权益子编码
     */
    private String interestSpecCode;

    /**
     * 权益子类别
     */
    private String interestSpecType;

    /**
     * 权益主编码
     */
    private String interestCode;

    /**
     * 权益主类别
     */
    private String interestType;

    /**
     * 购买权益金额
     */
    private Integer interestSpecAmount;

    /**
     * 权益子名称
     */
    private String interestSpecName;

    /**
     * 权益图
     */
    private String interestSpecImg;

    private String interestSpecImgExt1;

    private String interestSpecImgExt2;

    private String interestSpecImgExt3;

    /**
     * 权益描述
     */
    private String interestSpecDesc;

    private String interestSpecDescExt1;

    private String interestSpecDescExt2;

    private String interestSpecDescExt3;

    /**
     * 上下架状态
     */
    private String sellState;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 原始数量
     */
    private Integer allQuantity;

    /**
     * 商户编码
     */
    private String merchantCode;

    private Date createAt;

    private Date updateAt;

    @TableField(exist = false)
    private String gradientStyle;


}

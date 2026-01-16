package com.ht.merchant.entity;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 用户，卡绑定关系
 * </p>
 *
 * @author ${author}
 * @since 2025-12-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class CardUseTrace implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 用户openid
     */
    private String userOpenId;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 商户编码
     */
    private String merchantCode;

    /**
     * 归属商家名称
     */
    private String merchantName;

    /**
     * 卡编码
     */
    private String interestsSpecCode;

    /**
     * 卡名称
     */
    private String interestsSpecName;

    /**
     * 卡类型(计次券,金额券,满减券,折扣券)
     */
    private String interestsSpecType;

    /**
     * 具体卡号
     */
    private String interestsSpecNo;

    /**
     * 卡分类编码
     */
    private String categoryCode;

    /**
     * 卡分类名称
     */
    private String categoryName;

    /**
     * 卡面值（计次卡有用）
     */
    private String faceValue;

    /**
     * 卡分配状态
     */
    private String state;

    /**
     * 卡分配类型
     */
    private String type;

    /**
     * 预约状态
     */
    private String reservationState;

    private String interestsCode;

    private String interestsType;

    /**
     * 卡券来源标识(商城购买来源 使用order_detatil的id)
     */
    private String refSourceKey;

    /**
     * 操作人员
     */
    private String operator;

    private Date createAt;

    private Date updateAt;

    /**
     * 核销日期
     */
    private Date useDate;


}

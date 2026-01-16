package com.ht.merchant.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 商户信息表
 * </p>
 *
 * @author ${author}
 * @since 2025-10-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("merchant_info")
public class Info implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 入网时间
     */
    private String joinDate;

    /**
     * 商户号
     */
    private String merchantCode;

    /**
     * 商户名
     */
    private String merchantName;

    /**
     * 商户状态
     */
    private String merchantStatus;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 商户详细地址
     */
    private String merchantAddress;

    /**
     * 联系手机
     */
    private String contactPhone;

    /**
     * 负责人/法人
     */
    private String legalPerson;

    /**
     * 1-是 2-不是
     */
    private String mapMch;

    private String categoryCode;

    private Date createAt;

    private Date updateAt;

    @TableField(exist = false)
    private double distance;

    @TableField(exist = false)
    private List<InterestsSpec> interestsSpecList;

    private Integer sortFlag;

    private String merchantUserAccount;

    private String merchantUserId;


//    @TableField(exist = false)
//    private boolean expanded;
//
//    @TableField(exist = false)
//    private Integer remainingCount;

}

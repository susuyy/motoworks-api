package com.ht.auth2.entity;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;

import com.alibaba.fastjson.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author ${author}
 * @since 2020-07-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class UserMapGroupRole implements Serializable {

    private static final long serialVersionUID=1L;

    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 角色编码
     */
    private String roleCode;

    /**
     * 状态
     */
    private String state;

    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    private Date createAt;

    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    private Date updateAt;


}

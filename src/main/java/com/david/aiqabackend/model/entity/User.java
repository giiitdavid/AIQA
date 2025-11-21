package com.david.aiqabackend.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 用戶
 *


 */
@TableName(value = "user")
@Data
public class User implements Serializable {

    /**
     * id
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 用戶賬號
     */
    private String userAccount;

    /**
     * 用戶密碼
     */
    private String userPassword;

    /**
     * 開放平臺id
     */
    private String unionId;

    /**
     * 公衆號openId
     */
    private String mpOpenId;

    /**
     * 用戶暱稱
     */
    private String userName;

    /**
     * 用戶頭像
     */
    private String userAvatar;

    /**
     * 用戶簡介
     */
    private String userProfile;

    /**
     * 用戶角色：user/admin/ban
     */
    private String userRole;

    /**
     * 創建時間
     */
    private Date createTime;

    /**
     * 更新時間
     */
    private Date updateTime;

    /**
     * 是否刪除
     */
    @TableLogic
    private Integer isDelete;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
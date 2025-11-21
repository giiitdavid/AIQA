package com.david.aiqabackend.model.vo;

import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 已登錄用戶視圖（脫敏）
 *


 **/
@Data
public class LoginUserVO implements Serializable {

    /**
     * 用戶 id
     */
    private Long id;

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

    private static final long serialVersionUID = 1L;
}
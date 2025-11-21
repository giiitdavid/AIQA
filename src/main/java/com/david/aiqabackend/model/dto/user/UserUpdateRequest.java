package com.david.aiqabackend.model.dto.user;

import java.io.Serializable;
import lombok.Data;

/**
 * 用戶更新請求
 *


 */
@Data
public class UserUpdateRequest implements Serializable {
    /**
     * id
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
     * 簡介
     */
    private String userProfile;

    /**
     * 用戶角色：user/admin/ban
     */
    private String userRole;

    private static final long serialVersionUID = 1L;
}
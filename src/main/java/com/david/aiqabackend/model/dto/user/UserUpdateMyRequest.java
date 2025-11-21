package com.david.aiqabackend.model.dto.user;

import java.io.Serializable;
import lombok.Data;

/**
 * 用戶更新個人信息請求
 *


 */
@Data
public class UserUpdateMyRequest implements Serializable {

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

    private static final long serialVersionUID = 1L;
}
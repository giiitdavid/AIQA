package com.david.aiqabackend.model.dto.user;

import java.io.Serializable;
import lombok.Data;

/**
 * 用戶創建請求
 *


 */
@Data
public class UserAddRequest implements Serializable {

    /**
     * 用戶暱稱
     */
    private String userName;

    /**
     * 賬號
     */
    private String userAccount;

    /**
     * 用戶頭像
     */
    private String userAvatar;

    /**
     * 用戶角色: user, admin
     */
    private String userRole;

    private static final long serialVersionUID = 1L;
}
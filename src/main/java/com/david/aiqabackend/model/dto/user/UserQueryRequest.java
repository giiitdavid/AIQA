package com.david.aiqabackend.model.dto.user;

import com.david.aiqabackend.common.PageRequest;

import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 用戶查詢請求
 *


 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserQueryRequest extends PageRequest implements Serializable {
    /**
     * id
     */
    private Long id;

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
     * 簡介
     */
    private String userProfile;

    /**
     * 用戶角色：user/admin/ban
     */
    private String userRole;

    private static final long serialVersionUID = 1L;
}
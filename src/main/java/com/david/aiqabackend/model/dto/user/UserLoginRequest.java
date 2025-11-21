package com.david.aiqabackend.model.dto.user;

import java.io.Serializable;
import lombok.Data;

/**
 * 用戶登錄請求
 *


 */
@Data
public class UserLoginRequest implements Serializable {

    private static final long serialVersionUID = 3191241716373120793L;

    private String userAccount;

    private String userPassword;
}

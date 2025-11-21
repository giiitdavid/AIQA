package com.david.aiqabackend.model.dto.user;

import java.io.Serializable;
import lombok.Data;

/**
 * 用戶註冊請求體
 *


 */
@Data
public class UserRegisterRequest implements Serializable {

    private static final long serialVersionUID = 3191241716373120793L;

    private String userAccount;

    private String userPassword;

    private String checkPassword;
}

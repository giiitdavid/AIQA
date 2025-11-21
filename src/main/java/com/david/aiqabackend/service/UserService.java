package com.david.aiqabackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.david.aiqabackend.model.dto.user.UserQueryRequest;
import com.david.aiqabackend.model.entity.User;
import com.david.aiqabackend.model.vo.LoginUserVO;
import com.david.aiqabackend.model.vo.UserVO;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;

/**
 * 用戶服務
 *


 */
public interface UserService extends IService<User> {

    /**
     * 用戶註冊
     *
     * @param userAccount   用戶賬戶
     * @param userPassword  用戶密碼
     * @param checkPassword 校驗密碼
     * @return 新用戶 id
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 用戶登錄
     *
     * @param userAccount  用戶賬戶
     * @param userPassword 用戶密碼
     * @param request
     * @return 脫敏後的用戶信息
     */
    LoginUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 用戶登錄（微信開放平臺）
     *
     * @param wxOAuth2UserInfo 從微信獲取的用戶信息
     * @param request
     * @return 脫敏後的用戶信息
     */
    LoginUserVO userLoginByMpOpen(WxOAuth2UserInfo wxOAuth2UserInfo, HttpServletRequest request);

    /**
     * 獲取當前登錄用戶
     *
     * @param request
     * @return
     */
    User getLoginUser(HttpServletRequest request);

    /**
     * 獲取當前登錄用戶（允許未登錄）
     *
     * @param request
     * @return
     */
    User getLoginUserPermitNull(HttpServletRequest request);

    /**
     * 是否爲管理員
     *
     * @param request
     * @return
     */
    boolean isAdmin(HttpServletRequest request);

    /**
     * 是否爲管理員
     *
     * @param user
     * @return
     */
    boolean isAdmin(User user);

    /**
     * 用戶註銷
     *
     * @param request
     * @return
     */
    boolean userLogout(HttpServletRequest request);

    /**
     * 獲取脫敏的已登錄用戶信息
     *
     * @return
     */
    LoginUserVO getLoginUserVO(User user);

    /**
     * 獲取脫敏的用戶信息
     *
     * @param user
     * @return
     */
    UserVO getUserVO(User user);

    /**
     * 獲取脫敏的用戶信息
     *
     * @param userList
     * @return
     */
    List<UserVO> getUserVO(List<User> userList);

    /**
     * 獲取查詢條件
     *
     * @param userQueryRequest
     * @return
     */
    QueryWrapper<User> getQueryWrapper(UserQueryRequest userQueryRequest);

}

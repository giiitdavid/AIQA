package com.david.aiqabackend.controller;

import com.david.aiqabackend.common.BaseResponse;
import com.david.aiqabackend.common.ErrorCode;
import com.david.aiqabackend.exception.BusinessException;
import com.david.aiqabackend.common.ResultUtils;
import com.david.aiqabackend.model.dto.postthumb.PostThumbAddRequest;
import com.david.aiqabackend.model.entity.User;
import com.david.aiqabackend.service.PostThumbService;
import com.david.aiqabackend.service.UserService;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 帖子點贊接口
 *


 */
@RestController
@RequestMapping("/post_thumb")
@Slf4j
public class PostThumbController {

    @Resource
    private PostThumbService postThumbService;

    @Resource
    private UserService userService;

    /**
     * 點贊 / 取消點贊
     *
     * @param postThumbAddRequest
     * @param request
     * @return resultNum 本次點贊變化數
     */
    @PostMapping("/")
    public BaseResponse<Integer> doThumb(@RequestBody PostThumbAddRequest postThumbAddRequest,
                                         HttpServletRequest request) {
        if (postThumbAddRequest == null || postThumbAddRequest.getPostId() <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        // 登錄才能點贊
        final User loginUser = userService.getLoginUser(request);
        long postId = postThumbAddRequest.getPostId();
        int result = postThumbService.doPostThumb(postId, loginUser);
        return ResultUtils.success(result);
    }

}

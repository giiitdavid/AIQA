package com.david.aiqabackend.service;

import com.david.aiqabackend.model.entity.PostThumb;
import com.baomidou.mybatisplus.extension.service.IService;
import com.david.aiqabackend.model.entity.User;

/**
 * 帖子點贊服務
 *


 */
public interface PostThumbService extends IService<PostThumb> {

    /**
     * 點贊
     *
     * @param postId
     * @param loginUser
     * @return
     */
    int doPostThumb(long postId, User loginUser);

    /**
     * 帖子點贊（內部服務）
     *
     * @param userId
     * @param postId
     * @return
     */
    int doPostThumbInner(long userId, long postId);
}

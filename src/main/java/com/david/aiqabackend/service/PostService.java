package com.david.aiqabackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.david.aiqabackend.model.dto.post.PostQueryRequest;
import com.david.aiqabackend.model.entity.Post;
import com.david.aiqabackend.model.vo.PostVO;
import javax.servlet.http.HttpServletRequest;

/**
 * 帖子服務
 *


 */
public interface PostService extends IService<Post> {

    /**
     * 校驗
     *
     * @param post
     * @param add
     */
    void validPost(Post post, boolean add);

    /**
     * 獲取查詢條件
     *
     * @param postQueryRequest
     * @return
     */
    QueryWrapper<Post> getQueryWrapper(PostQueryRequest postQueryRequest);

    /**
     * 從 ES 查詢
     *
     * @param postQueryRequest
     * @return
     */
    Page<Post> searchFromEs(PostQueryRequest postQueryRequest);

    /**
     * 獲取帖子封裝
     *
     * @param post
     * @param request
     * @return
     */
    PostVO getPostVO(Post post, HttpServletRequest request);

    /**
     * 分頁獲取帖子封裝
     *
     * @param postPage
     * @param request
     * @return
     */
    Page<PostVO> getPostVOPage(Page<Post> postPage, HttpServletRequest request);
}

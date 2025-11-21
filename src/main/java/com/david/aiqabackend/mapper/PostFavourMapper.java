package com.david.aiqabackend.mapper;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.david.aiqabackend.model.entity.Post;
import com.david.aiqabackend.model.entity.PostFavour;
import org.apache.ibatis.annotations.Param;

/**
 * 帖子收藏數據庫操作
 *


 */
public interface PostFavourMapper extends BaseMapper<PostFavour> {

    /**
     * 分頁查詢收藏帖子列表
     *
     * @param page
     * @param queryWrapper
     * @param favourUserId
     * @return
     */
    Page<Post> listFavourPostByPage(IPage<Post> page, @Param(Constants.WRAPPER) Wrapper<Post> queryWrapper,
            long favourUserId);

}





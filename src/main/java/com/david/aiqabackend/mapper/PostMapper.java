package com.david.aiqabackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.david.aiqabackend.model.entity.Post;
import java.util.Date;
import java.util.List;

/**
 * 帖子數據庫操作
 *


 */
public interface PostMapper extends BaseMapper<Post> {

    /**
     * 查詢帖子列表（包括已被刪除的數據）
     */
    List<Post> listPostWithDelete(Date minUpdateTime);

}





package com.david.aiqabackend.model.dto.postfavour;

import com.david.aiqabackend.common.PageRequest;
import com.david.aiqabackend.model.dto.post.PostQueryRequest;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 帖子收藏查詢請求
 *


 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PostFavourQueryRequest extends PageRequest implements Serializable {

    /**
     * 帖子查詢請求
     */
    private PostQueryRequest postQueryRequest;

    /**
     * 用戶 id
     */
    private Long userId;

    private static final long serialVersionUID = 1L;
}
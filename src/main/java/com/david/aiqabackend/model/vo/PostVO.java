package com.david.aiqabackend.model.vo;

import cn.hutool.json.JSONUtil;
import com.david.aiqabackend.model.entity.Post;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import lombok.Data;
import org.springframework.beans.BeanUtils;

/**
 * 帖子視圖
 *


 */
@Data
public class PostVO implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 標題
     */
    private String title;

    /**
     * 內容
     */
    private String content;

    /**
     * 點贊數
     */
    private Integer thumbNum;

    /**
     * 收藏數
     */
    private Integer favourNum;

    /**
     * 創建用戶 id
     */
    private Long userId;

    /**
     * 創建時間
     */
    private Date createTime;

    /**
     * 更新時間
     */
    private Date updateTime;

    /**
     * 標籤列表
     */
    private List<String> tagList;

    /**
     * 創建人信息
     */
    private UserVO user;

    /**
     * 是否已點贊
     */
    private Boolean hasThumb;

    /**
     * 是否已收藏
     */
    private Boolean hasFavour;

    /**
     * 包裝類轉對象
     *
     * @param postVO
     * @return
     */
    public static Post voToObj(PostVO postVO) {
        if (postVO == null) {
            return null;
        }
        Post post = new Post();
        BeanUtils.copyProperties(postVO, post);
        List<String> tagList = postVO.getTagList();
        post.setTags(JSONUtil.toJsonStr(tagList));
        return post;
    }

    /**
     * 對象轉包裝類
     *
     * @param post
     * @return
     */
    public static PostVO objToVo(Post post) {
        if (post == null) {
            return null;
        }
        PostVO postVO = new PostVO();
        BeanUtils.copyProperties(post, postVO);
        postVO.setTagList(JSONUtil.toList(post.getTags(), String.class));
        return postVO;
    }
}

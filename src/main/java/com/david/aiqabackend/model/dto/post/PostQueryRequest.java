package com.david.aiqabackend.model.dto.post;

import com.david.aiqabackend.common.PageRequest;

import java.io.Serializable;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 查詢請求
 *


 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PostQueryRequest extends PageRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * id
     */
    private Long notId;

    /**
     * 搜索詞
     */
    private String searchText;

    /**
     * 標題
     */
    private String title;

    /**
     * 內容
     */
    private String content;

    /**
     * 標籤列表
     */
    private List<String> tags;

    /**
     * 至少有一個標籤
     */
    private List<String> orTags;

    /**
     * 創建用戶 id
     */
    private Long userId;

    /**
     * 收藏用戶 id
     */
    private Long favourUserId;

    private static final long serialVersionUID = 1L;
}
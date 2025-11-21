package com.david.aiqabackend.common;

import com.david.aiqabackend.constant.CommonConstant;
import lombok.Data;

/**
 * 分頁請求
 *


 */
@Data
public class PageRequest {

    /**
     * 當前頁號
     */
    private int current = 1;

    /**
     * 頁面大小
     */
    private int pageSize = 10;

    /**
     * 排序字段
     */
    private String sortField;

    /**
     * 排序順序（默認升序）
     */
    private String sortOrder = CommonConstant.SORT_ORDER_ASC;
}

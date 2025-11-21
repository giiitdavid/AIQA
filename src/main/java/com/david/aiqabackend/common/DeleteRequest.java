package com.david.aiqabackend.common;

import java.io.Serializable;
import lombok.Data;

/**
 * 刪除請求
 *


 */
@Data
public class DeleteRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}
package com.david.aiqabackend.model.dto.file;

import java.io.Serializable;
import lombok.Data;

/**
 * 文件上傳請求
 *


 */
@Data
public class UploadFileRequest implements Serializable {

    /**
     * 業務
     */
    private String biz;

    private static final long serialVersionUID = 1L;
}
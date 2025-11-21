package com.david.aiqabackend.common;

/**
 * 自定義錯誤碼
 *


 */
public enum ErrorCode {

    SUCCESS(0, "ok"),
    PARAMS_ERROR(40000, "請求參數錯誤"),
    NOT_LOGIN_ERROR(40100, "未登錄"),
    NO_AUTH_ERROR(40101, "無權限"),
    NOT_FOUND_ERROR(40400, "請求數據不存在"),
    FORBIDDEN_ERROR(40300, "禁止訪問"),
    SYSTEM_ERROR(50000, "系統內部異常"),
    OPERATION_ERROR(50001, "操作失敗");

    /**
     * 狀態碼
     */
    private final int code;

    /**
     * 信息
     */
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

}

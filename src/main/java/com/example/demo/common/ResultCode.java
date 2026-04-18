
package com.example.demo.common;

//public enum ResultCode {
//    USER_HAS_EXISTED(400, "用户名已存在"),
//    USER_NOT_EXIST(401, "用户不存在"),
//    PASSWORD_ERROR(402, "密码错误");
//
//    private int code;
//    private String msg;
//
//    ResultCode(int code, String msg) {
//        this.code = code;
//        this.msg = msg;
//    }
//
//    public int getCode() { return code; }
//    public String getMsg() { return msg; }
//}

import lombok.Getter;

@Getter
public enum ResultCode {
    SUCCESS(200, "操作成功"),
    USER_NOT_EXIST(404, "用户不存在"),
    PARAM_ERROR(400, "参数错误"),
    SYSTEM_ERROR(500, "系统错误");

    public static final String USER_HAS_EXISTED = null;
    public static final String PASSWORD_ERROR =null;
    public static final String ERROR = null;
    private final Integer code;
    private final String msg;

    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }
    public int getCode() { return code; }
}
// Result.java
package com.example.demo.common;

import lombok.Getter;

@lombok.Setter
@Getter
public class Result<T> {
    // getter/setter
    private int code;
    private String msg;
    private T data;

    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>();
        r.setCode(200);
        r.setMsg("操作成功");
        r.setData(data);
        return r;
    }

    public static <T> Result<T> error(ResultCode code) {
        Result<T> r = new Result<>();
        r.setCode(code.getCode());
        r.setMsg(code.getMsg());
        return r;
    }

}




//import lombok.Data;
//
//@Data
//public class Result<T> {
//    private Integer code;
//    private String msg;
//    private T data;
//
//    public static <T> Result<T> success(T data) {
//        Result<T> result = new Result<>();
//        result.setCode(ResultCode.SUCCESS.getCode());
//        result.setMsg(ResultCode.SUCCESS.getMsg());
//        result.setData(data);
//        return result;
//    }

//    public static <T> Result<T> ERROR(ResultCode code) {
//        Result<T> result = new Result<>();
//        result.setCode(code.getCode());
//        result.setMsg(code.getMsg());
//        return result;
//    }
//}
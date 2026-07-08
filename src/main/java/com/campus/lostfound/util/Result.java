package com.campus.lostfound.util;
import lombok.Data;

@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    // 成功响应（带数据）
    public static <T> Result<T> ok(T data){
        Result<T> r = new Result<>();
        r.setCode(200);
        r.setMsg("操作成功");
        r.setData(data);
        return r;
    }

    // 成功响应（无返回数据）
    public static <T> Result<T> ok(){
        return ok(null);
    }

    // 失败响应（自定义提示信息）
    public static <T> Result<T> fail(String msg){
        Result<T> r = new Result<>();
        r.setCode(500);
        r.setMsg(msg);
        return r;
    }

    // 拓展：自定义错误码失败方法（可选）
    public static <T> Result<T> fail(Integer code, String msg){
        Result<T> r = new Result<>();
        r.setCode(code);
        r.setMsg(msg);
        return r;
    }
}
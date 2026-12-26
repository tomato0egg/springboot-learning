package org.example.blogapi.common;

public class Result<T> {
    private int code;
    private String msg;
    private T data;

    public Result() {
    }

    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public int getCode() {
        return code;
    }
    public String getMsg() {
        return msg;
    }
    public T getData() {
        return data;
    }
    public static <T> Result<T> ok(int code,String msg,T data){
        return new Result<>(code,msg,data);
    }
    public static <T> Result<T> fail(int code, String msg){
        return new Result<>(code,msg,null);
    }


}

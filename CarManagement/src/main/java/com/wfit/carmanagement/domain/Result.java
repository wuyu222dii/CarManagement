package com.wfit.carmanagement.domain;

import com.wfit.carmanagement.config.constant.HttpStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
public class Result {
    private Integer code;
    private String msg;
    private Object data;


    public static Result success() {
        return new Result(HttpStatus.SUCCESS, "success", null);
    }

    public static Result success(String msg) {
        return new Result(HttpStatus.SUCCESS, msg, null);
    }

    public static Result success(String msg,Object data) {
        return new Result(HttpStatus.SUCCESS, msg, data);
    }

    public static Result success(Object data) {
        return new Result(HttpStatus.SUCCESS, "success", data);
    }

    public static Result error() {
        return new Result(HttpStatus.ERROR, "error", null);
    }

    public static Result error(String msg) {
        return new Result(HttpStatus.ERROR, msg, null);
    }

    public static Result error(Integer code, String msg) {
        return new Result(code, msg, null);
    }

    @Override
    public String toString() {
        return "{" +
                "\"code\":" + code +
                ", \"msg\":\"" + msg + '\"' +
                ", \"data\":\"" + data +
                "\"}";
    }
}

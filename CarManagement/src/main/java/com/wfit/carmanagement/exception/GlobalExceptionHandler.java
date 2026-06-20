package com.wfit.carmanagement.exception;

import com.wfit.carmanagement.domain.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {

    // 处理其他类型的异常
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result handleGeneralException(Exception ex) {
        return Result.error("出现错误，请联系管理员"+ex.getMessage());
    }
}

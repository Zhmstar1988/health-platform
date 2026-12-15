package com.health.common.starter;

import com.health.common.core.result.Result;
import com.health.common.core.exception.BizException;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Configuration
public class HealthAutoConfiguration {

    @RestControllerAdvice
    public static class GlobalExceptionHandler {
        @ExceptionHandler(BizException.class)
        public Result<Void> handleBiz(BizException e) {
            return Result.fail(e.getCode(), e.getMessage());
        }
        @ExceptionHandler(Exception.class)
        public Result<Void> handleAll(Exception e) {
            return Result.fail(e.getMessage());
        }
    }
}

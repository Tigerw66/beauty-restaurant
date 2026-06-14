package com.beauty.handler;

import com.beauty.constant.MessageConstant;
import com.beauty.exception.BaseException;
import com.beauty.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    /**
     * 全局异常处理器方法
     * 用于处理自定义的BaseException异常
     *
     * @param ex 自定义异常对象，继承自BaseException
     *           该方法接收一个BaseException类型的异常作为参数，
     *           并记录异常信息到日志系统中
     * @return Result对象，包含错误信息
     * 当发生异常时，该方法会创建并返回一个包含异常信息的Result对象，
     * 用于向调用者报告错误详情
     */
    @ExceptionHandler
    public Result exceptionHandler(BaseException ex) {
        log.error("异常信息：{}", ex.getMessage());
        return Result.error(ex.getMessage());
    }
    /**
     * 全局异常处理器方法
     * 用于处理数据库操作异常
     *
     * @param ex 数据库操作异常对象，继承自SQLIntegrityConstraintViolationException
     *           该方法接收一个SQLIntegrityConstraintViolationException类型的异常作为参数，
     *           并记录异常信息到日志系统中
     * @return Result对象，包含错误信息
     * 当发生数据库操作异常时，该方法会创建并返回一个包含错误信息的Result对象，
     * 用于向调用者报告错误详情
     */
    @ExceptionHandler
    public Result exceptionHandler(SQLIntegrityConstraintViolationException ex) {
        //Duplicate entry 'laowei' for key 'employee.idx_username
        String message = ex.getMessage();
        if (message.contains("Duplicate entry")){
            String[] split = message.split(" ");
            String msg = split[2] + MessageConstant.ALREADY_EXISTST;
            return Result.error(msg);
        }else{
        return Result.error(MessageConstant.UNKNOWN_ERROR);
    }
    }
}

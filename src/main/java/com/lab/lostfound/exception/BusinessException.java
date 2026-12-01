package com.lab.lostfound.exception;

/**
 * 统一业务异常：Service 校验失败、DAO 异常包装均使用本异常，
 * 由 Servlet 统一捕获并回显到页面，避免异常类型分散。
 */
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}

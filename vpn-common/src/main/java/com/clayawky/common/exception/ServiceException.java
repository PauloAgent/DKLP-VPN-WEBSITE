package com.clayawky.common.exception;

import io.swagger.models.auth.In;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ServiceException extends RuntimeException {
    private static final long serialVersionUID = -5598865415547474216L;
    private  Integer code;
    private String msg;
    private  Throwable cause;
    public ServiceException() {
        super();
    }

    public ServiceException(String message) {
        super(message);
        this.msg=message;
    }

    public ServiceException(Throwable cause) {
        super(cause);
        this.cause=cause;
    }
    public ServiceException(Throwable cause, String message, Integer code) {
        super(message,cause);
        this.cause=cause;
        this.msg=message;
        this.code=code;
    }
    public ServiceException(Integer code, String message) {
        super(message);
        this.msg=message;
        this.code=code;
    }
}

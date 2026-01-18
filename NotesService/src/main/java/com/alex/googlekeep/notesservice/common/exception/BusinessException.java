package com.alex.googlekeep.notesservice.common.exception;

import com.alex.googlekeep.notesservice.common.dto.ErrorCode;

public class BusinessException extends RuntimeException {

    public ErrorCode errorCode;

    public BusinessException(String message) {
        super(message);
    }
}

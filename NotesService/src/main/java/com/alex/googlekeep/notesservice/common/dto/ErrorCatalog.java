package com.alex.googlekeep.notesservice.common.dto;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import java.util.Map;

public class ErrorCatalog {

    private ErrorCatalog() {};

    public static final Map<ErrorCode, HttpStatus> STATUS = Map.of(
            ErrorCode.NOTE_NOT_FOUND, HttpStatus.NOT_FOUND
    );

    public static HttpStatus statufOf(ErrorCode errorCode) {
        return STATUS.getOrDefault(errorCode, HttpStatus.BAD_REQUEST);
    }

}

package com.alex.googlekeep.notesservice.common.controller;

import com.alex.googlekeep.notesservice.common.dto.ApiError;
import com.alex.googlekeep.notesservice.common.exception.MediaServiceUnavailableException;
import com.alex.googlekeep.notesservice.common.exception.NoteNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoteNotFoundException.class)
    public ResponseEntity<ApiError> handleMediaServiceUnavailableException(MediaServiceUnavailableException exception) {
        ApiError apiError = new ApiError(exception.getMessage(), exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
    }

}

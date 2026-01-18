package com.alex.googlekeep.notesservice.common.dto;

public record ApiError(String message,
                       Object details) {
}

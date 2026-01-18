package com.alex.googlekeep.notesservice.dto;

import jakarta.validation.constraints.NotBlank;

public record LabelRequest(@NotBlank String name) {
}


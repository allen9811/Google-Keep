package com.alex.googlekeep.labelsservice.dto;

import jakarta.validation.constraints.NotBlank;

public record LabelRequest(@NotBlank String name) {
}

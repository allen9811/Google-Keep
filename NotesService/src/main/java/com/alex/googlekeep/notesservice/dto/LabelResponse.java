package com.alex.googlekeep.notesservice.dto;

import java.time.Instant;

public record LabelResponse(Long id,
                            String name,
                            Instant createdAt) {
}

package com.alex.googlekeep.labelsservice.dto;

import java.time.Instant;

public record LabelResponse(Long id,
                            String name,
                            Instant createdAt) {
}

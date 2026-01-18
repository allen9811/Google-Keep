package com.alex.googlekeep.notesservice.dto;

import java.util.List;

public record UpdateNoteRequest(Long id,
                                String title,
                                String content,
                                List<String> imageIds,
                                List<String> newImages) {
}

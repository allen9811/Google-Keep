package com.alex.googlekeep.notesservice.dto;

import java.util.List;

public record CreateNoteRequest(String title,
                                String content,
                                List<String> images) {
}

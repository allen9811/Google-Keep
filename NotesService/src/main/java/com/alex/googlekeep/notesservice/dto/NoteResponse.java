package com.alex.googlekeep.notesservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteResponse {

    private Long id;

    private String title;

    private String content;

    private List<MediaResponse> images = new ArrayList<>();

    private List<LabelResponse> labels = new ArrayList<>();

    private Instant createdAt;

    private Instant updatedAt;

}

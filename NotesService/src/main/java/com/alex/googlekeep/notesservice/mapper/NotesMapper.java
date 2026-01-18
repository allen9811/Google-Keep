package com.alex.googlekeep.notesservice.mapper;

import com.alex.googlekeep.notesservice.dto.LabelResponse;
import com.alex.googlekeep.notesservice.dto.MediaResponse;
import com.alex.googlekeep.notesservice.dto.NoteResponse;
import com.alex.googlekeep.notesservice.entity.Note;
import com.alex.googlekeep.notesservice.entity.NoteMediaRef;

import java.util.List;

public class NotesMapper {

    public static NoteResponse toNoteResponse(Note note, List<MediaResponse> imagesSaved) {
        if (note == null )return null;
        return NoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .images(imagesSaved)
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .build();
    }

    public static NoteResponse toNoteResponseLabel(Note note, List<LabelResponse> labelsSaved) {
        if (note == null )return null;
        return NoteResponse.builder()
                .id(note.getId())
                .title(note.getTitle())
                .content(note.getContent())
                .images(toMediaResponse(note.getNoteMediaRefList()))
                .labels(labelsSaved)
                .createdAt(note.getCreatedAt())
                .updatedAt(note.getUpdatedAt())
                .build();
    }

    private static List<MediaResponse> toMediaResponse(List<NoteMediaRef> noteMediaRefList) {
        return noteMediaRefList.stream()
                .map(noteMediaRef -> new MediaResponse(noteMediaRef.getMediaId(), ""))
                .toList();
    }


}

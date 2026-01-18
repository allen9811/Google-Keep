package com.alex.googlekeep.notesservice.service;

import com.alex.googlekeep.notesservice.dto.AttachLabelRequest;
import com.alex.googlekeep.notesservice.dto.CreateNoteRequest;
import com.alex.googlekeep.notesservice.dto.NoteResponse;
import com.alex.googlekeep.notesservice.dto.UpdateNoteRequest;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.List;

public interface NotesService {

    NoteResponse saveNote(CreateNoteRequest createNoteRequest, String username);

    List<NoteResponse> getAllNotes(String user);

    NoteResponse getNoteById(Long id, String username);

    void deleteNoteById(Long id, String username);

    NoteResponse updateNote(Long id, UpdateNoteRequest updateNoteRequest, String username);

    NoteResponse attachLabelToNote(Long id, AttachLabelRequest listLabelsIds);

}

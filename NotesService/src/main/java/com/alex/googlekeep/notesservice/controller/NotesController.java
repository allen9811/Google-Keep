package com.alex.googlekeep.notesservice.controller;

import com.alex.googlekeep.notesservice.dto.*;
import com.alex.googlekeep.notesservice.service.NotesService;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@Validated
public class NotesController {

    private final NotesService notesService;

    @GetMapping
    public ResponseEntity<?> getNotes(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(notesService.getAllNotes(jwt.getClaimAsString("username")));
    }

    @PostMapping
    public ResponseEntity<NoteResponse> saveNote(@RequestBody CreateNoteRequest createNoteRequest) {
        var auth = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Jwt jwt = (Jwt) auth;
        return ResponseEntity.status(HttpStatus.CREATED).body(notesService.saveNote(createNoteRequest, jwt.getClaim("username")));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getNoteById(@PathVariable @NotNull Long id, @AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(notesService.getNoteById(id, jwt.getClaim("username")));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NoteResponse> updateNote(@PathVariable Long id, @RequestBody UpdateNoteRequest updateNoteRequest, @AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(notesService.updateNote(id, updateNoteRequest, jwt.getClaim("username")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable @NotNull Long id, @AuthenticationPrincipal Jwt jwt) {
        //lamar a media service para borrar imagenes
        notesService.deleteNoteById(id, jwt.getClaim("username"));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/labels")
    public ResponseEntity<?> attachLabelToNote(@PathVariable Long id, @RequestBody AttachLabelRequest attachLabelRequest) {
        return ResponseEntity.ok(notesService.attachLabelToNote(id, attachLabelRequest));
    }

    @PostMapping("/{id}/copy")
    public ResponseEntity<?> duplicateNote(@PathVariable Long id) {
        return null;
    }

    @DeleteMapping("/internal/remove-label/{id}")
    public ResponseEntity<?> deleteLabel() {
        return null;
    }

}

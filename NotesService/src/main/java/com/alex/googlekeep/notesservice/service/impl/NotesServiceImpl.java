package com.alex.googlekeep.notesservice.service.impl;

import com.alex.googlekeep.notesservice.client.LabelClient;
import com.alex.googlekeep.notesservice.client.MediaClient;
import com.alex.googlekeep.notesservice.common.exception.NoteNotFoundException;
import com.alex.googlekeep.notesservice.dto.*;
import com.alex.googlekeep.notesservice.entity.Note;
import com.alex.googlekeep.notesservice.entity.NoteLabelRef;
import com.alex.googlekeep.notesservice.entity.NoteMediaRef;
import com.alex.googlekeep.notesservice.mapper.NotesMapper;
import com.alex.googlekeep.notesservice.repository.NoteLabelRefRepository;
import com.alex.googlekeep.notesservice.repository.NoteMediaRefRepository;
import com.alex.googlekeep.notesservice.repository.NotesRepository;
import com.alex.googlekeep.notesservice.service.NotesService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotesServiceImpl implements NotesService {

    private final NotesRepository notesRepository;

    private final MediaClient mediaClient;

    private final NoteMediaRefRepository noteMediaRefRepository;

    private final LabelClient labelClient;

    private final NoteLabelRefRepository noteLabelRefRepository;

    public List<NoteResponse> getAllNotes(String user) {
        List<Note> listNotes = notesRepository.findByUsername(user);

        return listNotes.stream()
                .map(note -> NotesMapper.toNoteResponse(note, List.of()))
                .toList();
    }

    public NoteResponse getNoteById(Long id, String username) {
        Note note = notesRepository.findByIdAndUsername(id, username).orElseThrow(() -> new NoteNotFoundException("Note not found"));
        return NotesMapper.toNoteResponse(note, List.of());
    }

    public NoteResponse saveNote(CreateNoteRequest createNoteRequest, String username) {
        List<MediaResponse> imagesSaved = new ArrayList<>();

        Note note = Note.builder()
                .title(createNoteRequest.title())
                .content(createNoteRequest.content())
                .username(username)
                .build();

        Note noteSaved = notesRepository.save(note);

        if(createNoteRequest.images() != null && !createNoteRequest.images().isEmpty()) {
            imagesSaved = mediaClient.savesImages(createNoteRequest.images());
        }

        List<NoteMediaRef> noteMediaRefList = imagesSaved.stream()
                .map(uploadResponse -> NoteMediaRef.builder().note(noteSaved).mediaId(uploadResponse.id()).build())
                .toList();

        noteMediaRefRepository.saveAll(noteMediaRefList);

        return NotesMapper.toNoteResponse(noteSaved, imagesSaved);
    }

    public void deleteNoteById(Long id, String username) {
        Note note = notesRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new NoteNotFoundException("Note Not Found"));
        notesRepository.delete(note);
    }

    @Transactional
    public NoteResponse updateNote(Long id, UpdateNoteRequest updateNoteRequest, String username) {
        Note note = notesRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new NoteNotFoundException("Note Not Found"));

        note.setContent(updateNoteRequest.content());
        note.setTitle(updateNoteRequest.title());

        Note noteSaved = notesRepository.save(note);

        List<MediaResponse> imagesSaved = new ArrayList<>();
        if(updateNoteRequest.newImages() != null && !updateNoteRequest.newImages().isEmpty()) {
            imagesSaved = mediaClient.savesImages(updateNoteRequest.newImages());
        }

        if(updateNoteRequest.imageIds() != null && !updateNoteRequest.imageIds().isEmpty()) {
            List<MediaResponse> originalImages = updateNoteRequest.imageIds()
                    .stream()
                    .map(image -> new MediaResponse(Long.valueOf(image), ""))
                    .toList();
            imagesSaved.addAll(originalImages);
        }

        List<NoteMediaRef> refNewImagesNoteMedia = imagesSaved.stream()
                .filter(images -> !images.imagePath().isBlank())
                .map(uploadResponse -> NoteMediaRef.builder().note(noteSaved).mediaId(uploadResponse.id()).build())
                .toList();

        noteMediaRefRepository.saveAll(refNewImagesNoteMedia);

        return NotesMapper.toNoteResponse(noteSaved, imagesSaved);
    }

    @Transactional
    public NoteResponse attachLabelToNote(Long id, AttachLabelRequest attachLabelRequest) {

        Note note = notesRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException("Note Not Found"));

        List<LabelResponse> getLabelsByUsername = labelClient.getLabelsByUsername();
        noteLabelRefRepository.deleteAllByNoteId(id);

        List<LabelResponse> noteLabels = getLabelsByUsername.stream()
                .filter(label -> attachLabelRequest.labelIds().contains(label.id()))
                .toList();

        List<NoteLabelRef> noteLabelRefs = noteLabels.stream()
                .map(label -> new NoteLabelRef(note, label.id()))
                .toList();
        noteLabelRefRepository.saveAll(noteLabelRefs);

        //note.setNoteLabelRefList(noteLabelRefs);

        return NotesMapper.toNoteResponseLabel(note, noteLabels);
    }


}

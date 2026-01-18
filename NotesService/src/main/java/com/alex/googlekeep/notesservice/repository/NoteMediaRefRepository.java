package com.alex.googlekeep.notesservice.repository;

import com.alex.googlekeep.notesservice.entity.NoteMediaRef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteMediaRefRepository extends JpaRepository<NoteMediaRef, Long> {


    @Query("Select nmr From NoteMediaRef nmr where nmr.note.id = :noteId")
    List<NoteMediaRef> findByNoteId(Long noteId);

}

package com.alex.googlekeep.notesservice.repository;

import com.alex.googlekeep.notesservice.entity.NoteLabelRef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteLabelRefRepository extends JpaRepository<NoteLabelRef, Long> {
    List<NoteLabelRef> id(Long id);

    @Modifying
    @Query("Delete FROM NoteLabelRef nlr where nlr.note.id = :noteId")
    void deleteAllByNoteId(Long noteId);
}

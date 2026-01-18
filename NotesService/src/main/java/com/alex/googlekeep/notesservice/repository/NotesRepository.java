package com.alex.googlekeep.notesservice.repository;

import com.alex.googlekeep.notesservice.entity.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NotesRepository extends JpaRepository<Note, Long> {
    List<Note> findByUsername(String username);

    Optional<Note> findById(Long id);

    Optional<Note> findByIdAndUsername(Long id, String username);
}

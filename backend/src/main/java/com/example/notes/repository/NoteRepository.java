package com.example.notes.repository;

import com.example.notes.entity.Note;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Integer> {
    Page<Note> findByUserId(int userId, Pageable pageable);
}

package com.example.notes.controller;

import com.example.notes.entity.Note;
import com.example.notes.service.NoteService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/note")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping("/create")
    public Note createNote(@RequestBody Note note) {
        return noteService.createNote(note);
    }

    @GetMapping("/all")
    public List<Note> getNotes() {
        return noteService.getNotes();
    }

    @GetMapping("/get-note")
    public Note getNote(@RequestParam int id) {
        return noteService.getNoteById(id);
    }

    @GetMapping("/get-user-notes/{userId}")
    public Page<Note> getUserNotes(
            @PathVariable int userId,
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize) {
        return noteService.getUserNotes(userId, pageNumber, pageSize);
    }
}

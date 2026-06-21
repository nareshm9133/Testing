package com.naresh.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.naresh.entity.Note;
import com.naresh.repository.NoteRepository;

@RestController
@RequestMapping("/api/notes")
@CrossOrigin(origins = "http://localhost:3000")
public class NoteController {

    @Autowired
    private NoteRepository noteRepository;

    @PostMapping
    public Note save(@RequestBody Note note){
        return noteRepository.save(note);
    }

    @GetMapping("/{email}")
    public List<Note> getNotes(@PathVariable String email){
        return noteRepository.findByEmail(email);
    }

    @PutMapping("/{id}")
    public Note update(@PathVariable Long id,
                       @RequestBody Note note){

        Note db = noteRepository.findById(id).get();

        db.setTitle(note.getTitle());
        db.setDescription(note.getDescription());

        return noteRepository.save(db);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){

        noteRepository.deleteById(id);

        return "Deleted Successfully";
    }
}
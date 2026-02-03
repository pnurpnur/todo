package com.example.todo.controller;

import com.example.todo.model.Note;
import com.example.todo.repository.NoteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/notes")
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("notes", noteRepository.findAll());
        model.addAttribute("nyNote", new Note());
        return "notes";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Note note) {
        noteRepository.save(note);
        return "redirect:/notes";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        noteRepository.deleteById(id);
        return "redirect:/notes";
    }
}

package com.example.todo.controller;

import com.example.todo.model.Note;
import com.example.todo.repository.NoteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/notes")
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("notes", noteRepository.findAllByOrderByPrioritetAsc());
        model.addAttribute("nyNote", new Note());
        return "notes";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Note note) {
        List<Note> all = noteRepository.findAllByOrderByPrioritetAsc();
        note.setPrioritet(all.size());
        noteRepository.save(note);
        return "redirect:/notes";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        noteRepository.deleteById(id);
        return "redirect:/notes";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("notes", noteRepository.findAllByOrderByPrioritetAsc());
        model.addAttribute("nyNote", new Note());
        model.addAttribute("editNote", noteRepository.findById(id).orElse(null));
        return "notes";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @RequestParam String tittel, @RequestParam String innhold) {
        noteRepository.findById(id).ifPresent(note -> {
            note.setTittel(tittel);
            note.setInnhold(innhold);
            noteRepository.save(note);
        });
        return "redirect:/notes";
    }

    @PostMapping("/reorder")
    @ResponseBody
    public String reorder(@RequestBody List<Map<String, Object>> order) {
        for (int i = 0; i < order.size(); i++) {
            Long id = Long.valueOf(order.get(i).get("id").toString());
            int finalI = i;
            noteRepository.findById(id).ifPresent(note -> {
                note.setPrioritet(finalI);
                noteRepository.save(note);
            });
        }
        return "ok";
    }
}

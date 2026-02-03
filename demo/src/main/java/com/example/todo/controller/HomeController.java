package com.example.todo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.todo.repository.TodoRepository;
import com.example.todo.repository.NoteRepository;

@Controller
public class HomeController {

    private final TodoRepository todoRepository;
    private final NoteRepository noteRepository;

    public HomeController(TodoRepository todoRepository, NoteRepository noteRepository) {
        this.todoRepository = todoRepository;
        this.noteRepository = noteRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todos", todoRepository.findAllByOrderByPrioritetAsc());
        model.addAttribute("notes", noteRepository.findAllByOrderByPrioritetAsc());
        return "index";
    }
}

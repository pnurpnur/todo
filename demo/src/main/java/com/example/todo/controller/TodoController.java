package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        model.addAttribute("nyTodo", new Todo());
        return "todos";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Todo todo) {
        todoRepository.save(todo);
        return "redirect:/todos";
    }

    @PostMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        todoRepository.findById(id).ifPresent(todo -> {
            todo.setFerdig(!todo.isFerdig());
            todoRepository.save(todo);
        });
        return "redirect:/todos";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        todoRepository.deleteById(id);
        return "redirect:/todos";
    }
}

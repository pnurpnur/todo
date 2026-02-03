package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/todos")
public class TodoController {

    private final TodoRepository todoRepository;

    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("todos", todoRepository.findAllByOrderByPrioritetAsc());
        model.addAttribute("nyTodo", new Todo());
        return "todos";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Todo todo) {
        List<Todo> all = todoRepository.findAllByOrderByPrioritetAsc();
        todo.setPrioritet(all.size());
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

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("todos", todoRepository.findAllByOrderByPrioritetAsc());
        model.addAttribute("nyTodo", new Todo());
        model.addAttribute("editTodo", todoRepository.findById(id).orElse(null));
        return "todos";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @RequestParam String tittel, @RequestParam String beskrivelse) {
        todoRepository.findById(id).ifPresent(todo -> {
            todo.setTittel(tittel);
            todo.setBeskrivelse(beskrivelse);
            todoRepository.save(todo);
        });
        return "redirect:/todos";
    }

    @PostMapping("/reorder")
    @ResponseBody
    public String reorder(@RequestBody List<Map<String, Object>> order) {
        for (int i = 0; i < order.size(); i++) {
            Long id = Long.valueOf(order.get(i).get("id").toString());
            int finalI = i;
            todoRepository.findById(id).ifPresent(todo -> {
                todo.setPrioritet(finalI);
                todoRepository.save(todo);
            });
        }
        return "ok";
    }
}

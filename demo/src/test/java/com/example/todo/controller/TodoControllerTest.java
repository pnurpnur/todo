package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TodoController.class)
class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TodoRepository todoRepository;

    private Todo todo;

    @BeforeEach
    void setUp() {
        todo = new Todo();
        todo.setId(1L);
        todo.setTittel("Test Todo");
        todo.setBeskrivelse("Test beskrivelse");
        todo.setFerdig(false);
    }

    @Test
    void listSkalViseTodosSiden() throws Exception {
        when(todoRepository.findAll()).thenReturn(Arrays.asList(todo));

        mockMvc.perform(get("/todos"))
                .andExpect(status().isOk())
                .andExpect(view().name("todos"))
                .andExpect(model().attributeExists("todos"))
                .andExpect(model().attributeExists("nyTodo"));
    }

    @Test
    void addSkalLagreTodoOgRedirecte() throws Exception {
        when(todoRepository.save(any(Todo.class))).thenReturn(todo);

        mockMvc.perform(post("/todos/add")
                        .param("tittel", "Ny Todo")
                        .param("beskrivelse", "Ny beskrivelse"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/todos"));

        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    void toggleSkalEndreFerdigStatus() throws Exception {
        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));
        when(todoRepository.save(any(Todo.class))).thenReturn(todo);

        mockMvc.perform(post("/todos/toggle/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/todos"));

        verify(todoRepository).findById(1L);
        verify(todoRepository).save(any(Todo.class));
    }

    @Test
    void toggleSkalHaandtereIkkeEksisterendeTodo() throws Exception {
        when(todoRepository.findById(999L)).thenReturn(Optional.empty());

        mockMvc.perform(post("/todos/toggle/999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/todos"));

        verify(todoRepository).findById(999L);
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void deleteSkalSletteTodoOgRedirecte() throws Exception {
        doNothing().when(todoRepository).deleteById(1L);

        mockMvc.perform(post("/todos/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/todos"));

        verify(todoRepository).deleteById(1L);
    }
}

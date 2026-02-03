package com.example.todo.controller;

import com.example.todo.model.Note;
import com.example.todo.model.Todo;
import com.example.todo.repository.NoteRepository;
import com.example.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HomeController.class)
class HomeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TodoRepository todoRepository;

    @MockBean
    private NoteRepository noteRepository;

    private Todo todo;
    private Note note;

    @BeforeEach
    void setUp() {
        todo = new Todo();
        todo.setId(1L);
        todo.setTittel("Test Todo");
        todo.setBeskrivelse("Test beskrivelse");

        note = new Note();
        note.setId(1L);
        note.setTittel("Test Note");
        note.setInnhold("Test innhold");
    }

    @Test
    void indexSkalViseForsiden() throws Exception {
        when(todoRepository.findAll()).thenReturn(Collections.emptyList());
        when(noteRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attributeExists("todos"))
                .andExpect(model().attributeExists("notes"));
    }

    @Test
    void indexSkalViseTodosOgNotater() throws Exception {
        when(todoRepository.findAll()).thenReturn(Arrays.asList(todo));
        when(noteRepository.findAll()).thenReturn(Arrays.asList(note));

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("todos", Arrays.asList(todo)))
                .andExpect(model().attribute("notes", Arrays.asList(note)));
    }

    @Test
    void indexSkalHaandtereTomListe() throws Exception {
        when(todoRepository.findAll()).thenReturn(Collections.emptyList());
        when(noteRepository.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("todos", Collections.emptyList()))
                .andExpect(model().attribute("notes", Collections.emptyList()));
    }
}

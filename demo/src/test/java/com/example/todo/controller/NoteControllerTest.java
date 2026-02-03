package com.example.todo.controller;

import com.example.todo.model.Note;
import com.example.todo.repository.NoteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NoteController.class)
class NoteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private NoteRepository noteRepository;

    private Note note;

    @BeforeEach
    void setUp() {
        note = new Note();
        note.setId(1L);
        note.setTittel("Test Note");
        note.setInnhold("Test innhold");
    }

    @Test
    void listSkalViseNotaterSiden() throws Exception {
        when(noteRepository.findAll()).thenReturn(Arrays.asList(note));

        mockMvc.perform(get("/notes"))
                .andExpect(status().isOk())
                .andExpect(view().name("notes"))
                .andExpect(model().attributeExists("notes"))
                .andExpect(model().attributeExists("nyNote"));
    }

    @Test
    void addSkalLagreNoteOgRedirecte() throws Exception {
        when(noteRepository.save(any(Note.class))).thenReturn(note);

        mockMvc.perform(post("/notes/add")
                        .param("tittel", "Nytt Notat")
                        .param("innhold", "Nytt innhold"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/notes"));

        verify(noteRepository).save(any(Note.class));
    }

    @Test
    void deleteSkalSletteNoteOgRedirecte() throws Exception {
        doNothing().when(noteRepository).deleteById(1L);

        mockMvc.perform(post("/notes/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/notes"));

        verify(noteRepository).deleteById(1L);
    }

    @Test
    void listSkalHaandtereTomListe() throws Exception {
        when(noteRepository.findAll()).thenReturn(Arrays.asList());

        mockMvc.perform(get("/notes"))
                .andExpect(status().isOk())
                .andExpect(view().name("notes"));
    }
}

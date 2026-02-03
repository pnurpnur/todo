package com.example.todo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tittel;

    @Column(length = 5000)
    private String innhold;

    private LocalDateTime opprettet;
    private Integer prioritet = 0;

    public Note() {
        this.opprettet = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTittel() {
        return tittel;
    }

    public void setTittel(String tittel) {
        this.tittel = tittel;
    }

    public String getInnhold() {
        return innhold;
    }

    public void setInnhold(String innhold) {
        this.innhold = innhold;
    }

    public LocalDateTime getOpprettet() {
        return opprettet;
    }

    public void setOpprettet(LocalDateTime opprettet) {
        this.opprettet = opprettet;
    }

    public Integer getPrioritet() {
        return prioritet;
    }

    public void setPrioritet(Integer prioritet) {
        this.prioritet = prioritet;
    }
}

package com.alura.literalura.model;

import com.alura.literalura.model.Autor;
import jakarta.persistence.*;

@Entity
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true) // Garante que não haverá livros duplicados
    private String titulo;
    private String idioma;
    private Integer numeroDownloads;

    @ManyToOne
    private Autor autor;
    // Getters, Setters, Construtores e toString()
}
package com.biblioteca_digital.entity;

import com.biblioteca_digital.entity.enums.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@Entity
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public class Livro {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String titulo;
        private String autor;
        private String isbn;
        private Integer quantidadeExemplares;
        private Integer quantidadeDisponivel;
        private LocalDate dataCadastro;
        private Status statusLivro;
    }


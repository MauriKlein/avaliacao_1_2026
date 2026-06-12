package com.biblioteca_digital.entity;


import com.biblioteca_digital.dto.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@AllArgsConstructor
@Data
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
    private String LivroCodigoInterno;

    @PrePersist
    public void prePersist() {
        if (LivroCodigoInterno == null || LivroCodigoInterno.isBlank()) {
            LivroCodigoInterno = UUID.randomUUID().toString();
        }
    }
}


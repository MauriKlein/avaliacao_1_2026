package com.biblioteca_digital.dtos;

import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.entity.enums.Status;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class LivroRequestDTO {

    @Size(min = 5, message = "O título deve ter no mínimo 5 caracteres")
    private String titulo;

    @Size(min = 3, message = "O nome do autor deve conter no mínimo 3 caracteres")
    private String autor;

    @Size(min = 0, max = 13,message = "O ISBN deve conter exatamente 13 caracteres")
    private String isbn;

    @Min(value = 0, message = "A qtd de exemplares deve maior ou igual a 0")
    private Integer quantidadeExemplares;

    @Min(value = 0, message = "A qtd disponível deve ser maior ou igual a 0")
    private Integer quantidadeDisponivel;

    private LocalDate dataCadastro;

    private Status statusLivro;

    public static Livro dtoToEntity(LivroRequestDTO livroRequestDTO) {
        return Livro.builder()
                .titulo(livroRequestDTO.getTitulo())
                .autor(livroRequestDTO.getAutor())
                .isbn(livroRequestDTO.getIsbn())
                .quantidadeExemplares(livroRequestDTO.getQuantidadeExemplares())
                .quantidadeDisponivel(livroRequestDTO.getQuantidadeDisponivel())
                .dataCadastro(LocalDate.now())
                .statusLivro(livroRequestDTO.getStatusLivro())
                .codigoInterno(java.util.UUID.randomUUID().toString())
                .build();
    }
}
package com.biblioteca_digital.dtos;

import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class LivroResponseDTO {

    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private Integer quantidadeExemplares;
    private Integer quantidadeDisponivel;
    private LocalDate dataCadastro;
    private Status statusLivro;

    public static LivroResponseDTO entityToDto(Livro livro) {
        return LivroResponseDTO.builder()
                .id(livro.getId())
                .titulo(livro.getTitulo())
                .autor(livro.getAutor())
                .isbn(livro.getIsbn())
                .quantidadeDisponivel(livro.getQuantidadeDisponivel())
                .statusLivro(livro.getStatusLivro())
                .build();
    }
}

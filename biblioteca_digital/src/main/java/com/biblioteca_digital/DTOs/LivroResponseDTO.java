package com.biblioteca_digital.DTOs;

import com.biblioteca_digital.Entity.Livros;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Builder
@Data
@AllArgsConstructor
public class LivroResponseDTO {
    String titulo;
    String autor;
    String isbn;
    Integer quantidadeExemplares;
    Integer quantidadeDisponivel;

    public static LivroResponseDTO entityToDto(Livros livros) {
        return LivroResponseDTO.builder()

                .titulo(livros.getTitulo())
                .autor(livros.getAutor())
                .isbn(livros.getIsbn())
                .quantidadeExemplares(livros.getQuantidadeExemplares())
                .quantidadeDisponivel(livros.getQuantidadeDisponivel())
                .build();
    }
}

package com.biblioteca_digital.dtos;

import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.entity.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BibliotecaResponseDTO {

    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private Integer quantidadeDisponivel;
    private Status statusLivro;

    public static BibliotecaResponseDTO fromEntity(Livro entity) {
        return BibliotecaResponseDTO.builder()
                .id(entity.getId())
                .autor(entity.getAutor())
                .titulo(entity.getTitulo())
                .isbn(entity.getIsbn())
                .quantidadeDisponivel(entity.getQuantidadeDisponivel())
                .statusLivro(entity.getStatusLivro())
                .build();

    }
}

package com.biblioteca_digital.dto;

import com.biblioteca_digital.entity.Livro;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LivroResponseDTO {
private Long id;
private String titulo;
private String autor;
private String isbn;
private Integer quantidadeDisponivel;
private Status statusLivro;
public static LivroResponseDTO fromEntity(Livro entity){
    return LivroResponseDTO.builder()
            .titulo(entity.getTitulo())
            .autor(entity.getAutor())
            .isbn(entity.getIsbn())
            .quantidadeDisponivel(entity.getQuantidadeDisponivel())
            .statusLivro(entity.getStatusLivro())
            .build();
}
}

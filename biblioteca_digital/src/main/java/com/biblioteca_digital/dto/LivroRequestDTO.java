package com.biblioteca_digital.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class LivroRequestDTO {
    @Size(min=5, max =100, message = "O titulo deve ter entre 5 ou 100 caracteres")
    private String titulo;
    @Size(min=3, max =100, message = "O nome do autor deve ter entre 3 ou 100 caracteres")
    private String autor;
    @Size(min= 13,max =13, message = "O isbn deve ter exatos 13 caracteres")
    private String isbn;
    @Min(value = 0, message = "A quantidade de exemplares de livros deve ser maior ou igual a 0")
    private Integer quantidadeExemplares;
    @Min(value = 0, message = "A quantidade de exemplares de livros deve ser maior ou igual a 0")
    private Integer quantidadeDisponivel;
    public static LivroRequestDTO dtoToEntity( LivroRequestDTO entity){
        return LivroRequestDTO.builder()
                .titulo(entity.getTitulo())
                .autor(entity.getAutor())
                .isbn(entity.getIsbn())
                .quantidadeExemplares(entity.getQuantidadeExemplares())
                .quantidadeDisponivel(entity.getQuantidadeDisponivel())
                .build();
}
    }

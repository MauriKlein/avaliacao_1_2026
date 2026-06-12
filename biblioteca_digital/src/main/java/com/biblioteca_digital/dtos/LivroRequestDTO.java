package com.biblioteca_digital.dtos;

import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.entity.enums.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class LivroRequestDTO {

    @NotBlank(message = "Obrigatório, mínimo 5 caracteres")
    private String titulo;

    @NotBlank(message = "Obrigatório, mínimo 3 caracteres")
    private String autor;

    @Min(value = 13, message = "Obrigatório, exatamente 13 caracteres")
    private String isbn;

    @Size(message = "Deve ser maior ou igual a 0")
    private Integer quantidadeExemplares;

    @Size(message = "Deve ser maior ou igual a 0")
    private Integer quantidadeDisponivel;


    public static Livro dtoToEntity(LivroRequestDTO livroRequestDTO) {
        return Livro.builder()
                .titulo(livroRequestDTO.getTitulo())
                .autor(livroRequestDTO.getAutor())
                .isbn(livroRequestDTO.getIsbn())
                .quantidadeExemplares(livroRequestDTO.getQuantidadeExemplares())
                .quantidadeDisponivel(livroRequestDTO.getQuantidadeDisponivel())
                .statusLivro(livroRequestDTO.getQuantidadeDisponivel() == 0 ? Status.INDISPONIVEL :
                        livroRequestDTO.getQuantidadeDisponivel() > 2 ? Status.DISPONIVEL :
                        Status.ULTIMOS_EXEMPLARES)
                .build();
    }
}



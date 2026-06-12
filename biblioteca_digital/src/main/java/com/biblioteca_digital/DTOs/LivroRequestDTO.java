package com.biblioteca_digital.DTOs;

import com.biblioteca_digital.Entity.Livros;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Builder
@Data
@AllArgsConstructor
public class LivroRequestDTO {
    @NotBlank(message = "deve aver um titolho")
    @Size(min = 3 ,max=100, message = "deveter no maximo 3 linhas no titulo")
    private String titulo;

    @NotBlank(message = "deve aver um autor")
    @Size(min = 3 , message = "deveter no maximo 3 linhas no autor")
    private String autor;

    @NotBlank(message = "deve aver um isbn")
    @Size(min = 13 , message = "deveter no maximo 3 linhas no isbn")
    private String isbn;

    @Positive(message = "a cantia deve ser positivo")
    private Integer quantidadeExemplares;

    @Positive(message = "a cantia deve ser positivo")
    private Integer quantidadeDisponivel;

    public static Livros dtoToEmatiy(LivroRequestDTO livroRequestDTO) {
        return Livros.builder()
                .titulo(livroRequestDTO.getTitulo())
                .autor(livroRequestDTO.getAutor())
                .isbn(livroRequestDTO.getIsbn())
                .quantidadeExemplares(livroRequestDTO.quantidadeExemplares)
                .quantidadeDisponivel(livroRequestDTO.quantidadeDisponivel)
                .build();
    }
}

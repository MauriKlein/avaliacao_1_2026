package com.biblioteca_digital.dtos;

import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.entity.enums.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class BibliotecaRequestDTO {

    @NotBlank (message = "O titulo é obrigatório")
    @Size(min = 5, max = 100, message = "O titulo deve ter entre 5 e 100 caracteres")
    private String titulo;

    @NotBlank (message = "O nome do autor é obrigatório")
    @Size(min = 3, message = "O nome do autor deve ter ao menos 3 caracteres")
    private String autor;

    @NotBlank (message = "O isbn é obrigatório")
    @Size(min = 13, max = 13, message = "O isbn contém 13 números")
    private String isbn;

    @Min(value = 0, message = "A quantidade mínima de exemplares deve ser >= 0")
    private Integer quantidadeExemplares;

    @Min(value = 0, message = "A quantidade mínima disponível deve ser >= 0")
    private Integer quantidadeDisponivel;

    public static Livro dtoToEntity(BibliotecaRequestDTO BibliotecaRequestDTO) {
        return Livro.builder()
                .titulo(BibliotecaRequestDTO.getTitulo())
                .autor(BibliotecaRequestDTO.getAutor())
                .isbn(BibliotecaRequestDTO.getIsbn())
                .quantidadeExemplares(BibliotecaRequestDTO.getQuantidadeExemplares())
                .quantidadeDisponivel(BibliotecaRequestDTO.getQuantidadeDisponivel())
                .statusLivro(calcularStatus(BibliotecaRequestDTO.getQuantidadeDisponivel()))
                .build();
    }
    public static Status calcularStatus(int quantidadeDisponivel) {
        if (quantidadeDisponivel == 0) {
            return Status.INDISPONIVEL;
        } else if (quantidadeDisponivel >= 1 && quantidadeDisponivel <= 2) {
            return Status.ULTIMOS_EXEMPLARES;
        } else { return Status.DISPONIVEL; }
    }
}

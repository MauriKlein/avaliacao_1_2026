package com.biblioteca_digital.service;

import com.biblioteca_digital.dtos.BibliotecaRequestDTO;
import com.biblioteca_digital.dtos.BibliotecaResponseDTO;
import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.handlers.MinhaException;
import com.biblioteca_digital.repository.BibliotecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BibliotecaService {
    @Autowired
    private BibliotecaRepository bibliotecaRepository;

    public BibliotecaResponseDTO save(BibliotecaRequestDTO dto) {

        return BibliotecaResponseDTO.fromEntity(bibliotecaRepository.save(BibliotecaRequestDTO.dtoToEntity(dto)));
    }

    public List<BibliotecaResponseDTO> findAll() {
        return bibliotecaRepository.findAll().stream()
                .map(BibliotecaResponseDTO::fromEntity)
                .toList();
    }

    public BibliotecaResponseDTO findById(Long id) {
        Livro livro = bibliotecaRepository.findById(id)
                .orElseThrow(() -> new MinhaException("livro nao encontrado para o id: " + id));
        return BibliotecaResponseDTO.fromEntity(livro);
    }

    public BibliotecaResponseDTO editarLivro(Long id, BibliotecaRequestDTO dto) {
        Livro livroExistente = bibliotecaRepository.findById(id)
                .orElseThrow(() -> new MinhaException("Livro não encontrado para o id: " + id));


        livroExistente.setTitulo(dto.getTitulo() != null ?
                dto.getTitulo() : livroExistente.getTitulo());

        livroExistente.setIsbn(dto.getIsbn() != null ?
                dto.getIsbn() : livroExistente.getIsbn());

        livroExistente.setAutor(dto.getAutor() != null ?
                dto.getAutor() : livroExistente.getAutor());

        livroExistente.setQuantidadeExemplares(dto.getQuantidadeExemplares() != null ?
                dto.getQuantidadeExemplares() : livroExistente.getQuantidadeExemplares());

        livroExistente.setQuantidadeDisponivel(dto.getQuantidadeDisponivel() != null ?
                dto.getQuantidadeDisponivel() : livroExistente.getQuantidadeDisponivel());


        return BibliotecaResponseDTO.fromEntity(bibliotecaRepository.save(livroExistente));
    }

    public void delete(Long id) {
        if (!bibliotecaRepository.existsById(id)) {
            throw new MinhaException("Livro não encontrado para o id: " + id);
        }
        bibliotecaRepository.deleteById(id);
    }

    public List<BibliotecaResponseDTO> findByAutor(String autor) {
        return bibliotecaRepository.findByAutorContainingIgnoreCase(autor).stream()
                .map(BibliotecaResponseDTO::fromEntity)
                .toList();

    }

}

package com.biblioteca_digital.service;

import com.biblioteca_digital.dto.LivroRequestDTO;
import com.biblioteca_digital.dto.LivroResponseDTO;
import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.handlers.MinhaException;
import com.biblioteca_digital.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public LivroResponseDTO save(LivroRequestDTO dto) {

        return LivroResponseDTO.fromEntity(livroRepository.save(LivroRequestDTO.dtoToEntity(dto)));


    }

    public LivroResponseDTO findById(Long id) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new MinhaException("Livro não encontrado para o id: " + id));
        return LivroResponseDTO.fromEntity(livro);
    }

    public List<LivroResponseDTO> findAll() {
        return livroRepository.findAll().stream()
                .map(LivroResponseDTO::fromEntity)
                .toList();
    }

    public LivroResponseDTO update(Long id, LivroRequestDTO dto) {
        Livro livro = livroRepository.findById(id)
                .orElseThrow(() -> new MinhaException("Coringa nao encontrado para o id: " + id));

        livro.setTitulo(dto.getTitulo() != null ?
                dto.getTitulo() : livro.getTitulo());

        livro.setAutor(dto.getAutor() != null ?
                dto.getAutor() : livro.getAutor());

        livro.setIsbn(dto.getIsbn() != null ?
                dto.getIsbn() : livro.getIsbn());

        livro.setQuantidadeExemplares(dto.getQuantidadeExemplares() != null ?
                dto.getQuantidadeExemplares() : livro.getQuantidadeExemplares());
        livro.setQuantidadeDisponivel(dto.getQuantidadeDisponivel() != null ?
                dto.getQuantidadeDisponivel() : livro.getQuantidadeDisponivel());
        return LivroResponseDTO.fromEntity(LivroRepository.save(livro));
    }
    public void delete(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new MinhaException("Coringa nao encontrado para o id: " + id);
        }
        livroRepository.deleteById(id);
}
    public LivroResponseDTO findByAutor(Long id) {
        Livro livro = livroRepository.findByAutor(id)
                .orElseThrow(() -> new MinhaException("Autor não encontrado para o id: " + id));
        return LivroResponseDTO.fromEntity(livro);
}


package com.biblioteca_digital.Service;

import com.biblioteca_digital.DTOs.LivroRequestDTO;
import com.biblioteca_digital.DTOs.LivroResponseDTO;
import com.biblioteca_digital.Entity.Livros;
import com.biblioteca_digital.Repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public LivroResponseDTO save(LivroRequestDTO dto) {
        Livros livros = livroRepository.save(LivroRequestDTO.dtoToEmatiy(dto));
        return LivroResponseDTO.entityToDto(livros);

    }

    public List<LivroResponseDTO> findAll() {
        return livroRepository.findAll().stream().map(LivroResponseDTO::entityToDto).toList();
    }

    public LivroResponseDTO fidById(Long id) {
        return LivroResponseDTO.entityToDto(livroRepository.findById(id).get());

    }

    public LivroResponseDTO update(Long id, LivroRequestDTO livroRequestDTO) {
        Optional<Livros> livroSalvo = livroRepository.findById(id);
        if (livroSalvo.isPresent()) {
            Livros livros = livroSalvo.get();

            livros.setTitulo(livroRequestDTO.getTitulo());
            livros.setAutor(livroRequestDTO.getAutor());
            livros.setIsbn(livroRequestDTO.getIsbn());
            livros.setQuantidadeDisponivel(livroRequestDTO.getQuantidadeDisponivel());
            livros.setQuantidadeExemplares(livroRequestDTO.getQuantidadeExemplares());
            return LivroResponseDTO.entityToDto(livroRepository.save(livros));
        }
        throw new RuntimeException("o id do livro não foi encontrado");
    }

    public void deleteById(Long id) {
        Optional<Livros> livroSalvo = livroRepository.findById(id);
        if (livroSalvo.isPresent()) {
            livroRepository.deleteById(id);
        }
        throw new RuntimeException("id nao encontrado");
    }
    public LivroResponseDTO fidByAutor(String autor) {
 return LivroResponseDTO.entityToDto((Livros) livroRepository.findByAutor(autor).get());
}
}

package com.biblioteca_digital.service;

import com.biblioteca_digital.dtos.LivroRequestDTO;
import com.biblioteca_digital.dtos.LivroResponseDTO;
import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    @Autowired
    private LivroRepository livroRepository;

    public LivroResponseDTO save(LivroRequestDTO livroRequestDTO){
        Livro livro = livroRepository.save(LivroRequestDTO.dtoToEntity(livroRequestDTO));
        return LivroResponseDTO.entityToDto(livro);
    }
    public List<LivroResponseDTO> findAll(){
        return livroRepository.findAll().stream()
                .map(LivroResponseDTO::entityToDto)
                .toList();
    }
    public LivroResponseDTO findById(Long id){
        return LivroResponseDTO.entityToDto(livroRepository.findById(id).get());
    }
    public LivroResponseDTO updateLivro(Long id, LivroRequestDTO livroRequestDTO) {
        Optional<Livro> livroSalvo = livroRepository.findById(id);
        if (livroSalvo.isPresent()) {
            Livro livro = livroSalvo.get();
            livro.setTitulo(livroRequestDTO.getTitulo());
            livro.setAutor(livroRequestDTO.getAutor());
            livro.setIsbn(livroRequestDTO.getIsbn());
            livro.setQuantidadeExemplares(livroRequestDTO.getQuantidadeExemplares());
            livro.setQuantidadeDisponivel(livroRequestDTO.getQuantidadeDisponivel());
            livro.setDataCadastro(livroRequestDTO.getDataCadastro());
            return LivroResponseDTO.entityToDto(livroRepository.save(livro));
        }
        public void deleteById ( long id){
            livroRepository.deleteById(id);
        }
        public LivroResponseDTO findByAutor (String) {
        return LivroResponseDTO.entityToDto(livroRepository.findByAutor(Autor).get());
        }
        throw new RuntimeException("Esse Livro não foi encontrado!");
    }

    public void deleteById(long id) {
        livroRepository.deleteById(id);
    }
}



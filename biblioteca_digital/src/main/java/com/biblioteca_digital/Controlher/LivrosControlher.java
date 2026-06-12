package com.biblioteca_digital.Controlher;

import com.biblioteca_digital.DTOs.LivroRequestDTO;
import com.biblioteca_digital.DTOs.LivroResponseDTO;
import com.biblioteca_digital.Repository.LivroRepository;
import com.biblioteca_digital.Service.LivroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("api/livros")
public class LivrosControlher {

    @Autowired
    private LivroService livroService;

    @Autowired
    private LivroRepository livroRepository;

    @PostMapping
    public LivroResponseDTO criarLivro(@RequestBody @Valid LivroRequestDTO dto) {
        return livroService.save(dto);
    }
    @GetMapping ("listar")
    public List<LivroResponseDTO> findAll() {
        return livroService.findAll();
    }
    @GetMapping("{id}")
    public LivroResponseDTO fidById(@PathVariable Long id) {
        return livroService.fidById(id);
    }
    @PutMapping("{id}")
    public LivroResponseDTO update(@PathVariable Long id, @RequestBody LivroRequestDTO jogoRequestDTO) {
        return livroService.update(id, jogoRequestDTO);
    }
    @DeleteMapping("{id}")
    public void deletar(@PathVariable Long id) {
        livroService.deleteById(id);
    }
    @GetMapping("{autor}")
    public LivroResponseDTO fidByAutor(@PathVariable String autor) {
        return livroService.fidByAutor(autor);
    }
}

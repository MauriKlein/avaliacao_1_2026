package com.biblioteca_digital.controller;

import com.biblioteca_digital.dtos.LivroRequestDTO;
import com.biblioteca_digital.dtos.LivroResponseDTO;
import com.biblioteca_digital.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/api/livro")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping
    public LivroResponseDTO save(@RequestBody LivroRequestDTO livroRequestDTO) {
        return  livroService.save(livroRequestDTO);
    }

    @GetMapping()
    public List<LivroResponseDTO> findAll() {
        return livroService.findAll();
    }

    @GetMapping("/{id}")
    public LivroResponseDTO findById(@PathVariable Long id) {
        return livroService.findById(id);
    }

    @PutMapping("/{id}")
    public LivroResponseDTO update(@PathVariable Long id, @RequestBody LivroRequestDTO livroRequestDTO){
        return livroService.updateLivro(id, livroRequestDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        livroService.deleteById(id);
    }

    @GetMapping("/{autor}")
    public LivroResponseDTO findByAutor(@PathVariable String) {
        return livroService.findByAutor(autor);
    }
}
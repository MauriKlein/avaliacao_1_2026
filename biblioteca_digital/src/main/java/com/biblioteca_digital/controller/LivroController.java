package com.biblioteca_digital.controller;

import com.biblioteca_digital.dtos.LivroRequestDTO;
import com.biblioteca_digital.dtos.LivroResponseDTO;
import com.biblioteca_digital.entity.Livro;
import com.biblioteca_digital.repository.LivroRepository;
import com.biblioteca_digital.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@ControllerAdvice
@CrossOrigin
@RestController
@RequestMapping("api/biblioteca_digital")

public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping
    public LivroResponseDTO save(@RequestBody LivroRequestDTO livroRequestDTO) {
        return livroService.save(livroRequestDTO);

    }

    @GetMapping("/{id}")
    public LivroResponseDTO findById(@PathVariable Long id) {
        return livroService.findById(id);
    }

    @GetMapping("/autor/{autor}")
    public List<Livro> listByAutor(@PathVariable String autor) {
        return livroService.findByAutorContainingIgnoreCase(autor);
    }

    @GetMapping()
    public List< LivroResponseDTO> findAll() {
        return livroService.findAll();

    }

    @DeleteMapping("api/livros/{id}")
    public void deleteByID(@PathVariable Long id) {
        livroService.deleteById(id);
    }

    @PutMapping("/{id}")
    public  LivroResponseDTO update( @PathVariable Long id, @RequestBody  LivroRequestDTO livroRequestDTO){
        return  livroService.updateLivro(id, livroRequestDTO);


    }
}



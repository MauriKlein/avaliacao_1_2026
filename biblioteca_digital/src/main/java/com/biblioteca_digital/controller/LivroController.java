package com.biblioteca_digital.controller;

import com.biblioteca_digital.dto.LivroRequestDTO;
import com.biblioteca_digital.dto.LivroResponseDTO;
import com.biblioteca_digital.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("api/livros")
public class livroController {
    @Autowired
    private LivroService livroService;
    @PostMapping
    public LivroResponseDTO save(@Valid @RequestBody LivroRequestDTO livroRequestDTO) {
        return livroService.save(livroRequestDTO);

    }
    @GetMapping("{id}")
    public LivroResponseDTO findById(@PathVariable Long id) {
        return livroService.findById(id);
    }
}
@PutMapping("{id}")
public LivroResponseDTO update(@PathVariable Long id, @Valid @RequestBody LivroRequestDTO livroRequestDTO) {

    return LivroService.update(id, livroRequestDTO);
}
@DeleteMapping("{id}")
public void delete(@PathVariable Long id) {
    LivroService.delete(id);
}
}
@GetMapping("{id}")
public LivroResponseDTO findByAutor(@PathVariable Long id){
    return LivroService.findByAutor(id);
}
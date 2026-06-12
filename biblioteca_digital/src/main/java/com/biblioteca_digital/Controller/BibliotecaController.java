package com.biblioteca_digital.Controller;

import com.biblioteca_digital.dtos.BibliotecaRequestDTO;
import com.biblioteca_digital.dtos.BibliotecaResponseDTO;
import com.biblioteca_digital.service.BibliotecaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("api/biblioteca")
public class BibliotecaController {
    @Autowired
    private BibliotecaService bibliotecaService;

    @PostMapping
    public BibliotecaResponseDTO save(@Valid @RequestBody BibliotecaRequestDTO BibliotecaRequestDTO) {
        return bibliotecaService.save(BibliotecaRequestDTO);
    }

    @GetMapping("{id}")
    public BibliotecaResponseDTO findById(@PathVariable Long id) {
        return bibliotecaService.findById(id);
    }

    @GetMapping
    public List<BibliotecaResponseDTO> findAll() {
        return bibliotecaService.findAll();
    }

    @PutMapping("/{id}")
    public BibliotecaResponseDTO editarLivro(@RequestParam Long id, @RequestBody BibliotecaRequestDTO bibliotecaRequestDTO) {
        return bibliotecaService.editarLivro(id, bibliotecaRequestDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bibliotecaService.delete(id);
    }

}

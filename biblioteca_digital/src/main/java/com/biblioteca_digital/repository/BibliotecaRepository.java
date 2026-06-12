package com.biblioteca_digital.repository;

import com.biblioteca_digital.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BibliotecaRepository extends JpaRepository<Livro, Long> {
    List<Livro> findByAutorContainingIgnoreCase(String autor);
}

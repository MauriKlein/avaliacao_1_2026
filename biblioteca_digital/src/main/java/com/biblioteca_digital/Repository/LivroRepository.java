package com.biblioteca_digital.Repository;

import com.biblioteca_digital.Entity.Livros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livros, Long > {
    Optional<List<Livros>> findByAutor(String autor);
}

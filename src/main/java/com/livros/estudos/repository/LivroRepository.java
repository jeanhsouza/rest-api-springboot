package com.livros.estudos.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.livros.estudos.entity.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
	Optional<Livro> findById(Long id);
}

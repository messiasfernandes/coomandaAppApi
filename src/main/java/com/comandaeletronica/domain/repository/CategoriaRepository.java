package com.comandaeletronica.domain.repository;


import com.comandaeletronica.domain.entidade.Categoria;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@NullMarked
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

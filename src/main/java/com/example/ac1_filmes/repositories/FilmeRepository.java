package com.example.ac1_filmes.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ac1_filmes.models.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long> {

    List<Filme> findByDuracaoGreaterThan(Integer duracao);

    List<Filme> findByDuracaoLessThanEqual(Integer duracao);

    List<Filme> findByTituloLike(String titulo);
}

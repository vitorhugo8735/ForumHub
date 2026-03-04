package com.example.demo.repositories;

import com.example.demo.models.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    
    Optional<Topico> findByTituloAndMensagem(String titulo, String mensagem);
    
    @Query("SELECT t FROM Topico t WHERE t.curso.nome = :nomeCurso ORDER BY t.dataCriacao ASC")
    Page<Topico> findByCursoNome(@Param("nomeCurso") String nomeCurso, Pageable pageable);
    
    @Query("SELECT t FROM Topico t WHERE YEAR(t.dataCriacao) = :ano ORDER BY t.dataCriacao ASC")
    Page<Topico> findByAno(@Param("ano") Integer ano, Pageable pageable);
    
    @Query("SELECT t FROM Topico t WHERE t.curso.nome = :nomeCurso AND YEAR(t.dataCriacao) = :ano ORDER BY t.dataCriacao ASC")
    Page<Topico> findByCursoNomeAndAno(@Param("nomeCurso") String nomeCurso, @Param("ano") Integer ano, Pageable pageable);
}


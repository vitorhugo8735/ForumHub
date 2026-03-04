package com.example.demo.controllers;

import com.example.demo.dtos.AtualizarTopicoDTO;
import com.example.demo.dtos.CriarTopicoDTO;
import com.example.demo.dtos.TopicoResponseDTO;
import com.example.demo.services.TopicoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/topicos")
@CrossOrigin(origins = "*", maxAge = 3600)
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    /**
     * Cria um novo tópico
     * @param dto Dados do tópico
     * @return Tópico criado com status 201
     */
    @PostMapping
    public ResponseEntity<TopicoResponseDTO> criar(@Valid @RequestBody CriarTopicoDTO dto) {
        TopicoResponseDTO topicoCriado = topicoService.criarTopico(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(topicoCriado);
    }

    /**
     * Lista todos os tópicos com paginação e filtros opcionais
     * @param pageable Parâmetros de paginação (padrão: 10 itens por página, ordenado por data de criação ASC)
     * @param nomeCurso Filtro opcional por nome do curso
     * @param ano Filtro opcional por ano
     * @return Lista paginada de tópicos
     */
    @GetMapping
    public ResponseEntity<Page<TopicoResponseDTO>> listarTodos(
            @PageableDefault(size = 10, sort = "dataCriacao", direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String nomeCurso,
            @RequestParam(required = false) Integer ano) {
        
        Page<TopicoResponseDTO> topicos;
        
        if (nomeCurso != null && ano != null) {
            topicos = topicoService.listarPorCursoEAno(nomeCurso, ano, pageable);
        } else if (nomeCurso != null) {
            topicos = topicoService.listarPorCurso(nomeCurso, pageable);
        } else if (ano != null) {
            topicos = topicoService.listarPorAno(ano, pageable);
        } else {
            topicos = topicoService.listarTodos(pageable);
        }
        
        return ResponseEntity.ok(topicos);
    }

    /**
     * Obtém um tópico específico pelo ID
     * @param id ID do tópico
     * @return Tópico encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> obterPorId(@PathVariable Long id) {
        TopicoResponseDTO topico = topicoService.obterPorId(id);
        return ResponseEntity.ok(topico);
    }

    /**
     * Atualiza um tópico existente
     * @param id ID do tópico
     * @param dto Novos dados do tópico
     * @return Tópico atualizado
     */
    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody AtualizarTopicoDTO dto) {
        TopicoResponseDTO topicoAtualizado = topicoService.atualizar(id, dto);
        return ResponseEntity.ok(topicoAtualizado);
    }

    /**
     * Deleta um tópico
     * @param id ID do tópico
     * @return Status 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        topicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

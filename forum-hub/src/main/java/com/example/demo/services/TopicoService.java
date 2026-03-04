package com.example.demo.services;

import com.example.demo.dtos.AtualizarTopicoDTO;
import com.example.demo.dtos.CriarTopicoDTO;
import com.example.demo.dtos.TopicoResponseDTO;
import com.example.demo.exceptions.RecursoNaoEncontradoException;
import com.example.demo.exceptions.ToplicoDuplicadoException;
import com.example.demo.models.Curso;
import com.example.demo.models.StatusTopico;
import com.example.demo.models.Topico;
import com.example.demo.models.Usuario;
import com.example.demo.repositories.CursoRepository;
import com.example.demo.repositories.TopicoRepository;
import com.example.demo.repositories.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public TopicoService(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    @Transactional
    public TopicoResponseDTO criarTopico(CriarTopicoDTO dto) {
        // Validar se tópico duplicado existe
        topicoRepository.findByTituloAndMensagem(dto.getTitulo(), dto.getMensagem())
                .ifPresent(topico -> {
                    throw new ToplicoDuplicadoException(
                        "Já existe um tópico com o mesmo título e mensagem"
                    );
                });

        // Validar se usuário existe
        Usuario autor = usuarioRepository.findById(dto.getAutorId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                    "Usuário com ID " + dto.getAutorId() + " não encontrado"
                ));

        // Validar se curso existe
        Curso curso = cursoRepository.findById(dto.getCursoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                    "Curso com ID " + dto.getCursoId() + " não encontrado"
                ));

        Topico topico = Topico.builder()
                .titulo(dto.getTitulo())
                .mensagem(dto.getMensagem())
                .autor(autor)
                .curso(curso)
                .status(StatusTopico.ABERTO)
                .build();

        Topico topicoSalvo = topicoRepository.save(topico);
        return converterParaDTO(topicoSalvo);
    }

    public Page<TopicoResponseDTO> listarTodos(Pageable pageable) {
        return topicoRepository.findAll(pageable)
                .map(this::converterParaDTO);
    }

    public Page<TopicoResponseDTO> listarPorCurso(String nomeCurso, Pageable pageable) {
        return topicoRepository.findByCursoNome(nomeCurso, pageable)
                .map(this::converterParaDTO);
    }

    public Page<TopicoResponseDTO> listarPorAno(Integer ano, Pageable pageable) {
        return topicoRepository.findByAno(ano, pageable)
                .map(this::converterParaDTO);
    }

    public Page<TopicoResponseDTO> listarPorCursoEAno(String nomeCurso, Integer ano, Pageable pageable) {
        return topicoRepository.findByCursoNomeAndAno(nomeCurso, ano, pageable)
                .map(this::converterParaDTO);
    }

    public TopicoResponseDTO obterPorId(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                    "Tópico com ID " + id + " não encontrado"
                ));
        return converterParaDTO(topico);
    }

    @Transactional
    public TopicoResponseDTO atualizar(Long id, AtualizarTopicoDTO dto) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                    "Tópico com ID " + id + " não encontrado"
                ));

        // Validar se haverá duplicação com outro tópico (excluindo o tópico atual)
        if (!topico.getTitulo().equals(dto.getTitulo()) || !topico.getMensagem().equals(dto.getMensagem())) {
            topicoRepository.findByTituloAndMensagem(dto.getTitulo(), dto.getMensagem())
                    .ifPresent(topicoExistente -> {
                        throw new ToplicoDuplicadoException(
                            "Já existe um tópico com o mesmo título e mensagem"
                        );
                    });
        }

        topico.setTitulo(dto.getTitulo());
        topico.setMensagem(dto.getMensagem());

        Topico topicoAtualizado = topicoRepository.save(topico);
        return converterParaDTO(topicoAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                    "Tópico com ID " + id + " não encontrado"
                ));
        topicoRepository.delete(topico);
    }

    private TopicoResponseDTO converterParaDTO(Topico topico) {
        return TopicoResponseDTO.builder()
                .id(topico.getId())
                .titulo(topico.getTitulo())
                .mensagem(topico.getMensagem())
                .dataCriacao(topico.getDataCriacao())
                .dataAtualizacao(topico.getDataAtualizacao())
                .status(topico.getStatus())
                .autorNome(topico.getAutor().getNome())
                .cursoNome(topico.getCurso().getNome())
                .build();
    }
}

package com.example.demo.dtos;

import com.example.demo.models.StatusTopico;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TopicoResponseDTO {

    private Long id;

    private String titulo;

    private String mensagem;

    private LocalDateTime dataCriacao;

    private LocalDateTime dataAtualizacao;

    private StatusTopico status;

    private String autorNome;

    private String cursoNome;
}

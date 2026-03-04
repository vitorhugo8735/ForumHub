package com.example.demo.services;

import com.example.demo.dtos.RegistroUsuarioDTO;
import com.example.demo.exceptions.RecursoNaoEncontradoException;
import com.example.demo.models.Perfil;
import com.example.demo.models.Usuario;
import com.example.demo.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Registra um novo usuário
     * @param dto Dados do usuário
     * @return Usuário criado
     */
    @Transactional
    public Usuario registrarUsuario(RegistroUsuarioDTO dto) {
        if (usuarioRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        Usuario usuario = Usuario.builder()
                .email(dto.getEmail())
                .nome(dto.getNome())
                .senha(passwordEncoder.encode(dto.getSenha()))
                .perfil(Perfil.USUARIO)
                .build();

        return usuarioRepository.save(usuario);
    }

    /**
     * Obtém um usuário por ID
     * @param id ID do usuário
     * @return Usuário encontrado
     */
    public Usuario obterPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                    "Usuário com ID " + id + " não encontrado"
                ));
    }
}

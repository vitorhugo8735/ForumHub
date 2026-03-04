package com.example.demo.controllers;

import com.example.demo.dtos.RegistroUsuarioDTO;
import com.example.demo.models.Usuario;
import com.example.demo.services.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Registra um novo usuário
     * @param dto Dados do usuário
     * @return Usuário criado
     */
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody RegistroUsuarioDTO dto) {
        try {
            Usuario usuario = usuarioService.registrarUsuario(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("{\"id\": " + usuario.getId() + ", \"email\": \"" + usuario.getEmail() + 
                           "\", \"nome\": \"" + usuario.getNome() + "\", \"mensagem\": \"Usuário criado com sucesso\"}");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("{\"mensagem\": \"" + ex.getMessage() + "\", \"status\": \"ERRO\"}");
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"mensagem\": \"Erro ao registrar usuário\", \"status\": \"ERRO\"}");
        }
    }
}

package com.example.demo.infra;

import com.example.demo.repositories.UsuarioRepository;
import com.example.demo.services.TokenService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        var tokenHeader = recuperarToken(request);
        
        if (tokenHeader != null) {
            try {
                var email = tokenService.validarTokenEExtrairEmail(tokenHeader);
                var usuario = usuarioRepository.findByEmail(email)
                        .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
                
                var authentication = new UsernamePasswordAuthenticationToken(
                    usuario, 
                    null, 
                    usuario.getAuthorities()
                );
                
                SecurityContextHolder.getContext().setAuthentication(authentication);
            } catch (RuntimeException ex) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json");
                response.getWriter().write("{\"mensagem\": \"" + ex.getMessage() + "\", \"status\": \"ERRO\"}");
                return;
            }
        }
        
        filterChain.doFilter(request, response);
    }

    /**
     * Recupera o token do header Authorization
     * @param request HttpServletRequest
     * @return Token ou null se não encontrado
     */
    private String recuperarToken(HttpServletRequest request) {
        var authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }
        return null;
    }
}

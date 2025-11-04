package com.example.desafio.Controller;

import com.example.desafio.Service.UsuarioService;
import com.example.desafio.Entities.UsuarioModel;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import com.example.desafio.config.JwtService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;
    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(JwtService jwtService, UsuarioService usuarioService, PasswordEncoder passwordEncoder) {
        this.jwtService = jwtService;
        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String celular = credentials.get("celular");
        String senha = credentials.get("senha");

        UsuarioModel usuario = usuarioService.buscarPorCelular(celular);

        if (usuario != null && passwordEncoder.matches(senha, usuario.getSenha())) {
            String token = jwtService.generateToken(usuario.getCelular());
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "tipo", "Bearer"));
        }

        return ResponseEntity.status(401).body(Map.of("mensagem", "Credenciais inválidas"));
    }
}
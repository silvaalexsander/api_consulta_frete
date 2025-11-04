package com.example.desafio.Service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.desafio.Entities.UsuarioModel;
import com.example.desafio.Repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioModel salvar(UsuarioModel model) {
        // Criptografa a senha antes de salvar
        model.setSenha(passwordEncoder.encode(model.getSenha()));
        return usuarioRepository.save(model);
    }

    public List<UsuarioModel> listarTodos() {
        return usuarioRepository.findAll();
    }

    public UsuarioModel buscarPorCelular(String celular) {
        return usuarioRepository.findByCelular(celular).orElse(null);
    }
}
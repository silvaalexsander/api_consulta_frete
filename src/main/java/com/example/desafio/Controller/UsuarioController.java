package com.example.desafio.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.desafio.DTO.UsuarioDTO;
import com.example.desafio.Entities.UsuarioModel;
import com.example.desafio.Service.UsuarioService;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<UsuarioDTO> criar(@RequestBody UsuarioModel model) {
        if (model == null ||
                model.getNome() == null || model.getNome().isEmpty() ||
                model.getSenha() == null || model.getSenha().isEmpty() ||
                model.getCelular() == null || model.getCelular().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        UsuarioModel usuarioCriado = usuarioService.salvar(model);
        UsuarioDTO usuarioDTO = new UsuarioDTO();
        usuarioDTO.setNome(usuarioCriado.getNome());
        usuarioDTO.setCelular(usuarioCriado.getCelular());
        return ResponseEntity.ok(usuarioDTO);
    }

    @GetMapping
    public List<UsuarioModel> listarTodos() {
        return usuarioService.listarTodos();
    }

}

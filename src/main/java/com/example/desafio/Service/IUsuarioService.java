package com.example.desafio.Service;

import java.util.List;

import com.example.desafio.Entities.UsuarioModel;

public interface IUsuarioService {

    public UsuarioModel salvar(UsuarioModel usuario);
    public List<UsuarioModel> listarTodos();

}

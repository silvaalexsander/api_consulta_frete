package com.example.desafio.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "T_USUARIO")
public class UsuarioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_USUARIO")
    private Integer IdUsuario;

    @Column(name = "NOME", nullable = true)
    private String Nome;

    @Column(name = "CELULAR", nullable = true, unique = true)
    private String Celular;

    @Column(name = "SENHA", nullable = true)
    private String Senha;

    // Getters and Setters

    public Integer getId() {
        return IdUsuario;
    }

    public void setId(Integer id) {
        this.IdUsuario = id;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        this.Nome = nome;
    }

    public String getCelular() {
        return Celular;
    }

    public void setCelular(String celular) {
        this.Celular = celular;
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String senha) {
        this.Senha = senha;
    }
}

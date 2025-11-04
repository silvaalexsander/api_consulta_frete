package com.example.desafio.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "T_USUARIO")
public class UsuarioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_USUARIO")
    private Integer idUsuario;

    @Column(name = "NOME", nullable = true)
    private String nome;

    @Column(name = "CELULAR", nullable = true, unique = true)
    private String celular;

    @Column(name = "SENHA", nullable = true)
    private String senha;

    // Getters and Setters (camelCase)
    public Integer getId() {
        return idUsuario;
    }

    public void setId(Integer id) {
        this.idUsuario = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

}

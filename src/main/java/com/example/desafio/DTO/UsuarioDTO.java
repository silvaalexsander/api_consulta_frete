package com.example.desafio.DTO;
import jakarta.validation.constraints.NotBlank;

public class UsuarioDTO {

    @NotBlank(message = "Nome é obrigatório")
    private String Nome;

    @NotBlank(message = "Senha é obrigatória")
    private String Senha;

    @NotBlank(message = "Celular é obrigatório")
    private String Celular;

    // Constructors
    public UsuarioDTO() {}

    public UsuarioDTO(String nome, String senha, String celular) {
        this.Nome = nome;
        this.Senha = senha;
        this.Celular = celular;
    }

    // Getters and Setters
    public String getNome() {
        return Nome;
    }

    public void setNome(String nome) {
        this.Nome = nome;
    }

    public String getSenha() {
        return Senha;
    }

    public void setSenha(String senha) {
        this.Senha = senha;
    }

    public String getCelular() {
        return Celular;
    }

    public void setCelular(String celular) {
        this.Celular = celular;
    }
}

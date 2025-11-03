package com.example.desafio.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RequestEnvioDTO {
    @NotBlank(message = "Nome Remetente é obrigatório")
    private String NomeRemetente;

    @NotBlank(message = "Endereço Remetente é obrigatório")
    private String Endereco;

    @NotBlank(message = "CEP origem é obrigatório")
    private String CepOrigem;

    @NotBlank(message = "CEP destino é obrigatório")
    private String CepDestino;

    @NotNull(message = "Altura é obrigatória")
    private Double Altura;

    @NotNull(message = "Largura é obrigatória")
    private Double Largura;

    @NotNull(message = "Peso é obrigatório")
    private Double Peso;

    @NotNull(message = "Comprimento é obrigatório")
    private Double Comprimento;

    public RequestEnvioDTO() {
    }

    public RequestEnvioDTO(String NomeRemetente, String Endereco, String CepOrigem, String CepDestino, Double Altura,
            Double Largura, Double Peso, Double Comprimento) {
        this.NomeRemetente = NomeRemetente;
        this.Endereco = Endereco;
        this.CepOrigem = CepOrigem;
        this.CepDestino = CepDestino;
        this.Altura = Altura;
        this.Largura = Largura;
        this.Peso = Peso;
        this.Comprimento = Comprimento;
    }

    public String getNomeRemetente() {
        return NomeRemetente;
    }

    public void setNomeRemetente(String NomeRemetente) {
        this.NomeRemetente = NomeRemetente;
    }

    public String getEndereco() {
        return Endereco;
    }

    public void setEndereco(String Endereco) {
        this.Endereco = Endereco;
    }

    public String getCepOrigem() {
        return CepOrigem;
    }

    public void setCepOrigem(String CepOrigem) {
        this.CepOrigem = CepOrigem;
    }

    public String getCepDestino() {
        return CepDestino;
    }

    public void setCepDestino(String CepDestino) {
        this.CepDestino = CepDestino;
    }

    public Double getAltura() {
        return Altura;
    }

    public void setAltura(Double Altura) {
        this.Altura = Altura;
    }

    public Double getLargura() {
        return Largura;
    }

    public void setLargura(Double Largura) {
        this.Largura = Largura;
    }

    public Double getPeso() {
        return Peso;
    }

    public void setPeso(Double Peso) {
        this.Peso = Peso;
    }

    public Double getComprimento() {
        return Comprimento;
    }

    public void setComprimento(Double Comprimento) {
        this.Comprimento = Comprimento;
    }

}

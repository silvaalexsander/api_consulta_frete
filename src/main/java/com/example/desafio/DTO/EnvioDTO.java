package com.example.desafio.DTO;

import jakarta.validation.constraints.NotBlank;

public class EnvioDTO {

    @NotBlank(message = "Nome Remetente é obrigatório")
    private String NomeRemetente;

    @NotBlank(message = "Endereço Remetente é obrigatório")
    private String Endereco;

    @NotBlank(message = "CEP origem é obrigatório")
    private String CepOrigem;

    @NotBlank(message = "CEP destino é obrigatório")
    private String CepDestino;

    @NotBlank(message = "Altura é obrigatória")
    private Double Altura;

    @NotBlank(message = "Largura é obrigatória")
    private Double Largura;

    @NotBlank(message = "Peso é obrigatório")
    private Double Peso;

    private Double ValorPac;

    private Double ValorSedex;
    
    private Integer PrazoPac;
    
    private Integer PrazoSedex;
    
    private String LinkPostagem;
    
    private Integer IdUsuario;

    public EnvioDTO() {
    }

    public EnvioDTO(String nomeRemetente, String endereco, String cepOrigem, String cepDestino, Double altura, Double largura, Double peso, Double valorPac, Double valorSedex, Integer prazoPac, Integer prazoSedex, String linkPostagem, Integer idUsuario) {
        this.NomeRemetente = nomeRemetente;
        this.Endereco = endereco;
        this.CepOrigem = cepOrigem;
        this.CepDestino = cepDestino;
        this.Altura = altura;
        this.Largura = largura;
        this.Peso = peso;
        this.ValorPac = valorPac;
        this.ValorSedex = valorSedex;
        this.PrazoPac = prazoPac;
        this.PrazoSedex = prazoSedex;
        this.LinkPostagem = linkPostagem;
        this.IdUsuario = idUsuario;
    }

    // Getters and Setters

    public String getNomeRemetente() {
        return NomeRemetente;
    }
    
    public void setNomeRemetente(String nomeRemetente) {
        NomeRemetente = nomeRemetente;
    }
    
    public String getEndereco() {
        return Endereco;
    }
    
    public void setEndereco(String endereco) {
        Endereco = endereco;
    }

    public String getCepOrigem() {
        return CepOrigem;
    }

    public void setCepOrigem(String cepOrigem) {
        CepOrigem = cepOrigem;
    }

    public String getCepDestino() {
        return CepDestino;
    }

    public void setCepDestino(String cepDestino) {
        CepDestino = cepDestino;
    }

    public Double getAltura() {
        return Altura;
    }

    public void setAltura(Double altura) {
        Altura = altura;
    }

    public Double getLargura() {
        return Largura;
    }

    public void setLargura(Double largura) {
        Largura = largura;
    }

    public Double getPeso() {
        return Peso;
    }

    public void setPeso(Double peso) {
        Peso = peso;
    }

    public Double getValorPac() {
        return ValorPac;
    }

    public void setValorPac(Double valorPac) {
        ValorPac = valorPac;
    }

    public Double getValorSedex() {
        return ValorSedex;
    }

    public void setValorSedex(Double valorSedex) {
        ValorSedex = valorSedex;
    }

    public Integer getPrazoPac() {
        return PrazoPac;
    }

    public void setPrazoPac(Integer prazoPac) {
        PrazoPac = prazoPac;
    }

    public Integer getPrazoSedex() {
        return PrazoSedex;
    }

    public void setPrazoSedex(Integer prazoSedex) {
        PrazoSedex = prazoSedex;
    }

    public String getLinkPostagem() {
        return LinkPostagem;
    }

    public void setLinkPostagem(String linkPostagem) {
        LinkPostagem = linkPostagem;
    }

    public Integer getIdUsuario() {
        return IdUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        IdUsuario = idUsuario;
    }

}

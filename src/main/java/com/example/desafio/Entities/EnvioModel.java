package com.example.desafio.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_ENVIO")
public class EnvioModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ENVIO")
    private Integer IdEnvio;

    @Column(name = "CEP_ORIGEM", nullable = true)
    private String CepOrigem;

    @Column(name = "CEP_DESTINO", nullable = true)
    private String CepDestino;

    @Column(name = "VALOR_PAC", nullable = true)
    private Double ValorPac;

    @Column(name = "VALOR_SEDEX", nullable = true)
    private Double ValorSedex;

    @Column(name = "PRAZO_PAC", nullable = true)
    private Integer PrazoPac;

    @Column(name = "PRAZO_SEDEX", nullable = true)
    private Integer PrazoSedex;

    @Column(name = "LINK_POSTAGEM", nullable = true)
    private String LinkPostagem;

    @Column(name = "ALTURA", nullable = true)
    private Double Altura;

    @Column(name = "LARGURA", nullable = true)
    private Double Largura;

    @Column(name = "PESO", nullable = true)
    private Double Peso;

    @Column(name = "COMPRIMENTO", nullable = true)
    private Double Comprimento;

    @Column(name = "DH_INICIO", nullable = true)
    private String DhInicio;

    @Column(name = "NOME_REMETENTE", nullable = true)
    private String NomeRemetente;

    @Column(name = "ENDERECO", nullable = true)
    private String Endereco;

    // Getters and Setters
    public Integer getIdEnvio() {
        return IdEnvio;
    }

    public void setIdEnvio(Integer idEnvio) {
        IdEnvio = idEnvio;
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

    public Double getComprimento() {
        return Comprimento;
    }

    public void setComprimento(Double comprimento) {
        Comprimento = comprimento;
    }

    public String getDhInicio() {
        return DhInicio;
    }

    public void setDhInicio(String dhInicio) {
        DhInicio = dhInicio;
    }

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
}

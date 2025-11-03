package com.example.desafio.DTO;

public class ResponseEnvioDTO {

    private String NomeRemetente;
    private String Endereco;
    private String CepOrigem;
    private String CepDestino;
    private FreteDTO Frete;
    private String Mensagem;

    public ResponseEnvioDTO() {
    }

    public ResponseEnvioDTO(String nomeRemetente, String endereco, String cepOrigem, String cepDestino, FreteDTO frete, String mensagem) {
        NomeRemetente = nomeRemetente;
        Endereco = endereco;
        CepOrigem = cepOrigem;
        CepDestino = cepDestino;
        Frete = frete;
        Mensagem = mensagem;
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

    public FreteDTO getFrete() {
        return Frete;
    }

    public void setFrete(FreteDTO frete) {
        Frete = frete;
    }

    public String getMensagem() {
        return Mensagem;
    }

    public void setMensagem(String mensagem) {
        Mensagem = mensagem;
    }

}

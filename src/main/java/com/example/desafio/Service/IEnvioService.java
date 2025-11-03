package com.example.desafio.Service;

import java.util.List;

import com.example.desafio.DTO.RequestEnvioDTO;
import com.example.desafio.DTO.ResponseEnvioDTO;
import com.example.desafio.Entities.EnvioModel;

public interface IEnvioService {

    public ResponseEnvioDTO calcularFrete(RequestEnvioDTO envio);

    public List<EnvioModel> obterTodosEnvios();
}

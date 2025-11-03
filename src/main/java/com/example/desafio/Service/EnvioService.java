package com.example.desafio.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import com.example.desafio.DTO.RequestEnvioDTO;
import com.example.desafio.DTO.ResponseEnvioDTO;
import com.example.desafio.DTO.FreteDTO;
import com.example.desafio.DTO.MelhorEnvioResponseDTO;
import com.example.desafio.config.ApiTokenConfig;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

import java.io.IOException;
import java.util.List;

import com.example.desafio.Entities.EnvioModel;
import com.example.desafio.Repository.IEnvioRepository;

@Service
public class EnvioService implements IEnvioService {

    @Autowired
    private ApiTokenConfig apiTokenConfig;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final IEnvioRepository repository;

    @Autowired
    public EnvioService(IEnvioRepository repository) {
        this.repository = repository;
    }

    @Override
    public ResponseEnvioDTO calcularFrete(RequestEnvioDTO envio) {
        if (envio.getCepOrigem() == null || envio.getCepOrigem().isEmpty() ||
                envio.getCepDestino() == null || envio.getCepDestino().isEmpty()) {
            throw new IllegalArgumentException("CEP de origem e destino devem ser fornecidos.");
        }

        // Valida se os CEPs são válidos
        if (!validaCEP(envio.getCepOrigem()) || !validaCEP(envio.getCepDestino())) {
            throw new IllegalArgumentException("CEP invalido");
        }

        // Se chegou até aqui, os CEPs são válidos - calcula o frete
        return calcularFreteValido(envio);
    }

    @Override
    public List<EnvioModel> obterTodosEnvios() {
        return repository.findAll();
    }

    private ResponseEnvioDTO calcularFreteValido(RequestEnvioDTO envio) {
        try {
            OkHttpClient client = new OkHttpClient();

            String altura = String.valueOf(envio.getAltura());
            String largura = String.valueOf(envio.getLargura());
            String peso = String.valueOf(envio.getPeso());
            String comprimento = String.valueOf(envio.getComprimento());
            String cepOrigem = envio.getCepOrigem().replaceAll("[^0-9]", "");
            String cepDestino = envio.getCepDestino().replaceAll("[^0-9]", "");

            MediaType mediaType = MediaType.parse("application/json");
            String jsonBody = String.format(
                    "{\"from\":{\"postal_code\":\"%s\"},\"to\":{\"postal_code\":\"%s\"},\"package\":{\"height\":%s,\"width\":%s,\"length\":%s,\"weight\":%s}}",
                    cepOrigem, cepDestino, altura, largura, comprimento, peso);

            RequestBody body = RequestBody.create(jsonBody, mediaType);
            Request request = new Request.Builder()
                    .url("https://www.melhorenvio.com.br/api/v2/me/shipment/calculate")
                    .post(body)
                    .addHeader("Accept", "application/json")
                    .addHeader("Content-Type", "application/json")
                    .addHeader("Authorization", "Bearer " + apiTokenConfig.getToken())
                    .addHeader("User-Agent", "Aplicacao alexsander.silva14@live.com")
                    .build();

            Response response = client.newCall(request).execute();

            if (response.isSuccessful()) {
                var responseBody = response.body();
                if (responseBody != null) {
                    String jsonResponse = responseBody.string();
                    return processarRespostaMelhorEnvio(jsonResponse, envio);
                }
            } else {
                throw new RuntimeException("Erro na API Melhor Envio: " + response.code());
            }
            throw new RuntimeException("Resposta vazia da API Melhor Envio");
        } catch (IOException e) {
            throw new RuntimeException("Erro ao calcular o frete: " + e.getMessage(), e);
        }
    }

    private ResponseEnvioDTO processarRespostaMelhorEnvio(String jsonResponse, RequestEnvioDTO envio) {
        try {
            List<MelhorEnvioResponseDTO> fretes = objectMapper.readValue(
                    jsonResponse,
                    new TypeReference<List<MelhorEnvioResponseDTO>>() {
                    });

            FreteDTO frete = new FreteDTO();

            // Busca PAC e SEDEX na resposta
            for (MelhorEnvioResponseDTO freteItem : fretes) {
                if ("PAC".equalsIgnoreCase(freteItem.getName())) {
                    frete.setValorPAC(freteItem.getPriceAsDouble());
                    frete.setPrazoPAC(freteItem.getDeliveryTime());
                } else if ("SEDEX".equalsIgnoreCase(freteItem.getName())) {
                    frete.setValorSEDEX(freteItem.getPriceAsDouble());
                    frete.setPrazoSEDEX(freteItem.getDeliveryTime());
                }
            }

            ResponseEnvioDTO response = new ResponseEnvioDTO(
                    envio.getNomeRemetente(),
                    envio.getEndereco(),
                    envio.getCepOrigem(),
                    envio.getCepDestino(),
                    frete,
                    "Frete calculado com sucesso");

            EnvioModel envioModel = new EnvioModel();
            envioModel.setCepOrigem(envio.getCepOrigem());
            envioModel.setCepDestino(envio.getCepDestino());
            envioModel.setAltura(envio.getAltura());
            envioModel.setLargura(envio.getLargura());
            envioModel.setPeso(envio.getPeso());
            envioModel.setComprimento(envio.getComprimento());
            envioModel.setNomeRemetente(envio.getNomeRemetente());
            envioModel.setEndereco(envio.getEndereco());
            envioModel.setValorPac(frete.getValorPAC());
            envioModel.setValorSedex(frete.getValorSEDEX());
            envioModel.setPrazoPac(frete.getPrazoPAC());
            envioModel.setPrazoSedex(frete.getPrazoSEDEX());
            envioModel.setDhInicio(java.time.LocalDateTime.now().toString());
            envioModel.setLinkPostagem("N/A");
            this.repository.save(envioModel);

            return response;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar resposta da API Melhor Envio: " + e.getMessage(), e);
        }
    }

    private boolean validaCEP(String cep) {
        // Remove caracteres não numéricos
        String cepLimpo = cep.replaceAll("[^0-9]", "");

        // Verifica se tem 8 dígitos
        if (cepLimpo.length() != 8) {
            return false;
        }

        // Formata o CEP para a consulta
        String cepFormatado = cepLimpo.substring(0, 5) + "-" + cepLimpo.substring(5);

        try {
            OkHttpClient client = new OkHttpClient().newBuilder()
                    .build();
            Request request = new Request.Builder()
                    .url("https://viacep.com.br/ws/" + cepFormatado + "/json/")
                    .method("GET", null)
                    .build();
            Response response = client.newCall(request).execute();
            if (response.isSuccessful()) {
                var responseBody = response.body();
                if (responseBody != null) {
                    String bodyString = responseBody.string();
                    // Se a resposta contém erro, o CEP é inválido
                    return !bodyString.contains("\"erro\": true");
                }
            }
            return false; // Se não conseguiu obter resposta válida, considera inválido

        } catch (IOException e) {
            throw new RuntimeException("Erro ao validar CEP: " + cep, e);
        }
    }

}
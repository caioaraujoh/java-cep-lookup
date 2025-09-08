package model;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

import javax.management.RuntimeErrorException;

import com.google.gson.Gson;

public class ConsultaCep {

    public Endereco busEndereco(String cep){

        URI endereco = URI.create("https://viacep.com.br/ws/" + cep + "/json/");

        HttpRequest request = HttpRequest.newBuilder()
            .uri(endereco)
            .build();
        
        
        try{
        HttpResponse<String> response = HttpClient
            .newHttpClient()
            .send(request, HttpResponse.BodyHandlers.ofString());

        return new Gson().fromJson(response.body(), Endereco.class);

        }catch (Exception e) {
            throw new RuntimeException("Não conseguimos obter o endereço a partir desse cep.");
        }
                
    }
}
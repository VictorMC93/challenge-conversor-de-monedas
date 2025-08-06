package com.aluracursos.conversormonedas.modelos;

import com.google.gson.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorDeMonedas {
    String valor1;
    String valor2;
    double cantidad;
    public ConversorDeMonedas(String valor1, String valor2, double cantidad) {
        this.valor1=valor1;
        this.valor2=valor2;
        this.cantidad=cantidad;
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/10f2dea4a593938188ebed44/pair/"+valor1+"/"+valor2+"/"+cantidad);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()//la peticion a la pagina
                .uri(direccion)
                .build();
        try {
            HttpResponse<String> response = client//enviar peticion
                    .send(request, HttpResponse.BodyHandlers.ofString());
            String json=response.body();
            JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();
            double valorFinal = jsonObject.get("conversion_result").getAsDouble();
            System.out.println("El valor "+cantidad+" ["+valor1+"] corresponde al valor final de =>>> "+valorFinal+" ["+valor2+"]");
        } catch (Exception e) {
            System.out.println(e.getMessage());
            throw new RuntimeException("ERROR");
        }
    }
}

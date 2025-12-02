package com.conversor.api;

import com.conversor.models.LatestRates;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {
    public static final String API_KEY = "4514edc780f424d74717c8f8";
    public static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    private HttpClient client;
    private Gson gson;

    public ApiClient() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }


 public LatestRates obtenerTasas(String baseCode) throws Exception {

        String url =  "https://v6.exchangerate-api.com/v6/4514edc780f424d74717c8f8/latest/" + baseCode;
        HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url))
                .GET()
                .build();


     HttpResponse<String> response = client.send (request,HttpResponse.BodyHandlers.ofString());

     return gson.fromJson(response.body(), LatestRates.class);

        }
  }

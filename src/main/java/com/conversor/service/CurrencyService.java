package com.conversor.service;

import com.google.gson.Gson;
import com.conversor.models.ConversionResultado;
import com.conversor.models.LatestRates;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyService {
    private static final String API_KEY = "4514edc780f424d74717c8f8";

    public ConversionResultado convertir(String base, String target, double amount) throws IOException {

        String urlStr ="https://v6.exchangerate-api.com/v6/4514edc780f424d74717c8f8/pair/" + base + "/" + target + "/" + amount;

        URL url = new URL(urlStr);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        Scanner scanner = new Scanner(connection.getInputStream());
        StringBuilder json = new StringBuilder();
        while (scanner.hasNext()) json.append(scanner.nextLine());
            scanner.close();
            return new Gson().fromJson(json.toString(), ConversionResultado.class);
        }


        public LatestRates obtenerLatest(String base) throws IOException {

            String urlStr = " https://v6.exchangerate-api.com/v6/4514edc780f424d74717c8f8/latest/" + base;

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            Scanner scanner = new Scanner(connection.getInputStream());
            StringBuilder json = new StringBuilder();

            while (scanner.hasNext()) json.append(scanner.nextLine());
            scanner.close();
            return new Gson().fromJson(json.toString(), LatestRates.class);
        }

    }


package com.weather;

import java.io.IOException;
import java.time.Instant;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class WeatherService {
    private final String apiKey;
    protected final OkHttpClient client;
    private final String baseUrl;

    public WeatherService(String apiKey) {
        this(apiKey, "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric", new OkHttpClient());
    }

    public WeatherService(String apiKey, String baseUrl, OkHttpClient client) {
        this.apiKey = apiKey;
        this.baseUrl = baseUrl;
        this.client = client;
    }

    public WeatherData fetchWeather(String city) throws IOException {
        String url = String.format(baseUrl, city, apiKey);
        Request request = new Request.Builder().url(url).build();
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("API request failed with status code: " + response.code());
            }
            if (response.body() == null) {
                throw new IOException("API response body is null");
            }
            JsonObject json;
            try {
                json = JsonParser.parseString(response.body().string()).getAsJsonObject();
            } catch (Exception e) {
                throw new IOException("Failed to parse API response", e);
            }
            if (!json.has("main") || !json.has("weather")) {
                throw new IOException("Invalid API response structure");
            }
            double temp = json.getAsJsonObject("main").get("temp").getAsDouble();
            int humidity = json.getAsJsonObject("main").get("humidity").getAsInt();
            String description = json.getAsJsonArray("weather").get(0).getAsJsonObject().get("description").getAsString();
            String timestamp = Instant.now().toString();
            return new WeatherData(city, temp, humidity, description, timestamp);
        }
    }
}

package com.weather;


import okhttp3.OkHttpClient;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;

import static org.junit.Assert.*;


public class WeatherServiceTest {
    private MockWebServer mockWebServer;
    private WeatherService weatherService;

    @Before
    public void setup() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();

        weatherService = new WeatherService("dummy-api-key") {
            @Override
            public WeatherData fetchWeather(String city) throws IOException {
                return super.fetchWeather(city);
            }
        };
    }

    @After
    public void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    public void testFetchWeather_parsesResponseCorrectly() throws Exception {
        mockWebServer.enqueue(new MockResponse()
                .setBody("{\"main\":{\"temp\":23.5,\"humidity\":60},\"weather\":[{\"description\":\"clear sky\"}]}")
                .setResponseCode(200)
                .addHeader("Content-Type", "application/json"));

        String mockBaseUrl = mockWebServer.url("/data/2.5/weather?q=%s&appid=%s&units=metric").toString();
        WeatherService service = new WeatherService("dummy", mockBaseUrl, new OkHttpClient());

        WeatherData data = service.fetchWeather("Tokyo");
        assertEquals(23.5, data.getTemperatureC(), 0.01);
    }
}

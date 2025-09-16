package com.weather;

public class WeatherData {
    private final String city;
    private final double temperatureC;
    private final int humidity;
    private final String description;
    private final String timestamp;

    public WeatherData(String city, double temperatureC, int humidity, String description, String timestamp) {
        this.city = city;
        this.temperatureC = temperatureC;
        this.humidity = humidity;
        this.description = description;
        this.timestamp = timestamp;
    }

    public String getCity() {
        return city;
    }

    public double getTemperatureC() {
        return temperatureC;
    }

    public int getHumidity() {
        return humidity;
    }

    public String getDescription() {
        return description;
    }

    public String getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("%s: %.1f°C, %d%% humidity, %s (%s)", city, temperatureC, humidity, description,
                timestamp);
    }
}

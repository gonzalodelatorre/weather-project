package com.weather;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class WeatherCsvWriter {
    private final PrintWriter writer;
    private boolean headerWritten = false;

    public WeatherCsvWriter(String filename) {
        try {
            this.writer = new PrintWriter(new FileWriter(filename));
        } catch (IOException e) {
            throw new RuntimeException("Failed to open CSV file", e);
        }
    }

    public void write(WeatherData data) {
        if (!headerWritten) {
            writer.println("city,temperature_c,humidity,description,timestamp");
            headerWritten = true;
        }
        writer.printf("%s,%.1f,%d,%s,%s%n",
                data.getCity(), data.getTemperatureC(), data.getHumidity(),
                data.getDescription(), data.getTimestamp());
    }

    public void close() {
        writer.close();
    }
}

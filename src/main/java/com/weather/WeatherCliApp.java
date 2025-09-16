package com.weather;

import org.apache.commons.cli.*;

import java.io.IOException;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

public class WeatherCliApp {

    public static void main(String[] args) {
        Options options = new Options();
        options.addOption("c", "city", true, "City name (Tokyo, Osaka, Kyoto)");
        options.addOption("a", "all", false, "Fetch weather for all default cities");
        options.addOption("f", "format", true, "Output format: text, json, csv (default: text)");

        CommandLineParser parser = new DefaultParser();
        HelpFormatter formatter = new HelpFormatter();
        CommandLine cmd;

        try {
            cmd = parser.parse(options, args);
        } catch (ParseException e) {
            System.out.println(e.getMessage());
            formatter.printHelp("weather-cli", options);
            System.exit(1);
            return;
        }

        String apiKey = System.getenv("OPENWEATHERMAP_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("Error: OPENWEATHERMAP_API_KEY environment variable not set.");
            System.exit(1);
        }

        WeatherService service = new WeatherService(apiKey);
        List<String> cities;

        if (cmd.hasOption("all")) {
            cities = Arrays.asList("Tokyo", "Osaka", "Kyoto");
        } else if (cmd.hasOption("city")) {
            cities = List.of(cmd.getOptionValue("city"));
        } else {
            System.err.println("Error: must specify --city <name> or --all");
            formatter.printHelp("weather-cli", options);
            return;
        }

        String format = cmd.getOptionValue("format", "text").toLowerCase();

        if (format.equals("csv")) {
            WeatherCsvWriter csvWriter = new WeatherCsvWriter("weather.csv");
            for (String city : cities) {
                try {
                    WeatherData data = service.fetchWeather(city);
                    csvWriter.write(data);
                } catch (IOException e) {
                    System.err.println("Failed to fetch weather for " + city + ": " + e.getMessage());
                }
            }
            csvWriter.close();
            System.out.println("CSV written to weather.csv at " + Instant.now());
        } else {
            for (String city : cities) {
                try {
                    WeatherData data = service.fetchWeather(city);
                    switch (format) {
                    case "json":
                        System.out.printf("{\"city\":\"%s\",\"temp\":%.1f,\"humidity\":%d,\"description\":\"%s\",\"timestamp\":\"%s\"}%n",
                                data.getCity(), data.getTemperatureC(), data.getHumidity(),
                                data.getDescription(), data.getTimestamp());
                        break;
                    case "text":
                    default:
                        System.out.println(data);
                        break;
                    }
                } catch (IOException e) {
                    System.err.println("Failed to fetch weather for " + city + ": " + e.getMessage());
                }
            }
        }
    }
}

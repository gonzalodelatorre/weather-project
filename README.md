# Weather CLI Project

A simple Java command-line utility to fetch current weather information for cities in Japan (Tokyo, Osaka, Kyoto) using the OpenWeatherMap API.

## Features

* Fetches **temperature**, **humidity**, and **weather description** for specified cities.
* CLI utility using Apache Commons CLI for arguments.
* Handles HTTP errors and invalid responses.
* Unit and integration tests included (using JUnit and MockWebServer).

## Prerequisites

* Java 11 or higher
* Maven 3.x
* OpenWeatherMap API key (free)

## How to Obtain an API Key

1. Go to [OpenWeatherMap](https://home.openweathermap.org/users/sign_up) and create a free account.
2. After signing in, go to **API Keys** section in your profile.
3. Copy your API key.

## Setting the API Key

Before running the CLI, set the environment variable `OPENWEATHERMAP_API_KEY`:

### macOS/Linux (bash/zsh):

```bash
export OPENWEATHERMAP_API_KEY=your_api_key_here
```

### Windows (cmd):

```cmd
setx OPENWEATHERMAP_API_KEY "your_api_key_here"
```

> Replace `your_api_key_here` with the key you obtained from OpenWeatherMap.

## Build the Project

From the project root:

```bash
mvn clean package
```

This will create an executable JAR with dependencies:

```
target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Running the CLI

Run the CLI specifying the city or all default cities and optionally the format:

### Single city (default format is text)
```bash
java -jar target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar --city Tokyo
java -jar target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar --city Kyoto --format json
java -jar target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar --city Osaka --format csv
```

### All cities
```bash
java -jar target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar --all
java -jar target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar --all --format json
java -jar target/weather-project-1.0-SNAPSHOT-jar-with-dependencies.jar --all --format csv
```

### Example output

**Text format:**
```
City: Tokyo
Temperature: 23.5°C
Humidity: 60%
Description: clear sky
Timestamp: 2025-09-17T12:34:56Z
```

**JSON format:**
```json
{"city":"Tokyo","temp":23.5,"humidity":60,"description":"clear sky","timestamp":"2025-09-17T12:34:56Z"}
```

**CSV format:**
```
City,Temperature,Humidity,Description,Timestamp
Tokyo,23.5,60,clear sky,2025-09-17T12:34:56Z
Osaka,25.1,55,partly cloudy,2025-09-17T12:34:57Z
Kyoto,22.8,65,light rain,2025-09-17T12:35:01Z
```

> Notes:
> - Always pass `--city <name>` or `--all`; `--format` only changes the output style.
> - Supported formats: text (default), json, csv.
> - CSV output writes to `weather.csv` in the current directory.

## Running Tests

The project includes unit and integration tests using JUnit and MockWebServer:

```bash
mvn test
```

## Dependencies

* [OkHttp](https://square.github.io/okhttp/) – HTTP client
* [Gson](https://github.com/google/gson) – JSON parsing
* [Apache Commons CLI](https://commons.apache.org/proper/commons-cli/) – CLI argument parsing
* [JUnit 4](https://junit.org/junit4/) – Testing
* [MockWebServer](https://github.com/square/okhttp/tree/master/mockwebserver) – HTTP mocking for tests

## Notes

* The CLI currently supports **Tokyo, Osaka, and Kyoto**.
* Ensure your API key is valid and the environment variable is set before running.
* Handles HTTP errors gracefully and prints messages when the API is unavailable.

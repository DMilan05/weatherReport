package org.example.service;

import org.example.entity.WeatherData;
import org.example.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class WeatherService {

    private final WeatherRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${weather.api.key}")
    private String apiKey;


    public WeatherService(WeatherRepository repository) {
        this.repository = repository;
    }

    public WeatherData fetchWeather(String city) {
        try {
            String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city
                    + "&appid=" + apiKey + "&units=metric";

            Map<String, Object> response = restTemplate.getForObject(url, Map.class);
            Map<String, Object> main = (Map<String, Object>) response.get("main");
            Map<String, Object> wind = (Map<String, Object>) response.get("wind");

            double temp = ((Number) main.get("temp")).doubleValue();
            double humidity = ((Number) main.get("humidity")).doubleValue();
            double windSpeed = ((Number) wind.get("speed")).doubleValue();

            WeatherData data = WeatherData.builder()
                    .city(city)
                    .temperature(temp)
                    .humidity(humidity)
                    .windSpeed(windSpeed)
                    .timestamp(LocalDateTime.now())
                    .build();

            repository.save(data);
            return data;

        } catch (Exception e) {
            System.err.println("❌ Weather API hiba: " + e.getMessage());
            return null;
        }
    }




    public List<WeatherData> getAllWeatherData() {
        return repository.findAll();
    }
}

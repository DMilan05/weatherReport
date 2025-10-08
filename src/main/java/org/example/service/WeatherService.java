package org.example.service;

import org.example.entity.WeatherData;
import org.example.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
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
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" +
                city + "&appid=" + apiKey + "&units=metric";
        Map<String, Object> response = restTemplate.getForObject(url, Map.class);
        double temp = ((Map<String, Double>) response.get("main")).get("temp");
        double humidity = ((Map<String, Double>) response.get("main")).get("humidity");
        double wind = ((Map<String, Double>) ((Map<String, Object>) response.get("wind"))).get("speed");

        WeatherData data = new WeatherData(city, temp, humidity, wind, LocalDateTime.now());
        repository.save(data);
        return data;
    }

    public List<WeatherData> getAllWeatherData() {
        return repository.findAll();
    }
}

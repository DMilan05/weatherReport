package org.example.controller;

import org.example.service.WeatherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/weather")
public class WeatherController {
    private final WeatherService service;

    public WeatherController(WeatherService weatherService) {
        this.service = weatherService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("weatherList", service.getAllWeatherData());
        return "index";
    }

    @PostMapping("/refresh")
    public String refreshWeather(@RequestParam String city) {
        service.fetchWeather(city);
        return "redirect:/";
    }
}

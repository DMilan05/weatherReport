package org.example.controller;

import org.example.entity.WeatherData;
import org.example.service.WeatherService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WeatherController {
    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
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
